package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One input item the upstream provider changed before inference, e.g. a replayed reasoning item removed because the conversation before it was edited.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ResponsesInputTransformation extends JsonValue {

    private ResponsesInputTransformation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponsesInputTransformation of(Object raw) {
        return raw == null ? null : new ResponsesInputTransformation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "id") && Json.has(raw, "reason") && Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public String action() {
        return get("action", Json::string);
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
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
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
        }

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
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

        public ResponsesInputTransformation build() {

            Json.require(json, "action");

            Json.require(json, "id");

            Json.require(json, "reason");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
