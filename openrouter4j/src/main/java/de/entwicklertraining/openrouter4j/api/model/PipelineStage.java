package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PipelineStage extends JsonValue {

    private PipelineStage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PipelineStage of(Object raw) {
        return raw == null ? null : new PipelineStage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cost_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double costUsd() {
        return get("cost_usd", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> data() {
        return getMap("data", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code guardrail_id}, {@code null} (a list or map: empty) when absent
     */
    public String guardrailId() {
        return get("guardrail_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code guardrail_scope}, {@code null} (a list or map: empty) when absent
     */
    public String guardrailScope() {
        return get("guardrail_scope", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public String summary() {
        return get("summary", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public PipelineStageType type() {
        return get("type", PipelineStageType::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cost_usd}.  */
        public Builder costUsd(Double value) {
            Json.put(json, "cost_usd", value);
            return this;
        }

        /** Sets {@code cost_usd}.  */
        public Builder costUsd(double value) {
            Json.put(json, "cost_usd", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cost_usd}. */
        public Builder costUsdNull() {
            json.put("cost_usd", JSONObject.NULL);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(Map<String, Object> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(org.json.JSONObject value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(String key, Object value) {
            Json.entry(json, "data", key, value);
            return this;
        }

        /** Sets {@code guardrail_id}.  */
        public Builder guardrailId(String value) {
            Json.put(json, "guardrail_id", value);
            return this;
        }

        /** Sets {@code guardrail_scope}.  */
        public Builder guardrailScope(String value) {
            Json.put(json, "guardrail_scope", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(String value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(PipelineStageType value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", PipelineStageType.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PipelineStage build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
