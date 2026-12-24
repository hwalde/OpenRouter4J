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
public final class PrivateEndpointListItem extends JsonValue {

    private PrivateEndpointListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointListItem of(Object raw) {
        return raw == null ? null : new PrivateEndpointListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "id") && Json.has(raw, "model_name") && Json.has(raw, "model_permaslug") && Json.has(raw, "model_slug") && Json.has(raw, "provider_name") && Json.has(raw, "status") && Json.has(raw, "is_owner") && raw != null;
    }

    /**
     * ISO timestamp of when the endpoint was created.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Stable identifier of the private endpoint.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Display name of the model, or `null` when the model is no longer listed.
     *
     * @return JSON field {@code model_name}, {@code null} (a list or map: empty) when absent
     */
    public String modelName() {
        return get("model_name", Json::string);
    }

    /**
     * Permanent slug of the model this endpoint serves.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Public model slug, or `null` when the model is no longer listed.
     *
     * @return JSON field {@code model_slug}, {@code null} (a list or map: empty) when absent
     */
    public String modelSlug() {
        return get("model_slug", Json::string);
    }

    /**
     * Display name of the upstream provider.
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointStatus status() {
        return get("status", PrivateEndpointStatus::of);
    }

    /**
     * Whether your organization manages this endpoint. `false` means your organization has a routing grant but someone else, usually OpenRouter, manages the endpoint, so get, update, delete and state-change calls return 403 `endpoint_not_managed`. Check `status` for whether the endpoint is currently routable.
     *
     * @return JSON field {@code is_owner}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isOwner() {
        return get("is_owner", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}. ISO timestamp of when the endpoint was created. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}. Stable identifier of the private endpoint. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model_name}. Display name of the model, or `null` when the model is no longer listed. */
        public Builder modelName(String value) {
            Json.put(json, "model_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_name}. */
        public Builder modelNameNull() {
            json.put("model_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_permaslug}. Permanent slug of the model this endpoint serves. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code model_slug}. Public model slug, or `null` when the model is no longer listed. */
        public Builder modelSlug(String value) {
            Json.put(json, "model_slug", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_slug}. */
        public Builder modelSlugNull() {
            json.put("model_slug", JSONObject.NULL);
            return this;
        }

        /** Sets {@code provider_name}. Display name of the upstream provider. */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(PrivateEndpointStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", PrivateEndpointStatus.of(value));
            return this;
        }

        /** Sets {@code is_owner}. Whether your organization manages this endpoint. `false` means your organization has a routing grant but someone else, usually OpenRouter, manages the endpoint, so get, update, delete and state-change calls return 403 `endpoint_not_managed`. Check `status` for whether the endpoint is currently routable. */
        public Builder isOwner(Boolean value) {
            Json.put(json, "is_owner", value);
            return this;
        }

        /** Sets {@code is_owner}. Whether your organization manages this endpoint. `false` means your organization has a routing grant but someone else, usually OpenRouter, manages the endpoint, so get, update, delete and state-change calls return 403 `endpoint_not_managed`. Check `status` for whether the endpoint is currently routable. */
        public Builder isOwner(boolean value) {
            Json.put(json, "is_owner", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointListItem build() {

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "model_name");

            Json.require(json, "model_permaslug");

            Json.require(json, "model_slug");

            Json.require(json, "provider_name");

            Json.require(json, "status");

            Json.require(json, "is_owner");

            return of(Json.copy(json));
        }
    }
}
