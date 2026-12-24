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
public final class MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError extends JsonValue {

    private MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_tool_result_error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error_code}, {@code null} (a list or map: empty) when absent
     */
    public String errorCode() {
        return get("error_code", Json::string);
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
            json.put("type", "web_search_tool_result_error");
        }

        /** Sets {@code error_code}.  */
        public Builder errorCode(String value) {
            Json.put(json, "error_code", value);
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

        public MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError build() {

            Json.require(json, "error_code");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
