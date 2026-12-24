package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * File content part for document processing
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatContentFile extends JsonValue {

    private ChatContentFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentFile of(Object raw) {
        return raw == null ? null : new ChatContentFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code file}, {@code null} (a list or map: empty) when absent
     */
    public ChatContentFileFile file() {
        return get("file", ChatContentFileFile::of);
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
        public Builder file(ChatContentFileFile value) {
            Json.put(json, "file", value);
            return this;
        }

        /** Sets {@code file}.  */
        public Builder file(UnaryOperator<ChatContentFileFile.Builder> spec) {
            Json.put(json, "file", spec.apply(ChatContentFileFile.builder()).build());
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

        public ChatContentFile build() {

            Json.require(json, "file");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
