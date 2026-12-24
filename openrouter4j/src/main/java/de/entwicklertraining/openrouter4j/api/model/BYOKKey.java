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
public final class BYOKKey extends JsonValue {

    private BYOKKey(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BYOKKey of(Object raw) {
        return raw == null ? null : new BYOKKey(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "allowed_api_key_hashes") && Json.has(raw, "allowed_models") && Json.has(raw, "allowed_user_ids") && Json.has(raw, "created_at") && Json.has(raw, "declared_region") && Json.has(raw, "declared_zdr") && Json.has(raw, "disabled") && Json.has(raw, "id") && Json.has(raw, "is_byok_only") && Json.has(raw, "is_exclusive") && Json.has(raw, "is_fallback") && Json.has(raw, "is_required") && Json.has(raw, "label") && Json.has(raw, "provider") && Json.has(raw, "sort_order") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) that may use this credential. `null` means no restriction. Keys newly added to a credential pinned to a workspace must be in that workspace; a listed key that has since moved to another workspace stays listed.
     *
     * @return JSON field {@code allowed_api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedApiKeyHashes() {
        return getList("allowed_api_key_hashes", Json.list(Json::string));
    }

    /**
     * Optional allowlist of model slugs this credential may be used for. `null` means no restriction.
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     * Optional allowlist of user IDs that may use this credential. `null` means no restriction.
     *
     * @return JSON field {@code allowed_user_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedUserIds() {
        return getList("allowed_user_ids", Json.list(Json::string));
    }

    /**
     * ISO timestamp of when the credential was created.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Your declaration of the data region in which the upstream provider account behind this credential processes requests, used for routing eligibility on OpenRouter's regional hosts. `null` means undeclared and `global` is behaviorally identical: the credential follows the region OpenRouter records for the endpoint. `europe` or `us` lets requests to `eu.openrouter.ai` or `us.openrouter.ai` use this credential for that provider (private endpoints, endpoints pinned to another cloud region, cross-region inference profiles and video models are excluded). Self-declared and not verified by OpenRouter. For OpenAI and Fireworks the region comes from the key material (a `{"api_key": ..., "region": ...}` key), so the value must match the key's region. Among other providers, Azure accepts `europe` or `us` and Anthropic accepts `us` only.
     *
     * @return JSON field {@code declared_region}, {@code null} (a list or map: empty) when absent
     */
    public String declaredRegion() {
        return get("declared_region", Json::string);
    }

    /**
     * Your declaration of whether the upstream provider account behind this credential has zero data retention (ZDR). `null` inherits OpenRouter's data policy for the provider's endpoint; `true` declares the account ZDR so requests that require ZDR may route to this credential even when the shared endpoint retains data; `false` declares it non-ZDR so such requests never route to it. Self-declared and not verified by OpenRouter.
     *
     * @return JSON field {@code declared_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean declaredZdr() {
        return get("declared_zdr", Json::bool);
    }

    /**
     * Whether this credential is currently disabled.
     *
     * @return JSON field {@code disabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean disabled() {
        return get("disabled", Json::bool);
    }

    /**
     * Stable public identifier for this BYOK credential.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Whether OpenRouter's shared endpoints on this provider are removed for every model, including models outside `allowed_models` and after all of your keys for the provider fail. The provider is skipped instead of spending OpenRouter credits. Only valid on non-fallback credentials.
     *
     * @return JSON field {@code is_byok_only}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByokOnly() {
        return get("is_byok_only", Json::bool);
    }

    /**
     * Whether requests for the models this credential covers run only on exclusive credentials covering that model: never on another provider, a non-exclusive key, or OpenRouter's shared capacity. Every exclusive credential that covers the model and is eligible for the request may serve it, so two exclusive credentials with overlapping models share those models. Only credentials eligible for the request (its API key and member restrictions) count, so a request no exclusive credential is eligible for uses normal routing. A request for a model that an eligible exclusive credential covers returns a 404 when none of those credentials can serve it. The covered models are `allowed_models` when non-empty; with no or an empty `allowed_models`, an OpenAI, Anthropic, or Google credential covers every closed-weight model by that lab (for example every `openai/*` model except open-weight models such as `openai/gpt-oss-120b`, which stay on normal routing unless listed), and other providers must set a non-empty `allowed_models`. Only valid on non-fallback credentials.
     *
     * @return JSON field {@code is_exclusive}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isExclusive() {
        return get("is_exclusive", Json::bool);
    }

    /**
     * Whether this credential is treated as a fallback — used only after non-fallback keys for the same provider have been tried. Cannot be combined with `is_byok_only`.
     *
     * @return JSON field {@code is_fallback}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isFallback() {
        return get("is_fallback", Json::bool);
    }

    /**
     * Whether OpenRouter's shared endpoints on this provider are removed for the models this credential applies to (its `allowed_models`, or every model when `null`). Requests for those models run only on your keys; models outside the allowlist may still fall back to shared capacity on this provider.
     *
     * @return JSON field {@code is_required}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isRequired() {
        return get("is_required", Json::bool);
    }

    /**
     * Short masked snippet of the key (e.g. the first/last few characters) used to identify it in the UI.
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
    }

    /**
     * Optional human-readable name for the credential.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public BYOKProviderSlug provider() {
        return get("provider", BYOKProviderSlug::of);
    }

    /**
     * Position within the provider — credentials are tried in ascending sort order.
     *
     * @return JSON field {@code sort_order}, {@code null} (a list or map: empty) when absent
     */
    public Long sortOrder() {
        return get("sort_order", Json::integer);
    }

    /**
     * The workspace this credential is scoped to, or `null` when it is global — usable across every workspace in the account. A `null` value does not mean the default workspace.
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

        /** Sets {@code allowed_api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) that may use this credential. `null` means no restriction. Keys newly added to a credential pinned to a workspace must be in that workspace; a listed key that has since moved to another workspace stays listed. */
        public Builder allowedApiKeyHashes(List<String> value) {
            Json.put(json, "allowed_api_key_hashes", value);
            return this;
        }

        /** Sets {@code allowed_api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) that may use this credential. `null` means no restriction. Keys newly added to a credential pinned to a workspace must be in that workspace; a listed key that has since moved to another workspace stays listed. */
        public Builder allowedApiKeyHashes(String... values) {
            Json.put(json, "allowed_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_api_key_hashes}. Optional allowlist of OpenRouter API key hashes (`api_keys.hash`) that may use this credential. `null` means no restriction. Keys newly added to a credential pinned to a workspace must be in that workspace; a listed key that has since moved to another workspace stays listed. */
        public Builder addAllowedApiKeyHash(String value) {
            Json.add(json, "allowed_api_key_hashes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_api_key_hashes}. */
        public Builder allowedApiKeyHashesNull() {
            json.put("allowed_api_key_hashes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_models}. Optional allowlist of model slugs this credential may be used for. `null` means no restriction. */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}. Optional allowlist of model slugs this credential may be used for. `null` means no restriction. */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}. Optional allowlist of model slugs this credential may be used for. `null` means no restriction. */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_models}. */
        public Builder allowedModelsNull() {
            json.put("allowed_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_user_ids}. Optional allowlist of user IDs that may use this credential. `null` means no restriction. */
        public Builder allowedUserIds(List<String> value) {
            Json.put(json, "allowed_user_ids", value);
            return this;
        }

        /** Sets {@code allowed_user_ids}. Optional allowlist of user IDs that may use this credential. `null` means no restriction. */
        public Builder allowedUserIds(String... values) {
            Json.put(json, "allowed_user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_user_ids}. Optional allowlist of user IDs that may use this credential. `null` means no restriction. */
        public Builder addAllowedUserId(String value) {
            Json.add(json, "allowed_user_ids", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_user_ids}. */
        public Builder allowedUserIdsNull() {
            json.put("allowed_user_ids", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}. ISO timestamp of when the credential was created. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code declared_region}. Your declaration of the data region in which the upstream provider account behind this credential processes requests, used for routing eligibility on OpenRouter's regional hosts. `null` means undeclared and `global` is behaviorally identical: the credential follows the region OpenRouter records for the endpoint. `europe` or `us` lets requests to `eu.openrouter.ai` or `us.openrouter.ai` use this credential for that provider (private endpoints, endpoints pinned to another cloud region, cross-region inference profiles and video models are excluded). Self-declared and not verified by OpenRouter. For OpenAI and Fireworks the region comes from the key material (a `{"api_key": ..., "region": ...}` key), so the value must match the key's region. Among other providers, Azure accepts `europe` or `us` and Anthropic accepts `us` only. */
        public Builder declaredRegion(String value) {
            Json.put(json, "declared_region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_region}. */
        public Builder declaredRegionNull() {
            json.put("declared_region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code declared_zdr}. Your declaration of whether the upstream provider account behind this credential has zero data retention (ZDR). `null` inherits OpenRouter's data policy for the provider's endpoint; `true` declares the account ZDR so requests that require ZDR may route to this credential even when the shared endpoint retains data; `false` declares it non-ZDR so such requests never route to it. Self-declared and not verified by OpenRouter. */
        public Builder declaredZdr(Boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sets {@code declared_zdr}. Your declaration of whether the upstream provider account behind this credential has zero data retention (ZDR). `null` inherits OpenRouter's data policy for the provider's endpoint; `true` declares the account ZDR so requests that require ZDR may route to this credential even when the shared endpoint retains data; `false` declares it non-ZDR so such requests never route to it. Self-declared and not verified by OpenRouter. */
        public Builder declaredZdr(boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_zdr}. */
        public Builder declaredZdrNull() {
            json.put("declared_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code disabled}. Whether this credential is currently disabled. */
        public Builder disabled(Boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code disabled}. Whether this credential is currently disabled. */
        public Builder disabled(boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code id}. Stable public identifier for this BYOK credential. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_byok_only}. Whether OpenRouter's shared endpoints on this provider are removed for every model, including models outside `allowed_models` and after all of your keys for the provider fail. The provider is skipped instead of spending OpenRouter credits. Only valid on non-fallback credentials. */
        public Builder isByokOnly(Boolean value) {
            Json.put(json, "is_byok_only", value);
            return this;
        }

        /** Sets {@code is_byok_only}. Whether OpenRouter's shared endpoints on this provider are removed for every model, including models outside `allowed_models` and after all of your keys for the provider fail. The provider is skipped instead of spending OpenRouter credits. Only valid on non-fallback credentials. */
        public Builder isByokOnly(boolean value) {
            Json.put(json, "is_byok_only", value);
            return this;
        }

        /** Sets {@code is_exclusive}. Whether requests for the models this credential covers run only on exclusive credentials covering that model: never on another provider, a non-exclusive key, or OpenRouter's shared capacity. Every exclusive credential that covers the model and is eligible for the request may serve it, so two exclusive credentials with overlapping models share those models. Only credentials eligible for the request (its API key and member restrictions) count, so a request no exclusive credential is eligible for uses normal routing. A request for a model that an eligible exclusive credential covers returns a 404 when none of those credentials can serve it. The covered models are `allowed_models` when non-empty; with no or an empty `allowed_models`, an OpenAI, Anthropic, or Google credential covers every closed-weight model by that lab (for example every `openai/*` model except open-weight models such as `openai/gpt-oss-120b`, which stay on normal routing unless listed), and other providers must set a non-empty `allowed_models`. Only valid on non-fallback credentials. */
        public Builder isExclusive(Boolean value) {
            Json.put(json, "is_exclusive", value);
            return this;
        }

        /** Sets {@code is_exclusive}. Whether requests for the models this credential covers run only on exclusive credentials covering that model: never on another provider, a non-exclusive key, or OpenRouter's shared capacity. Every exclusive credential that covers the model and is eligible for the request may serve it, so two exclusive credentials with overlapping models share those models. Only credentials eligible for the request (its API key and member restrictions) count, so a request no exclusive credential is eligible for uses normal routing. A request for a model that an eligible exclusive credential covers returns a 404 when none of those credentials can serve it. The covered models are `allowed_models` when non-empty; with no or an empty `allowed_models`, an OpenAI, Anthropic, or Google credential covers every closed-weight model by that lab (for example every `openai/*` model except open-weight models such as `openai/gpt-oss-120b`, which stay on normal routing unless listed), and other providers must set a non-empty `allowed_models`. Only valid on non-fallback credentials. */
        public Builder isExclusive(boolean value) {
            Json.put(json, "is_exclusive", value);
            return this;
        }

        /** Sets {@code is_fallback}. Whether this credential is treated as a fallback — used only after non-fallback keys for the same provider have been tried. Cannot be combined with `is_byok_only`. */
        public Builder isFallback(Boolean value) {
            Json.put(json, "is_fallback", value);
            return this;
        }

        /** Sets {@code is_fallback}. Whether this credential is treated as a fallback — used only after non-fallback keys for the same provider have been tried. Cannot be combined with `is_byok_only`. */
        public Builder isFallback(boolean value) {
            Json.put(json, "is_fallback", value);
            return this;
        }

        /** Sets {@code is_required}. Whether OpenRouter's shared endpoints on this provider are removed for the models this credential applies to (its `allowed_models`, or every model when `null`). Requests for those models run only on your keys; models outside the allowlist may still fall back to shared capacity on this provider. */
        public Builder isRequired(Boolean value) {
            Json.put(json, "is_required", value);
            return this;
        }

        /** Sets {@code is_required}. Whether OpenRouter's shared endpoints on this provider are removed for the models this credential applies to (its `allowed_models`, or every model when `null`). Requests for those models run only on your keys; models outside the allowlist may still fall back to shared capacity on this provider. */
        public Builder isRequired(boolean value) {
            Json.put(json, "is_required", value);
            return this;
        }

        /** Sets {@code label}. Short masked snippet of the key (e.g. the first/last few characters) used to identify it in the UI. */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sets {@code name}. Optional human-readable name for the credential. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code name}. */
        public Builder nameNull() {
            json.put("name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(BYOKProviderSlug value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", BYOKProviderSlug.of(value));
            return this;
        }

        /** Sets {@code sort_order}. Position within the provider — credentials are tried in ascending sort order. */
        public Builder sortOrder(Long value) {
            Json.put(json, "sort_order", value);
            return this;
        }

        /** Sets {@code sort_order}. Position within the provider — credentials are tried in ascending sort order. */
        public Builder sortOrder(long value) {
            Json.put(json, "sort_order", value);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace this credential is scoped to, or `null` when it is global — usable across every workspace in the account. A `null` value does not mean the default workspace. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code workspace_id}. */
        public Builder workspaceIdNull() {
            json.put("workspace_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BYOKKey build() {

            Json.require(json, "allowed_api_key_hashes");

            Json.require(json, "allowed_models");

            Json.require(json, "allowed_user_ids");

            Json.require(json, "created_at");

            Json.require(json, "declared_region");

            Json.require(json, "declared_zdr");

            Json.require(json, "disabled");

            Json.require(json, "id");

            Json.require(json, "is_byok_only");

            Json.require(json, "is_exclusive");

            Json.require(json, "is_fallback");

            Json.require(json, "is_required");

            Json.require(json, "label");

            Json.require(json, "provider");

            Json.require(json, "sort_order");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
