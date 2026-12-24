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
public final class ChatFileAnnotationFile extends JsonValue {

    private ChatFileAnnotationFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFileAnnotationFile of(Object raw) {
        return raw == null ? null : new ChatFileAnnotationFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "content") && Json.has(raw, "hash") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatFileAnnotationFileContentItem> content() {
        return getList("content", Json.list(ChatFileAnnotationFileContentItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code hash}, {@code null} (a list or map: empty) when absent
     */
    public String hash() {
        return get("hash", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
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
        public Builder content(List<ChatFileAnnotationFileContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ChatFileAnnotationFileContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ChatFileAnnotationFileContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ChatFileAnnotationFileContentItemText value) {
            Json.add(json, "content", ChatFileAnnotationFileContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ChatFileAnnotationFileContentItemImageUrl value) {
            Json.add(json, "content", ChatFileAnnotationFileContentItem.of(value));
            return this;
        }

        /** Sets {@code hash}.  */
        public Builder hash(String value) {
            Json.put(json, "hash", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatFileAnnotationFile build() {

            Json.require(json, "content");

            Json.require(json, "hash");

            return of(Json.copy(json));
        }
    }
}
