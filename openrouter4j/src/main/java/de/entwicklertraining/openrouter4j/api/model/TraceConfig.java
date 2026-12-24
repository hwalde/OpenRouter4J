package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Metadata for observability and tracing. Known keys (trace_id, trace_name, span_name, generation_name, parent_span_id) have special handling. Additional keys are passed through as custom metadata to configured broadcast destinations.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TraceConfig extends JsonValue {

    private TraceConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TraceConfig of(Object raw) {
        return raw == null ? null : new TraceConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code generation_name}, {@code null} (a list or map: empty) when absent
     */
    public String generationName() {
        return get("generation_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code parent_span_id}, {@code null} (a list or map: empty) when absent
     */
    public String parentSpanId() {
        return get("parent_span_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code span_name}, {@code null} (a list or map: empty) when absent
     */
    public String spanName() {
        return get("span_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code trace_id}, {@code null} (a list or map: empty) when absent
     */
    public String traceId() {
        return get("trace_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code trace_name}, {@code null} (a list or map: empty) when absent
     */
    public String traceName() {
        return get("trace_name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code generation_name}.  */
        public Builder generationName(String value) {
            Json.put(json, "generation_name", value);
            return this;
        }

        /** Sets {@code parent_span_id}.  */
        public Builder parentSpanId(String value) {
            Json.put(json, "parent_span_id", value);
            return this;
        }

        /** Sets {@code span_name}.  */
        public Builder spanName(String value) {
            Json.put(json, "span_name", value);
            return this;
        }

        /** Sets {@code trace_id}.  */
        public Builder traceId(String value) {
            Json.put(json, "trace_id", value);
            return this;
        }

        /** Sets {@code trace_name}.  */
        public Builder traceName(String value) {
            Json.put(json, "trace_name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TraceConfig build() {

            return of(Json.copy(json));
        }
    }
}
