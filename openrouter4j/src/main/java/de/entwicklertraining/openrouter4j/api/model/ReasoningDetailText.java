package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reasoning detail text schema
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningDetailText extends JsonValue {

    private ReasoningDetailText(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningDetailText of(Object raw) {
        return raw == null ? null : new ReasoningDetailText(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "reasoning.text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String format() {
        return get("format", Json::string);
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
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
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
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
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
            json.put("type", "reasoning.text");
        }

        /** Sets {@code format}.  */
        @Deprecated
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code format}. */
        public Builder formatNull() {
            json.put("format", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code signature}.  */
        public Builder signature(String value) {
            Json.put(json, "signature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code signature}. */
        public Builder signatureNull() {
            json.put("signature", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code text}. */
        public Builder textNull() {
            json.put("text", JSONObject.NULL);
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

        public ReasoningDetailText build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
