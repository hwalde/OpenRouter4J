package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /decisions}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateDecisionsResponse extends OpenRouterResponse<CreateDecisionsRequest> {

    CreateDecisionsResponse(JSONObject json, CreateDecisionsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DecisionsV1Response body() {
        return DecisionsV1Response.of(json);
    }

    /**
     * Sources for the request as a whole, when the provider returns them. Not attributed to individual answers.
     *
     * @return JSON field {@code annotations}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsUrlCitationAnnotation> annotations() {
        return Json.getList(json, "annotations", Json.list(DecisionsUrlCitationAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code answers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsV1ResponseAnswersValue> answers() {
        return Json.getMap(json, "answers", Json.map(DecisionsV1ResponseAnswersValue::of));
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return Json.get(json, "model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return Json.get(json, "provider", Json::string);
    }

    /**
     * The text that spans index into, when requested through provider options.
     *
     * @return JSON field {@code state_text}, {@code null} (a list or map: empty) when absent
     */
    public String stateText() {
        return Json.get(json, "state_text", Json::string);
    }

    /**
     * True when the provider read only a prefix of the state.
     *
     * @return JSON field {@code truncated}, {@code null} (a list or map: empty) when absent
     */
    public Boolean truncated() {
        return Json.get(json, "truncated", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1ResponseUsage usage() {
        return Json.get(json, "usage", DecisionsV1ResponseUsage::of);
    }
}
