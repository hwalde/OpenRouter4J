package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;

/**
 * Fetches one text-to-speech (TTS) model from the catalog:
 * {@code GET https://openrouter.ai/api/v1/audio/speech/models/{author}/{slug}}.
 *
 * <p>Returns the model with its widened top-level modality envelope and every
 * serving {@link OpenRouterSpeechModelEndpoint} with the exact inputs and
 * speech parameters that endpoint accepts. Inspect
 * {@link OpenRouterSpeechModel#endpoints()} rather than the widened top-level
 * envelope before relying on a specific parameter combination.
 */
public final class OpenRouterSpeechModelGetRequest
        extends OpenRouterRequest<OpenRouterSpeechModelResponse> {

    private final String author;
    private final String slug;

    private OpenRouterSpeechModelGetRequest(Builder builder) {
        super(builder);
        this.author = builder.author;
        this.slug = builder.slug;
    }

    /**
     * @return the author segment of the path
     */
    public String author() {
        return author;
    }

    /**
     * @return the slug segment of the path
     */
    public String slug() {
        return slug;
    }

    @Override
    public String getRelativeUrl() {
        return "/audio/speech/models/"
                + OpenRouterAudioCatalogJson.encodeSegment(author)
                + "/"
                + OpenRouterAudioCatalogJson.encodeSegment(slug);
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
    public OpenRouterSpeechModelResponse createResponse(String responseBody) {
        return new OpenRouterSpeechModelResponse(
                OpenRouterAudioCatalogJson.parseResponseObject(responseBody), this);
    }

    /**
     * Builder for {@link OpenRouterSpeechModelGetRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterSpeechModelGetRequest> {

        private final OpenRouterClient client;
        private final String author;
        private final String slug;

        /**
         * Creates a builder bound to the given client and model id segments.
         *
         * @param client the client used to send the request
         * @param author the author segment (non-null, non-blank, not {@code "."} or {@code ".."})
         * @param slug   the slug segment (non-null, non-blank, not {@code "."} or {@code ".."})
         */
        public Builder(OpenRouterClient client, String author, String slug) {
            super(client);
            this.client = client;
            this.author = OpenRouterAudioCatalogJson.requireSegment(author, "author");
            this.slug = OpenRouterAudioCatalogJson.requireSegment(slug, "slug");
        }

        @Override
        public OpenRouterSpeechModelGetRequest build() {
            return new OpenRouterSpeechModelGetRequest(this);
        }

        @Override
        public OpenRouterSpeechModelResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterSpeechModelResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterSpeechModelResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
