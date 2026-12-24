package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Fields to update. Omitted fields keep their value; send at least one.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateOrganizationSettingsRequest extends JsonValue {

    private UpdateOrganizationSettingsRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateOrganizationSettingsRequest of(Object raw) {
        return raw == null ? null : new UpdateOrganizationSettingsRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code api_key_tag_policy}, {@code null} (a list or map: empty) when absent
     */
    public ApiKeyTagPolicyRequest apiKeyTagPolicy() {
        return get("api_key_tag_policy", ApiKeyTagPolicyRequest::of);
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
        public Builder apiKeyTagPolicy(ApiKeyTagPolicyRequest value) {
            Json.put(json, "api_key_tag_policy", value);
            return this;
        }

        /** Sets {@code api_key_tag_policy}.  */
        public Builder apiKeyTagPolicy(UnaryOperator<ApiKeyTagPolicyRequest.Builder> spec) {
            Json.put(json, "api_key_tag_policy", spec.apply(ApiKeyTagPolicyRequest.builder()).build());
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

        public UpdateOrganizationSettingsRequest build() {

            return of(Json.copy(json));
        }
    }
}
