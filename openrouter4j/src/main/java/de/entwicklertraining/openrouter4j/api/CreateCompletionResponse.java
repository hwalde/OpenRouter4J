package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /completions}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateCompletionResponse extends OpenRouterResponse<CreateCompletionRequest> {

    CreateCompletionResponse(JSONObject json, CreateCompletionRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CompletionResponse body() {
        return CompletionResponse.of(json);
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
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return Json.get(json, "object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return Json.get(json, "created", Json::integer);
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
     *
     *
     * @return JSON field {@code system_fingerprint}, {@code null} (a list or map: empty) when absent
     */
    public String systemFingerprint() {
        return Json.get(json, "system_fingerprint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code choices}, {@code null} (a list or map: empty) when absent
     */
    public List<CompletionChoice> choices() {
        return Json.getList(json, "choices", Json.list(CompletionChoice::of));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ChatUsage usage() {
        return Json.get(json, "usage", ChatUsage::of);
    }
}
