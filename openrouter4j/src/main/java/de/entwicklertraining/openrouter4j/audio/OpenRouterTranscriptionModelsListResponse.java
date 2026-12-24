package de.entwicklertraining.openrouter4j.audio;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of {@code GET /audio/transcriptions/models}: the list of
 * speech-to-text models in the catalog (schema
 * {@code TranscriptionModelsListResponse}).
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}/empty
 * convention. Use {@link #getJson()} to inspect the raw response.
 */
public final class OpenRouterTranscriptionModelsListResponse
        extends OpenRouterResponse<OpenRouterTranscriptionModelsListRequest> {

    OpenRouterTranscriptionModelsListResponse(
            JSONObject json, OpenRouterTranscriptionModelsListRequest request) {
        super(json, request);
    }

    /**
     * @return every STT model in {@code data[]}, empty when {@code data} is
     *         absent or not an array (non-object entries are skipped)
     */
    public List<OpenRouterTranscriptionModel> models() {
        List<OpenRouterTranscriptionModel> result = new ArrayList<>();
        try {
            JSONArray data = json.optJSONArray("data");
            if (data != null) {
                for (int i = 0; i < data.length(); i++) {
                    JSONObject entry = data.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterTranscriptionModel(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow: return whatever was collected before the failure
        }
        return result;
    }
}
