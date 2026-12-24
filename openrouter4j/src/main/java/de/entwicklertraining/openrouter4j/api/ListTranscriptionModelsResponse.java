package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/transcriptions/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListTranscriptionModelsResponse extends OpenRouterResponse<ListTranscriptionModelsRequest> {

    ListTranscriptionModelsResponse(JSONObject json, ListTranscriptionModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public TranscriptionModelsListResponse body() {
        return TranscriptionModelsListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<TranscriptionModel> data() {
        return Json.getList(json, "data", Json.list(TranscriptionModel::of));
    }
}
