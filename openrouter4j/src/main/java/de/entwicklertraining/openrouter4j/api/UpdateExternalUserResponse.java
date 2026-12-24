package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /external-users/{user}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateExternalUserResponse extends OpenRouterResponse<UpdateExternalUserRequest> {

    UpdateExternalUserResponse(JSONObject json, UpdateExternalUserRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ExternalUserResponse body() {
        return ExternalUserResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ExternalUser data() {
        return Json.get(json, "data", ExternalUser::of);
    }
}
