package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /byok}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateBYOKKeyResponse extends OpenRouterResponse<CreateBYOKKeyRequest> {

    CreateBYOKKeyResponse(JSONObject json, CreateBYOKKeyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateBYOKKeyResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateBYOKKeyResponse.of(json);
    }

    /**
     * The created BYOK credential.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public BYOKKey data() {
        return Json.get(json, "data", BYOKKey::of);
    }
}
