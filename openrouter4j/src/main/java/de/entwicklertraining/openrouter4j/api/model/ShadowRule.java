package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A workspace shadow rule: copies of the live traffic one source model serves in a workspace, pinned to one target for testing under real load. Copies run as the workspace shadow key and never change the response the caller receives.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShadowRule extends JsonValue {

    private ShadowRule(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShadowRule of(Object raw) {
        return raw == null ? null : new ShadowRule(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "enabled") && Json.has(raw, "id") && Json.has(raw, "sample_percent") && Json.has(raw, "source_model") && Json.has(raw, "target_byok_key_id") && Json.has(raw, "target_endpoint_id") && Json.has(raw, "target_model") && Json.has(raw, "updated_at") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * ISO 8601 timestamp of when the rule was created.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Whether the rule copies traffic. A paused rule keeps its settings.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     * Stable identifier of the shadow rule.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request.
     *
     * @return JSON field {@code sample_percent}, {@code null} (a list or map: empty) when absent
     */
    public Long samplePercent() {
        return get("sample_percent", Json::integer);
    }

    /**
     * The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation.
     *
     * @return JSON field {@code source_model}, {@code null} (a list or map: empty) when absent
     */
    public String sourceModel() {
        return get("source_model", Json::string);
    }

    /**
     * The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set.
     *
     * @return JSON field {@code target_byok_key_id}, {@code null} (a list or map: empty) when absent
     */
    public String targetByokKeyId() {
        return get("target_byok_key_id", Json::string);
    }

    /**
     * The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set.
     *
     * @return JSON field {@code target_endpoint_id}, {@code null} (a list or map: empty) when absent
     */
    public String targetEndpointId() {
        return get("target_endpoint_id", Json::string);
    }

    /**
     * The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved.
     *
     * @return JSON field {@code target_model}, {@code null} (a list or map: empty) when absent
     */
    public String targetModel() {
        return get("target_model", Json::string);
    }

    /**
     * ISO 8601 timestamp of when the rule was last edited, paused or resumed.
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the rule was created. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code id}. Stable identifier of the shadow rule. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. */
        public Builder samplePercent(Long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. */
        public Builder samplePercent(long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sample_percent}. */
        public Builder samplePercentNull() {
            json.put("sample_percent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source_model}. The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation. */
        public Builder sourceModel(String value) {
            Json.put(json, "source_model", value);
            return this;
        }

        /** Sets {@code target_byok_key_id}. The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set. */
        public Builder targetByokKeyId(String value) {
            Json.put(json, "target_byok_key_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_byok_key_id}. */
        public Builder targetByokKeyIdNull() {
            json.put("target_byok_key_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_endpoint_id}. The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set. */
        public Builder targetEndpointId(String value) {
            Json.put(json, "target_endpoint_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_endpoint_id}. */
        public Builder targetEndpointIdNull() {
            json.put("target_endpoint_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_model}. The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. */
        public Builder targetModel(String value) {
            Json.put(json, "target_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_model}. */
        public Builder targetModelNull() {
            json.put("target_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of when the rule was last edited, paused or resumed. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ShadowRule build() {

            Json.require(json, "created_at");

            Json.require(json, "enabled");

            Json.require(json, "id");

            Json.require(json, "sample_percent");

            Json.require(json, "source_model");

            Json.require(json, "target_byok_key_id");

            Json.require(json, "target_endpoint_id");

            Json.require(json, "target_model");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
