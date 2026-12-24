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
public final class OpenAIResponseInputMessageItem extends JsonValue {

    private OpenAIResponseInputMessageItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponseInputMessageItem of(Object raw) {
        return raw == null ? null : new OpenAIResponseInputMessageItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<OpenAIResponseInputMessageItemContentItem> content() {
        return get("content", Json.list(OpenAIResponseInputMessageItemContentItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, or {@code null} when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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

        /** Sets {@code content}.  */
        public Builder content(List<OpenAIResponseInputMessageItemContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(OpenAIResponseInputMessageItemContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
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

        public OpenAIResponseInputMessageItem build() {

            Json.require(json, "content");

            Json.require(json, "id");

            Json.require(json, "role");

            return of(json);
        }
    }
}
