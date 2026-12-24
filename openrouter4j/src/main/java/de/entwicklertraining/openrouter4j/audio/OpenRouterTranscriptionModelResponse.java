package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/transcriptions/models/{author}/{slug}}: a
 * single speech-to-text model returned directly at the JSON root (schema
 * {@code TranscriptionModel}).
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}/empty
 * convention. Use {@link #getJson()} to inspect the raw response.
 */
public final class OpenRouterTranscriptionModelResponse
        extends OpenRouterResponse<OpenRouterTranscriptionModelGetRequest> {

    OpenRouterTranscriptionModelResponse(
            JSONObject json, OpenRouterTranscriptionModelGetRequest request) {
        super(json, request);
    }

    /**
     * @return the STT model as a typed {@link OpenRouterTranscriptionModel}
     *         view, or {@code null} when the response body is empty
     */
    public OpenRouterTranscriptionModel model() {
        if (json == null || json.isEmpty()) {
            return null;
        }
        return new OpenRouterTranscriptionModel(json);
    }
}
