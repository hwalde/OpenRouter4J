package de.entwicklertraining.openrouter4j;

import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.api.base.ApiHttpConfiguration;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiResponse;
import de.entwicklertraining.openrouter4j.api.OpenRouterEndpoints;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionRequest;
import de.entwicklertraining.openrouter4j.messages.OpenRouterMessagesRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;

/**
 * Ein Client für die OpenRouter-API mit integrierter Rate-Limit-Prüfung.
 * OpenRouter verwendet Bearer Token Authentication im Authorization Header.
 *
 * <p>The client automatically reads the API key from the OPENROUTER_API_KEY environment variable
 * if not explicitly provided via {@link ApiHttpConfiguration}.
 */
public final class OpenRouterClient extends OpenRouterEndpoints {

    private static final String DEFAULT_BASE_URL = "https://openrouter.ai/api/v1";

    private static final ThreadLocal<Boolean> SUPPRESS_GLOBAL_AUTHORIZATION =
            ThreadLocal.withInitial(() -> Boolean.FALSE);

    private static final class GlobalAuthRequestModifier
            implements java.util.function.Consumer<java.net.http.HttpRequest.Builder> {
        private final String authValue;

        private GlobalAuthRequestModifier(String authValue) {
            this.authValue = authValue;
        }

        @Override
        public void accept(java.net.http.HttpRequest.Builder reqBuilder) {
            if (!Boolean.TRUE.equals(SUPPRESS_GLOBAL_AUTHORIZATION.get())) {
                reqBuilder.setHeader("Authorization", authValue);
            }
        }
    }

    private volatile OpenRouterAppAttribution appAttribution;
    private volatile OpenRouterClient alphaClient;

    /**
     * Creates a new OpenRouterClient with default settings.
     * The API key is read from the OPENROUTER_API_KEY environment variable.
     */
    public OpenRouterClient() {
        this(ApiClientSettings.builder().build(), null, DEFAULT_BASE_URL);
    }

    /**
     * Creates a new OpenRouterClient with custom settings.
     * The API key is read from the OPENROUTER_API_KEY environment variable.
     *
     * @param settings Client settings for retry behavior and timeouts
     */
    public OpenRouterClient(ApiClientSettings settings) {
        this(settings, null, DEFAULT_BASE_URL);
    }

    /**
     * Creates a new OpenRouterClient with custom settings and HTTP configuration.
     *
     * @param settings Client settings for retry behavior and timeouts
     * @param httpConfig HTTP configuration including authentication headers
     */
    public OpenRouterClient(ApiClientSettings settings, ApiHttpConfiguration httpConfig) {
        this(settings, httpConfig, DEFAULT_BASE_URL);
    }

    /**
     * Creates a new OpenRouterClient with custom settings, HTTP configuration, and base URL.
     *
     * @param settings Client settings for retry behavior and timeouts
     * @param httpConfig HTTP configuration including authentication headers (can be null)
     * @param customBaseUrl Custom base URL for the API
     */
    public OpenRouterClient(ApiClientSettings settings, ApiHttpConfiguration httpConfig, String customBaseUrl) {
        super(settings, buildHttpConfig(httpConfig));

        setBaseUrl(customBaseUrl);

        // Register OpenRouter-specific HTTP status code exceptions: the enriched
        // subclasses carry the OpenRouterErrorMetadata accessors (error body metadata,
        // Retry-After) and remain catchable as their api-base supertypes.
        registerStatusCodeException(400, OpenRouterRequestRejectedException.class, "HTTP 400 (Bad Request)", false);
        registerStatusCodeException(403, OpenRouterPermissionDeniedException.class, "HTTP 403 (Forbidden)", false);
        registerStatusCodeException(404, OpenRouterNotFoundException.class, "HTTP 404 (Not Found)", false);
        registerStatusCodeException(429, OpenRouterRateLimitOrQuotaException.class, "HTTP 429 (Rate Limited)", true);
        registerStatusCodeException(500, OpenRouterServerErrorException.class, "HTTP 500 (Internal Server Error)", true);
        registerStatusCodeException(503, OpenRouterServiceUnavailableException.class, "HTTP 503 (Service Unavailable)", true);
        registerStatusCodeException(504, OpenRouterServerTimeoutException.class, "HTTP 504 (Gateway Timeout)", false);
    }

