package de.entwicklertraining.openrouter4j;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.api.base.ApiHttpConfiguration;
import de.entwicklertraining.openrouter4j.activity.OpenRouterAnalyticsMetaRequest;
import de.entwicklertraining.openrouter4j.activity.OpenRouterActivityRequest;
import de.entwicklertraining.openrouter4j.activity.OpenRouterAnalyticsQueryRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterSpeechModelGetRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterSpeechModelsListRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterSpeechRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterSttRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterTranscriptionModelGetRequest;
import de.entwicklertraining.openrouter4j.audio.OpenRouterTranscriptionModelsListRequest;
import de.entwicklertraining.openrouter4j.byok.OpenRouterByokCreateRequest;
import de.entwicklertraining.openrouter4j.byok.OpenRouterByokDeleteRequest;
import de.entwicklertraining.openrouter4j.byok.OpenRouterByokGetRequest;
import de.entwicklertraining.openrouter4j.byok.OpenRouterByokListRequest;
import de.entwicklertraining.openrouter4j.byok.OpenRouterByokUpdateRequest;
import de.entwicklertraining.openrouter4j.batches.OpenRouterBatchDeleteRequest;
import de.entwicklertraining.openrouter4j.batches.OpenRouterBatchGetRequest;
import de.entwicklertraining.openrouter4j.batches.OpenRouterBatchListRequest;
import de.entwicklertraining.openrouter4j.batches.OpenRouterBatchSubmitRequest;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionRequest;
import de.entwicklertraining.openrouter4j.containers.OpenRouterContainerFileContentRequest;
import de.entwicklertraining.openrouter4j.containers.OpenRouterContainerFileGetRequest;
import de.entwicklertraining.openrouter4j.containers.OpenRouterContainerFileListRequest;
import de.entwicklertraining.openrouter4j.containers.OpenRouterContainerFilePromoteRequest;
import de.entwicklertraining.openrouter4j.containers.OpenRouterContainers;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchaseCreateRequest;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchaseGetRequest;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditsRequest;
import de.entwicklertraining.openrouter4j.decisions.OpenRouterDecisionsRequest;
import de.entwicklertraining.openrouter4j.systemone.OpenRouterSystemOneRequest;
import de.entwicklertraining.openrouter4j.embeddings.OpenRouterEmbeddingsModelsRequest;
import de.entwicklertraining.openrouter4j.embeddings.OpenRouterEmbeddingsRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileContentRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileDeleteRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileGetRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileListRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileUploadRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFiles;
import de.entwicklertraining.openrouter4j.externalusers.OpenRouterExternalUserCreateRequest;
import de.entwicklertraining.openrouter4j.externalusers.OpenRouterExternalUserDeactivateRequest;
import de.entwicklertraining.openrouter4j.externalusers.OpenRouterExternalUserGetRequest;
import de.entwicklertraining.openrouter4j.externalusers.OpenRouterExternalUserUpdateRequest;
import de.entwicklertraining.openrouter4j.externalusers.OpenRouterExternalUsersListRequest;
import de.entwicklertraining.openrouter4j.extractions.OpenRouterExtractionsRequest;
import de.entwicklertraining.openrouter4j.generation.OpenRouterGenerationContentRequest;
import de.entwicklertraining.openrouter4j.generation.OpenRouterGenerationFeedbackRequest;
import de.entwicklertraining.openrouter4j.generation.OpenRouterGenerationRequest;
import de.entwicklertraining.openrouter4j.guardrailpolicies.*;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailAllKeyAssignmentsListRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailAllMemberAssignmentsListRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailCreateRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailDeleteRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailGetRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailKeyAssignmentsListRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailKeysAssignRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailKeysUnassignRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailMemberAssignmentsListRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailMembersAssignRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailMembersUnassignRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailUpdateRequest;
import de.entwicklertraining.openrouter4j.guardrails.OpenRouterGuardrailsListRequest;
import de.entwicklertraining.openrouter4j.image.OpenRouterImageGenerationRequest;
import de.entwicklertraining.openrouter4j.image.OpenRouterImageModelEndpointsRequest;
import de.entwicklertraining.openrouter4j.image.OpenRouterImageModelsRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterKeyCreateRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterKeyDeleteRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterKeyGetRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterKeyUpdateRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterKeysListRequest;
import de.entwicklertraining.openrouter4j.keys.OpenRouterCurrentKeyRequest;
import de.entwicklertraining.openrouter4j.messages.OpenRouterMessagesRequest;
import de.entwicklertraining.openrouter4j.models.OpenRouterModelEndpointsRequest;
import de.entwicklertraining.openrouter4j.models.OpenRouterModelRequest;
import de.entwicklertraining.openrouter4j.models.OpenRouterModelsCountRequest;
import de.entwicklertraining.openrouter4j.models.OpenRouterModelsListRequest;
import de.entwicklertraining.openrouter4j.models.OpenRouterUserModelsRequest;
import de.entwicklertraining.openrouter4j.observability.OpenRouterObservabilityDestinationCreateRequest;
import de.entwicklertraining.openrouter4j.observability.OpenRouterObservabilityDestinationDeleteRequest;
import de.entwicklertraining.openrouter4j.observability.OpenRouterObservabilityDestinationGetRequest;
import de.entwicklertraining.openrouter4j.observability.OpenRouterObservabilityDestinationUpdateRequest;
import de.entwicklertraining.openrouter4j.observability.OpenRouterObservabilityDestinationsListRequest;
import de.entwicklertraining.openrouter4j.oauth.OpenRouterAuthorizationCodeExchangeRequest;
import de.entwicklertraining.openrouter4j.oauth.OpenRouterCreateAuthorizationCodeRequest;
import de.entwicklertraining.openrouter4j.oauth.OpenRouterJwksRequest;
import de.entwicklertraining.openrouter4j.oauth.OpenRouterWorkloadIdentityExchangeRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointActivateRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointCreateRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointDeleteRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointDisableRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointEnableRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointGetRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointUpdateRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointValidateRequest;
import de.entwicklertraining.openrouter4j.privateendpoints.OpenRouterPrivateEndpointsListRequest;
import de.entwicklertraining.openrouter4j.privateproviders.OpenRouterPrivateProviderCreateRequest;
import de.entwicklertraining.openrouter4j.privateproviders.OpenRouterPrivateProviderDeleteRequest;
import de.entwicklertraining.openrouter4j.privateproviders.OpenRouterPrivateProviderGetRequest;
import de.entwicklertraining.openrouter4j.privateproviders.OpenRouterPrivateProviderUpdateRequest;
import de.entwicklertraining.openrouter4j.privateproviders.OpenRouterPrivateProvidersListRequest;
import de.entwicklertraining.openrouter4j.providers.OpenRouterProvidersRequest;
import de.entwicklertraining.openrouter4j.providers.OpenRouterZdrEndpointsRequest;
import de.entwicklertraining.openrouter4j.publicdata.OpenRouterAppRankingsRequest;
import de.entwicklertraining.openrouter4j.publicdata.OpenRouterBenchmarksRequest;
import de.entwicklertraining.openrouter4j.publicdata.OpenRouterRankingsDailyRequest;
import de.entwicklertraining.openrouter4j.publicdata.OpenRouterSessionCostRequest;
import de.entwicklertraining.openrouter4j.publicdata.OpenRouterTaskClassificationsRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetDeleteRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetGetRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetRestoreRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetUpsertFromChatRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetUpsertFromMessagesRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetUpsertFromResponsesRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetVersionGetRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetVersionsListRequest;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetsListRequest;
import de.entwicklertraining.openrouter4j.rerank.OpenRouterRerankRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupMappingCreateRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupMappingDeleteRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupMappingGetRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupMappingUpdateRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupMappingsListRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimGroupsListRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimSyncJobCreateRequest;
import de.entwicklertraining.openrouter4j.scim.OpenRouterScimSyncJobGetRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternChatRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternCreateRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternConnectionsRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternDaemonAccessRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternDeleteRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternGetRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternInvokeRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternProvisionRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternSuspendRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternUpdateRequest;
import de.entwicklertraining.openrouter4j.interns.OpenRouterInternsListRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultInternEffectiveSecretsListRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultInternSecretDeleteRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultInternSecretStoreRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultInternSecretsListRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultSecretCopyRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultSecretDeleteRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultSecretStoreRequest;
import de.entwicklertraining.openrouter4j.vault.OpenRouterVaultSecretsListRequest;
import de.entwicklertraining.openrouter4j.tools.OpenRouterToolGetRequest;
import de.entwicklertraining.openrouter4j.tools.OpenRouterToolsListRequest;
import de.entwicklertraining.openrouter4j.video.OpenRouterVideoContentRequest;
import de.entwicklertraining.openrouter4j.video.OpenRouterVideoGenerationRequest;
import de.entwicklertraining.openrouter4j.video.OpenRouterVideoJobRequest;
import de.entwicklertraining.openrouter4j.video.OpenRouterVideoModelsRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterOrganizationMembersListRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterOrganizationSettingsGetRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterOrganizationSettingsUpdateRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspacesListRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceBudgetDeleteRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceBudgetGetRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceBudgetsListRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceBudgetUpsertRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceCreateRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceDeleteRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceGetRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceMembersAddRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceMembersListRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceMembersRemoveRequest;
import de.entwicklertraining.openrouter4j.workspace.OpenRouterWorkspaceUpdateRequest;

/**
 * Ein Client für die OpenRouter-API mit integrierter Rate-Limit-Prüfung.
 * OpenRouter verwendet Bearer Token Authentication im Authorization Header.
 *
 * <p>The client automatically reads the API key from the OPENROUTER_API_KEY environment variable
 * if not explicitly provided via {@link ApiHttpConfiguration}.
 */
public final class OpenRouterClient extends ApiClient {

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

    public OpenRouterChat chat() {
        return new OpenRouterChat(this);
    }

    /**
     * Reads the credit balance of the account ({@code GET /credits},
     * management key required), and exposes the agent credit purchase surface
     * via {@link OpenRouterCreditsRequest.Builder#purchases()}
     * ({@code POST /credits/purchases} and
     * {@code GET /credits/purchases/{id}}).
     *
     * @return the starting point for the credit balance request (or
     *         {@code .purchases()} for agent credit purchases)
     */
    public OpenRouterCreditsRequest.Builder credits() {
        return new OpenRouterCreditsRequest.Builder(this);
    }

    /**
     * Entry point for the agent credit purchase endpoints
     * ({@code POST /credits/purchases} and
     * {@code GET /credits/purchases/{id}}, Machine Payments Protocol;
     * management key required) - equivalent to
     * {@code client.credits().purchases()}.
     *
     * @return the credit purchases facade
     */
    public OpenRouterCreditPurchases creditPurchases() {
        return new OpenRouterCreditPurchases(this);
    }

    /**
     * Lists the full OpenRouter model catalog:
     * GET /models.
     *
     * @return the starting point for the request
     */
    public OpenRouterModelsListRequest.Builder models() {
        return new OpenRouterModelsListRequest.Builder(this);
    }

    /**
     * Counts the models in the catalog:
     * GET /models/count.
     *
     * @return the starting point for the request
     */
    public OpenRouterModelsCountRequest.Builder modelsCount() {
        return new OpenRouterModelsCountRequest.Builder(this);
    }

    /**
     * Lists the models the authenticated account may use:
     * GET /models/user.
     *
     * @return the starting point for the request
     */
    public OpenRouterUserModelsRequest.Builder userModels() {
        return new OpenRouterUserModelsRequest.Builder(this);
    }

    /**
     * Fetches one model from the catalog:
     * GET /model/{author}/{slug}.
     *
     * @param modelId the full model id ({@code author/slug}); the first slash splits it
     * @return the starting point for the request
     */
    public OpenRouterModelRequest.Builder model(String modelId) {
        int slash = modelId != null ? modelId.indexOf('/') : -1;
        if (modelId == null || modelId.isEmpty() || slash <= 0 || slash == modelId.length() - 1) {
            throw new IllegalArgumentException(
                    "modelId must be of the form \"author/slug\", got: " + modelId);
        }
        return new OpenRouterModelRequest.Builder(this,
                modelId.substring(0, slash), modelId.substring(slash + 1));
    }

