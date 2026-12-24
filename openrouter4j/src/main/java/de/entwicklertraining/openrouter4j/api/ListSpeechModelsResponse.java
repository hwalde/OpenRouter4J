package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/speech/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListSpeechModelsResponse extends OpenRouterResponse<ListSpeechModelsRequest> {

    ListSpeechModelsResponse(JSONObject json, ListSpeechModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public SpeechModelsListResponse body() {
        return SpeechModelsListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<SpeechModelResponse> data() {
        return Json.getList(json, "data", Json.list(SpeechModelResponse::of));
    }
}
