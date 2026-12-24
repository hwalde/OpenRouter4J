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
public final class Guardrail extends JsonValue {

    private Guardrail(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Guardrail of(Object raw) {
        return raw == null ? null : new Guardrail(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "id") && Json.has(raw, "include_byok_in_budgets") && Json.has(raw, "name") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Whether requests may use provisional providers, whose security practices have not been reviewed by OpenRouter. false excludes them. true and null never override an account that excludes them. Inherits the account setting when not provided.
     *
     * @return JSON field {@code allow_provisional_providers}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowProvisionalProviders() {
        return get("allow_provisional_providers", Json::bool);
    }

    /**
     * Whether ZDR-only requests to google/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided.
     *
     * @return JSON field {@code allow_safety_retention_google}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionGoogle() {
        return get("allow_safety_retention_google", Json::bool);
    }

    /**
     * Whether ZDR-only requests to openai/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. Applies only while OpenAI ZDR is on for the account or this guardrail; otherwise allow_safety_retention_other applies. Follows allow_safety_retention_other when null; on update, null clears a saved choice and omitting the field leaves it unchanged. While the account enforces ZDR for OpenAI or for other models, a guardrail can only be more restrictive than that account setting.
     *
     * @return JSON field {@code allow_safety_retention_openai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionOpenai() {
        return get("allow_safety_retention_openai", Json::bool);
    }

    /**
     * Whether ZDR-only requests to models outside the named providers (for example open-weight models on Vertex) may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided.
     *
     * @return JSON field {@code allow_safety_retention_other}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionOther() {
        return get("allow_safety_retention_other", Json::bool);
    }

    /**
     * Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value.
     *
     * @return JSON field {@code allowed_data_regions}, {@code null} (a list or map: empty) when absent
     */
    public List<GuardrailDataRegion> allowedDataRegions() {
        return getList("allowed_data_regions", Json.list(GuardrailDataRegion::of));
    }

    /**
     * Array of model canonical_slugs (immutable identifiers)
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     * List of allowed provider IDs
     *
     * @return JSON field {@code allowed_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedProviders() {
        return getList("allowed_providers", Json.list(Json::string));
    }

    /**
     * Builtin content filters applied to requests. Includes PII detectors and the regex-based prompt injection detector.
     *
     * @return JSON field {@code content_filter_builtins}, {@code null} (a list or map: empty) when absent
     */
    public List<ContentFilterBuiltinEntry> contentFilterBuiltins() {
        return getList("content_filter_builtins", Json.list(ContentFilterBuiltinEntry::of));
    }

    /**
     * Custom regex content filters applied to request messages
     *
     * @return JSON field {@code content_filters}, {@code null} (a list or map: empty) when absent
     */
    public List<ContentFilterReadEntry> contentFilters() {
        return getList("content_filters", Json.list(ContentFilterReadEntry::of));
    }

    /**
     * ISO 8601 timestamp of when the guardrail was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Description of the guardrail
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Whether this guardrail allows free endpoints that publish prompts.
     *
     * @return JSON field {@code enable_free_model_publication}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableFreeModelPublication() {
        return get("enable_free_model_publication", Json::bool);
    }

    /**
     * Whether this guardrail allows free endpoints that train on request data.
     *
     * @return JSON field {@code enable_free_model_training}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableFreeModelTraining() {
        return get("enable_free_model_training", Json::bool);
    }

    /**
     * Whether this guardrail allows paid endpoints that train on request data.
     *
     * @return JSON field {@code enable_paid_model_training}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enablePaidModelTraining() {
        return get("enable_paid_model_training", Json::bool);
    }

    /**
     * Whether coding harnesses list only their vendor's own models: Codex lists OpenAI models and Claude Code and Claude Desktop list Anthropic models. Affects only the model list those harnesses request from GET /models; a model the client names directly is still routed. Any true across the workspace default, member, and API key guardrails applies.
     *
     * @return JSON field {@code enforce_first_party_harness_models}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceFirstPartyHarnessModels() {
        return get("enforce_first_party_harness_models", Json::bool);
    }

    /**
     * Route every model only to ZDR endpoints whose provider has independently verified zero data retention. Safety Retention endpoints still follow the allow_safety_retention_* choices. Null or false inherits the account setting; a guardrail can only tighten it.
     *
     * @return JSON field {@code enforce_verified_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceVerifiedZdr() {
        return get("enforce_verified_zdr", Json::bool);
    }

    /**
     * Deprecated. Use enforce_zdr_anthropic, enforce_zdr_openai, enforce_zdr_google, enforce_zdr_xai, and enforce_zdr_other instead. When provided, its value is copied into any of those per-provider fields that are not explicitly specified on the request.
     *
     * @return JSON field {@code enforce_zdr}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Boolean enforceZdr() {
        return get("enforce_zdr", Json::bool);
    }

    /**
     * Whether to enforce zero data retention for Anthropic models. Falls back to enforce_zdr when not provided.
     *
     * @return JSON field {@code enforce_zdr_anthropic}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrAnthropic() {
        return get("enforce_zdr_anthropic", Json::bool);
    }

    /**
     * Whether to enforce zero data retention for Google models. Falls back to enforce_zdr when not provided.
     *
     * @return JSON field {@code enforce_zdr_google}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrGoogle() {
        return get("enforce_zdr_google", Json::bool);
    }

    /**
     * Whether to enforce zero data retention for OpenAI models. Falls back to enforce_zdr when not provided.
     *
     * @return JSON field {@code enforce_zdr_openai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrOpenai() {
        return get("enforce_zdr_openai", Json::bool);
    }

    /**
     * Whether to enforce zero data retention for models that are not from Anthropic, OpenAI, Google, or xAI. Falls back to enforce_zdr when not provided.
     *
     * @return JSON field {@code enforce_zdr_other}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrOther() {
        return get("enforce_zdr_other", Json::bool);
    }

    /**
     * Whether to enforce zero data retention for xAI models. Falls back to enforce_zdr when not provided.
     *
     * @return JSON field {@code enforce_zdr_xai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrXai() {
        return get("enforce_zdr_xai", Json::bool);
    }

    /**
     * Unique identifier for the guardrail
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Array of model canonical_slugs to exclude from routing. `["all"]` blocks every model.
     *
     * @return JSON field {@code ignored_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ignoredModels() {
        return getList("ignored_models", Json.list(Json::string));
    }

    /**
     * List of provider IDs to exclude from routing
     *
     * @return JSON field {@code ignored_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ignoredProviders() {
        return getList("ignored_providers", Json.list(Json::string));
    }

    /**
     * Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend.
     *
     * @return JSON field {@code include_byok_in_budgets}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInBudgets() {
        return get("include_byok_in_budgets", Json::bool);
    }

    /**
     * Spending limit in USD
     *
     * @return JSON field {@code limit_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double limitUsd() {
        return get("limit_usd", Json::number);
    }

    /**
     * Name of the guardrail
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reset_interval}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailInterval resetInterval() {
        return get("reset_interval", GuardrailInterval::of);
    }

    /**
     * ISO 8601 timestamp of when the guardrail was last updated
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * The workspace this guardrail belongs to, or `null` for an unscoped legacy guardrail predating workspaces. Workspace membership organizes the guardrail; it does not apply the guardrail to the workspace's traffic. A `null` value does not mean the default workspace, and does not apply the guardrail across every workspace.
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

        /** Sets {@code allow_provisional_providers}. Whether requests may use provisional providers, whose security practices have not been reviewed by OpenRouter. false excludes them. true and null never override an account that excludes them. Inherits the account setting when not provided. */
        public Builder allowProvisionalProviders(Boolean value) {
            Json.put(json, "allow_provisional_providers", value);
            return this;
        }

        /** Sets {@code allow_provisional_providers}. Whether requests may use provisional providers, whose security practices have not been reviewed by OpenRouter. false excludes them. true and null never override an account that excludes them. Inherits the account setting when not provided. */
        public Builder allowProvisionalProviders(boolean value) {
            Json.put(json, "allow_provisional_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_provisional_providers}. */
        public Builder allowProvisionalProvidersNull() {
            json.put("allow_provisional_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_google}. Whether ZDR-only requests to google/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided. */
        public Builder allowSafetyRetentionGoogle(Boolean value) {
            Json.put(json, "allow_safety_retention_google", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_google}. Whether ZDR-only requests to google/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided. */
        public Builder allowSafetyRetentionGoogle(boolean value) {
            Json.put(json, "allow_safety_retention_google", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_google}. */
        public Builder allowSafetyRetentionGoogleNull() {
            json.put("allow_safety_retention_google", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_openai}. Whether ZDR-only requests to openai/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. Applies only while OpenAI ZDR is on for the account or this guardrail; otherwise allow_safety_retention_other applies. Follows allow_safety_retention_other when null; on update, null clears a saved choice and omitting the field leaves it unchanged. While the account enforces ZDR for OpenAI or for other models, a guardrail can only be more restrictive than that account setting. */
        public Builder allowSafetyRetentionOpenai(Boolean value) {
            Json.put(json, "allow_safety_retention_openai", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_openai}. Whether ZDR-only requests to openai/* models may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. Applies only while OpenAI ZDR is on for the account or this guardrail; otherwise allow_safety_retention_other applies. Follows allow_safety_retention_other when null; on update, null clears a saved choice and omitting the field leaves it unchanged. While the account enforces ZDR for OpenAI or for other models, a guardrail can only be more restrictive than that account setting. */
        public Builder allowSafetyRetentionOpenai(boolean value) {
            Json.put(json, "allow_safety_retention_openai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_openai}. */
        public Builder allowSafetyRetentionOpenaiNull() {
            json.put("allow_safety_retention_openai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_other}. Whether ZDR-only requests to models outside the named providers (for example open-weight models on Vertex) may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided. */
        public Builder allowSafetyRetentionOther(Boolean value) {
            Json.put(json, "allow_safety_retention_other", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_other}. Whether ZDR-only requests to models outside the named providers (for example open-weight models on Vertex) may also use Safety Retention endpoints, which may retain prompts and responses from any request, only to prevent abuse, and do not use them for training. false allows only ZDR endpoints. A guardrail can only be more restrictive than the account setting. Inherits the account setting when not provided. */
        public Builder allowSafetyRetentionOther(boolean value) {
            Json.put(json, "allow_safety_retention_other", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_other}. */
        public Builder allowSafetyRetentionOtherNull() {
            json.put("allow_safety_retention_other", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_data_regions}. Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value. */
        public Builder allowedDataRegions(List<GuardrailDataRegion> value) {
            Json.put(json, "allowed_data_regions", value);
            return this;
        }

        /** Sets {@code allowed_data_regions}. Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value. */
        public Builder allowedDataRegions(GuardrailDataRegion... values) {
            Json.put(json, "allowed_data_regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code allowed_data_regions}. Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value. */
        public Builder allowedDataRegions(String... values) {
            Json.put(json, "allowed_data_regions", java.util.Arrays.stream(values).map(GuardrailDataRegion::of).toList());
            return this;
        }

        /** Adds one entry to {@code allowed_data_regions}. Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value. */
        public Builder addAllowedDataRegion(GuardrailDataRegion value) {
            Json.add(json, "allowed_data_regions", value);
            return this;
        }

        /** Adds one entry to {@code allowed_data_regions}. Data regions through which requests governed by this guardrail must arrive. `global` is https://openrouter.ai, `europe` is https://eu.openrouter.ai, and `us` is https://us.openrouter.ai. Requests arriving through any other region are rejected. `null` leaves the ingress region unrestricted. When several guardrails apply (workspace default, member, API key), the effective regions are the intersection of every non-null value. */
        public Builder addAllowedDataRegion(String value) {
            Json.add(json, "allowed_data_regions", GuardrailDataRegion.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_data_regions}. */
        public Builder allowedDataRegionsNull() {
            json.put("allowed_data_regions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_models}. Array of model canonical_slugs (immutable identifiers) */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}. Array of model canonical_slugs (immutable identifiers) */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}. Array of model canonical_slugs (immutable identifiers) */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_models}. */
        public Builder allowedModelsNull() {
            json.put("allowed_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_providers}. List of allowed provider IDs */
        public Builder allowedProviders(List<String> value) {
            Json.put(json, "allowed_providers", value);
            return this;
        }

        /** Sets {@code allowed_providers}. List of allowed provider IDs */
        public Builder allowedProviders(String... values) {
            Json.put(json, "allowed_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_providers}. List of allowed provider IDs */
        public Builder addAllowedProvider(String value) {
            Json.add(json, "allowed_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_providers}. */
        public Builder allowedProvidersNull() {
            json.put("allowed_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content_filter_builtins}. Builtin content filters applied to requests. Includes PII detectors and the regex-based prompt injection detector. */
        public Builder contentFilterBuiltins(List<ContentFilterBuiltinEntry> value) {
            Json.put(json, "content_filter_builtins", value);
            return this;
        }

        /** Sets {@code content_filter_builtins}. Builtin content filters applied to requests. Includes PII detectors and the regex-based prompt injection detector. */
        public Builder contentFilterBuiltins(ContentFilterBuiltinEntry... values) {
            Json.put(json, "content_filter_builtins", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content_filter_builtins}. Builtin content filters applied to requests. Includes PII detectors and the regex-based prompt injection detector. */
        public Builder addContentFilterBuiltin(ContentFilterBuiltinEntry value) {
            Json.add(json, "content_filter_builtins", value);
            return this;
        }

        /** Adds one entry to {@code content_filter_builtins}. Builtin content filters applied to requests. Includes PII detectors and the regex-based prompt injection detector. */
        public Builder addContentFilterBuiltin(UnaryOperator<ContentFilterBuiltinEntry.Builder> spec) {
            Json.add(json, "content_filter_builtins", spec.apply(ContentFilterBuiltinEntry.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content_filter_builtins}. */
        public Builder contentFilterBuiltinsNull() {
            json.put("content_filter_builtins", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content_filters}. Custom regex content filters applied to request messages */
        public Builder contentFilters(List<ContentFilterReadEntry> value) {
            Json.put(json, "content_filters", value);
            return this;
        }

        /** Sets {@code content_filters}. Custom regex content filters applied to request messages */
        public Builder contentFilters(ContentFilterReadEntry... values) {
            Json.put(json, "content_filters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content_filters}. Custom regex content filters applied to request messages */
        public Builder addContentFilter(ContentFilterReadEntry value) {
            Json.add(json, "content_filters", value);
            return this;
        }

        /** Adds one entry to {@code content_filters}. Custom regex content filters applied to request messages */
        public Builder addContentFilter(UnaryOperator<ContentFilterReadEntry.Builder> spec) {
            Json.add(json, "content_filters", spec.apply(ContentFilterReadEntry.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content_filters}. */
        public Builder contentFiltersNull() {
            json.put("content_filters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the guardrail was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code description}. Description of the guardrail */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code description}. */
        public Builder descriptionNull() {
            json.put("description", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_free_model_publication}. Whether this guardrail allows free endpoints that publish prompts. */
        public Builder enableFreeModelPublication(Boolean value) {
            Json.put(json, "enable_free_model_publication", value);
            return this;
        }

        /** Sets {@code enable_free_model_publication}. Whether this guardrail allows free endpoints that publish prompts. */
        public Builder enableFreeModelPublication(boolean value) {
            Json.put(json, "enable_free_model_publication", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_free_model_publication}. */
        public Builder enableFreeModelPublicationNull() {
            json.put("enable_free_model_publication", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_free_model_training}. Whether this guardrail allows free endpoints that train on request data. */
        public Builder enableFreeModelTraining(Boolean value) {
            Json.put(json, "enable_free_model_training", value);
            return this;
        }

        /** Sets {@code enable_free_model_training}. Whether this guardrail allows free endpoints that train on request data. */
        public Builder enableFreeModelTraining(boolean value) {
            Json.put(json, "enable_free_model_training", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_free_model_training}. */
        public Builder enableFreeModelTrainingNull() {
            json.put("enable_free_model_training", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_paid_model_training}. Whether this guardrail allows paid endpoints that train on request data. */
        public Builder enablePaidModelTraining(Boolean value) {
            Json.put(json, "enable_paid_model_training", value);
            return this;
        }

        /** Sets {@code enable_paid_model_training}. Whether this guardrail allows paid endpoints that train on request data. */
        public Builder enablePaidModelTraining(boolean value) {
            Json.put(json, "enable_paid_model_training", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_paid_model_training}. */
        public Builder enablePaidModelTrainingNull() {
            json.put("enable_paid_model_training", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_first_party_harness_models}. Whether coding harnesses list only their vendor's own models: Codex lists OpenAI models and Claude Code and Claude Desktop list Anthropic models. Affects only the model list those harnesses request from GET /models; a model the client names directly is still routed. Any true across the workspace default, member, and API key guardrails applies. */
        public Builder enforceFirstPartyHarnessModels(Boolean value) {
            Json.put(json, "enforce_first_party_harness_models", value);
            return this;
        }

        /** Sets {@code enforce_first_party_harness_models}. Whether coding harnesses list only their vendor's own models: Codex lists OpenAI models and Claude Code and Claude Desktop list Anthropic models. Affects only the model list those harnesses request from GET /models; a model the client names directly is still routed. Any true across the workspace default, member, and API key guardrails applies. */
        public Builder enforceFirstPartyHarnessModels(boolean value) {
            Json.put(json, "enforce_first_party_harness_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_first_party_harness_models}. */
        public Builder enforceFirstPartyHarnessModelsNull() {
            json.put("enforce_first_party_harness_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_verified_zdr}. Route every model only to ZDR endpoints whose provider has independently verified zero data retention. Safety Retention endpoints still follow the allow_safety_retention_* choices. Null or false inherits the account setting; a guardrail can only tighten it. */
        public Builder enforceVerifiedZdr(Boolean value) {
            Json.put(json, "enforce_verified_zdr", value);
            return this;
        }

        /** Sets {@code enforce_verified_zdr}. Route every model only to ZDR endpoints whose provider has independently verified zero data retention. Safety Retention endpoints still follow the allow_safety_retention_* choices. Null or false inherits the account setting; a guardrail can only tighten it. */
        public Builder enforceVerifiedZdr(boolean value) {
            Json.put(json, "enforce_verified_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_verified_zdr}. */
        public Builder enforceVerifiedZdrNull() {
            json.put("enforce_verified_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr}. Deprecated. Use enforce_zdr_anthropic, enforce_zdr_openai, enforce_zdr_google, enforce_zdr_xai, and enforce_zdr_other instead. When provided, its value is copied into any of those per-provider fields that are not explicitly specified on the request. */
        @Deprecated
        public Builder enforceZdr(Boolean value) {
            Json.put(json, "enforce_zdr", value);
            return this;
        }

        /** Sets {@code enforce_zdr}. Deprecated. Use enforce_zdr_anthropic, enforce_zdr_openai, enforce_zdr_google, enforce_zdr_xai, and enforce_zdr_other instead. When provided, its value is copied into any of those per-provider fields that are not explicitly specified on the request. */
        @Deprecated
        public Builder enforceZdr(boolean value) {
            Json.put(json, "enforce_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr}. */
        public Builder enforceZdrNull() {
            json.put("enforce_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_anthropic}. Whether to enforce zero data retention for Anthropic models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrAnthropic(Boolean value) {
            Json.put(json, "enforce_zdr_anthropic", value);
            return this;
        }

        /** Sets {@code enforce_zdr_anthropic}. Whether to enforce zero data retention for Anthropic models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrAnthropic(boolean value) {
            Json.put(json, "enforce_zdr_anthropic", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_anthropic}. */
        public Builder enforceZdrAnthropicNull() {
            json.put("enforce_zdr_anthropic", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_google}. Whether to enforce zero data retention for Google models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrGoogle(Boolean value) {
            Json.put(json, "enforce_zdr_google", value);
            return this;
        }

        /** Sets {@code enforce_zdr_google}. Whether to enforce zero data retention for Google models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrGoogle(boolean value) {
            Json.put(json, "enforce_zdr_google", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_google}. */
        public Builder enforceZdrGoogleNull() {
            json.put("enforce_zdr_google", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_openai}. Whether to enforce zero data retention for OpenAI models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrOpenai(Boolean value) {
            Json.put(json, "enforce_zdr_openai", value);
            return this;
        }

        /** Sets {@code enforce_zdr_openai}. Whether to enforce zero data retention for OpenAI models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrOpenai(boolean value) {
            Json.put(json, "enforce_zdr_openai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_openai}. */
        public Builder enforceZdrOpenaiNull() {
            json.put("enforce_zdr_openai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_other}. Whether to enforce zero data retention for models that are not from Anthropic, OpenAI, Google, or xAI. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrOther(Boolean value) {
            Json.put(json, "enforce_zdr_other", value);
            return this;
        }

        /** Sets {@code enforce_zdr_other}. Whether to enforce zero data retention for models that are not from Anthropic, OpenAI, Google, or xAI. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrOther(boolean value) {
            Json.put(json, "enforce_zdr_other", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_other}. */
        public Builder enforceZdrOtherNull() {
            json.put("enforce_zdr_other", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_xai}. Whether to enforce zero data retention for xAI models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrXai(Boolean value) {
            Json.put(json, "enforce_zdr_xai", value);
            return this;
        }

        /** Sets {@code enforce_zdr_xai}. Whether to enforce zero data retention for xAI models. Falls back to enforce_zdr when not provided. */
        public Builder enforceZdrXai(boolean value) {
            Json.put(json, "enforce_zdr_xai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_xai}. */
        public Builder enforceZdrXaiNull() {
            json.put("enforce_zdr_xai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the guardrail */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code ignored_models}. Array of model canonical_slugs to exclude from routing. `["all"]` blocks every model. */
        public Builder ignoredModels(List<String> value) {
            Json.put(json, "ignored_models", value);
            return this;
        }

        /** Sets {@code ignored_models}. Array of model canonical_slugs to exclude from routing. `["all"]` blocks every model. */
        public Builder ignoredModels(String... values) {
            Json.put(json, "ignored_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ignored_models}. Array of model canonical_slugs to exclude from routing. `["all"]` blocks every model. */
        public Builder addIgnoredModel(String value) {
            Json.add(json, "ignored_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignored_models}. */
        public Builder ignoredModelsNull() {
            json.put("ignored_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ignored_providers}. List of provider IDs to exclude from routing */
        public Builder ignoredProviders(List<String> value) {
            Json.put(json, "ignored_providers", value);
            return this;
        }

        /** Sets {@code ignored_providers}. List of provider IDs to exclude from routing */
        public Builder ignoredProviders(String... values) {
            Json.put(json, "ignored_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ignored_providers}. List of provider IDs to exclude from routing */
        public Builder addIgnoredProvider(String value) {
            Json.add(json, "ignored_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignored_providers}. */
        public Builder ignoredProvidersNull() {
            json.put("ignored_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend. */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend. */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_usd}. */
        public Builder limitUsdNull() {
            json.put("limit_usd", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Name of the guardrail */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code reset_interval}.  */
        public Builder resetInterval(GuardrailInterval value) {
            Json.put(json, "reset_interval", value);
            return this;
        }

        /** Sets {@code reset_interval}.  */
        public Builder resetInterval(String value) {
            Json.put(json, "reset_interval", GuardrailInterval.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reset_interval}. */
        public Builder resetIntervalNull() {
            json.put("reset_interval", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of when the guardrail was last updated */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code updated_at}. */
        public Builder updatedAtNull() {
            json.put("updated_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace this guardrail belongs to, or `null` for an unscoped legacy guardrail predating workspaces. Workspace membership organizes the guardrail; it does not apply the guardrail to the workspace's traffic. A `null` value does not mean the default workspace, and does not apply the guardrail across every workspace. */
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

        public Guardrail build() {

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "include_byok_in_budgets");

            Json.require(json, "name");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
