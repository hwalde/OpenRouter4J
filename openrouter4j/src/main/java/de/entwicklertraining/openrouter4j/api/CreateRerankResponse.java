package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /rerank}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankResponse extends OpenRouterResponse<CreateRerankRequest> {

    CreateRerankResponse(JSONObject json, CreateRerankRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreateRerankResult body() {
        return CreateRerankResult.of(json);
    }

    /**
     * Unique identifier for the rerank response (ORID format)
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     * The model used for reranking
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return Json.get(json, "model", Json::string);
    }

    /**
     * The provider that served the rerank request
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return Json.get(json, "provider", Json::string);
    }

    /**
     * List of rerank results sorted by relevance
     *
     * @return JSON field {@code results}, {@code null} (a list or map: empty) when absent
     */
    public List<CreateRerankResultResultsItem> results() {
        return Json.getList(json, "results", Json.list(CreateRerankResultResultsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public CreateRerankResultUsage usage() {
        return Json.get(json, "usage", CreateRerankResultUsage::of);
    }
}
