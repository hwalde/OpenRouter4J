package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /external-users}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateExternalUserResponse extends OpenRouterResponse<CreateExternalUserRequest> {

    CreateExternalUserResponse(JSONObject json, CreateExternalUserRequest request) {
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
