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
public final class GuardrailModerationPolicyConfig extends JsonValue {

    private GuardrailModerationPolicyConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModerationPolicyConfig of(Object raw) {
        return raw == null ? null : new GuardrailModerationPolicyConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code armor}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailModerationPolicyConfigArmor armor() {
        return get("armor", GuardrailModerationPolicyConfigArmor::of);
    }

    /**
     *
     *
     * @return JSON field {@code broadcast_model_armor_flagged_requests}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broadcastModelArmorFlaggedRequests() {
        return get("broadcast_model_armor_flagged_requests", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code content_filter_blocks_requests}, {@code null} (a list or map: empty) when absent
     */
    public Boolean contentFilterBlocksRequests() {
        return get("content_filter_blocks_requests", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code content_filter_builtins}, {@code null} (a list or map: empty) when absent
     */
    public List<GuardrailModerationPolicyConfigContentFilterBuiltinsItem> contentFilterBuiltins() {
        return getList("content_filter_builtins", Json.list(GuardrailModerationPolicyConfigContentFilterBuiltinsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code content_filter_patterns}, {@code null} (a list or map: empty) when absent
     */
    public List<String> contentFilterPatterns() {
        return getList("content_filter_patterns", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code content_filters}, {@code null} (a list or map: empty) when absent
     */
    public List<GuardrailModerationPolicyConfigContentFiltersItem> contentFilters() {
        return getList("content_filters", Json.list(GuardrailModerationPolicyConfigContentFiltersItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code enable_model_armor_injection_protection}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableModelArmorInjectionProtection() {
        return get("enable_model_armor_injection_protection", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code lakera_injection_protection_mode}, {@code null} (a list or map: empty) when absent
     */
    public String lakeraInjectionProtectionMode() {
        return get("lakera_injection_protection_mode", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model_armor_injection_confidence_level}, {@code null} (a list or map: empty) when absent
     */
    public String modelArmorInjectionConfidenceLevel() {
        return get("model_armor_injection_confidence_level", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model_armor_injection_protection_mode}, {@code null} (a list or map: empty) when absent
     */
    public String modelArmorInjectionProtectionMode() {
        return get("model_armor_injection_protection_mode", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code pii_filters}, {@code null} (a list or map: empty) when absent
     */
    public List<GuardrailModerationPolicyConfigPiiFiltersItem> piiFilters() {
        return getList("pii_filters", Json.list(GuardrailModerationPolicyConfigPiiFiltersItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code platform_image_moderated_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> platformImageModeratedProviders() {
        return getList("platform_image_moderated_providers", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code platform_moderated_providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> platformModeratedProviders() {
        return getList("platform_moderated_providers", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code armor}.  */
        public Builder armor(GuardrailModerationPolicyConfigArmor value) {
            Json.put(json, "armor", value);
            return this;
        }

        /** Sets {@code armor}.  */
        public Builder armor(UnaryOperator<GuardrailModerationPolicyConfigArmor.Builder> spec) {
            Json.put(json, "armor", spec.apply(GuardrailModerationPolicyConfigArmor.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code armor}. */
        public Builder armorNull() {
            json.put("armor", JSONObject.NULL);
            return this;
        }

        /** Sets {@code broadcast_model_armor_flagged_requests}.  */
        public Builder broadcastModelArmorFlaggedRequests(Boolean value) {
            Json.put(json, "broadcast_model_armor_flagged_requests", value);
            return this;
        }

        /** Sets {@code broadcast_model_armor_flagged_requests}.  */
        public Builder broadcastModelArmorFlaggedRequests(boolean value) {
            Json.put(json, "broadcast_model_armor_flagged_requests", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code broadcast_model_armor_flagged_requests}. */
        public Builder broadcastModelArmorFlaggedRequestsNull() {
            json.put("broadcast_model_armor_flagged_requests", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content_filter_blocks_requests}.  */
        public Builder contentFilterBlocksRequests(Boolean value) {
            Json.put(json, "content_filter_blocks_requests", value);
            return this;
        }

        /** Sets {@code content_filter_blocks_requests}.  */
        public Builder contentFilterBlocksRequests(boolean value) {
            Json.put(json, "content_filter_blocks_requests", value);
            return this;
        }

        /** Sets {@code content_filter_builtins}.  */
        public Builder contentFilterBuiltins(List<GuardrailModerationPolicyConfigContentFilterBuiltinsItem> value) {
            Json.put(json, "content_filter_builtins", value);
            return this;
        }

        /** Sets {@code content_filter_builtins}.  */
        public Builder contentFilterBuiltins(GuardrailModerationPolicyConfigContentFilterBuiltinsItem... values) {
            Json.put(json, "content_filter_builtins", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content_filter_builtins}.  */
        public Builder addContentFilterBuiltin(GuardrailModerationPolicyConfigContentFilterBuiltinsItem value) {
            Json.add(json, "content_filter_builtins", value);
            return this;
        }

        /** Adds one entry to {@code content_filter_builtins}.  */
        public Builder addContentFilterBuiltin(UnaryOperator<GuardrailModerationPolicyConfigContentFilterBuiltinsItem.Builder> spec) {
            Json.add(json, "content_filter_builtins", spec.apply(GuardrailModerationPolicyConfigContentFilterBuiltinsItem.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content_filter_builtins}. */
        public Builder contentFilterBuiltinsNull() {
            json.put("content_filter_builtins", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content_filter_patterns}.  */
        public Builder contentFilterPatterns(List<String> value) {
            Json.put(json, "content_filter_patterns", value);
            return this;
        }

        /** Sets {@code content_filter_patterns}.  */
        public Builder contentFilterPatterns(String... values) {
            Json.put(json, "content_filter_patterns", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content_filter_patterns}.  */
        public Builder addContentFilterPattern(String value) {
            Json.add(json, "content_filter_patterns", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content_filter_patterns}. */
        public Builder contentFilterPatternsNull() {
            json.put("content_filter_patterns", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content_filters}.  */
        public Builder contentFilters(List<GuardrailModerationPolicyConfigContentFiltersItem> value) {
            Json.put(json, "content_filters", value);
            return this;
        }

        /** Sets {@code content_filters}.  */
        public Builder contentFilters(GuardrailModerationPolicyConfigContentFiltersItem... values) {
            Json.put(json, "content_filters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content_filters}.  */
        public Builder addContentFilter(GuardrailModerationPolicyConfigContentFiltersItem value) {
            Json.add(json, "content_filters", value);
            return this;
        }

        /** Adds one entry to {@code content_filters}.  */
        public Builder addContentFilter(UnaryOperator<GuardrailModerationPolicyConfigContentFiltersItem.Builder> spec) {
            Json.add(json, "content_filters", spec.apply(GuardrailModerationPolicyConfigContentFiltersItem.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content_filters}. */
        public Builder contentFiltersNull() {
            json.put("content_filters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enable_model_armor_injection_protection}.  */
        public Builder enableModelArmorInjectionProtection(Boolean value) {
            Json.put(json, "enable_model_armor_injection_protection", value);
            return this;
        }

        /** Sets {@code enable_model_armor_injection_protection}.  */
        public Builder enableModelArmorInjectionProtection(boolean value) {
            Json.put(json, "enable_model_armor_injection_protection", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enable_model_armor_injection_protection}. */
        public Builder enableModelArmorInjectionProtectionNull() {
            json.put("enable_model_armor_injection_protection", JSONObject.NULL);
            return this;
        }

        /** Sets {@code lakera_injection_protection_mode}.  */
        public Builder lakeraInjectionProtectionMode(String value) {
            Json.put(json, "lakera_injection_protection_mode", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code lakera_injection_protection_mode}. */
        public Builder lakeraInjectionProtectionModeNull() {
            json.put("lakera_injection_protection_mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_armor_injection_confidence_level}.  */
        public Builder modelArmorInjectionConfidenceLevel(String value) {
            Json.put(json, "model_armor_injection_confidence_level", value);
            return this;
        }

        /** Sets {@code model_armor_injection_protection_mode}.  */
        public Builder modelArmorInjectionProtectionMode(String value) {
            Json.put(json, "model_armor_injection_protection_mode", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_armor_injection_protection_mode}. */
        public Builder modelArmorInjectionProtectionModeNull() {
            json.put("model_armor_injection_protection_mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pii_filters}.  */
        public Builder piiFilters(List<GuardrailModerationPolicyConfigPiiFiltersItem> value) {
            Json.put(json, "pii_filters", value);
            return this;
        }

        /** Sets {@code pii_filters}.  */
        public Builder piiFilters(GuardrailModerationPolicyConfigPiiFiltersItem... values) {
            Json.put(json, "pii_filters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code pii_filters}.  */
        public Builder addPiiFilter(GuardrailModerationPolicyConfigPiiFiltersItem value) {
            Json.add(json, "pii_filters", value);
            return this;
        }

        /** Adds one entry to {@code pii_filters}.  */
        public Builder addPiiFilter(UnaryOperator<GuardrailModerationPolicyConfigPiiFiltersItem.Builder> spec) {
            Json.add(json, "pii_filters", spec.apply(GuardrailModerationPolicyConfigPiiFiltersItem.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code pii_filters}. */
        public Builder piiFiltersNull() {
            json.put("pii_filters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code platform_image_moderated_providers}.  */
        public Builder platformImageModeratedProviders(List<String> value) {
            Json.put(json, "platform_image_moderated_providers", value);
            return this;
        }

        /** Sets {@code platform_image_moderated_providers}.  */
        public Builder platformImageModeratedProviders(String... values) {
            Json.put(json, "platform_image_moderated_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code platform_image_moderated_providers}.  */
        public Builder addPlatformImageModeratedProvider(String value) {
            Json.add(json, "platform_image_moderated_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code platform_image_moderated_providers}. */
        public Builder platformImageModeratedProvidersNull() {
            json.put("platform_image_moderated_providers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code platform_moderated_providers}.  */
        public Builder platformModeratedProviders(List<String> value) {
            Json.put(json, "platform_moderated_providers", value);
            return this;
        }

        /** Sets {@code platform_moderated_providers}.  */
        public Builder platformModeratedProviders(String... values) {
            Json.put(json, "platform_moderated_providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code platform_moderated_providers}.  */
        public Builder addPlatformModeratedProvider(String value) {
            Json.add(json, "platform_moderated_providers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code platform_moderated_providers}. */
        public Builder platformModeratedProvidersNull() {
            json.put("platform_moderated_providers", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailModerationPolicyConfig build() {

            return of(Json.copy(json));
        }
    }
}
