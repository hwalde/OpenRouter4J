package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A detected entity, returned when the provider runs entity detection
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTEntity extends JsonValue {

    private STTEntity(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTEntity of(Object raw) {
        return raw == null ? null : new STTEntity(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end_char") && Json.has(raw, "start_char") && Json.has(raw, "text") && Json.has(raw, "type") && raw != null;
    }

    /**
     * Zero-based exclusive character offset of the entity end within the response-level text (not seconds)
     *
     * @return JSON field {@code end_char}, {@code null} (a list or map: empty) when absent
     */
    public Long endChar() {
        return get("end_char", Json::integer);
    }

    /**
     * Zero-based character offset of the entity start within the response-level text (not seconds)
     *
     * @return JSON field {@code start_char}, {@code null} (a list or map: empty) when absent
     */
    public Long startChar() {
        return get("start_char", Json::integer);
    }

    /**
     * Entity text as it appears in the transcript
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     * Provider entity type label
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

        /** Sets {@code end_char}. Zero-based exclusive character offset of the entity end within the response-level text (not seconds) */
        public Builder endChar(Long value) {
            Json.put(json, "end_char", value);
            return this;
        }

        /** Sets {@code end_char}. Zero-based exclusive character offset of the entity end within the response-level text (not seconds) */
        public Builder endChar(long value) {
            Json.put(json, "end_char", value);
            return this;
        }

        /** Sets {@code start_char}. Zero-based character offset of the entity start within the response-level text (not seconds) */
        public Builder startChar(Long value) {
            Json.put(json, "start_char", value);
            return this;
        }

        /** Sets {@code start_char}. Zero-based character offset of the entity start within the response-level text (not seconds) */
        public Builder startChar(long value) {
            Json.put(json, "start_char", value);
            return this;
        }

        /** Sets {@code text}. Entity text as it appears in the transcript */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code type}. Provider entity type label */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTEntity build() {

            Json.require(json, "end_char");

            Json.require(json, "start_char");

            Json.require(json, "text");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
