package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/speech/models/{author}/{slug}}: a single
 * text-to-speech model returned directly at the JSON root (schema
 * {@code SpeechModelResponse}).
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}/empty
 * convention. Use {@link #getJson()} to inspect the raw response.
 */
public final class OpenRouterSpeechModelResponse
        extends OpenRouterResponse<OpenRouterSpeechModelGetRequest> {

    OpenRouterSpeechModelResponse(JSONObject json, OpenRouterSpeechModelGetRequest request) {
        super(json, request);
    }

    /**
     * @return the TTS model as a typed {@link OpenRouterSpeechModel} view, or
     *         {@code null} when the response body is empty
     */
    public OpenRouterSpeechModel model() {
        if (json == null || json.isEmpty()) {
            return null;
        }
        return new OpenRouterSpeechModel(json);
    }
}
