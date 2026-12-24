package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /external-users}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListExternalUsersResponse extends OpenRouterResponse<ListExternalUsersRequest> {

    ListExternalUsersResponse(JSONObject json, ListExternalUsersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListExternalUsersResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListExternalUsersResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ExternalUser> data() {
        return Json.getList(json, "data", Json.list(ExternalUser::of));
    }

    /**
     * Number of registrations matching the filters before pagination.
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
