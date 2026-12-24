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
public final class OutputItemWebSearchCall extends JsonValue {

    private OutputItemWebSearchCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemWebSearchCall of(Object raw) {
        return raw == null ? null : new OutputItemWebSearchCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public OutputItemWebSearchCallAction action() {
        return get("action", OutputItemWebSearchCallAction::of);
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
            json.put("type", "web_search_call");
        }

        /** Sets {@code action}.  */
        public Builder action(OutputItemWebSearchCallAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(OutputItemWebSearchCallActionSearch value) {
            Json.put(json, "action", OutputItemWebSearchCallAction.of(value));
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(OutputItemWebSearchCallActionOpenPage value) {
            Json.put(json, "action", OutputItemWebSearchCallAction.of(value));
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(OutputItemWebSearchCallActionFindInPage value) {
            Json.put(json, "action", OutputItemWebSearchCallAction.of(value));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public OutputItemWebSearchCall build() {

            Json.require(json, "id");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
