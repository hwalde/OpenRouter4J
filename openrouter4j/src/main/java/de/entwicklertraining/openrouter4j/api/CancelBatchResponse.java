package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /batches/{id}/cancel}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CancelBatchResponse extends OpenRouterResponse<CancelBatchRequest> {

    CancelBatchResponse(JSONObject json, CancelBatchRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BatchObject body() {
        return BatchObject.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code completion_window}, or {@code null} when absent
     */
    public String completionWindow() {
        return Json.get(json, "completion_window", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, or {@code null} when absent
     */
    public Long createdAt() {
        return Json.get(json, "created_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code endpoint}, or {@code null} when absent
     */
    public String endpoint() {
        return Json.get(json, "endpoint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code error}, or {@code null} when absent
     */
    public BatchObjectError error() {
        return Json.get(json, "error", BatchObjectError::of);
    }

    /**
     * Unix timestamp after which the assigned provider no longer completes unfinished requests. Derived from the provider's documented batch window, so it can exceed `created_at` plus `completion_window` (Google Vertex can take up to 96 hours). `null` when the provider documents no hard expiry.
     *
     * @return JSON field {@code expires_at}, or {@code null} when absent
     */
    public Long expiresAt() {
        return Json.get(json, "expires_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code finalized_at}, or {@code null} when absent
     */
    public Long finalizedAt() {
        return Json.get(json, "finalized_at", Json::integer);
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
     * @return JSON field {@code object}, or {@code null} when absent
     */
    public String object() {
        return Json.get(json, "object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output}, or {@code null} when absent
     */
    public BatchOutputReference output() {
        return Json.get(json, "output", BatchOutputReference::of);
    }

    /**
     * Provider OpenRouter assigned to run the batch, using the same name as the `provider` field of sync responses.
     *
     * @return JSON field {@code provider}, or {@code null} when absent
     */
    public String provider() {
        return Json.get(json, "provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code request_counts}, or {@code null} when absent
     */
    public BatchObjectRequestCounts requestCounts() {
        return Json.get(json, "request_counts", BatchObjectRequestCounts::of);
    }

    /**
     *
     *
     * @return JSON field {@code results}, or {@code null} when absent
     */
    public List<BatchResult> results() {
        return Json.get(json, "results", Json.list(BatchResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code status}, or {@code null} when absent
     */
    public String status() {
        return Json.get(json, "status", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, or {@code null} when absent
     */
    public BatchObjectUsage usage() {
        return Json.get(json, "usage", BatchObjectUsage::of);
    }
}
