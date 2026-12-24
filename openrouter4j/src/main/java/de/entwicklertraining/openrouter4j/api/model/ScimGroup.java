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
public final class ScimGroup extends JsonValue {

    private ScimGroup(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScimGroup of(Object raw) {
        return raw == null ? null : new ScimGroup(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "display_name") && Json.has(raw, "external_id") && Json.has(raw, "id") && Json.has(raw, "organization_id") && Json.has(raw, "updated_at") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code external_id}, {@code null} (a list or map: empty) when absent
     */
    public String externalId() {
        return get("external_id", Json::string);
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
     * @return JSON field {@code organization_id}, {@code null} (a list or map: empty) when absent
     */
    public String organizationId() {
        return get("organization_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code display_name}.  */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code external_id}.  */
        public Builder externalId(String value) {
            Json.put(json, "external_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code external_id}. */
        public Builder externalIdNull() {
            json.put("external_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code organization_id}.  */
        public Builder organizationId(String value) {
            Json.put(json, "organization_id", value);
            return this;
        }

        /** Sets {@code updated_at}.  */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScimGroup build() {

            Json.require(json, "created_at");

            Json.require(json, "display_name");

            Json.require(json, "external_id");

            Json.require(json, "id");

            Json.require(json, "organization_id");

            Json.require(json, "updated_at");

            return of(Json.copy(json));
        }
    }
}
