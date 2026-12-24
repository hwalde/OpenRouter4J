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
        return Json.has(raw, "content") && Json.has(raw, "id") && Json.has(raw, "role") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenAIResponseInputMessageItemContentItem> content() {
        return getList("content", Json.list(OpenAIResponseInputMessageItemContentItem::of));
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
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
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

        /** Adds one entry to {@code content}.  */
        public Builder addContent(OpenAIResponseInputMessageItemContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(InputText value) {
            Json.add(json, "content", OpenAIResponseInputMessageItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(InputImage value) {
            Json.add(json, "content", OpenAIResponseInputMessageItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(InputFile value) {
            Json.add(json, "content", OpenAIResponseInputMessageItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(InputAudio value) {
            Json.add(json, "content", OpenAIResponseInputMessageItemContentItem.of(value));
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

            return of(Json.copy(json));
        }
    }
}
