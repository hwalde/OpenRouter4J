package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;

/**
 * Lists every text-to-speech (TTS) model in the catalog:
 * {@code GET https://openrouter.ai/api/v1/audio/speech/models}.
 *
 * <p>Each returned {@link OpenRouterSpeechModel} carries its widened top-level
 * {@code input_modalities} and {@code output_modalities} envelope merged across
 * all endpoints, plus each serving {@link OpenRouterSpeechModelEndpoint} with
 * the exact inputs and speech parameters that endpoint accepts. Inspect
 * {@link OpenRouterSpeechModel#endpoints()} rather than the widened top-level
 * envelope before relying on a specific parameter combination.
 */
public final class OpenRouterSpeechModelsListRequest
        extends OpenRouterRequest<OpenRouterSpeechModelsListResponse> {

    private OpenRouterSpeechModelsListRequest(Builder builder) {
        super(builder);
    }

    @Override
    public String getRelativeUrl() {
        return "/audio/speech/models";
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    /**
     * GET requests carry no body.
     *
     * @return always {@code null}
     */
    @Override
    public String getBody() {
        return null;
    }

    @Override
    public OpenRouterSpeechModelsListResponse createResponse(String responseBody) {
        return new OpenRouterSpeechModelsListResponse(
                OpenRouterAudioCatalogJson.parseResponseObject(responseBody), this);
    }

    /**
     * Builder for {@link OpenRouterSpeechModelsListRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterSpeechModelsListRequest> {

        private final OpenRouterClient client;

        /**
         * Creates a builder bound to the given client.
         *
         * @param client the client used to send the request
         */
        public Builder(OpenRouterClient client) {
            super(client);
            this.client = client;
        }

        @Override
        public OpenRouterSpeechModelsListRequest build() {
            return new OpenRouterSpeechModelsListRequest(this);
        }

        @Override
        public OpenRouterSpeechModelsListResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterSpeechModelsListResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterSpeechModelsListResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
