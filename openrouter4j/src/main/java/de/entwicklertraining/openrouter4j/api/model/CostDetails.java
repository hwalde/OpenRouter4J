package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Breakdown of upstream inference costs
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CostDetails extends JsonValue {

    private CostDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CostDetails of(Object raw) {
        return raw == null ? null : new CostDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "upstream_inference_completions_cost") && Json.has(raw, "upstream_inference_prompt_cost") && raw != null;
    }

    /**
     * Metered server-tool execution cost (for example, shell sandbox time) billed for this request, in USD. Matches the billed checkpoint and settlement amounts exactly. 0 when a metered server tool ran but settled at zero dollars; absent when no metered server tool ran.
     *
     * @return JSON field {@code server_tool_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double serverToolCost() {
        return get("server_tool_cost", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code upstream_inference_completions_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceCompletionsCost() {
        return get("upstream_inference_completions_cost", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code upstream_inference_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceCost() {
        return get("upstream_inference_cost", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code upstream_inference_prompt_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferencePromptCost() {
        return get("upstream_inference_prompt_cost", Json::number);
    }

    /**
     * Flat per-request fee charged by the endpoint for this request, in USD. Absent when the endpoint has no per-request fee.
     *
     * @return JSON field {@code upstream_inference_request_cost}, {@code null} (a list or map: empty) when absent
     */
    public Double upstreamInferenceRequestCost() {
        return get("upstream_inference_request_cost", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code server_tool_cost}. Metered server-tool execution cost (for example, shell sandbox time) billed for this request, in USD. Matches the billed checkpoint and settlement amounts exactly. 0 when a metered server tool ran but settled at zero dollars; absent when no metered server tool ran. */
        public Builder serverToolCost(Double value) {
            Json.put(json, "server_tool_cost", value);
            return this;
        }

        /** Sets {@code server_tool_cost}. Metered server-tool execution cost (for example, shell sandbox time) billed for this request, in USD. Matches the billed checkpoint and settlement amounts exactly. 0 when a metered server tool ran but settled at zero dollars; absent when no metered server tool ran. */
        public Builder serverToolCost(double value) {
            Json.put(json, "server_tool_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code server_tool_cost}. */
        public Builder serverToolCostNull() {
            json.put("server_tool_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_completions_cost}.  */
        public Builder upstreamInferenceCompletionsCost(Double value) {
            Json.put(json, "upstream_inference_completions_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_completions_cost}.  */
        public Builder upstreamInferenceCompletionsCost(double value) {
            Json.put(json, "upstream_inference_completions_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_cost}.  */
        public Builder upstreamInferenceCost(Double value) {
            Json.put(json, "upstream_inference_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_cost}.  */
        public Builder upstreamInferenceCost(double value) {
            Json.put(json, "upstream_inference_cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upstream_inference_cost}. */
        public Builder upstreamInferenceCostNull() {
            json.put("upstream_inference_cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upstream_inference_prompt_cost}.  */
        public Builder upstreamInferencePromptCost(Double value) {
            Json.put(json, "upstream_inference_prompt_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_prompt_cost}.  */
        public Builder upstreamInferencePromptCost(double value) {
            Json.put(json, "upstream_inference_prompt_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_request_cost}. Flat per-request fee charged by the endpoint for this request, in USD. Absent when the endpoint has no per-request fee. */
        public Builder upstreamInferenceRequestCost(Double value) {
            Json.put(json, "upstream_inference_request_cost", value);
            return this;
        }

        /** Sets {@code upstream_inference_request_cost}. Flat per-request fee charged by the endpoint for this request, in USD. Absent when the endpoint has no per-request fee. */
        public Builder upstreamInferenceRequestCost(double value) {
            Json.put(json, "upstream_inference_request_cost", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CostDetails build() {

            Json.require(json, "upstream_inference_completions_cost");

            Json.require(json, "upstream_inference_prompt_cost");

            return of(Json.copy(json));
        }
    }
}
