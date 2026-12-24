package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;

/**
 * Fetches one speech-to-text (STT) model from the catalog:
 * {@code GET https://openrouter.ai/api/v1/audio/transcriptions/models/{author}/{slug}}.
 *
 * <p>Returns the model with its widened top-level Models API V2 modality
 * envelope and every serving {@link OpenRouterTranscriptionModelEndpoint} with
 * its own exact members. Inspect
 * {@link OpenRouterTranscriptionModel#endpoints()} rather than the widened
 * top-level envelope before relying on a specific parameter combination.
 */
public final class OpenRouterTranscriptionModelGetRequest
        extends OpenRouterRequest<OpenRouterTranscriptionModelResponse> {

    private final String author;
    private final String slug;

    private OpenRouterTranscriptionModelGetRequest(Builder builder) {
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
        return "/audio/transcriptions/models/"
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
    public OpenRouterTranscriptionModelResponse createResponse(String responseBody) {
        return new OpenRouterTranscriptionModelResponse(
                OpenRouterAudioCatalogJson.parseResponseObject(responseBody), this);
    }

    /**
     * Builder for {@link OpenRouterTranscriptionModelGetRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterTranscriptionModelGetRequest> {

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
        public OpenRouterTranscriptionModelGetRequest build() {
            return new OpenRouterTranscriptionModelGetRequest(this);
        }

        @Override
        public OpenRouterTranscriptionModelResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterTranscriptionModelResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterTranscriptionModelResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
