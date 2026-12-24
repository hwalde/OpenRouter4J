package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /keys}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateKeysResponse extends OpenRouterResponse<CreateKeysRequest> {

    CreateKeysResponse(JSONObject json, CreateKeysRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreateKeysResult body() {
        return CreateKeysResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CreateKeysResultData data() {
        return Json.get(json, "data", CreateKeysResultData::of);
    }

    /**
     * The actual API key string (only shown once)
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return Json.get(json, "key", Json::string);
    }
}
