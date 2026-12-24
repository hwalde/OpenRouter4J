package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /organization/settings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetOrganizationSettingsResponse extends OpenRouterResponse<GetOrganizationSettingsRequest> {

    GetOrganizationSettingsResponse(JSONObject json, GetOrganizationSettingsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GetOrganizationSettingsResult body() {
        return GetOrganizationSettingsResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public OrganizationSettings data() {
        return Json.get(json, "data", OrganizationSettings::of);
    }
}
