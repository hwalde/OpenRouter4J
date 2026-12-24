package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;

/**
 * Lists every speech-to-text (STT) model in the catalog:
 * {@code GET https://openrouter.ai/api/v1/audio/transcriptions/models}.
 *
 * <p>Each returned {@link OpenRouterTranscriptionModel} carries its widened
 * top-level Models API V2 {@code input_modalities} and
 * {@code output_modalities} envelope merged across all endpoints, plus each
 * serving {@link OpenRouterTranscriptionModelEndpoint} with its own exact
 * members. Inspect {@link OpenRouterTranscriptionModel#endpoints()} rather than
 * the widened top-level envelope before relying on a specific parameter
 * combination (such as {@code diarize}, {@code keyterms}, or
 * {@code timestamp_granularities}).
 */
public final class OpenRouterTranscriptionModelsListRequest
        extends OpenRouterRequest<OpenRouterTranscriptionModelsListResponse> {

    private OpenRouterTranscriptionModelsListRequest(Builder builder) {
        super(builder);
    }

    @Override
    public String getRelativeUrl() {
        return "/audio/transcriptions/models";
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
    public OpenRouterTranscriptionModelsListResponse createResponse(String responseBody) {
        return new OpenRouterTranscriptionModelsListResponse(
                OpenRouterAudioCatalogJson.parseResponseObject(responseBody), this);
    }

    /**
     * Builder for {@link OpenRouterTranscriptionModelsListRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterTranscriptionModelsListRequest> {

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
        public OpenRouterTranscriptionModelsListRequest build() {
            return new OpenRouterTranscriptionModelsListRequest(this);
        }

        @Override
        public OpenRouterTranscriptionModelsListResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterTranscriptionModelsListResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterTranscriptionModelsListResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
