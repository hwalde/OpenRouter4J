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
public final class OutputFileSearchCallItem extends JsonValue {

    private OutputFileSearchCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputFileSearchCallItem of(Object raw) {
        return raw == null ? null : new OutputFileSearchCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "file_search_call") && raw != null;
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
     *
     *
     * @return JSON field {@code queries}, {@code null} (a list or map: empty) when absent
     */
    public List<String> queries() {
        return getList("queries", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public WebSearchStatus status() {
        return get("status", WebSearchStatus::of);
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
            json.put("type", "file_search_call");
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code queries}.  */
        public Builder queries(List<String> value) {
            Json.put(json, "queries", value);
            return this;
        }

        /** Sets {@code queries}.  */
        public Builder queries(String... values) {
            Json.put(json, "queries", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code queries}.  */
        public Builder addQuery(String value) {
            Json.add(json, "queries", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(WebSearchStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", WebSearchStatus.of(value));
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

        public OutputFileSearchCallItem build() {

            Json.require(json, "id");

            Json.require(json, "queries");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
