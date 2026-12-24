package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A compaction output item carrying the encrypted summary of the compacted conversation. Emitted in reply to a `compaction_trigger` input item.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputCompactionItem extends JsonValue {

    private OutputCompactionItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputCompactionItem of(Object raw) {
        return raw == null ? null : new OutputCompactionItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "compaction") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_by}, {@code null} (a list or map: empty) when absent
     */
    public String createdBy() {
        return get("created_by", Json::string);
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
            json.put("type", "compaction");
        }

        /** Sets {@code created_by}.  */
        public Builder createdBy(String value) {
            Json.put(json, "created_by", value);
            return this;
        }

        /** Sets {@code encrypted_content}.  */
        public Builder encryptedContent(String value) {
            Json.put(json, "encrypted_content", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public OutputCompactionItem build() {

            Json.require(json, "encrypted_content");

            Json.require(json, "id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
