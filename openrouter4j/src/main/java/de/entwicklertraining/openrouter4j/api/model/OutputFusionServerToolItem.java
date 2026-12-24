package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:fusion server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputFusionServerToolItem extends JsonValue {

    private OutputFusionServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputFusionServerToolItem of(Object raw) {
        return raw == null ? null : new OutputFusionServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:fusion") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code analysis}, {@code null} (a list or map: empty) when absent
     */
    public FusionAnalysisResult analysis() {
        return get("analysis", FusionAnalysisResult::of);
    }

    /**
     * Error message when the fusion run did not produce an analysis result.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Models that were requested as part of the analysis panel but did not produce a response. Present when at least one requested analysis model failed. On a completed item the fusion result is still usable but was produced from a degraded panel; on a failed item it lists the panels that failed before the run stopped, so the caller can see which models were attempted even though no analysis was produced.
     *
     * @return JSON field {@code failed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputFusionServerToolItemFailedModelsItem> failedModels() {
        return getList("failed_models", Json.list(OutputFusionServerToolItemFailedModelsItem::of));
    }

    /**
     * Typed failure reason when the fusion run failed. Possible values include: all_panels_failed, insufficient_credits, rate_limited, invalid_model, judge_not_valid_json, judge_schema_mismatch, judge_upstream_error, judge_empty_completion. The four analysis-stage codes keep their pre-rename `judge_` spelling so existing consumers keep matching. The consumer-cancellation code is `cancelled`.
     *
     * @return JSON field {@code failure_reason}, {@code null} (a list or map: empty) when absent
     */
    public String failureReason() {
        return get("failure_reason", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Analysis models that produced a response in this fusion run, with each model's full panel content.
     *
     * @return JSON field {@code responses}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputFusionServerToolItemResponsesItem> responses() {
        return getList("responses", Json.list(OutputFusionServerToolItemResponsesItem::of));
    }

    /**
     * Web pages the analysis panels and analyst retrieved via web search during this fusion run, deduplicated by URL across the whole run. Present when at least one model cited a source.
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionSource> sources() {
        return getList("sources", Json.list(FusionSource::of));
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "openrouter:fusion");
        }

        /** Sets {@code analysis}.  */
        public Builder analysis(FusionAnalysisResult value) {
            Json.put(json, "analysis", value);
            return this;
        }

        /** Sets {@code analysis}.  */
        public Builder analysis(UnaryOperator<FusionAnalysisResult.Builder> spec) {
            Json.put(json, "analysis", spec.apply(FusionAnalysisResult.builder()).build());
            return this;
        }

        /** Sets {@code error}. Error message when the fusion run did not produce an analysis result. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code failed_models}. Models that were requested as part of the analysis panel but did not produce a response. Present when at least one requested analysis model failed. On a completed item the fusion result is still usable but was produced from a degraded panel; on a failed item it lists the panels that failed before the run stopped, so the caller can see which models were attempted even though no analysis was produced. */
        public Builder failedModels(List<OutputFusionServerToolItemFailedModelsItem> value) {
            Json.put(json, "failed_models", value);
            return this;
        }

        /** Sets {@code failed_models}. Models that were requested as part of the analysis panel but did not produce a response. Present when at least one requested analysis model failed. On a completed item the fusion result is still usable but was produced from a degraded panel; on a failed item it lists the panels that failed before the run stopped, so the caller can see which models were attempted even though no analysis was produced. */
        public Builder failedModels(OutputFusionServerToolItemFailedModelsItem... values) {
            Json.put(json, "failed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code failed_models}. Models that were requested as part of the analysis panel but did not produce a response. Present when at least one requested analysis model failed. On a completed item the fusion result is still usable but was produced from a degraded panel; on a failed item it lists the panels that failed before the run stopped, so the caller can see which models were attempted even though no analysis was produced. */
        public Builder addFailedModel(OutputFusionServerToolItemFailedModelsItem value) {
            Json.add(json, "failed_models", value);
            return this;
        }

        /** Adds one entry to {@code failed_models}. Models that were requested as part of the analysis panel but did not produce a response. Present when at least one requested analysis model failed. On a completed item the fusion result is still usable but was produced from a degraded panel; on a failed item it lists the panels that failed before the run stopped, so the caller can see which models were attempted even though no analysis was produced. */
        public Builder addFailedModel(UnaryOperator<OutputFusionServerToolItemFailedModelsItem.Builder> spec) {
            Json.add(json, "failed_models", spec.apply(OutputFusionServerToolItemFailedModelsItem.builder()).build());
            return this;
        }

        /** Sets {@code failure_reason}. Typed failure reason when the fusion run failed. Possible values include: all_panels_failed, insufficient_credits, rate_limited, invalid_model, judge_not_valid_json, judge_schema_mismatch, judge_upstream_error, judge_empty_completion. The four analysis-stage codes keep their pre-rename `judge_` spelling so existing consumers keep matching. The consumer-cancellation code is `cancelled`. */
        public Builder failureReason(String value) {
            Json.put(json, "failure_reason", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code responses}. Analysis models that produced a response in this fusion run, with each model's full panel content. */
        public Builder responses(List<OutputFusionServerToolItemResponsesItem> value) {
            Json.put(json, "responses", value);
            return this;
        }

        /** Sets {@code responses}. Analysis models that produced a response in this fusion run, with each model's full panel content. */
        public Builder responses(OutputFusionServerToolItemResponsesItem... values) {
            Json.put(json, "responses", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code responses}. Analysis models that produced a response in this fusion run, with each model's full panel content. */
        public Builder addResponse(OutputFusionServerToolItemResponsesItem value) {
            Json.add(json, "responses", value);
            return this;
        }

        /** Adds one entry to {@code responses}. Analysis models that produced a response in this fusion run, with each model's full panel content. */
        public Builder addResponse(UnaryOperator<OutputFusionServerToolItemResponsesItem.Builder> spec) {
            Json.add(json, "responses", spec.apply(OutputFusionServerToolItemResponsesItem.builder()).build());
            return this;
        }

        /** Sets {@code sources}. Web pages the analysis panels and analyst retrieved via web search during this fusion run, deduplicated by URL across the whole run. Present when at least one model cited a source. */
        public Builder sources(List<FusionSource> value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}. Web pages the analysis panels and analyst retrieved via web search during this fusion run, deduplicated by URL across the whole run. Present when at least one model cited a source. */
        public Builder sources(FusionSource... values) {
            Json.put(json, "sources", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code sources}. Web pages the analysis panels and analyst retrieved via web search during this fusion run, deduplicated by URL across the whole run. Present when at least one model cited a source. */
        public Builder addSource(FusionSource value) {
            Json.add(json, "sources", value);
            return this;
        }

        /** Adds one entry to {@code sources}. Web pages the analysis panels and analyst retrieved via web search during this fusion run, deduplicated by URL across the whole run. Present when at least one model cited a source. */
        public Builder addSource(UnaryOperator<FusionSource.Builder> spec) {
            Json.add(json, "sources", spec.apply(FusionSource.builder()).build());
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputFusionServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