    /**
     * Lists the serving endpoints of one model:
     * GET /models/{author}/{slug}/endpoints.
     *
     * @param modelId the full model id ({@code author/slug}); the first slash splits it
     * @return the starting point for the request
     */
    public OpenRouterModelEndpointsRequest.Builder modelEndpoints(String modelId) {
        int slash = modelId != null ? modelId.indexOf('/') : -1;
        if (modelId == null || modelId.isEmpty() || slash <= 0 || slash == modelId.length() - 1) {
            throw new IllegalArgumentException(
                    "modelId must be of the form \"author/slug\", got: " + modelId);
        }
        return new OpenRouterModelEndpointsRequest.Builder(this,
                modelId.substring(0, slash), modelId.substring(slash + 1));
    }

    /**
     * Fetches the request/usage metadata of one generation:
     * GET /generation?id=... (management key required). OpenRouter needs a few
     * seconds after a completion before the metadata is queryable - querying
     * earlier fails with HTTP 404.
     *
     * @param generationId the generation id ({@code gen-...})
     * @return the starting point for the request
     */
    public OpenRouterGenerationRequest.Builder generation(String generationId) {
        return new OpenRouterGenerationRequest.Builder(this, generationId);
    }

    /**
     * Fetches the stored prompt and completion of one generation:
     * GET /generation/content?id=... (management key required). OpenRouter
     * needs a few seconds after a completion before the content is queryable -
     * querying earlier fails with HTTP 404.
     *
     * @param generationId the generation id ({@code gen-...})
     * @return the starting point for the request
     */
    public OpenRouterGenerationContentRequest.Builder generationContent(String generationId) {
        return new OpenRouterGenerationContentRequest.Builder(this, generationId);
    }

    /**
     * Submits structured feedback on one generation:
     * POST /generation/feedback (management key required).
     *
     * @return the starting point for the request
     */
    public OpenRouterGenerationFeedbackRequest.Builder generationFeedback() {
        return new OpenRouterGenerationFeedbackRequest.Builder(this);
    }

    /**
     * Reads the usage activity of the account:
     * GET /activity (management key required).
     *
     * @return the starting point for the request
     */
    public OpenRouterActivityRequest.Builder activity() {
        return new OpenRouterActivityRequest.Builder(this);
    }

    /**
     * Queries the account's usage analytics:
     * POST /analytics/query (management key required).
     *
     * @return the starting point for the request
     */
    public OpenRouterAnalyticsQueryRequest.Builder analyticsQuery() {
        return new OpenRouterAnalyticsQueryRequest.Builder(this);
    }

    /**
     * Reads the metrics, dimensions, filter operators and granularities the
     * analytics query engine accepts:
     * GET /analytics/meta (management key required).
     *
     * @return the starting point for the request
     */
    public OpenRouterAnalyticsMetaRequest.Builder analyticsMeta() {
        return new OpenRouterAnalyticsMetaRequest.Builder(this);
    }

    /**
     * Lists all providers integrated on OpenRouter:
     * GET /providers - the discovery counterpart of the provider-routing
     * options.
     *
     * @return the starting point for the request
     */
    public OpenRouterProvidersRequest.Builder providers() {
        return new OpenRouterProvidersRequest.Builder(this);
    }

    /**
     * Previews the impact of zero-data-retention on the available endpoints:
     * GET /endpoints/zdr - the documented way to check before
     * {@code zdr(true)} that enough ZDR endpoints remain.
     *
     * @return the starting point for the request
     */
    public OpenRouterZdrEndpointsRequest.Builder zdrEndpoints() {
        return new OpenRouterZdrEndpointsRequest.Builder(this);
    }

    /**
     * Reads the server-tool catalog: GET /tools (list) and GET /tools/{name}
     * (one tool - by canonical name; an alias lookup answers HTTP 308 and
     * fails, see {@link OpenRouterToolGetRequest}) - the accepted
     * {@code tools[].type} spellings per API format, the engines behind a
     * tool with their pricing, and the models that run it natively.
     *
     * @return the starting point for the catalog requests
     */
    public OpenRouterServerTools serverTools() {
        return new OpenRouterServerTools(this);
    }

    /**
     * Reads the unified benchmark data:
     * GET /benchmarks (works with any valid API key).
     *
     * @return the starting point for the request
     */
    public OpenRouterBenchmarksRequest.Builder benchmarks() {
        return new OpenRouterBenchmarksRequest.Builder(this);
    }

    /**
     * Reads the public market datasets: top apps by token usage
     * (GET /datasets/app-rankings), daily token totals for the top 50 models
     * (GET /datasets/rankings-daily) and cost per session by harness and
     * model (GET /datasets/session-cost).
     *
     * @return the starting point for the dataset requests
     */
    public OpenRouterDatasets datasets() {
        return new OpenRouterDatasets(this);
    }

    /**
     * Reads the task-classification market share:
     * GET /classifications/task (works with any valid API key).
     *
     * @return the starting point for the request
     */
    public OpenRouterTaskClassificationsRequest.Builder taskClassifications() {
        return new OpenRouterTaskClassificationsRequest.Builder(this);
    }

    /**
     * Reads the data of the API key making the call:
     * GET /key (works with a normal inference key).
     *
     * @return the starting point for the request
     */
    public OpenRouterCurrentKeyRequest.Builder currentKey() {
        return new OpenRouterCurrentKeyRequest.Builder(this);
    }

    /**
     * Manages the API keys of the account:
     * GET /keys, POST /keys, GET /keys/{hash}, PATCH /keys/{hash},
     * DELETE /keys/{hash} (management key required).
     *
     * @return the starting point for the key-management requests
     */
    public OpenRouterKeys keys() {
        return new OpenRouterKeys(this);
    }

    /**
     * Manages asynchronous inference batches:
     * POST /batches (submit), GET /batches (list), GET /batches/{id} (poll
     * for results), DELETE /batches/{id} (delete a terminal batch).
     *
     * @return the starting point for the batch requests
     */
    public OpenRouterBatches batches() {
        return new OpenRouterBatches(this);
    }

    /**
     * Manages the workspaces and budgets of the account:
     * GET/POST /workspaces, GET/PATCH/DELETE /workspaces/{id},
     * the members endpoints under /workspaces/{id}/members and the budget
     * endpoints under /workspaces/{ref}/budgets (management key required).
     *
     * @return the starting point for the workspace-management requests
     */
    public OpenRouterWorkspaces workspaces() {
        return new OpenRouterWorkspaces(this);
    }

    /**
     * Reads the organization of the account:
     * GET /organization/members (management key required).
     *
     * @return the starting point for the organization requests
     */
    public OpenRouterOrganization organization() {
        return new OpenRouterOrganization(this);
    }

    /**
     * Manages the guardrails of the account:
     * GET/POST /guardrails, GET/PATCH/DELETE /guardrails/{id} and the
     * assignment endpoints under /guardrails/assignments and
     * /guardrails/{id}/assignments (management key required).
     *
     * @return the starting point for the guardrail requests
     */
    public OpenRouterGuardrails guardrails() {
        return new OpenRouterGuardrails(this);
    }

    /**
     * Manages the guardrail policies of the account (the typed successors of
     * the monolithic guardrail CRUD): the workspace-wide (account-level)
     * policies, the budget / model-availability / moderation policy CRUD per
     * workspace and the policy assignment endpoints (management key
     * required).
     *
     * @return the starting point for the guardrail policy requests
     */
    public OpenRouterGuardrailPolicies guardrailPolicies() {
        return new OpenRouterGuardrailPolicies(this);
    }

    /**
     * Manages the BYOK provider credentials of the account:
     * GET/POST /byok, GET/PATCH/DELETE /byok/{id} (management key required).
     *
     * @return the starting point for the BYOK requests
     */
    public OpenRouterByok byok() {
        return new OpenRouterByok(this);
    }

    /**
     * Manages the organization's private, bring-your-own-key inference
     * endpoints: GET/POST /private-endpoints, GET/PATCH/DELETE
     * /private-endpoints/{id} and the lifecycle routes
     * POST /private-endpoints/{id}/activate, /disable, /enable and /validate
     * (management key and the private endpoints entitlement required).
     *
     * <p>Draft lifecycle: a created endpoint is a non-routable draft -
     * validate it, then activate it, or pass {@code activate(workspaceId)}
     * on create to do all three in one call. Traps: a create response does
     * not echo {@code declared_parameters} or {@code tested_parameters}
     * (read them with GET); {@code base_url}/{@code upstream_model_id} are
     * draft-only on PATCH (409 {@code already_active}); the deprecated
     * {@code PUT /private-endpoints/{id}/parameters} and
     * {@code /pricing} routes are deliberately not typed - they behave like
     * PATCH /private-endpoints/{id}. Not yet live-verified (management
     * route; probing mutates account state).
     *
     * @return the starting point for the private endpoint requests
     */
    public OpenRouterPrivateEndpoints privateEndpoints() {
        return new OpenRouterPrivateEndpoints(this);
    }

    /**
     * Manages the private providers of the account - the bring-your-own-key
     * containers under which private endpoints are created:
     * GET/POST /private-providers, GET/PATCH/DELETE /private-providers/{slug}
     * (management key required, plus the private endpoints entitlement).
     *
     * <p>Traps: the {@code name} and {@code slug} are fixed at creation and
     * cannot be changed later; neither may match a public provider name or
     * slug (case-insensitive); the data policy is fixed by OpenRouter (a
     * private provider's endpoints are recorded as retaining no prompts,
     * training on none and publishing none); and DELETE refuses with 409
     * while any private endpoint still runs under the provider.
     *
     * @return the starting point for the private-provider requests
     */
    public OpenRouterPrivateProviders privateProviders() {
        return new OpenRouterPrivateProviders(this);
    }

