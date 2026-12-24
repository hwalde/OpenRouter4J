package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /api/alpha/decisions}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateApiAlphaDecisionsResponse extends OpenRouterResponse<CreateApiAlphaDecisionsRequest> {

    CreateApiAlphaDecisionsResponse(JSONObject json, CreateApiAlphaDecisionsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DecisionsResponse body() {
        return DecisionsResponse.of(json);
    }

    /**
     * Sources for the request as a whole, when the provider returns them. Not attributed to individual answers.
     *
     * @return JSON field {@code annotations}, or {@code null} when absent
     */
    public List<DecisionsUrlCitationAnnotation> annotations() {
        return Json.get(json, "annotations", Json.list(DecisionsUrlCitationAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code answers}, or {@code null} when absent
     */
    public Map<String, DecisionsResponseAnswersValue> answers() {
        return Json.get(json, "answers", Json.map(DecisionsResponseAnswersValue::of));
    }

    /**
     *
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, or {@code null} when absent
     */
    public String model() {
        return Json.get(json, "model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, or {@code null} when absent
     */
    public String provider() {
        return Json.get(json, "provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, or {@code null} when absent
     */
    public DecisionsResponseUsage usage() {
        return Json.get(json, "usage", DecisionsResponseUsage::of);
    }
}
