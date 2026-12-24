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
public final class OutputItemWebSearchCallActionFindInPage extends JsonValue {

    private OutputItemWebSearchCallActionFindInPage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemWebSearchCallActionFindInPage of(Object raw) {
        return raw == null ? null : new OutputItemWebSearchCallActionFindInPage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "find_in_page") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code pattern}, {@code null} (a list or map: empty) when absent
     */
    public String pattern() {
        return get("pattern", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "find_in_page");
        }

        /** Sets {@code pattern}.  */
        public Builder pattern(String value) {
            Json.put(json, "pattern", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code url}.  */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputItemWebSearchCallActionFindInPage build() {

            Json.require(json, "pattern");

            Json.require(json, "type");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