    /**
     * Manages the observability destinations the traces are broadcast to:
     * GET/POST /observability/destinations, GET/PATCH/DELETE
     * /observability/destinations/{id} (management key required). Requests
     * opt into tracing via the {@code trace} request object
     * ({@code OpenRouterTraceConfig}).
     *
     * @return the starting point for the observability requests
     */
    public OpenRouterObservability observability() {
        return new OpenRouterObservability(this);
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
     * Reads and manages the presets of the account:
     * GET /presets, GET /presets/{slug}, the version endpoints under
     * /presets/{slug}/versions, the create/update routes
     * POST /presets/{slug}/chat/completions, /messages and /responses, and
     * the archive/restore lifecycle routes DELETE /presets/{slug} and
     * POST /presets/{slug}/restore (management routes require a management
     * key; they are NOT inference routes). All operations accept the optional
     * {@code workspace_id} scoping query parameter via
     * {@code workspaceId(String)}.
     *
     * @return the starting point for the preset requests
     */
    public OpenRouterPresets presets() {
        return new OpenRouterPresets(this);
    }

    /**
     * Manages the SCIM provisioning of the organization:
     * GET/POST /scim/group-mappings, GET/PATCH/DELETE
     * /scim/group-mappings/{id}, GET /scim/groups and the sync-job endpoints
     * under /scim/sync-jobs (management key required for all of them).
     *
     * @return the starting point for the SCIM requests
     */
    public OpenRouterScim scim() {
        return new OpenRouterScim(this);
    }

    /**
     * Manages and drives the interns of the account - the OpenRouter "Ori"
     * programme:
     * GET/POST /interns, GET/PATCH/DELETE /interns/{internId},
     * POST /interns/{internId}/provision, POST /interns/{internId}/suspend,
     * POST /interns/{internId}/invoke (fire-and-forget run),
     * GET /interns/{internId}/daemon-access (ori tui attach credential) and
     * the streaming chat POST /interns/{internId}/chat/completions.
     * Every path answers 404 for keys outside the interns programme.
     *
     * @return the starting point for the intern requests
     */
    public OpenRouterInterns interns() {
        return new OpenRouterInterns(this);
    }

    /**
     * Manages the vault secrets of the account - host-bound secrets for the
     * active workspace and for interns:
     * GET /vault/secrets, PUT/DELETE /vault/secrets/{name}, the intern
     * routes under /vault/interns/{internId}/secrets, the effective-secrets
     * read GET /vault/interns/{internId}/effective-secrets and the copy
     * route POST /vault/interns/{internId}/secrets/copy. Responses are
     * metadata only - the plaintext value is never returned. Every vault
     * route, including the list, answers 404 outside the Intern API
     * programme.
     *
     * @return the starting point for the vault requests
     */
    public OpenRouterVault vault() {
        return new OpenRouterVault(this);
    }

    /**
     * External-user registration management (management key required): the
     * registrations created implicitly by sending {@code user} on inference
     * requests or {@code external.user} on API keys. List them, register one
     * explicitly, read it back, reactivate/deactivate its registration state
     * and soft-deactivate it. Registration state is not an inference
     * authorization decision - deactivating does not block inference.
     *
     * @return the starting point for the external-user requests
     */
    public OpenRouterExternalUsers externalUsers() {
        return new OpenRouterExternalUsers(this);
    }

    /**
     * Speech-to-text and text-to-speech on the dedicated Audio API:
     * POST /audio/transcriptions (STT) and POST /audio/speech (TTS, binary
     * audio response).
     *
     * @return the starting point for the audio requests
     */
    public OpenRouterAudio audio() {
        return new OpenRouterAudio(this);
    }

    /**
     * Async video generation with polling:
     * POST /videos, GET /videos/{jobId},
     * GET /videos/{jobId}/content and the video model listing
     * (GET /videos/models).
     *
     * @return the starting point for the video requests
     */
    public OpenRouterVideos videos() {
        return new OpenRouterVideos(this);
    }

    /**
     * Image generation on the dedicated Image API:
     * POST /images plus the image model listings
     * (GET /images/models, GET /images/models/{author}/{slug}/endpoints).
     *
     * @return the starting point for the image requests
     */
    public OpenRouterImages images() {
        return new OpenRouterImages(this);
    }

    /**
     * Files API: upload files, list them, read their metadata, download
     * their content, delete them again and read the storage usage
     * (POST/GET/DELETE /files*).
     *
     * @return the starting point for the Files API requests
     */
    public OpenRouterFiles files() {
        return new OpenRouterFiles(this);
    }

    /**
     * Code-execution container files: list the files a bash/shell server
     * tool wrote into a sandbox container, read one file's metadata,
     * download its content and promote it into the workspace's durable
     * document storage (GET/POST /containers/{container_id}/files*).
     *
     * @return the starting point for the container file requests
     */
    public OpenRouterContainers containers() {
        return new OpenRouterContainers(this);
    }

    /**
     * Creates embedding vectors:
     * POST /embeddings.
     *
     * @return the starting point for the request
     */
    public OpenRouterEmbeddingsRequest.Builder embeddings() {
        return new OpenRouterEmbeddingsRequest.Builder(this);
    }

    /**
     * Lists the embedding models of the catalog:
     * GET /embeddings/models.
     *
     * @return the starting point for the request
     */
    public OpenRouterEmbeddingsModelsRequest.Builder embeddingsModels() {
        return new OpenRouterEmbeddingsModelsRequest.Builder(this);
    }

    /**
     * Reranks documents against a query:
     * POST /rerank.
     *
     * @return the starting point for the request
     */
    public OpenRouterRerankRequest.Builder rerank() {
        return new OpenRouterRerankRequest.Builder(this);
    }

    /**
     * Creates an OAuth authorization code:
     * POST /auth/keys/code. Step one of the OAuth authorization-code flow
     * with PKCE; pair it with {@link de.entwicklertraining.openrouter4j.oauth.OpenRouterPkce}.
     *
     * @return the starting point for the request
     */
    public OpenRouterCreateAuthorizationCodeRequest.Builder createAuthorizationCode() {
        return new OpenRouterCreateAuthorizationCodeRequest.Builder(this);
    }

    /**
     * Exchanges an OAuth authorization code for an API key:
     * POST /auth/keys. Final step of the OAuth authorization-code flow with
     * PKCE.
     *
     * @return the starting point for the request
     */
    public OpenRouterAuthorizationCodeExchangeRequest.Builder exchangeAuthorizationCode() {
        return new OpenRouterAuthorizationCodeExchangeRequest.Builder(this);
    }

    /**
     * Exchanges a workload identity token (identity-provider JWT) for a
     * short-lived OpenRouter access token:
     * POST /oauth/token (RFC 8693, urlencoded form body).
     *
     * @return the starting point for the request
     */
    public OpenRouterWorkloadIdentityExchangeRequest.Builder exchangeWorkloadIdentityToken() {
        return new OpenRouterWorkloadIdentityExchangeRequest.Builder(this);
    }

    /**
     * Reads the public signing keys of OpenRouter access tokens:
     * GET /oauth/jwks - an RFC 7517 JWK Set. The counterpart needed to verify
     * the access tokens the exchange endpoints hand out (notably
     * {@link #exchangeWorkloadIdentityToken()}, which returns a short-lived
     * access token whose signature can only be checked against these keys).
     *
     * @return the starting point for the request
     */
    public OpenRouterJwksRequest.Builder oauthJwks() {
        return new OpenRouterJwksRequest.Builder(this);
    }

    /**
     * Submits a Decisions request to the Decisions router (alpha):
     * POST /api/alpha/decisions - evaluate content against typed questions
     * (boolean {@code noul}, multi-class {@code choice}, ordered
     * {@code score}).
     *
     * <p>Trap: the endpoint lives in OpenRouter's alpha namespace, outside
     * the {@code /api/v1} base of every other endpoint. This builder routes
     * through an internal client whose base URL is the API host's
     * {@code /api/alpha} namespace (derived from this client's base URL); the
     * alpha surface may change or disappear without a major version of the
     * API.
     *
     * @return the starting point for the request
     */
    public OpenRouterDecisionsRequest.Builder decisions() {
        return new OpenRouterDecisionsRequest.Builder(alphaClient());
    }

    /**
     * Submits an Extractions request to the extraction router (alpha):
     * POST /api/alpha/extractions - extract, compute, estimate or forecast
     * typed fields from a state string and image assets using an
     * extraction-style System One model (ScaleDown Extract family).
     *
     * <p>Trap: the endpoint lives in OpenRouter's alpha namespace, outside
     * the {@code /api/v1} base of every other endpoint. This builder routes
     * through an internal client whose base URL is the API host's
     * {@code /api/alpha} namespace (derived from this client's base URL), and
     * the route's own description is "Alpha: the shape is not stable" - the
     * surface may change or disappear without a major version of the API.
     *
     * @return the starting point for the request
     */
    public OpenRouterExtractionsRequest.Builder extractions() {
        return new OpenRouterExtractionsRequest.Builder(alphaClient());
    }

    /**
     * Submits a System One request to a System One model (TypeSafe Jev
     * family): POST /systemone - evaluate content against typed questions
     * (boolean {@code noul}, multi-class {@code choice}, ordered
     * {@code score}).
     *
     * <p>Related but distinct from {@link #decisions()}: the wire format and
     * the {@code OpenRouterDecisionQuestion} factories are identical, but
     * System One lives on the ordinary {@code /api/v1} base (this builder
     * uses the normal client, no alpha routing) and accepts bare model ids
     * such as {@code jev-1.13} / {@code jev-latest}, which the API maps onto
     * the {@code typesafe/} namespace.
     *
     * @return the starting point for the request
     */
    public OpenRouterSystemOneRequest.Builder systemOne() {
        return new OpenRouterSystemOneRequest.Builder(this);
    }

    private volatile OpenRouterClient alphaClient;

    /**
     * The internal client for the {@code /api/alpha} namespace, created
     * lazily on first use with the same settings, HTTP configuration and app
     * attribution as this client.
     *
     * @return the alpha-namespace client
     */
    OpenRouterClient alphaClient() {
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
     */
    public OpenRouterClient appAttribution(OpenRouterAppAttribution attribution) {
        this.appAttribution = attribution;
        return this;
    }

    /**
     * @return the client-level app attribution, or {@code null} when none is configured
     */
    public OpenRouterAppAttribution appAttribution() {
        return appAttribution;
    }

    /**
     * Entry point for the dedicated Audio API: transcribe audio to text
     * (STT) and synthesize speech from text (TTS).
     */
    public static class OpenRouterAudio {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterAudio(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Transcribes audio to text:
         * POST /audio/transcriptions (JSON body with base64 audio, or
         * multipart form with a file part).
         *
         * @return the starting point for the request
         */
        public OpenRouterSttRequest.Builder transcriptions() {
            return new OpenRouterSttRequest.Builder(client);
        }

        /**
         * Synthesizes speech from text:
         * POST /audio/speech (binary audio response, mp3 or pcm).
         *
         * @return the starting point for the request
         */
        public OpenRouterSpeechRequest.Builder speech() {
            return new OpenRouterSpeechRequest.Builder(client);
        }

        /**
         * Lists all text-to-speech (TTS) models in the catalog:
         * {@code GET /audio/speech/models}.
         *
         * <p>Each model's top-level {@code input_modalities} and
         * {@code output_modalities} are the widened union across all serving
         * endpoints; inspect {@code endpoints()} to see what a specific
         * provider endpoint actually accepts.
         *
         * @return the starting point for the request
         */
        public OpenRouterSpeechModelsListRequest.Builder speechModels() {
            return new OpenRouterSpeechModelsListRequest.Builder(client);
        }

        /**
         * Fetches one text-to-speech (TTS) model from the catalog:
         * {@code GET /audio/speech/models/{author}/{slug}}.
         *
         * <p>The model's top-level {@code input_modalities} and
         * {@code output_modalities} are the widened union across all serving
         * endpoints; inspect {@code endpoints()} to see what a specific
         * provider endpoint actually accepts.
         *
         * @param modelId the full model id ({@code author/slug}); the first slash splits it
         * @return the starting point for the request
         */
        public OpenRouterSpeechModelGetRequest.Builder speechModel(String modelId) {
            int slash = modelId != null ? modelId.indexOf('/') : -1;
            if (modelId == null || modelId.isEmpty() || slash <= 0 || slash == modelId.length() - 1) {
                throw new IllegalArgumentException(
                        "modelId must be of the form \"author/slug\", got: " + modelId);
            }
            return new OpenRouterSpeechModelGetRequest.Builder(
                    client, modelId.substring(0, slash), modelId.substring(slash + 1));
        }

        /**
         * Lists all speech-to-text (STT) models in the catalog:
         * {@code GET /audio/transcriptions/models}.
         *
         * <p>Each model's top-level Models API V2 {@code input_modalities} and
         * {@code output_modalities} are the widened union across all serving
         * endpoints; inspect {@code endpoints()} to see what a specific
         * provider endpoint actually accepts.
         *
         * @return the starting point for the request
         */
        public OpenRouterTranscriptionModelsListRequest.Builder transcriptionModels() {
            return new OpenRouterTranscriptionModelsListRequest.Builder(client);
        }

        /**
         * Fetches one speech-to-text (STT) model from the catalog:
         * {@code GET /audio/transcriptions/models/{author}/{slug}}.
         *
         * <p>The model's top-level Models API V2 {@code input_modalities} and
         * {@code output_modalities} are the widened union across all serving
         * endpoints; inspect {@code endpoints()} to see what a specific
         * provider endpoint actually accepts.
         *
         * @param modelId the full model id ({@code author/slug}); the first slash splits it
         * @return the starting point for the request
         */
        public OpenRouterTranscriptionModelGetRequest.Builder transcriptionModel(String modelId) {
            int slash = modelId != null ? modelId.indexOf('/') : -1;
            if (modelId == null || modelId.isEmpty() || slash <= 0 || slash == modelId.length() - 1) {
                throw new IllegalArgumentException(
                        "modelId must be of the form \"author/slug\", got: " + modelId);
            }
            return new OpenRouterTranscriptionModelGetRequest.Builder(
                    client, modelId.substring(0, slash), modelId.substring(slash + 1));
        }
    }

    /**
     * Entry point for the async video generation API: submit jobs, poll them
     * and download the finished video bytes.
     */
    public static class OpenRouterVideos {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterVideos(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Submits an async video generation job:
         * POST /videos (responds 202 with the job id and polling URL).
         *
         * @return the starting point for the request
         */
        public OpenRouterVideoGenerationRequest.Builder generate() {
            return new OpenRouterVideoGenerationRequest.Builder(client);
        }

        /**
         * Polls the status of one video generation job:
         * GET /videos/{jobId}.
         *
         * @param jobId the job id ({@code job-...}) from the submission response
         * @return the starting point for the request
         */
        public OpenRouterVideoJobRequest.Builder job(String jobId) {
            return new OpenRouterVideoJobRequest.Builder(client, jobId);
        }

        /**
         * Downloads the generated video content of one job:
         * GET /videos/{jobId}/content (binary video bytes, typically mp4).
         *
         * @param jobId the job id ({@code job-...}) of a completed job
         * @return the starting point for the request
         */
        public OpenRouterVideoContentRequest.Builder jobContent(String jobId) {
            return new OpenRouterVideoContentRequest.Builder(client, jobId);
        }

        /**
         * Lists the video generation models of the catalog:
         * GET /videos/models.
         *
         * @return the starting point for the request
         */
        public OpenRouterVideoModelsRequest.Builder models() {
            return new OpenRouterVideoModelsRequest.Builder(client);
        }
    }

    /**
     * Entry point for the dedicated Image API: generate images and discover
     * the image generation models.
     */
    public static class OpenRouterImages {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterImages(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Generates an image:
         * POST /images.
         *
         * @return the starting point for the request
         */
        public OpenRouterImageGenerationRequest.Builder generate() {
            return new OpenRouterImageGenerationRequest.Builder(client);
        }

        /**
         * Lists the image generation models of the catalog:
         * GET /images/models.
         *
         * @return the starting point for the request
         */
        public OpenRouterImageModelsRequest.Builder models() {
            return new OpenRouterImageModelsRequest.Builder(client);
        }

        /**
         * Lists the serving endpoints of one image model:
         * GET /images/models/{author}/{slug}/endpoints.
         *
         * @param modelId the full model id ({@code author/slug}); the first slash splits it
         * @return the starting point for the request
         */
        public OpenRouterImageModelEndpointsRequest.Builder modelEndpoints(String modelId) {
            int slash = modelId != null ? modelId.indexOf('/') : -1;
            if (modelId == null || modelId.isEmpty() || slash <= 0 || slash == modelId.length() - 1) {
                throw new IllegalArgumentException(
                        "modelId must be of the form \"author/slug\", got: " + modelId);
            }
            return new OpenRouterImageModelEndpointsRequest.Builder(client,
                    modelId.substring(0, slash), modelId.substring(slash + 1));
        }
    }

    /**
     * Entry point for the public market datasets: app rankings, daily model
     * rankings and per-session costs.
     */
    public static class OpenRouterDatasets {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterDatasets(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Reads the top public apps ranked by token usage:
         * GET /datasets/app-rankings.
         *
         * @return the starting point for the request
         */
        public OpenRouterAppRankingsRequest.Builder appRankings() {
            return new OpenRouterAppRankingsRequest.Builder(client);
        }

        /**
         * Reads the daily token totals for the top 50 public models:
         * GET /datasets/rankings-daily.
         *
         * @return the starting point for the request
         */
        public OpenRouterRankingsDailyRequest.Builder rankingsDaily() {
            return new OpenRouterRankingsDailyRequest.Builder(client);
        }

        /**
         * Reads the aggregated cost per session by harness and model:
         * GET /datasets/session-cost.
         *
         * @return the starting point for the request
         */
        public OpenRouterSessionCostRequest.Builder sessionCost() {
            return new OpenRouterSessionCostRequest.Builder(client);
        }
    }

    /**
     * Entry point for the API key management endpoints: list, create, get,
     * update and delete keys.
     */
    public static class OpenRouterKeys {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterKeys(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the API keys of the account:
         * GET /keys (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterKeysListRequest.Builder list() {
            return new OpenRouterKeysListRequest.Builder(client);
        }

        /**
         * Creates a new API key:
         * POST /keys (management key required). The plaintext key travels
         * only in the response - treat it as a secret.
         *
         * @return the starting point for the request
         */
        public OpenRouterKeyCreateRequest.Builder create() {
            return new OpenRouterKeyCreateRequest.Builder(client);
        }

        /**
         * Gets a single API key by hash:
         * GET /keys/{hash} (management key required).
         *
         * @param hash the hash identifier of the key
         * @return the starting point for the request
         */
        public OpenRouterKeyGetRequest.Builder get(String hash) {
            return new OpenRouterKeyGetRequest.Builder(client, hash);
        }

        /**
         * Updates an API key:
         * PATCH /keys/{hash} (management key required).
         *
         * @param hash the hash identifier of the key
         * @return the starting point for the request
         */
        public OpenRouterKeyUpdateRequest.Builder update(String hash) {
            return new OpenRouterKeyUpdateRequest.Builder(client, hash);
        }

        /**
         * Deletes an API key:
         * DELETE /keys/{hash} (management key required, permanent).
         *
         * @param hash the hash identifier of the key
         * @return the starting point for the request
         */
        public OpenRouterKeyDeleteRequest.Builder delete(String hash) {
            return new OpenRouterKeyDeleteRequest.Builder(client, hash);
        }
    }

    /**
     * Entry point for the Batch API: submit asynchronous batches of
     * inference requests, list and poll them, delete terminal ones.
     */
    public static class OpenRouterBatches {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterBatches(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Submits a batch of inference requests:
         * POST /batches - answers 202 {@code validating} (submission success
         * is not request success; poll for the outcome).
         *
         * @return the starting point for the request
         */
        public OpenRouterBatchSubmitRequest.Builder submit() {
            return new OpenRouterBatchSubmitRequest.Builder(client);
        }

        /**
         * Lists the batches of the workspace, newest first (metadata only,
         * no results):
         * GET /batches.
         *
         * @return the starting point for the request
         */
        public OpenRouterBatchListRequest.Builder list() {
            return new OpenRouterBatchListRequest.Builder(client);
        }

        /**
         * Polls one batch for its status and, once completed, its inline
         * results:
         * GET /batches/{id}.
         *
         * @param batchId the id of the batch (e.g. {@code batch_123})
         * @return the starting point for the request
         */
        public OpenRouterBatchGetRequest.Builder get(String batchId) {
            return new OpenRouterBatchGetRequest.Builder(client, batchId);
        }

        /**
         * Deletes a terminal batch and purges its artifacts:
         * DELETE /batches/{id} (an in-flight batch answers 409; deletion is
         * not cancellation).
         *
         * @param batchId the id of the batch
         * @return the starting point for the request
         */
        public OpenRouterBatchDeleteRequest.Builder delete(String batchId) {
            return new OpenRouterBatchDeleteRequest.Builder(client, batchId);
        }
    }

    /**
     * Facade for the workspace-management endpoints (management key
     * required): workspaces, their members and their budgets.
     */
    public static class OpenRouterWorkspaces {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterWorkspaces(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the workspaces of the account:
         * GET /workspaces (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterWorkspacesListRequest.Builder list() {
            return new OpenRouterWorkspacesListRequest.Builder(client);
        }

        /**
         * Creates a new workspace:
         * POST /workspaces (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceCreateRequest.Builder create() {
            return new OpenRouterWorkspaceCreateRequest.Builder(client);
        }

        /**
         * Gets a single workspace by id:
         * GET /workspaces/{id} (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceGetRequest.Builder get(String id) {
            return new OpenRouterWorkspaceGetRequest.Builder(client, id);
        }

        /**
         * Updates a workspace (renaming via {@code slug} included):
         * PATCH /workspaces/{id} (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceUpdateRequest.Builder update(String id) {
            return new OpenRouterWorkspaceUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a workspace (permanent; deleting the default workspace
         * needs {@code confirmDefaultWorkspaceDeletion(true)}):
         * DELETE /workspaces/{id} (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceDeleteRequest.Builder delete(String id) {
            return new OpenRouterWorkspaceDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the members of a workspace:
         * GET /workspaces/{id}/members (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceMembersListRequest.Builder members(String id) {
            return new OpenRouterWorkspaceMembersListRequest.Builder(client, id);
        }

        /**
         * Adds organization members to a workspace:
         * POST /workspaces/{id}/members/add (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceMembersAddRequest.Builder addMembers(String id) {
            return new OpenRouterWorkspaceMembersAddRequest.Builder(client, id);
        }

        /**
         * Removes members from a workspace:
         * POST /workspaces/{id}/members/remove (management key required).
         *
         * @param id the id (UUID) of the workspace
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceMembersRemoveRequest.Builder removeMembers(String id) {
            return new OpenRouterWorkspaceMembersRemoveRequest.Builder(client, id);
        }

        /**
         * Lists the budgets of a workspace:
         * GET /workspaces/{ref}/budgets (management key required).
         *
         * @param workspaceRef the workspace id or slug
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceBudgetsListRequest.Builder budgets(String workspaceRef) {
            return new OpenRouterWorkspaceBudgetsListRequest.Builder(client, workspaceRef);
        }

        /**
         * Gets one budget of a workspace:
         * GET /workspaces/{ref}/budgets/{interval} (management key required).
         *
         * @param workspaceRef the workspace id or slug
         * @param interval the budget interval ({@code daily}, {@code weekly},
         *                 {@code monthly} or {@code lifetime})
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceBudgetGetRequest.Builder budget(String workspaceRef, String interval) {
            return new OpenRouterWorkspaceBudgetGetRequest.Builder(client, workspaceRef, interval);
        }

        /**
         * Creates or updates one budget of a workspace:
         * PUT /workspaces/{ref}/budgets/{interval} (management key required).
         *
         * @param workspaceRef the workspace id or slug
         * @param interval the budget interval ({@code daily}, {@code weekly},
         *                 {@code monthly} or {@code lifetime})
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceBudgetUpsertRequest.Builder upsertBudget(String workspaceRef, String interval) {
            return new OpenRouterWorkspaceBudgetUpsertRequest.Builder(client, workspaceRef, interval);
        }

        /**
         * Deletes one budget of a workspace:
         * DELETE /workspaces/{ref}/budgets/{interval} (management key required).
         *
         * @param workspaceRef the workspace id or slug
         * @param interval the budget interval ({@code daily}, {@code weekly},
         *                 {@code monthly} or {@code lifetime})
         * @return the starting point for the request
         */
        public OpenRouterWorkspaceBudgetDeleteRequest.Builder deleteBudget(String workspaceRef, String interval) {
            return new OpenRouterWorkspaceBudgetDeleteRequest.Builder(client, workspaceRef, interval);
        }
    }

    /**
     * Facade for the organization endpoints (management key required).
     */
    public static class OpenRouterOrganization {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterOrganization(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the members of the organization:
         * GET /organization/members (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterOrganizationMembersListRequest.Builder members() {
            return new OpenRouterOrganizationMembersListRequest.Builder(client);
        }

        /**
         * The organization settings routes:
         * GET and PATCH /organization/settings (management key required).
         *
         * @return the starting point for the organization settings requests
         */
        public Settings settings() {
            return new Settings(client);
        }

        /**
         * Facade for the organization settings endpoints (management key
         * required): read and update {@code is_filtered_model_catalog_enabled}.
         */
        public static class Settings {
            private final OpenRouterClient client;

            /**
             * @param client the client used to send the requests
             */
            public Settings(OpenRouterClient client) {
                this.client = client;
            }

            /**
             * Reads the organization settings:
             * GET /organization/settings (management key required).
             *
             * @return the starting point for the request
             */
            public OpenRouterOrganizationSettingsGetRequest.Builder get() {
                return new OpenRouterOrganizationSettingsGetRequest.Builder(client);
            }

            /**
             * Updates the organization settings:
             * PATCH /organization/settings (management key required). The body
             * is the single required boolean {@code is_filtered_model_catalog_enabled}
             * - both {@code true} and {@code false} are set options and are
             * emitted; the setting controls the model list of the signed-in
             * dashboard, not what {@code GET /api/v1/models} answers for a key.
             *
             * @param isFilteredModelCatalogEnabled the required body field
             * @return the starting point for the request
             */
            public OpenRouterOrganizationSettingsUpdateRequest.Builder update(boolean isFilteredModelCatalogEnabled) {
                return new OpenRouterOrganizationSettingsUpdateRequest.Builder(client, isFilteredModelCatalogEnabled);
            }
        }
    }

    /**
     * Facade for the guardrail endpoints (management key required):
     * CRUD plus key and member assignments.
     */
    public static class OpenRouterGuardrails {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterGuardrails(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the guardrails of the account:
         * GET /guardrails (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailsListRequest.Builder list() {
            return new OpenRouterGuardrailsListRequest.Builder(client);
        }

        /**
         * Creates a new guardrail:
         * POST /guardrails (management key required). A created guardrail
         * enforces nothing until it is assigned to API keys or members.
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailCreateRequest.Builder create() {
            return new OpenRouterGuardrailCreateRequest.Builder(client);
        }

        /**
         * Gets a single guardrail by id:
         * GET /guardrails/{id} (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailGetRequest.Builder get(String id) {
            return new OpenRouterGuardrailGetRequest.Builder(client, id);
        }

        /**
         * Updates a guardrail:
         * PATCH /guardrails/{id} (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailUpdateRequest.Builder update(String id) {
            return new OpenRouterGuardrailUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a guardrail (permanent):
         * DELETE /guardrails/{id} (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailDeleteRequest.Builder delete(String id) {
            return new OpenRouterGuardrailDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the key assignments of one guardrail:
         * GET /guardrails/{id}/assignments/keys (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailKeyAssignmentsListRequest.Builder keyAssignments(String id) {
            return new OpenRouterGuardrailKeyAssignmentsListRequest.Builder(client, id);
        }

        /**
         * Lists the member assignments of one guardrail:
         * GET /guardrails/{id}/assignments/members (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailMemberAssignmentsListRequest.Builder memberAssignments(String id) {
            return new OpenRouterGuardrailMemberAssignmentsListRequest.Builder(client, id);
        }

        /**
         * Lists the key assignments of every guardrail:
         * GET /guardrails/assignments/keys (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAllKeyAssignmentsListRequest.Builder allKeyAssignments() {
            return new OpenRouterGuardrailAllKeyAssignmentsListRequest.Builder(client);
        }

        /**
         * Lists the member assignments of every guardrail:
         * GET /guardrails/assignments/members (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAllMemberAssignmentsListRequest.Builder allMemberAssignments() {
            return new OpenRouterGuardrailAllMemberAssignmentsListRequest.Builder(client);
        }

        /**
         * Assigns API keys to a guardrail:
         * POST /guardrails/{id}/assignments/keys (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailKeysAssignRequest.Builder assignKeys(String id) {
            return new OpenRouterGuardrailKeysAssignRequest.Builder(client, id);
        }

        /**
         * Unassigns API keys from a guardrail:
         * POST /guardrails/{id}/assignments/keys/remove (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailKeysUnassignRequest.Builder unassignKeys(String id) {
            return new OpenRouterGuardrailKeysUnassignRequest.Builder(client, id);
        }

        /**
         * Assigns members to a guardrail:
         * POST /guardrails/{id}/assignments/members (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailMembersAssignRequest.Builder assignMembers(String id) {
            return new OpenRouterGuardrailMembersAssignRequest.Builder(client, id);
        }

        /**
         * Unassigns members from a guardrail:
         * POST /guardrails/{id}/assignments/members/remove (management key required).
         *
         * @param id the id (UUID) of the guardrail
         * @return the starting point for the request
         */
        public OpenRouterGuardrailMembersUnassignRequest.Builder unassignMembers(String id) {
            return new OpenRouterGuardrailMembersUnassignRequest.Builder(client, id);
        }
    }

    /**
     * Facade for the guardrail policy endpoints (management key required):
     * the workspace-wide (account-level) policy CRUD, the typed budget /
     * model-availability / moderation policy CRUD and the policy assignment
     * reads and changes.
     *
     * <p><b>Two levels.</b> A workspace-wide policy (the {@code account}
     * routes) applies to every member and API key of an assigned workspace
     * and cannot be loosened by a member/key policy; a member or API key
     * holds at most one policy of each type per workspace. When levels
     * combine, the stricter rule wins: filters union, {@code block} beats
     * {@code redact}, and every budget is checked separately - budgets are
     * per-subject, never a shared pool. Defaults exist at both levels and can
     * be replaced or removed.
     *
     * <p><b>Assignments.</b> The assignment change PUT carries an
     * {@code expected_assignment} optimistic-concurrency guard and fails with
     * HTTP 409 when the stored state changed since it was read. The
     * {@code policy_type} of the assignment endpoints additionally accepts
     * {@code "rate_limit"}, which has no policy CRUD routes of its own in the
     * current spec - the enum value is accepted verbatim and documented.
     */
    public static class OpenRouterGuardrailPolicies {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterGuardrailPolicies(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the workspace-wide (account-level) policies:
         * GET /guardrails/policies/account (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAccountPoliciesListRequest.Builder listAccountPolicies() {
            return new OpenRouterGuardrailAccountPoliciesListRequest.Builder(client);
        }

        /**
         * Creates one workspace-wide (account-level) policy:
         * POST /guardrails/policies/account (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAccountPolicyCreateRequest.Builder createAccountPolicy() {
            return new OpenRouterGuardrailAccountPolicyCreateRequest.Builder(client);
        }

        /**
         * Updates one workspace-wide (account-level) policy:
         * PUT /guardrails/policies/account/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAccountPolicyUpdateRequest.Builder updateAccountPolicy(String id) {
            return new OpenRouterGuardrailAccountPolicyUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes one workspace-wide (account-level) policy:
         * DELETE /guardrails/policies/account/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailAccountPolicyDeleteRequest.Builder deleteAccountPolicy(String id) {
            return new OpenRouterGuardrailAccountPolicyDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the budget policies of a workspace:
         * GET /guardrails/policies/budget (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailBudgetPoliciesListRequest.Builder listBudgetPolicies() {
            return new OpenRouterGuardrailBudgetPoliciesListRequest.Builder(client);
        }

        /**
         * Creates one budget policy:
         * POST /guardrails/policies/budget (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailBudgetPolicyCreateRequest.Builder createBudgetPolicy() {
            return new OpenRouterGuardrailBudgetPolicyCreateRequest.Builder(client);
        }

        /**
         * Reads one budget policy:
         * GET /guardrails/policies/budget/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailBudgetPolicyGetRequest.Builder getBudgetPolicy(String id) {
            return new OpenRouterGuardrailBudgetPolicyGetRequest.Builder(client, id);
        }

        /**
         * Updates one budget policy:
         * PUT /guardrails/policies/budget/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailBudgetPolicyUpdateRequest.Builder updateBudgetPolicy(String id) {
            return new OpenRouterGuardrailBudgetPolicyUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes one budget policy:
         * DELETE /guardrails/policies/budget/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailBudgetPolicyDeleteRequest.Builder deleteBudgetPolicy(String id) {
            return new OpenRouterGuardrailBudgetPolicyDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the model-availability policies of a workspace:
         * GET /guardrails/policies/model-availability (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModelAvailabilityPoliciesListRequest.Builder listModelAvailabilityPolicies() {
            return new OpenRouterGuardrailModelAvailabilityPoliciesListRequest.Builder(client);
        }

        /**
         * Creates one model-availability policy:
         * POST /guardrails/policies/model-availability (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModelAvailabilityPolicyCreateRequest.Builder createModelAvailabilityPolicy() {
            return new OpenRouterGuardrailModelAvailabilityPolicyCreateRequest.Builder(client);
        }

        /**
         * Reads one model-availability policy:
         * GET /guardrails/policies/model-availability/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModelAvailabilityPolicyGetRequest.Builder getModelAvailabilityPolicy(String id) {
            return new OpenRouterGuardrailModelAvailabilityPolicyGetRequest.Builder(client, id);
        }

        /**
         * Updates one model-availability policy:
         * PUT /guardrails/policies/model-availability/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModelAvailabilityPolicyUpdateRequest.Builder updateModelAvailabilityPolicy(String id) {
            return new OpenRouterGuardrailModelAvailabilityPolicyUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes one model-availability policy:
         * DELETE /guardrails/policies/model-availability/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModelAvailabilityPolicyDeleteRequest.Builder deleteModelAvailabilityPolicy(String id) {
            return new OpenRouterGuardrailModelAvailabilityPolicyDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the moderation policies of a workspace:
         * GET /guardrails/policies/moderation (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModerationPoliciesListRequest.Builder listModerationPolicies() {
            return new OpenRouterGuardrailModerationPoliciesListRequest.Builder(client);
        }

        /**
         * Creates one moderation policy:
         * POST /guardrails/policies/moderation (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModerationPolicyCreateRequest.Builder createModerationPolicy() {
            return new OpenRouterGuardrailModerationPolicyCreateRequest.Builder(client);
        }

        /**
         * Reads one moderation policy:
         * GET /guardrails/policies/moderation/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModerationPolicyGetRequest.Builder getModerationPolicy(String id) {
            return new OpenRouterGuardrailModerationPolicyGetRequest.Builder(client, id);
        }

        /**
         * Updates one moderation policy:
         * PUT /guardrails/policies/moderation/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModerationPolicyUpdateRequest.Builder updateModerationPolicy(String id) {
            return new OpenRouterGuardrailModerationPolicyUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes one moderation policy:
         * DELETE /guardrails/policies/moderation/{id} (management key required).
         *
         * @param id the id (UUID) of the policy
         * @return the starting point for the request
         */
        public OpenRouterGuardrailModerationPolicyDeleteRequest.Builder deleteModerationPolicy(String id) {
            return new OpenRouterGuardrailModerationPolicyDeleteRequest.Builder(client, id);
        }

        /**
         * Reads the policy assignment of one API key:
         * GET /guardrails/policies/assignments/api-keys/{hash}
         * (management key required).
         *
         * @param hash the API key hash
         * @return the starting point for the request
         */
        public OpenRouterGuardrailApiKeyPolicyAssignmentGetRequest.Builder apiKeyPolicyAssignment(String hash) {
            return new OpenRouterGuardrailApiKeyPolicyAssignmentGetRequest.Builder(client, hash);
        }

        /**
         * Changes the policy assignment of one API key:
         * PUT /guardrails/policies/assignments/api-keys/{hash}
         * (management key required).
         *
         * @param hash the API key hash
         * @return the starting point for the request
         */
        public OpenRouterGuardrailApiKeyPolicyAssignmentChangeRequest.Builder changeApiKeyPolicyAssignment(String hash) {
            return new OpenRouterGuardrailApiKeyPolicyAssignmentChangeRequest.Builder(client, hash);
        }

        /**
         * Reads the policy assignment of one organization member:
         * GET /guardrails/policies/assignments/members/{member_id}
         * (management key required).
         *
         * @param memberId the organization member user id
         * @return the starting point for the request
         */
        public OpenRouterGuardrailMemberPolicyAssignmentGetRequest.Builder memberPolicyAssignment(String memberId) {
            return new OpenRouterGuardrailMemberPolicyAssignmentGetRequest.Builder(client, memberId);
        }

        /**
         * Changes the policy assignment of one organization member:
         * PUT /guardrails/policies/assignments/members/{member_id}
         * (management key required).
         *
         * @param memberId the organization member user id
         * @return the starting point for the request
         */
        public OpenRouterGuardrailMemberPolicyAssignmentChangeRequest.Builder changeMemberPolicyAssignment(String memberId) {
            return new OpenRouterGuardrailMemberPolicyAssignmentChangeRequest.Builder(client, memberId);
        }
    }

    /**
     * Facade for the BYOK endpoints (management key required).
     */
    public static class OpenRouterByok {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterByok(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the BYOK provider credentials of the account:
         * GET /byok (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterByokListRequest.Builder list() {
            return new OpenRouterByokListRequest.Builder(client);
        }

        /**
         * Creates a BYOK provider credential:
         * POST /byok (management key required). The provider key travels
         * only in the request - treat it as a secret.
         *
         * @return the starting point for the request
         */
        public OpenRouterByokCreateRequest.Builder create() {
            return new OpenRouterByokCreateRequest.Builder(client);
        }

        /**
         * Gets a single BYOK provider credential by id:
         * GET /byok/{id} (management key required).
         *
         * @param id the id (UUID) of the credential
         * @return the starting point for the request
         */
        public OpenRouterByokGetRequest.Builder get(String id) {
            return new OpenRouterByokGetRequest.Builder(client, id);
        }

        /**
         * Updates a BYOK provider credential (key rotation included):
         * PATCH /byok/{id} (management key required).
         *
         * @param id the id (UUID) of the credential
         * @return the starting point for the request
         */
        public OpenRouterByokUpdateRequest.Builder update(String id) {
            return new OpenRouterByokUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a BYOK provider credential (permanent):
         * DELETE /byok/{id} (management key required).
         *
         * @param id the id (UUID) of the credential
         * @return the starting point for the request
         */
        public OpenRouterByokDeleteRequest.Builder delete(String id) {
            return new OpenRouterByokDeleteRequest.Builder(client, id);
        }
    }

    /**
     * Facade for the private endpoint endpoints (management key and the
     * private endpoints entitlement required): the organization's private,
     * bring-your-own-key inference endpoints and their draft lifecycle.
     *
     * <p>Not yet live-verified (management route; probing mutates account
     * state).
     */
    public static class OpenRouterPrivateEndpoints {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterPrivateEndpoints(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the organization's private endpoints, drafts included:
         * GET /private-endpoints (management key required). One array of
         * summary rows, no pagination - the full fields need
         * {@link #get(String)}.
         *
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointsListRequest.Builder list() {
            return new OpenRouterPrivateEndpointsListRequest.Builder(client);
        }

        /**
         * Creates a private endpoint as a draft:
         * POST /private-endpoints (management key required). Drafts are not
         * routable - validate with {@link #validate(String, String)}, then
         * activate with {@link #activate(String)}, or pass
         * {@code activate(workspaceId)} on the builder to do all three in
         * one call (on a failed validation the draft is kept and returned
         * with the failed checks). Trap: the response does not echo
         * {@code declared_parameters} or {@code tested_parameters} - read
         * them with {@link #get(String)}. Use
         * {@code idempotencyKey(...)} to make retries safe.
         *
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointCreateRequest.Builder create() {
            return new OpenRouterPrivateEndpointCreateRequest.Builder(client);
        }

        /**
         * Reads one private endpoint with its upstream configuration and
         * current pricing: GET /private-endpoints/{id} (management key
         * required). This is the read-back for {@code declared_parameters}
         * and {@code tested_parameters}.
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointGetRequest.Builder get(String id) {
            return new OpenRouterPrivateEndpointGetRequest.Builder(client, id);
        }

        /**
         * Changes a private endpoint: PATCH /private-endpoints/{id}
         * (management key required). Only the fields present change.
         * Traps: {@code base_url}/{@code upstream_model_id} are draft-only
         * (409 {@code already_active} on an active endpoint, writing
         * nothing); {@code pricing}/{@code declared_parameters} replace
         * their stored value; {@code settings} is a partial update where an
         * explicit JSON {@code null} clears a limit or restores the provider
         * default. The deprecated PUT /private-endpoints/{id}/parameters and
         * /pricing routes behave exactly like this PATCH and are
         * deliberately not typed here.
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointUpdateRequest.Builder update(String id) {
            return new OpenRouterPrivateEndpointUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a private endpoint and stops routing to it:
         * DELETE /private-endpoints/{id} (management key required). With
         * {@code draftOnly(true)} the route refuses (409) when the endpoint
         * has been activated.
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointDeleteRequest.Builder delete(String id) {
            return new OpenRouterPrivateEndpointDeleteRequest.Builder(client, id);
        }

        /**
         * Makes a validated draft routable:
         * POST /private-endpoints/{id}/activate (management key required).
         * 409 when the endpoint was never validated, the validation is
         * stale, or it is already active.
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointActivateRequest.Builder activate(String id) {
            return new OpenRouterPrivateEndpointActivateRequest.Builder(client, id);
        }

        /**
         * Stops routing to an active endpoint without deleting it:
         * POST /private-endpoints/{id}/disable (management key required).
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointDisableRequest.Builder disable(String id) {
            return new OpenRouterPrivateEndpointDisableRequest.Builder(client, id);
        }

        /**
         * Resumes routing to a disabled endpoint:
         * POST /private-endpoints/{id}/enable (management key required).
         *
         * @param id the id (UUID) of the private endpoint
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointEnableRequest.Builder enable(String id) {
            return new OpenRouterPrivateEndpointEnableRequest.Builder(client, id);
        }

        /**
         * Runs a live validation of a draft endpoint:
         * POST /private-endpoints/{id}/validate (management key required).
         * A passing validation is required before activation; failed checks
         * answer HTTP 200 with {@code passed: false} - the verdict is in the
         * body, not the status code.
         *
         * @param id the id (UUID) of the private endpoint
         * @param workspaceId the workspace id (UUID) whose BYOK credential
         *        performs the live test call (must belong to your account)
         * @return the starting point for the request
         */
        public OpenRouterPrivateEndpointValidateRequest.Builder validate(String id, String workspaceId) {
            return new OpenRouterPrivateEndpointValidateRequest.Builder(client, id, workspaceId);
        }
    }

    /**
     * Facade for the private-provider endpoints (management key required,
     * plus the private endpoints entitlement).
     */
    public static class OpenRouterPrivateProviders {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterPrivateProviders(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the organization's private providers:
         * GET /private-providers (management key required). The route
         * carries no query parameters and the answer is one page without
         * pagination or total count.
         *
         * @return the starting point for the request
         */
        public OpenRouterPrivateProvidersListRequest.Builder list() {
            return new OpenRouterPrivateProvidersListRequest.Builder(client);
        }

        /**
         * Creates a private, bring-your-own-key provider visible only to
         * your organization: POST /private-providers (management key
         * required). Use its slug as {@code provider_slug} when creating
         * private endpoints ({@code POST /private-endpoints}) and BYOK keys,
         * and in {@code provider.order}, {@code only} and {@code ignore}.
         * Traps: the name and slug cannot be changed later; neither may
         * match a public provider name or slug (case-insensitive, server
         * rejected); the data policy is fixed by OpenRouter.
         *
         * @return the starting point for the request
         */
        public OpenRouterPrivateProviderCreateRequest.Builder create() {
            return new OpenRouterPrivateProviderCreateRequest.Builder(client);
        }

        /**
         * Gets one private provider by slug:
         * GET /private-providers/{slug} (management key required).
         *
         * @param slug the provider slug (URL-encoded into the path)
         * @return the starting point for the request
         */
        public OpenRouterPrivateProviderGetRequest.Builder get(String slug) {
            return new OpenRouterPrivateProviderGetRequest.Builder(client, slug);
        }

        /**
         * Updates a private provider's display name or base URL:
         * PATCH /private-providers/{slug} (management key required). The
         * name and slug cannot change, and the data policy is fixed by
         * OpenRouter, so a body with no editable field is rejected (400).
         *
         * @param slug the provider slug (URL-encoded into the path)
         * @return the starting point for the request
         */
        public OpenRouterPrivateProviderUpdateRequest.Builder update(String slug) {
            return new OpenRouterPrivateProviderUpdateRequest.Builder(client, slug);
        }

        /**
         * Deletes a private provider: DELETE /private-providers/{slug}
         * (management key required). Trap: refuses with 409 while any
         * private endpoint still runs under the provider.
         *
         * @param slug the provider slug (URL-encoded into the path)
         * @return the starting point for the request
         */
        public OpenRouterPrivateProviderDeleteRequest.Builder delete(String slug) {
            return new OpenRouterPrivateProviderDeleteRequest.Builder(client, slug);
        }
    }

    /**
     * Facade for the observability endpoints (management key required).
     */
    public static class OpenRouterObservability {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterObservability(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Manages the observability destinations the traces are broadcast
         * to (the request side is {@code OpenRouterTraceConfig}).
         *
         * @return the starting point for the destination requests
         */
        public OpenRouterObservabilityDestinations destinations() {
            return new OpenRouterObservabilityDestinations(client);
        }
    }

    /**
     * Facade for the observability destination endpoints (management key
     * required): CRUD on the destinations traces are broadcast to.
     */
    public static class OpenRouterObservabilityDestinations {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterObservabilityDestinations(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the destinations:
         * GET /observability/destinations (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterObservabilityDestinationsListRequest.Builder list() {
            return new OpenRouterObservabilityDestinationsListRequest.Builder(client);
        }

        /**
         * Creates a destination:
         * POST /observability/destinations (management key required).
         *
         * @return the starting point for the request
         */
        public OpenRouterObservabilityDestinationCreateRequest.Builder create() {
            return new OpenRouterObservabilityDestinationCreateRequest.Builder(client);
        }

        /**
         * Gets a single destination by id:
         * GET /observability/destinations/{id} (management key required).
         *
         * @param id the id (UUID) of the destination
         * @return the starting point for the request
         */
        public OpenRouterObservabilityDestinationGetRequest.Builder get(String id) {
            return new OpenRouterObservabilityDestinationGetRequest.Builder(client, id);
        }

        /**
         * Updates a destination:
         * PATCH /observability/destinations/{id} (management key required).
         *
         * @param id the id (UUID) of the destination
         * @return the starting point for the request
         */
        public OpenRouterObservabilityDestinationUpdateRequest.Builder update(String id) {
            return new OpenRouterObservabilityDestinationUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a destination (permanent):
         * DELETE /observability/destinations/{id} (management key required).
         *
         * @param id the id (UUID) of the destination
         * @return the starting point for the request
         */
        public OpenRouterObservabilityDestinationDeleteRequest.Builder delete(String id) {
            return new OpenRouterObservabilityDestinationDeleteRequest.Builder(client, id);
        }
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

    /**
     * Facade for the preset read and management endpoints. The read
     * endpoints surface the presets that inference requests reference via
     * the {@code preset} body field or a {@code @preset/} model id; the
     * create/update routes store a request body as a new preset version
     * (management key required, create-not-infer semantics).
     */
    public static class OpenRouterPresets {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterPresets(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the presets of the account:
         * GET /presets with {@code offset} / {@code limit}.
         *
         * @return the starting point for the request
         */
        public OpenRouterPresetsListRequest.Builder list() {
            return new OpenRouterPresetsListRequest.Builder(client);
        }

        /**
         * Gets one preset by slug, including its currently designated
         * version:
         * GET /presets/{slug}. The documented way to check a slug's
         * existence before an inference request - an unknown slug in the
         * {@code preset} body field is silently ignored on inference.
         *
         * @param slug the preset slug
         * @return the starting point for the request
         */
        public OpenRouterPresetGetRequest.Builder get(String slug) {
            return new OpenRouterPresetGetRequest.Builder(client, slug);
        }

        /**
         * Lists the versions of one preset:
         * GET /presets/{slug}/versions with {@code offset} / {@code limit}.
         *
         * @param slug the preset slug
         * @return the starting point for the request
         */
        public OpenRouterPresetVersionsListRequest.Builder versions(String slug) {
            return new OpenRouterPresetVersionsListRequest.Builder(client, slug);
        }

        /**
         * Gets one specific version of a preset:
         * GET /presets/{slug}/versions/{version}.
         *
         * @param slug the preset slug
         * @param version the version number (or {@code latest})
         * @return the starting point for the request
         */
        public OpenRouterPresetVersionGetRequest.Builder version(String slug, String version) {
            return new OpenRouterPresetVersionGetRequest.Builder(client, slug, version);
        }

        /**
         * Creates or updates a preset from a chat-completions request body:
         * POST /presets/{slug}/chat/completions (management key required;
         * create-not-infer semantics - the body is stored as a new version,
         * nothing is generated).
         *
         * @param slug the preset slug to create or update
         * @return the starting point for the request
         */
        public OpenRouterPresetUpsertFromChatRequest.Builder upsertFromChat(String slug) {
            return new OpenRouterPresetUpsertFromChatRequest.Builder(client, slug);
        }

        /**
         * Creates or updates a preset from an Anthropic-Messages request
         * body: POST /presets/{slug}/messages (management key required;
         * create-not-infer semantics).
         *
         * @param slug the preset slug to create or update
         * @return the starting point for the request
         */
        public OpenRouterPresetUpsertFromMessagesRequest.Builder upsertFromMessages(String slug) {
            return new OpenRouterPresetUpsertFromMessagesRequest.Builder(client, slug);
        }

        /**
         * Creates or updates a preset from a Responses-API request body:
         * POST /presets/{slug}/responses (management key required;
         * create-not-infer semantics).
         *
         * @param slug the preset slug to create or update
         * @return the starting point for the request
         */
        public OpenRouterPresetUpsertFromResponsesRequest.Builder upsertFromResponses(String slug) {
            return new OpenRouterPresetUpsertFromResponsesRequest.Builder(client, slug);
        }

        /**
         * Soft-archives a preset by slug:
         * DELETE /presets/{slug} (management key required). The preset no
         * longer resolves for inference and is hidden from {@code get} and
         * {@code list}, while its versions are kept and the slug stays taken;
         * re-activate it with {@link #restore(String)}. Deleting an already
         * archived preset succeeds again; a disabled preset returns HTTP 409.
         *
         * @param slug the preset slug to archive
         * @return the starting point for the request
         */
        public OpenRouterPresetDeleteRequest.Builder delete(String slug) {
            return new OpenRouterPresetDeleteRequest.Builder(client, slug);
        }

        /**
         * Re-activates an archived preset by slug:
         * POST /presets/{slug}/restore (management key required). No new
         * version is created and the designated version is unchanged.
         * Restoring an already active preset returns it unchanged; a disabled
         * preset returns HTTP 409.
         *
         * @param slug the preset slug to restore
         * @return the starting point for the request
         */
        public OpenRouterPresetRestoreRequest.Builder restore(String slug) {
            return new OpenRouterPresetRestoreRequest.Builder(client, slug);
        }
    }

    /**
     * Facade for the agent credit purchase endpoints (Machine Payments
     * Protocol, management key required):
     * {@code POST /credits/purchases} ({@link #buy(String)},
     * {@link #buy(java.math.BigDecimal)}, {@link #buy(double)}, {@link #buy()})
     * and {@code GET /credits/purchases/{id}} ({@link #get(String)}).
     *
     * <p>Flow: the first unpaid {@code buy(...)} call with a fresh
     * {@code Idempotency-Key} answers HTTP {@code 402} with a
     * {@code WWW-Authenticate: Payment ...} challenge (inspectable via
     * {@link de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchasePaymentRequired#of(Throwable)});
     * retry the <em>same</em> request with the <em>same</em>
     * {@code Idempotency-Key} and the signed credential in
     * {@code Payment-Authorization: Payment ...} (or in
     * {@code Authorization: Payment ...} when the management key is sent in
     * {@code X-Api-Key}). A paid request answers HTTP {@code 202}; poll
     * {@link #get(String)} using the purchase id from
     * {@code response.purchase().id()} or the {@code Location} header until
     * {@code status} is {@code "credited"} or {@code "failed"}.
     *
     * <p>The OpenAPI spec also lists three unauthenticated
     * {@code text/markdown} agent setup/skill documents at
     * {@code GET /credits/purchases},
     * {@code GET /credits/purchases/SKILL.md} and
     * {@code GET /credits/purchases/setup}.
     */
    public static class OpenRouterCreditPurchases {
        private final OpenRouterClient client;

        /**
         * Creates the credit purchases facade bound to the given client;
         * normally obtained via {@link OpenRouterClient#creditPurchases()} or
         * {@code client.credits().purchases()}.
         *
         * @param client the client used to send the requests
         */
        public OpenRouterCreditPurchases(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Starts an agent credit purchase for the given USD amount string
         * (at most two decimal places, e.g. {@code "25.00"}):
         * {@code POST /credits/purchases}.
         *
         * @param creditAmountUsd credits to buy in USD (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterCreditPurchaseCreateRequest.Builder buy(String creditAmountUsd) {
            return new OpenRouterCreditPurchaseCreateRequest.Builder(client, creditAmountUsd);
        }

        /**
         * Starts an agent credit purchase for the given USD amount
         * (formatted to two decimal places, e.g. {@code "25.00"}):
         * {@code POST /credits/purchases}.
         *
         * @param creditAmountUsd credits to buy in USD (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterCreditPurchaseCreateRequest.Builder buy(java.math.BigDecimal creditAmountUsd) {
            return new OpenRouterCreditPurchaseCreateRequest.Builder(client, creditAmountUsd);
        }

        /**
         * Starts an agent credit purchase for the given USD amount
         * (formatted to two decimal places, e.g. {@code "25.00"}):
         * {@code POST /credits/purchases}.
         *
         * @param creditAmountUsd credits to buy in USD (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterCreditPurchaseCreateRequest.Builder buy(double creditAmountUsd) {
            return new OpenRouterCreditPurchaseCreateRequest.Builder(client, creditAmountUsd);
        }

        /**
         * Starts a builder for {@code POST /credits/purchases}; set the USD
         * amount via {@code creditAmountUsd(...)} before calling
         * {@code build()}.
         *
         * @return the starting point for the request
         */
        public OpenRouterCreditPurchaseCreateRequest.Builder buy() {
            return new OpenRouterCreditPurchaseCreateRequest.Builder(client);
        }

        /**
         * Reads one agent credit purchase by its Stripe PaymentIntent ID:
         * {@code GET /credits/purchases/{id}}. Poll this after a {@code 202}
         * until {@code status} is {@code "credited"} or {@code "failed"}.
         *
         * @param id the purchase id (Stripe PaymentIntent ID, e.g.
         *           {@code "pi_3PqXyZ2eZvKYlo2C0abc1234"})
         * @return the starting point for the request
         */
        public OpenRouterCreditPurchaseGetRequest.Builder get(String id) {
            return new OpenRouterCreditPurchaseGetRequest.Builder(client, id);
        }
    }

    /**
     * Facade for the SCIM provisioning endpoints (management key required):
     * group-to-workspace mappings, the SCIM groups and the directory-sync
     * jobs.
     */
    public static class OpenRouterScim {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterScim(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the group-to-workspace mappings:
         * GET /scim/group-mappings with {@code offset} / {@code limit}.
         *
         * @return the starting point for the request
         */
        public OpenRouterScimGroupMappingsListRequest.Builder groupMappings() {
            return new OpenRouterScimGroupMappingsListRequest.Builder(client);
        }

        /**
         * Creates a group-to-workspace mapping:
         * POST /scim/group-mappings. Trap: re-creating the same mapping
         * with the same role succeeds and re-applies it; a different role
         * for an existing mapping is rejected with HTTP 409 - use
         * {@link #updateGroupMapping(String)} to change a role.
         *
         * @return the starting point for the request
         */
        public OpenRouterScimGroupMappingCreateRequest.Builder createGroupMapping() {
            return new OpenRouterScimGroupMappingCreateRequest.Builder(client);
        }

        /**
         * Gets one group-to-workspace mapping by id:
         * GET /scim/group-mappings/{id}.
         *
         * @param id the mapping id (UUID)
         * @return the starting point for the request
         */
        public OpenRouterScimGroupMappingGetRequest.Builder groupMapping(String id) {
            return new OpenRouterScimGroupMappingGetRequest.Builder(client, id);
        }

        /**
         * Updates a group-to-workspace mapping:
         * PATCH /scim/group-mappings/{id} ({@code role} only).
         *
         * @param id the mapping id (UUID)
         * @return the starting point for the request
         */
        public OpenRouterScimGroupMappingUpdateRequest.Builder updateGroupMapping(String id) {
            return new OpenRouterScimGroupMappingUpdateRequest.Builder(client, id);
        }

        /**
         * Deletes a group-to-workspace mapping:
         * DELETE /scim/group-mappings/{id} with the optional
         * {@code keep_members} query parameter.
         *
         * @param id the mapping id (UUID)
         * @return the starting point for the request
         */
        public OpenRouterScimGroupMappingDeleteRequest.Builder deleteGroupMapping(String id) {
            return new OpenRouterScimGroupMappingDeleteRequest.Builder(client, id);
        }

        /**
         * Lists the SCIM groups of the organization:
         * GET /scim/groups with {@code offset} / {@code limit} (the group
         * ids are the {@code scim_group_id} values of the mapping
         * endpoints).
         *
         * @return the starting point for the request
         */
        public OpenRouterScimGroupsListRequest.Builder groups() {
            return new OpenRouterScimGroupsListRequest.Builder(client);
        }

        /**
         * Starts a SCIM directory sync:
         * POST /scim/sync-jobs (answers 202 with the created job).
         *
         * @return the starting point for the request
         */
        public OpenRouterScimSyncJobCreateRequest.Builder startSyncJob() {
            return new OpenRouterScimSyncJobCreateRequest.Builder(client);
        }

        /**
         * Polls the status of a SCIM directory sync:
         * GET /scim/sync-jobs/{id}.
         *
         * @param id the sync-job id (UUID)
         * @return the starting point for the request
         */
        public OpenRouterScimSyncJobGetRequest.Builder syncJob(String id) {
            return new OpenRouterScimSyncJobGetRequest.Builder(client, id);
        }
    }

    /**
     * Facade for the intern endpoints (the OpenRouter "Ori" programme).
     * Every path answers 404 for keys outside the interns programme; there
     * is no default workspace fallback and regional hostnames are refused.
     */
    public static class OpenRouterInterns {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterInterns(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the interns visible to the API key, newest first:
         * GET /interns with the typed filters ({@code limit}, lifecycle
         * {@code status}, {@code starting_after} cursor,
         * {@code workspace_id}) plus the {@code queryParam} escape hatch.
         *
         * @return the starting point for the request
         */
        public OpenRouterInternsListRequest.Builder list() {
            return new OpenRouterInternsListRequest.Builder(client);
        }

        /**
         * Creates an intern:
         * POST /interns (idempotent on retry; the body is capped at 1 MiB).
         * Set {@code provision(true)} to boot immediately, otherwise the
         * intern stays queued until the provision endpoint is called.
         *
         * @param name the intern name (2-17 chars, lowercase pattern,
         *             validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterInternCreateRequest.Builder create(String name) {
            return new OpenRouterInternCreateRequest.Builder(client, name);
        }

        /**
         * Reads one intern's public lifecycle state and settings:
         * GET /interns/{internId}.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternGetRequest.Builder get(String internId) {
            return new OpenRouterInternGetRequest.Builder(client, internId);
        }

        /**
         * Updates an intern:
         * PATCH /interns/{internId} - omitted fields stay unchanged.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternUpdateRequest.Builder update(String internId) {
            return new OpenRouterInternUpdateRequest.Builder(client, internId);
        }

        /**
         * Deletes an intern - the safe teardown of intern, runtime and
         * vault: DELETE /interns/{internId}. Trap: without
         * {@code acknowledgeWorkspaceLoss(true)} the teardown is refused
         * while a workspace archive is missing.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternDeleteRequest.Builder delete(String internId) {
            return new OpenRouterInternDeleteRequest.Builder(client, internId);
        }

        /**
         * Provisions an intern - the first boot, or the resume after a
         * suspension: POST /interns/{internId}/provision.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternProvisionRequest.Builder provision(String internId) {
            return new OpenRouterInternProvisionRequest.Builder(client, internId);
        }

        /**
         * Suspends an intern - stops the runtime, keeps the disk and the
         * configuration: POST /interns/{internId}/suspend.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternSuspendRequest.Builder suspend(String internId) {
            return new OpenRouterInternSuspendRequest.Builder(client, internId);
        }

        /**
         * Streams one turn with an intern in the OpenAI chat-completions SSE
         * format: POST /interns/{internId}/chat/completions. The endpoint
         * only streams - a request without an installed streaming handler is
         * refused loudly. Only the last message is read; a tool reply
         * requires the {@code session_id} of the interaction's stream. Use
         * {@code OpenRouterInternChatAccumulator} as the handler for typed
         * access to {@code finish_reason}, the
         * {@code openrouter.provide_input} tool call and the
         * {@code session_id}.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternChatRequest.Builder chat(String internId) {
            return new OpenRouterInternChatRequest.Builder(client, internId);
        }

        /**
         * Starts an intern run without waiting for it:
         * POST /interns/{internId}/invoke. Answers 202 with
         * {@code session_id} and {@code status} ({@code started} or
         * {@code steered}); the run continues on the intern and reports
         * through its own tools. Trap: a {@code session_id} is accepted only
         * from the caller it was issued to, on the same intern.
         *
         * @param internId the id (UUID) of the intern
         * @param input the prompt text (1-32,000 characters, validated
         *              loudly)
         * @return the starting point for the request
         */
        public OpenRouterInternInvokeRequest.Builder invoke(String internId, String input) {
            return new OpenRouterInternInvokeRequest.Builder(client, internId, input);
        }

        /**
         * Reads one intern's daemon access - origin and bearer token for
         * {@code ori tui --host}:
         * GET /interns/{internId}/daemon-access. Trap: the token is a
         * credential (each reveal is logged server-side); regional hostnames
         * such as {@code eu.openrouter.ai} refuse the endpoint.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternDaemonAccessRequest.Builder daemonAccess(String internId) {
            return new OpenRouterInternDaemonAccessRequest.Builder(client, internId);
        }

        /**
         * Lists the connections in scope for the intern plus the vault's
         * routing table for it:
         * GET /vault/interns/{internId}/connections. The connection keys
         * list for every caller; {@code routing} and {@code routing_text}
         * are readable with the intern's own API key only (a slow vault
         * leaves {@code routing} {@code null} while the keys still list;
         * {@code routing_text} then carries the notice) and never carry
         * credentials. Traps: 404 outside the Intern API programme or for
         * an intern the key cannot see; 403 without a usable workspace
         * scope or on regional hostnames (refused); 408 on the route
         * deadline; 502 when the vault is unreachable or answers
         * unexpectedly; 503 when vault writes are disabled or the vault is
         * not configured; 504 when the vault does not answer in time.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterInternConnectionsRequest.Builder connections(String internId) {
            return new OpenRouterInternConnectionsRequest.Builder(client, internId);
        }
    }

    /**
     * Facade for the vault endpoints - host-bound secrets for the active
     * workspace and for interns. Responses are metadata only; the plaintext
     * value is never returned. Scope is selected by the API key's active
     * workspace (no workspace parameter, no fallback). Every vault route,
     * including the list, answers 404 outside the Intern API programme.
     */
    public static class OpenRouterVault {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterVault(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the workspace secret metadata:
         * GET /vault/secrets with {@code limit} / {@code offset}, sorted by
         * name.
         *
         * @return the starting point for the request
         */
        public OpenRouterVaultSecretsListRequest.Builder list() {
            return new OpenRouterVaultSecretsListRequest.Builder(client);
        }

        /**
         * Stores (creates or replaces) a workspace secret:
         * PUT /vault/secrets/{name}. The value is a write-only secret - it
         * is never returned by any vault response.
         *
         * @param name the secret name (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterVaultSecretStoreRequest.Builder store(String name) {
            return new OpenRouterVaultSecretStoreRequest.Builder(client, name);
        }

        /**
         * Deletes a workspace secret (permanent):
         * DELETE /vault/secrets/{name}. Unknown names answer 404.
         *
         * @param name the secret name (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterVaultSecretDeleteRequest.Builder delete(String name) {
            return new OpenRouterVaultSecretDeleteRequest.Builder(client, name);
        }

        /**
         * Lists one intern's secret metadata:
         * GET /vault/interns/{internId}/secrets with {@code limit} /
         * {@code offset}, sorted by name.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterVaultInternSecretsListRequest.Builder internSecrets(String internId) {
            return new OpenRouterVaultInternSecretsListRequest.Builder(client, internId);
        }

        /**
         * Lists the secrets an intern receives:
         * GET /vault/interns/{internId}/effective-secrets with
         * {@code limit} / {@code offset}, sorted by name - one entry per
         * name, the winner of the intern, attached and workspace vaults
         * (in that order). Metadata only, never values.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterVaultInternEffectiveSecretsListRequest.Builder effectiveInternSecrets(
                String internId) {
            return new OpenRouterVaultInternEffectiveSecretsListRequest.Builder(client, internId);
        }

        /**
         * Stores (creates or replaces) an intern secret:
         * PUT /vault/interns/{internId}/secrets/{name}. The value is a
         * write-only secret - it is never returned by any vault response.
         *
         * @param internId the id (UUID) of the intern
         * @param name the secret name (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterVaultInternSecretStoreRequest.Builder storeInternSecret(
                String internId, String name) {
            return new OpenRouterVaultInternSecretStoreRequest.Builder(client, internId, name);
        }

        /**
         * Deletes an intern secret (permanent):
         * DELETE /vault/interns/{internId}/secrets/{name}. Unknown names
         * answer 404.
         *
         * @param internId the id (UUID) of the intern
         * @param name the secret name (validated loudly)
         * @return the starting point for the request
         */
        public OpenRouterVaultInternSecretDeleteRequest.Builder deleteInternSecret(
                String internId, String name) {
            return new OpenRouterVaultInternSecretDeleteRequest.Builder(client, internId, name);
        }

        /**
         * Copies named workspace secrets into an intern's scope:
         * POST /vault/interns/{internId}/secrets/copy. Trap: every
         * requested name must exist - otherwise the API answers 404 and
         * nothing is copied.
         *
         * @param internId the id (UUID) of the intern
         * @return the starting point for the request
         */
        public OpenRouterVaultSecretCopyRequest.Builder copySecretsToIntern(String internId) {
            return new OpenRouterVaultSecretCopyRequest.Builder(client, internId);
        }
    }

    /**
     * Entry point for the external-user registration management routes
     * (GET/POST /external-users, GET/PATCH/DELETE /external-users/{user}).
     * All routes require a management key.
     */
    public static class OpenRouterExternalUsers {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterExternalUsers(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists the organization's external-user registrations:
         * GET /external-users. Inactive registrations are excluded unless
         * {@code includeInactive(true)} is set.
         *
         * @return the starting point for the request
         */
        public OpenRouterExternalUsersListRequest.Builder list() {
            return new OpenRouterExternalUsersListRequest.Builder(client);
        }

        /**
         * Registers an external user explicitly:
         * POST /external-users. Usually the registration is created
         * implicitly by sending {@code user} on an inference request or
         * {@code external.user} on an API key (for organization keys
         * outside HIPAA workspaces). Trap: a tracking id that is already
         * registered - active or deactivated - answers HTTP 409; bring a
         * deactivated registration back with {@code update(user, true)},
         * not by re-registering.
         *
         * @param user the tracking string (validated loudly per the documented
         *        contract: 1-512 characters, no NUL, no surrounding whitespace)
         * @return the starting point for the request
         */
        public OpenRouterExternalUserCreateRequest.Builder register(String user) {
            return new OpenRouterExternalUserCreateRequest.Builder(client, user);
        }

        /**
         * Gets one external-user registration by its URL-encoded tracking ID:
         * GET /external-users/{user}. Retrieves an active or inactive
         * registration; an id of {@code "."} or {@code ".."} cannot be
         * addressed by path - look those up with the list filter.
         *
         * @param user the tracking string (validated loudly; URL-encoded into
         *        the path - ids of {@code .} / {@code ..} or with internal spaces
         *        cannot be reliably addressed by path, use the list filter)
         * @return the starting point for the request
         */
        public OpenRouterExternalUserGetRequest.Builder get(String user) {
            return new OpenRouterExternalUserGetRequest.Builder(client, user);
        }

        /**
         * Changes an external-user registration's state:
         * PATCH /external-users/{user}. Registration state only; does not
         * enforce inference access.
         *
         * @param user the tracking string (validated loudly; URL-encoded into
         *        the path - ids of {@code .} / {@code ..} or with internal spaces
         *        cannot be reliably addressed by path, use the list filter)
         * @param isActive the registration state to write (reactivate with {@code true})
         * @return the starting point for the request
         */
        public OpenRouterExternalUserUpdateRequest.Builder update(String user, boolean isActive) {
            return new OpenRouterExternalUserUpdateRequest.Builder(client, user, isActive);
        }

        /**
         * Soft-deactivates an external-user registration while retaining its
         * tracking ID: DELETE /external-users/{user}. Repeat deactivation
         * succeeds; this does not block inference - reactivate through
         * {@link #update(String, boolean)}.
         *
         * @param user the tracking string (validated loudly; URL-encoded into
         *        the path - ids of {@code .} / {@code ..} or with internal spaces
         *        cannot be reliably addressed by path, use the list filter)
         * @return the starting point for the request
         */
        public OpenRouterExternalUserDeactivateRequest.Builder deactivate(String user) {
            return new OpenRouterExternalUserDeactivateRequest.Builder(client, user);
        }
    }

    /**
     * Entry point for the server-tool catalog routes (GET /tools,
     * GET /tools/{name}). Read-only; the catalog is the discovery
     * counterpart of the request-side {@code OpenRouterServerTool} family.
     */
    public static class OpenRouterServerTools {
        private final OpenRouterClient client;

        /**
         * @param client the client used to send the requests
         */
        public OpenRouterServerTools(OpenRouterClient client) {
            this.client = client;
        }

        /**
         * Lists every server tool OpenRouter can run on behalf of a model:
         * GET /tools. Returns the accepted {@code tools[].type} spellings
         * per API format, the engines behind each tool with their pricing,
         * and how many endpoints run it natively. When both {@code offset}
         * and {@code limit} are omitted the API returns the full list in
         * one page.
         *
         * @return the starting point for the request
         */
        public OpenRouterToolsListRequest.Builder list() {
            return new OpenRouterToolsListRequest.Builder(client);
        }

        /**
         * Reads one server tool: GET /tools/{name}. The name is
         * URL-encoded into the path (form encoding: a space renders as
         * {@code +}, which a path-decoding server reads as a literal plus);
         * null, blank and {@code "."} / {@code ".."} names are rejected
         * loudly. Alias trap: a lookup by an alias answers HTTP 308 with
         * the canonical tool URL in the {@code Location} header instead of
         * a body, and the transport neither follows redirects nor surfaces
         * response headers - the call fails with a generic
         * {@code ApiClientException} rather than returning the tool. So
         * resolve the canonical {@code id} from the list response's
         * {@code aliases()} and call {@code get(id)} with it.
         *
         * @param name the canonical {@code openrouter:*} name or an accepted
         *        alias (validated loudly: non-null, non-blank, no
         *        {@code "."} / {@code ".."})
         * @return the starting point for the request
         */
        public OpenRouterToolGetRequest.Builder get(String name) {
            return new OpenRouterToolGetRequest.Builder(client, name);
        }
    }

}
