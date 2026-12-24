package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A context compaction marker with an optional encrypted summary
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContextCompactionItem extends JsonValue {

    private ContextCompactionItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContextCompactionItem of(Object raw) {
        return raw == null ? null : new ContextCompactionItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "context_compaction") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code encrypted_content}, {@code null} (a list or map: empty) when absent
     */
    public String encryptedContent() {
        return get("encrypted_content", Json::string);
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
            json.put("type", "context_compaction");
        }

        /** Sets {@code encrypted_content}.  */
        public Builder encryptedContent(String value) {
            Json.put(json, "encrypted_content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code encrypted_content}. */
        public Builder encryptedContentNull() {
            json.put("encrypted_content", JSONObject.NULL);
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

        public ContextCompactionItem build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
