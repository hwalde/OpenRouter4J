package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /auth/keys/code}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAuthKeysCodeResponse extends OpenRouterResponse<CreateAuthKeysCodeRequest> {

    CreateAuthKeysCodeResponse(JSONObject json, CreateAuthKeysCodeRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreateAuthKeysCodeResult body() {
        return CreateAuthKeysCodeResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public CreateAuthKeysCodeResultData data() {
        return Json.get(json, "data", CreateAuthKeysCodeResultData::of);
    }
}
