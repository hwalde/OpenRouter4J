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
public final class MessagesMessageParamContentObjectListItemThinking extends JsonValue {

    private MessagesMessageParamContentObjectListItemThinking(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemThinking of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemThinking(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "thinking") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code signature}, {@code null} (a list or map: empty) when absent
     */
    public String signature() {
        return get("signature", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code thinking}, {@code null} (a list or map: empty) when absent
     */
    public String thinking() {
        return get("thinking", Json::string);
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
            json.put("type", "thinking");
        }

        /** Sets {@code signature}.  */
        public Builder signature(String value) {
            Json.put(json, "signature", value);
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(String value) {
            Json.put(json, "thinking", value);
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

        public MessagesMessageParamContentObjectListItemThinking build() {

            Json.require(json, "signature");

            Json.require(json, "thinking");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
