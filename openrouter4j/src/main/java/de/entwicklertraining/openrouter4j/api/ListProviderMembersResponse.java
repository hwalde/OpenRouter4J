package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /providers/{provider_slug}/members}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListProviderMembersResponse extends OpenRouterResponse<ListProviderMembersRequest> {

    ListProviderMembersResponse(JSONObject json, ListProviderMembersRequest request) {
        super(json, request);
    }
}
