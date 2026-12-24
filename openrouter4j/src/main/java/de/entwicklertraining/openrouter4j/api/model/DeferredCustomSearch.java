package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Caller-executed search returning existing tool identities under result_key.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeferredCustomSearch extends JsonValue {

    private DeferredCustomSearch(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeferredCustomSearch of(Object raw) {
        return raw == null ? null : new DeferredCustomSearch(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "custom") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_results}, {@code null} (a list or map: empty) when absent
     */
    public Long maxResults() {
        return get("max_results", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code result_key}, {@code null} (a list or map: empty) when absent
     */
    public String resultKey() {
        return get("result_key", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolId() {
        return get("tool_id", Json::string);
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
            json.put("type", "custom");
        }

        /** Sets {@code max_results}.  */
        public Builder maxResults(Long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code max_results}.  */
        public Builder maxResults(long value) {
            Json.put(json, "max_results", value);
            return this;
        }

        /** Sets {@code result_key}.  */
        public Builder resultKey(String value) {
            Json.put(json, "result_key", value);
            return this;
        }

        /** Sets {@code tool_id}.  */
        public Builder toolId(String value) {
            Json.put(json, "tool_id", value);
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

        public DeferredCustomSearch build() {

            Json.require(json, "result_key");

            Json.require(json, "tool_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
