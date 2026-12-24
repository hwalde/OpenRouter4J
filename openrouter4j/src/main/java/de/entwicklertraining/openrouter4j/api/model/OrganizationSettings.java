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
public final class OrganizationSettings extends JsonValue {

    private OrganizationSettings(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OrganizationSettings of(Object raw) {
        return raw == null ? null : new OrganizationSettings(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "is_filtered_model_catalog_enabled") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code api_key_tag_policy}, {@code null} (a list or map: empty) when absent
     */
    public ApiKeyTagPolicy apiKeyTagPolicy() {
        return get("api_key_tag_policy", ApiKeyTagPolicy::of);
    }

    /**
     * ID of the organization the settings belong to
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * When true, the signed-in dashboard lists only the models the organization can use. `GET /api/v1/models` called with an API key always returns only the models that key can use, whatever this setting says; anonymous requests receive the public catalog.
     *
     * @return JSON field {@code is_filtered_model_catalog_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isFilteredModelCatalogEnabled() {
        return get("is_filtered_model_catalog_enabled", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(ApiKeyTagPolicy value) {
            Json.put(json, "api_key_tag_policy", value);
            return this;
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(UnaryOperator<ApiKeyTagPolicy.Builder> spec) {
            Json.put(json, "api_key_tag_policy", spec.apply(ApiKeyTagPolicy.builder()).build());
            return this;
        }

        /** Sets {@code id}. ID of the organization the settings belong to */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_filtered_model_catalog_enabled}. When true, the signed-in dashboard lists only the models the organization can use. `GET /api/v1/models` called with an API key always returns only the models that key can use, whatever this setting says; anonymous requests receive the public catalog. */
        public Builder isFilteredModelCatalogEnabled(Boolean value) {
            Json.put(json, "is_filtered_model_catalog_enabled", value);
            return this;
        }

        /** Sets {@code is_filtered_model_catalog_enabled}. When true, the signed-in dashboard lists only the models the organization can use. `GET /api/v1/models` called with an API key always returns only the models that key can use, whatever this setting says; anonymous requests receive the public catalog. */
        public Builder isFilteredModelCatalogEnabled(boolean value) {
            Json.put(json, "is_filtered_model_catalog_enabled", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OrganizationSettings build() {

            Json.require(json, "id");

            Json.require(json, "is_filtered_model_catalog_enabled");

            return of(Json.copy(json));
        }
    }
}
