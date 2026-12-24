package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * File annotation with the parsed file content
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatFileAnnotation extends JsonValue {

    private ChatFileAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFileAnnotation of(Object raw) {
        return raw == null ? null : new ChatFileAnnotation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code file}, {@code null} (a list or map: empty) when absent
     */
    public ChatFileAnnotationFile file() {
        return get("file", ChatFileAnnotationFile::of);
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
            json.put("type", "file");
        }

        /** Sets {@code file}.  */
        public Builder file(ChatFileAnnotationFile value) {
            Json.put(json, "file", value);
            return this;
        }

        /** Sets {@code file}.  */
        public Builder file(UnaryOperator<ChatFileAnnotationFile.Builder> spec) {
            Json.put(json, "file", spec.apply(ChatFileAnnotationFile.builder()).build());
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

        public ChatFileAnnotation build() {

            Json.require(json, "file");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
