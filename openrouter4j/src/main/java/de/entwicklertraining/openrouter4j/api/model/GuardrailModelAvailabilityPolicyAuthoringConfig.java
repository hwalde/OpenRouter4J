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
public final class GuardrailModelAvailabilityPolicyAuthoringConfig extends JsonValue {

    private GuardrailModelAvailabilityPolicyAuthoringConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModelAvailabilityPolicyAuthoringConfig of(Object raw) {
        return raw == null ? null : new GuardrailModelAvailabilityPolicyAuthoringConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allow_provisional_providers}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowProvisionalProviders() {
        return get("allow_provisional_providers", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code allow_safety_retention_google}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionGoogle() {
        return get("allow_safety_retention_google", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code allow_safety_retention_openai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionOpenai() {
        return get("allow_safety_retention_openai", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code allow_safety_retention_other}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowSafetyRetentionOther() {
        return get("allow_safety_retention_other", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code allowed_data_regions}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedDataRegions() {
        return getList("allowed_data_regions", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code allowed_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedModels() {
        return getList("allowed_models", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code allowed_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedProviders() {
        return getList("allowed_providers", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code enable_free_model_publication}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableFreeModelPublication() {
        return get("enable_free_model_publication", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enable_free_model_training}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableFreeModelTraining() {
        return get("enable_free_model_training", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enable_paid_model_training}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enablePaidModelTraining() {
        return get("enable_paid_model_training", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_first_party_harness_models}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceFirstPartyHarnessModels() {
        return get("enforce_first_party_harness_models", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_verified_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceVerifiedZdr() {
        return get("enforce_verified_zdr", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdr() {
        return get("enforce_zdr", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr_anthropic}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrAnthropic() {
        return get("enforce_zdr_anthropic", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr_google}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrGoogle() {
        return get("enforce_zdr_google", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr_openai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrOpenai() {
        return get("enforce_zdr_openai", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr_other}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrOther() {
        return get("enforce_zdr_other", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code enforce_zdr_xai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enforceZdrXai() {
        return get("enforce_zdr_xai", Json::bool);
    }

    /**
     * Model identifiers to exclude from routing (slug or canonical_slug accepted). `["all"]` blocks every model wherever this policy applies; `all` must be the only entry.
     *
     * @return JSON field {@code ignored_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ignoredModels() {
        return getList("ignored_models", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code ignored_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ignoredProviders() {
        return getList("ignored_providers", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code platform_banned_authors}, {@code null} (a list or map: empty) when absent
     */
    public List<String> platformBannedAuthors() {
        return getList("platform_banned_authors", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code platform_banned_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> platformBannedModels() {
        return getList("platform_banned_models", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code platform_banned_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> platformBannedProviders() {
        return getList("platform_banned_providers", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code require_eu_data_region}, {@code null} (a list or map: empty) when absent
     */
    public Boolean requireEuDataRegion() {
        return get("require_eu_data_region", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allow_provisional_providers}.  */
        public Builder allowProvisionalProviders(Boolean value) {
            Json.put(json, "allow_provisional_providers", value);
            return this;
        }

        /** Sets {@code allow_provisional_providers}.  */
        public Builder allowProvisionalProviders(boolean value) {
            Json.put(json, "allow_provisional_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_provisional_providers}. */
        public Builder allowProvisionalProvidersNull() {
            json.put("allow_provisional_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_google}.  */
        public Builder allowSafetyRetentionGoogle(Boolean value) {
            Json.put(json, "allow_safety_retention_google", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_google}.  */
        public Builder allowSafetyRetentionGoogle(boolean value) {
            Json.put(json, "allow_safety_retention_google", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_google}. */
        public Builder allowSafetyRetentionGoogleNull() {
            json.put("allow_safety_retention_google", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_openai}.  */
        public Builder allowSafetyRetentionOpenai(Boolean value) {
            Json.put(json, "allow_safety_retention_openai", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_openai}.  */
        public Builder allowSafetyRetentionOpenai(boolean value) {
            Json.put(json, "allow_safety_retention_openai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_openai}. */
        public Builder allowSafetyRetentionOpenaiNull() {
            json.put("allow_safety_retention_openai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allow_safety_retention_other}.  */
        public Builder allowSafetyRetentionOther(Boolean value) {
            Json.put(json, "allow_safety_retention_other", value);
            return this;
        }

        /** Sets {@code allow_safety_retention_other}.  */
        public Builder allowSafetyRetentionOther(boolean value) {
            Json.put(json, "allow_safety_retention_other", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allow_safety_retention_other}. */
        public Builder allowSafetyRetentionOtherNull() {
            json.put("allow_safety_retention_other", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_data_regions}.  */
        public Builder allowedDataRegions(List<String> value) {
            Json.put(json, "allowed_data_regions", value);
            return this;
        }

        /** Sets {@code allowed_data_regions}.  */
        public Builder allowedDataRegions(String... values) {
            Json.put(json, "allowed_data_regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_data_regions}.  */
        public Builder addAllowedDataRegion(String value) {
            Json.add(json, "allowed_data_regions", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_data_regions}. */
        public Builder allowedDataRegionsNull() {
            json.put("allowed_data_regions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_models}.  */
        public Builder allowedModels(List<String> value) {
            Json.put(json, "allowed_models", value);
            return this;
        }

        /** Sets {@code allowed_models}.  */
        public Builder allowedModels(String... values) {
            Json.put(json, "allowed_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_models}.  */
        public Builder addAllowedModel(String value) {
            Json.add(json, "allowed_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_models}. */
        public Builder allowedModelsNull() {
            json.put("allowed_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code allowed_providers}.  */
        public Builder allowedProviders(List<String> value) {
            Json.put(json, "allowed_providers", value);
            return this;
        }

        /** Sets {@code allowed_providers}.  */
        public Builder allowedProviders(String... values) {
            Json.put(json, "allowed_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_providers}.  */
        public Builder addAllowedProvider(String value) {
            Json.add(json, "allowed_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_providers}. */
        public Builder allowedProvidersNull() {
            json.put("allowed_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_free_model_publication}.  */
        public Builder enableFreeModelPublication(Boolean value) {
            Json.put(json, "enable_free_model_publication", value);
            return this;
        }

        /** Sets {@code enable_free_model_publication}.  */
        public Builder enableFreeModelPublication(boolean value) {
            Json.put(json, "enable_free_model_publication", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_free_model_publication}. */
        public Builder enableFreeModelPublicationNull() {
            json.put("enable_free_model_publication", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_free_model_training}.  */
        public Builder enableFreeModelTraining(Boolean value) {
            Json.put(json, "enable_free_model_training", value);
            return this;
        }

        /** Sets {@code enable_free_model_training}.  */
        public Builder enableFreeModelTraining(boolean value) {
            Json.put(json, "enable_free_model_training", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_free_model_training}. */
        public Builder enableFreeModelTrainingNull() {
            json.put("enable_free_model_training", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_paid_model_training}.  */
        public Builder enablePaidModelTraining(Boolean value) {
            Json.put(json, "enable_paid_model_training", value);
            return this;
        }

        /** Sets {@code enable_paid_model_training}.  */
        public Builder enablePaidModelTraining(boolean value) {
            Json.put(json, "enable_paid_model_training", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_paid_model_training}. */
        public Builder enablePaidModelTrainingNull() {
            json.put("enable_paid_model_training", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_first_party_harness_models}.  */
        public Builder enforceFirstPartyHarnessModels(Boolean value) {
            Json.put(json, "enforce_first_party_harness_models", value);
            return this;
        }

        /** Sets {@code enforce_first_party_harness_models}.  */
        public Builder enforceFirstPartyHarnessModels(boolean value) {
            Json.put(json, "enforce_first_party_harness_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_first_party_harness_models}. */
        public Builder enforceFirstPartyHarnessModelsNull() {
            json.put("enforce_first_party_harness_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_verified_zdr}.  */
        public Builder enforceVerifiedZdr(Boolean value) {
            Json.put(json, "enforce_verified_zdr", value);
            return this;
        }

        /** Sets {@code enforce_verified_zdr}.  */
        public Builder enforceVerifiedZdr(boolean value) {
            Json.put(json, "enforce_verified_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_verified_zdr}. */
        public Builder enforceVerifiedZdrNull() {
            json.put("enforce_verified_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr}.  */
        public Builder enforceZdr(Boolean value) {
            Json.put(json, "enforce_zdr", value);
            return this;
        }

        /** Sets {@code enforce_zdr}.  */
        public Builder enforceZdr(boolean value) {
            Json.put(json, "enforce_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr}. */
        public Builder enforceZdrNull() {
            json.put("enforce_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_anthropic}.  */
        public Builder enforceZdrAnthropic(Boolean value) {
            Json.put(json, "enforce_zdr_anthropic", value);
            return this;
        }

        /** Sets {@code enforce_zdr_anthropic}.  */
        public Builder enforceZdrAnthropic(boolean value) {
            Json.put(json, "enforce_zdr_anthropic", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_anthropic}. */
        public Builder enforceZdrAnthropicNull() {
            json.put("enforce_zdr_anthropic", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_google}.  */
        public Builder enforceZdrGoogle(Boolean value) {
            Json.put(json, "enforce_zdr_google", value);
            return this;
        }

        /** Sets {@code enforce_zdr_google}.  */
        public Builder enforceZdrGoogle(boolean value) {
            Json.put(json, "enforce_zdr_google", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_google}. */
        public Builder enforceZdrGoogleNull() {
            json.put("enforce_zdr_google", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_openai}.  */
        public Builder enforceZdrOpenai(Boolean value) {
            Json.put(json, "enforce_zdr_openai", value);
            return this;
        }

        /** Sets {@code enforce_zdr_openai}.  */
        public Builder enforceZdrOpenai(boolean value) {
            Json.put(json, "enforce_zdr_openai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_openai}. */
        public Builder enforceZdrOpenaiNull() {
            json.put("enforce_zdr_openai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_other}.  */
        public Builder enforceZdrOther(Boolean value) {
            Json.put(json, "enforce_zdr_other", value);
            return this;
        }

        /** Sets {@code enforce_zdr_other}.  */
        public Builder enforceZdrOther(boolean value) {
            Json.put(json, "enforce_zdr_other", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_other}. */
        public Builder enforceZdrOtherNull() {
            json.put("enforce_zdr_other", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enforce_zdr_xai}.  */
        public Builder enforceZdrXai(Boolean value) {
            Json.put(json, "enforce_zdr_xai", value);
            return this;
        }

        /** Sets {@code enforce_zdr_xai}.  */
        public Builder enforceZdrXai(boolean value) {
            Json.put(json, "enforce_zdr_xai", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enforce_zdr_xai}. */
        public Builder enforceZdrXaiNull() {
            json.put("enforce_zdr_xai", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ignored_models}. Model identifiers to exclude from routing (slug or canonical_slug accepted). `["all"]` blocks every model wherever this policy applies; `all` must be the only entry. */
        public Builder ignoredModels(List<String> value) {
            Json.put(json, "ignored_models", value);
            return this;
        }

        /** Sets {@code ignored_models}. Model identifiers to exclude from routing (slug or canonical_slug accepted). `["all"]` blocks every model wherever this policy applies; `all` must be the only entry. */
        public Builder ignoredModels(String... values) {
            Json.put(json, "ignored_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ignored_models}. Model identifiers to exclude from routing (slug or canonical_slug accepted). `["all"]` blocks every model wherever this policy applies; `all` must be the only entry. */
        public Builder addIgnoredModel(String value) {
            Json.add(json, "ignored_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignored_models}. */
        public Builder ignoredModelsNull() {
            json.put("ignored_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ignored_providers}.  */
        public Builder ignoredProviders(List<String> value) {
            Json.put(json, "ignored_providers", value);
            return this;
        }

        /** Sets {@code ignored_providers}.  */
        public Builder ignoredProviders(String... values) {
            Json.put(json, "ignored_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ignored_providers}.  */
        public Builder addIgnoredProvider(String value) {
            Json.add(json, "ignored_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ignored_providers}. */
        public Builder ignoredProvidersNull() {
            json.put("ignored_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code platform_banned_authors}.  */
        public Builder platformBannedAuthors(List<String> value) {
            Json.put(json, "platform_banned_authors", value);
            return this;
        }

        /** Sets {@code platform_banned_authors}.  */
        public Builder platformBannedAuthors(String... values) {
            Json.put(json, "platform_banned_authors", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code platform_banned_authors}.  */
        public Builder addPlatformBannedAuthor(String value) {
            Json.add(json, "platform_banned_authors", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code platform_banned_authors}. */
        public Builder platformBannedAuthorsNull() {
            json.put("platform_banned_authors", JSONObject.NULL);
            return this;
        }

        /** Sets {@code platform_banned_models}.  */
        public Builder platformBannedModels(List<String> value) {
            Json.put(json, "platform_banned_models", value);
            return this;
        }

        /** Sets {@code platform_banned_models}.  */
        public Builder platformBannedModels(String... values) {
            Json.put(json, "platform_banned_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code platform_banned_models}.  */
        public Builder addPlatformBannedModel(String value) {
            Json.add(json, "platform_banned_models", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code platform_banned_models}. */
        public Builder platformBannedModelsNull() {
            json.put("platform_banned_models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code platform_banned_providers}.  */
        public Builder platformBannedProviders(List<String> value) {
            Json.put(json, "platform_banned_providers", value);
            return this;
        }

        /** Sets {@code platform_banned_providers}.  */
        public Builder platformBannedProviders(String... values) {
            Json.put(json, "platform_banned_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code platform_banned_providers}.  */
        public Builder addPlatformBannedProvider(String value) {
            Json.add(json, "platform_banned_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code platform_banned_providers}. */
        public Builder platformBannedProvidersNull() {
            json.put("platform_banned_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code require_eu_data_region}.  */
        public Builder requireEuDataRegion(Boolean value) {
            Json.put(json, "require_eu_data_region", value);
            return this;
        }

        /** Sets {@code require_eu_data_region}.  */
        public Builder requireEuDataRegion(boolean value) {
            Json.put(json, "require_eu_data_region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code require_eu_data_region}. */
        public Builder requireEuDataRegionNull() {
            json.put("require_eu_data_region", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailModelAvailabilityPolicyAuthoringConfig build() {

            return of(Json.copy(json));
        }
    }
}