    /**
     * Builds the HTTP configuration, adding the API key from environment variable if not already set,
     * and registering a request modifier that suppresses the client's global {@code Authorization}
     * header on the current thread when a single request supplies its own {@code Authorization}
     * header (see {@link #runRequest}).
     */
    private static ApiHttpConfiguration buildHttpConfig(ApiHttpConfiguration existingConfig) {
        String resolvedAuthHeader = null;
        java.util.Map<String, String> nonAuthGlobals = new java.util.LinkedHashMap<>();
        if (existingConfig != null) {
            if (existingConfig.getRequestModifiers() != null) {
                for (java.util.function.Consumer<java.net.http.HttpRequest.Builder> mod
                        : existingConfig.getRequestModifiers()) {
                    if (mod instanceof GlobalAuthRequestModifier) {
                        // Already processed by buildHttpConfig (e.g. reused by alphaClient()).
                        return existingConfig;
                    }
                }
            }
            for (java.util.Map.Entry<String, String> entry : existingConfig.getGlobalHeaders().entrySet()) {
                if (entry.getKey() != null && entry.getKey().equalsIgnoreCase("Authorization")) {
                    resolvedAuthHeader = entry.getValue();
                } else {
                    nonAuthGlobals.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (resolvedAuthHeader == null) {
            String apiKey = System.getenv("OPENROUTER_API_KEY");
            if (apiKey != null && !apiKey.isEmpty()) {
                resolvedAuthHeader = "Bearer " + apiKey;
            }
        }
        if (resolvedAuthHeader == null) {
            return existingConfig != null ? existingConfig : new ApiHttpConfiguration();
        }

        // Emit the client's global Authorization header via the FIRST request modifier
        // (matching global-header precedence before any caller-supplied request modifiers)
        // rather than globalHeaders so a single request that supplies its own Authorization
        // header (e.g. Authorization: Payment ... paired with X-Api-Key on
        // POST /credits/purchases) can suppress it on the calling thread via
        // SUPPRESS_GLOBAL_AUTHORIZATION without mutating the shared httpConfig field.
        java.util.List<java.util.function.Consumer<java.net.http.HttpRequest.Builder>> modifiers =
                new java.util.ArrayList<>();
        modifiers.add(new GlobalAuthRequestModifier(resolvedAuthHeader));
        if (existingConfig != null && existingConfig.getRequestModifiers() != null) {
            modifiers.addAll(existingConfig.getRequestModifiers());
        }

        ApiHttpConfiguration.Builder builder = ApiHttpConfiguration.builder()
                .headers(nonAuthGlobals)
                .requestModifiers(modifiers);
        if (existingConfig != null) {
            builder.streamingEnabled(existingConfig.isStreamingEnabled())
                    .streamingFormat(existingConfig.getDefaultStreamingFormat())
                    .streamingHeaders(existingConfig.getStreamingHeaders());
        }
        return builder.build();
    }

    /**
     * Converts any 2xx HTTP response ({@code 201 Created}, {@code 202 Accepted},
     * {@code 204 No Content}) into a normal {@code createResponse(...)} result
     * with its response headers attached, working around {@code api-base}'s
     * {@code statusCode == 200} check in {@code ApiClient.runRequest}.
     * <p>
     * Also suppresses the client's global {@code Authorization: Bearer ...}
     * header on the current thread for the duration of a single exchange when
     * the request supplies its own {@code Authorization} header via
     * {@code getAdditionalHeaders()} (e.g. {@code Authorization: Payment ...}
     * paired with {@code X-Api-Key} on {@code POST /credits/purchases}),
     * because {@code api-base} applies per-request headers with
     * {@code HttpRequest.Builder.header(...)} (which appends rather than
     * replaces). Using a {@link ThreadLocal} flag checked by the request
     * modifier keeps the shared {@code httpConfig} untouched and thread-safe
     * across concurrent requests.
     */
    @Override
    protected <T extends de.entwicklertraining.api.base.ApiRequest<U>, U extends de.entwicklertraining.api.base.ApiResponse<T>> U runRequest(
            T request, de.entwicklertraining.api.base.ApiRequestExecutionContext<T, U> context) {
        boolean suppressAuth = request != null
                && request.getAdditionalHeaders() != null
                && request.getAdditionalHeaders().keySet().stream()
                        .anyMatch(k -> k != null && k.equalsIgnoreCase("Authorization"));
        if (suppressAuth) {
            SUPPRESS_GLOBAL_AUTHORIZATION.set(Boolean.TRUE);
        }
        try {
            return super.runRequest(request, context);
        } catch (ApiClientException ex) {
            de.entwicklertraining.api.base.ApiErrorContext errorContext = ex.getApiErrorContext();
            if (errorContext != null) {
                int status = errorContext.statusCode();
                if (status >= 200 && status < 300) {
                    U response;
                    if (request.isBinaryResponse()) {
                        byte[] bytes = context.getResponseBytes();
                        response = request.createResponse(bytes == null ? new byte[0] : bytes);
                    } else {
                        String body = errorContext.responseBody();
                        response = request.createResponse(body == null ? "" : body);
                    }
                    response.setResponseHeaders(errorContext.responseHeaders());
                    return response;
                }
            }
            throw ex;
        } finally {
            if (suppressAuth) {
                SUPPRESS_GLOBAL_AUTHORIZATION.remove();
            }
        }
    }

    /** Requests with a streaming handler take the streaming path, so that the handler receives the events. */
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ApiRequest<U>, U extends ApiResponse<T>> U sendRequest(T request) {
        return request.isStreamingEnabled() ? (U) unwrapped(() -> execute(request)) : super.sendRequest(request);
    }

    /** See {@link #sendRequest}. */
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ApiRequest<U>, U extends ApiResponse<T>> U sendRequestWithRetry(T request) {
        return request.isStreamingEnabled() ? (U) unwrapped(() -> executeWithRetry(request))
                : super.sendRequestWithRetry(request);
    }

    /** Streaming runs on another thread, which wraps errors: callers get the same exceptions as without streaming. */
    private static <X> X unwrapped(java.util.function.Supplier<X> call) {
        try {
            return call.get();
        } catch (StreamingTimeoutException e) {
            throw new ApiTimeoutException(e.getMessage(), e);
        } catch (java.util.concurrent.CompletionException e) {
            RuntimeException best = e;
            Throwable cause = e.getCause();
            for (int depth = 0; cause != null && depth < 20; depth++, cause = cause.getCause()) {
                if (cause instanceof StreamingTimeoutException) {
                    throw new ApiTimeoutException(cause.getMessage(), cause);
                }
                if (cause instanceof RuntimeException r) {
                    best = r;
                }
                if (cause instanceof ApiClientException && !(cause instanceof StreamingException)) {
                    break;
                }
            }
            throw best;
        }
    }

    public OpenRouterChat chat() {
        return new OpenRouterChat(this);
    }

    /**
     * The Anthropic Messages API on OpenRouter:
     * POST /messages (top-level {@code system}, {@code max_tokens} required
     * by Anthropic semantics, SSE streaming with the Anthropic event model).
     *
     * @return the starting point for the request
     */
    public OpenRouterMessagesRequest.Builder messages() {
        return new OpenRouterMessagesRequest.Builder(this);
    }

    /**
     * The OpenAI Responses API on OpenRouter:
     * POST /responses (the successor surface for features that only exist
     * there, e.g. full {@code openrouter:tool_search} support,
     * {@code openrouter:apply_patch}, subagent function inheritance). SSE
     * streaming with the Responses event model.
     *
     * @return the starting point for the request
     */
    public OpenRouterResponsesRequest.Builder responses() {
        return new OpenRouterResponsesRequest.Builder(this);
    }

    /**
     * The internal client for the {@code /api/alpha} namespace, created
     * lazily on first use with the same settings, HTTP configuration and app
     * attribution as this client.
     *
     * @return the alpha-namespace client
     */
    @Override
    protected OpenRouterClient alphaClient() {
        OpenRouterClient result = alphaClient;
        if (result == null) {
            synchronized (this) {
                result = alphaClient;
                if (result == null) {
                    result = new OpenRouterClient(settings, httpConfig, alphaBaseUrl());
                    result.appAttribution(this.appAttribution);
                    alphaClient = result;
                }
            }
        }
        return result;
    }

    String alphaBaseUrl() {
        String base = getBaseUrl();
        if (base.endsWith("/api/alpha")) {
            return base;
        }
        if (base.endsWith("/api/v1")) {
            return base.substring(0, base.length() - "/api/v1".length()) + "/api/alpha";
        }
        return base + "/api/alpha";
    }

    /**
     * Configures app attribution headers (app URL, display name, marketplace
     * categories) once on the client; they are then sent with every request.
     * <p>
     * Per-request configuration via the
     * {@code httpReferer}/{@code appTitle}/{@code appCategories} builder methods
     * wins over this client-level default for that single request.
     * <p>
     * JSON fields: none - the values travel as the {@code HTTP-Referer},
     * {@code X-OpenRouter-Title} (legacy alias {@code X-Title}) and
     * {@code X-OpenRouter-Categories} (max 2 categories) HTTP headers.
     *
     * @param attribution the attribution data, or {@code null} to remove a previously
     *        configured client-level attribution
     * @return this client instance
     * <p>
     * Also the only typed way to hide a new app: with
     * {@code OpenRouterAppAttribution.Builder#hidden(boolean)} every request sends
     * {@code X-OpenRouter-App-Visibility: hidden}, including a Chat Completions
     * request that overrides {@code httpReferer}.
     */
    public OpenRouterClient appAttribution(OpenRouterAppAttribution attribution) {
        this.appAttribution = attribution;
        OpenRouterClient alpha = alphaClient;
        if (alpha != null) {
            alpha.appAttribution(attribution);
        }
        return this;
    }

    /**
     * @return the client-level app attribution, or {@code null} when none is configured
     */
    public OpenRouterAppAttribution appAttribution() {
        return appAttribution;
    }

    public static class OpenRouterChat {
        private final OpenRouterClient client;

        public OpenRouterChat(OpenRouterClient client) {
            this.client = client;
        }

        public OpenRouterChatCompletionRequest.Builder completion() {
            return OpenRouterChatCompletionRequest.builder(client);
        }
    }

    @Override
    protected OpenRouterClient client() {
        return this;
    }
}
