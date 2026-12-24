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
public final class UpdateShadowRuleRequest extends JsonValue {

    private UpdateShadowRuleRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateShadowRuleRequest of(Object raw) {
        return raw == null ? null : new UpdateShadowRuleRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether the rule copies traffic. A paused rule keeps its settings. Omit to keep the stored value.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     * The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Omit to keep the stored value; `null` copies every matching request.
     *
     * @return JSON field {@code sample_percent}, {@code null} (a list or map: empty) when absent
     */
    public Long samplePercent() {
        return get("sample_percent", Json::integer);
    }

    /**
     * The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation. Accepted only when equal to the stored value.
     *
     * @return JSON field {@code source_model}, {@code null} (a list or map: empty) when absent
     */
    public String sourceModel() {
        return get("source_model", Json::string);
    }

    /**
     * The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set. Omit to keep the stored value. Switching to an endpoint sends this as `null` with `target_endpoint_id`.
     *
     * @return JSON field {@code target_byok_key_id}, {@code null} (a list or map: empty) when absent
     */
    public String targetByokKeyId() {
        return get("target_byok_key_id", Json::string);
    }

    /**
     * The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set. Omit to keep the stored value. Switching to a BYOK credential sends this as `null` with `target_byok_key_id`.
     *
     * @return JSON field {@code target_endpoint_id}, {@code null} (a list or map: empty) when absent
     */
    public String targetEndpointId() {
        return get("target_endpoint_id", Json::string);
    }

    /**
     * The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Omit to keep the stored value; `null` clears it.
     *
     * @return JSON field {@code target_model}, {@code null} (a list or map: empty) when absent
     */
    public String targetModel() {
        return get("target_model", Json::string);
    }

    /**
     * The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces. Accepted only when equal to the stored value.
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

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Omit to keep the stored value. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Omit to keep the stored value. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Omit to keep the stored value; `null` copies every matching request. */
        public Builder samplePercent(Long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Omit to keep the stored value; `null` copies every matching request. */
        public Builder samplePercent(long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sample_percent}. */
        public Builder samplePercentNull() {
            json.put("sample_percent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source_model}. The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation. Accepted only when equal to the stored value. */
        public Builder sourceModel(String value) {
            Json.put(json, "source_model", value);
            return this;
        }

        /** Sets {@code target_byok_key_id}. The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set. Omit to keep the stored value. Switching to an endpoint sends this as `null` with `target_endpoint_id`. */
        public Builder targetByokKeyId(String value) {
            Json.put(json, "target_byok_key_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_byok_key_id}. */
        public Builder targetByokKeyIdNull() {
            json.put("target_byok_key_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_endpoint_id}. The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set. Omit to keep the stored value. Switching to a BYOK credential sends this as `null` with `target_byok_key_id`. */
        public Builder targetEndpointId(String value) {
            Json.put(json, "target_endpoint_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_endpoint_id}. */
        public Builder targetEndpointIdNull() {
            json.put("target_endpoint_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_model}. The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Omit to keep the stored value; `null` clears it. */
        public Builder targetModel(String value) {
            Json.put(json, "target_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_model}. */
        public Builder targetModelNull() {
            json.put("target_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces. Accepted only when equal to the stored value. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateShadowRuleRequest build() {

            return of(Json.copy(json));
        }
    }
}
