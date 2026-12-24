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
public final class KeyAssignment extends JsonValue {

    private KeyAssignment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static KeyAssignment of(Object raw) {
        return raw == null ? null : new KeyAssignment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "assigned_by") && Json.has(raw, "created_at") && Json.has(raw, "guardrail_id") && Json.has(raw, "id") && Json.has(raw, "key_hash") && Json.has(raw, "key_label") && Json.has(raw, "key_name") && raw != null;
    }

    /**
     * User ID of who made the assignment
     *
     * @return JSON field {@code assigned_by}, {@code null} (a list or map: empty) when absent
     */
    public String assignedBy() {
        return get("assigned_by", Json::string);
    }

    /**
     * ISO 8601 timestamp of when the assignment was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * ID of the guardrail
     *
     * @return JSON field {@code guardrail_id}, {@code null} (a list or map: empty) when absent
     */
    public String guardrailId() {
        return get("guardrail_id", Json::string);
    }

    /**
     * Unique identifier for the assignment
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Hash of the assigned API key
     *
     * @return JSON field {@code key_hash}, {@code null} (a list or map: empty) when absent
     */
    public String keyHash() {
        return get("key_hash", Json::string);
    }

    /**
     * Label of the API key
     *
     * @return JSON field {@code key_label}, {@code null} (a list or map: empty) when absent
     */
    public String keyLabel() {
        return get("key_label", Json::string);
    }

    /**
     * Name of the API key
     *
     * @return JSON field {@code key_name}, {@code null} (a list or map: empty) when absent
     */
    public String keyName() {
        return get("key_name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code assigned_by}. User ID of who made the assignment */
        public Builder assignedBy(String value) {
            Json.put(json, "assigned_by", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code assigned_by}. */
        public Builder assignedByNull() {
            json.put("assigned_by", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the assignment was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code guardrail_id}. ID of the guardrail */
        public Builder guardrailId(String value) {
            Json.put(json, "guardrail_id", value);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the assignment */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code key_hash}. Hash of the assigned API key */
        public Builder keyHash(String value) {
            Json.put(json, "key_hash", value);
            return this;
        }

        /** Sets {@code key_label}. Label of the API key */
        public Builder keyLabel(String value) {
            Json.put(json, "key_label", value);
            return this;
        }

        /** Sets {@code key_name}. Name of the API key */
        public Builder keyName(String value) {
            Json.put(json, "key_name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public KeyAssignment build() {

            Json.require(json, "assigned_by");

            Json.require(json, "created_at");

            Json.require(json, "guardrail_id");

            Json.require(json, "id");

            Json.require(json, "key_hash");

            Json.require(json, "key_label");

            Json.require(json, "key_name");

            return of(Json.copy(json));
        }
    }
}
