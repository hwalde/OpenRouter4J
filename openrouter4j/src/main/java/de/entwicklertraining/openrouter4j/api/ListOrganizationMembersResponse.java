package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /organization/members}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListOrganizationMembersResponse extends OpenRouterResponse<ListOrganizationMembersRequest> {

    ListOrganizationMembersResponse(JSONObject json, ListOrganizationMembersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListOrganizationMembersResult body() {
        return ListOrganizationMembersResult.of(json);
    }

    /**
     * List of organization members
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ListOrganizationMembersResultDataItem> data() {
        return Json.getList(json, "data", Json.list(ListOrganizationMembersResultDataItem::of));
    }

    /**
     * Total number of members in the organization
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
