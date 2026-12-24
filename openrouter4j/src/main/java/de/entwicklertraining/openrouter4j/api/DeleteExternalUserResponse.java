package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /external-users/{user}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteExternalUserResponse extends OpenRouterResponse<DeleteExternalUserRequest> {

    DeleteExternalUserResponse(JSONObject json, DeleteExternalUserRequest request) {
        super(json, request);
    }
}
