package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /embeddings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateEmbeddingsResponse extends OpenRouterResponse<CreateEmbeddingsRequest> {

    CreateEmbeddingsResponse(JSONObject json, CreateEmbeddingsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreateEmbeddingsResult body() {
        return CreateEmbeddingsResult.of(json);
    }

    /**
     * List of embedding objects
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<CreateEmbeddingsResultDataItem> data() {
        return Json.get(json, "data", Json.list(CreateEmbeddingsResultDataItem::of));
    }

    /**
     * Unique identifier for the embeddings response
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     * The model used for embeddings
     *
     * @return JSON field {@code model}, or {@code null} when absent
     */
    public String model() {
        return Json.get(json, "model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, or {@code null} when absent
     */
    public String object() {
        return Json.get(json, "object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, or {@code null} when absent
     */
    public CreateEmbeddingsResultUsage usage() {
        return Json.get(json, "usage", CreateEmbeddingsResultUsage::of);
    }
}
