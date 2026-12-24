package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Emitted when the fusion analyst starts producing the structured analysis.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FusionCallAnalysisInProgressEvent extends JsonValue {

    private FusionCallAnalysisInProgressEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionCallAnalysisInProgressEvent of(Object raw) {
        return raw == null ? null : new FusionCallAnalysisInProgressEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.fusion_call.analysis.in_progress") && raw != null;
    }

    /**
     * Slug of the model producing the structured analysis.
     *
     * @return JSON field {@code analyst_model}, {@code null} (a list or map: empty) when absent
     */
    public String analystModel() {
        return get("analyst_model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code item_id}, {@code null} (a list or map: empty) when absent
     */
    public String itemId() {
        return get("item_id", Json::string);
    }

    /**
     * Deprecated alias of `analyst_model`, kept so existing consumers keep working. Always carries the same value. Use `analyst_model`.
     *
     * @return JSON field {@code judge_model}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String judgeModel() {
        return get("judge_model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output_index}, {@code null} (a list or map: empty) when absent
     */
    public Long outputIndex() {
        return get("output_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code sequence_number}, {@code null} (a list or map: empty) when absent
     */
    public Long sequenceNumber() {
        return get("sequence_number", Json::integer);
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
            json.put("type", "response.fusion_call.analysis.in_progress");
        }

        /** Sets {@code analyst_model}. Slug of the model producing the structured analysis. */
        public Builder analystModel(String value) {
            Json.put(json, "analyst_model", value);
            return this;
        }

        /** Sets {@code item_id}.  */
        public Builder itemId(String value) {
            Json.put(json, "item_id", value);
            return this;
        }

        /** Sets {@code judge_model}. Deprecated alias of `analyst_model`, kept so existing consumers keep working. Always carries the same value. Use `analyst_model`. */
        @Deprecated
        public Builder judgeModel(String value) {
            Json.put(json, "judge_model", value);
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(Long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(Long value) {
            Json.put(json, "sequence_number", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(long value) {
            Json.put(json, "sequence_number", value);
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

        public FusionCallAnalysisInProgressEvent build() {

            Json.require(json, "analyst_model");

            Json.require(json, "item_id");

            Json.require(json, "judge_model");

            Json.require(json, "output_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
