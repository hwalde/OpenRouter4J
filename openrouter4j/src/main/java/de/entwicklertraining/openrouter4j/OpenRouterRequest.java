package de.entwicklertraining.openrouter4j;

import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;

/**
 * Eine abstrakte OpenRouter-spezifische Request-Klasse,
 * die nun von ApiRequest<T> erbt.
 */
public abstract class OpenRouterRequest<T extends OpenRouterResponse<?>> extends ApiRequest<T> {

    /**
     * Header {@code X-OpenRouter-Cache}: opts a request into OpenRouter-level
     * response caching ({@code true}) or out of it ({@code false}, which also
     * overrides a preset's {@code cache_enabled: true}). Caveat: a preset with
     * {@code cache_enabled: false} wins over this header in either direction.
     */
    public static final String HEADER_RESPONSE_CACHE = "X-OpenRouter-Cache";

    /**
     * Header {@code X-OpenRouter-Cache-Clear}: {@code true} deletes the cache
     * entry for this request's cache key and forces a fresh upstream call. Has
     * no effect unless caching is enabled for the request.
     */
    public static final String HEADER_RESPONSE_CACHE_CLEAR = "X-OpenRouter-Cache-Clear";

    /**
     * Header {@code X-OpenRouter-Cache-TTL}: the cache lifetime in seconds
     * (1-86400, default 300). Overrides a preset's {@code cache_ttl_seconds}.
     */
    public static final String HEADER_RESPONSE_CACHE_TTL = "X-OpenRouter-Cache-TTL";

    /**
     * Header {@code x-anthropic-beta}: comma-separated Anthropic beta features for
     * Claude models. OpenRouter forwards only the values on its allowlist for the
     * serving provider and drops the others without an error.
     */
    public static final String HEADER_ANTHROPIC_BETA = "x-anthropic-beta";

    /**
     * Header {@code X-OpenRouter-App-Visibility}: {@code hidden} creates a new app
     * hidden from the public lists, see
     * {@link OpenRouterAppAttribution.Builder#hidden(boolean)}.
     */
    public static final String HEADER_APP_VISIBILITY = "X-OpenRouter-App-Visibility";

    protected <Y extends ApiRequestBuilderBase<?, ?>> OpenRouterRequest(Y builder) {
        super(builder);
    }

    /**
     * @return z.B. "POST" oder "GET".
     */
    @Override
    public abstract String getHttpMethod();

    /**
     * @return Der JSON-Body (String) für diesen Request.
     */
    @Override
    public abstract String getBody();

    /**
     * Erzeugt die passende OpenRouterResponse-Subklasse aus dem JSON-String.
     */
    @Override
    public abstract T createResponse(String responseBody);

    /**
     * Adds the client-level app attribution headers unless this request carries its own. Called at the end of the
     * constructor of every request, after its own headers are set.
     *
     * @param client the client the request is sent with, may be {@code null}
     */
    protected final void applyAppAttribution(OpenRouterClient client) {
        OpenRouterAppAttribution attribution = client == null ? null : client.appAttribution();
        if (attribution != null) {
            defaultHeader("HTTP-Referer", attribution.httpReferer());
            defaultHeader("X-OpenRouter-Title", attribution.appTitle());
            defaultHeader("X-OpenRouter-Categories",
                    attribution.categories().isEmpty() ? null : String.join(",", attribution.categories()));
            defaultHeader(HEADER_APP_VISIBILITY, attribution.hidden() ? "hidden" : null);
        }
    }

    private void defaultHeader(String name, String value) {
        if (value != null && getAdditionalHeaders().keySet().stream().noneMatch(name::equalsIgnoreCase)) {
            setHeader(name, value);
        }
    }

    // Da wir isBinaryResponse, getBodyBytes etc. ggf. überschreiben können,
    // lassen wir sie hier unverändert. Standard-Implementierung reicht oft aus.
}
