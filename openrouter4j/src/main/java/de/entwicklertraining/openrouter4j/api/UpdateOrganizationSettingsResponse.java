package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /organization/settings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateOrganizationSettingsResponse extends OpenRouterResponse<UpdateOrganizationSettingsRequest> {

    UpdateOrganizationSettingsResponse(JSONObject json, UpdateOrganizationSettingsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public UpdateOrganizationSettingsResult body() {
        return UpdateOrganizationSettingsResult.of(json);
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
