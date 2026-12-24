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
public final class GuardrailModerationPolicyConfigArmor extends JsonValue {

    private GuardrailModerationPolicyConfigArmor(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModerationPolicyConfigArmor of(Object raw) {
        return raw == null ? null : new GuardrailModerationPolicyConfigArmor(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code classifier_context}, {@code null} (a list or map: empty) when absent
     */
    public ArmorContext classifierContext() {
        return get("classifier_context", ArmorContext::of);
    }

    /**
     * `enforce` withholds blocked calls; `audit` evaluates and reports the same verdicts without withholding any calls, regardless of `on_error`. Default `enforce`.
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public String mode() {
        return get("mode", Json::string);
    }

    /**
     * When the classifier cannot answer (timeout, upstream error, context too long) the call is reported `unavailable`; `block` rejects it and `log` releases it. Default `block`.
     *
     * @return JSON field {@code on_error}, {@code null} (a list or map: empty) when absent
     */
    public String onError() {
        return get("on_error", Json::string);
    }

    /**
     * Prepend Claude Code's built-in auto-mode rule set (1 hard-deny, 72 soft-deny, 17 allow, 21 environment slots) ahead of every configured rule. Defaults to true on the Anthropic Messages API and false elsewhere.
     *
     * @return JSON field {@code use_cc_style_default_rules}, {@code null} (a list or map: empty) when absent
     */
    public Boolean useCcStyleDefaultRules() {
        return get("use_cc_style_default_rules", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code classifier_context}.  */
        public Builder classifierContext(ArmorContext value) {
            Json.put(json, "classifier_context", value);
            return this;
        }

        /** Sets {@code classifier_context}.  */
        public Builder classifierContext(UnaryOperator<ArmorContext.Builder> spec) {
            Json.put(json, "classifier_context", spec.apply(ArmorContext.builder()).build());
            return this;
        }

        /** Sets {@code mode}. `enforce` withholds blocked calls; `audit` evaluates and reports the same verdicts without withholding any calls, regardless of `on_error`. Default `enforce`. */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sets {@code on_error}. When the classifier cannot answer (timeout, upstream error, context too long) the call is reported `unavailable`; `block` rejects it and `log` releases it. Default `block`. */
        public Builder onError(String value) {
            Json.put(json, "on_error", value);
            return this;
        }

        /** Sets {@code use_cc_style_default_rules}. Prepend Claude Code's built-in auto-mode rule set (1 hard-deny, 72 soft-deny, 17 allow, 21 environment slots) ahead of every configured rule. Defaults to true on the Anthropic Messages API and false elsewhere. */
        public Builder useCcStyleDefaultRules(Boolean value) {
            Json.put(json, "use_cc_style_default_rules", value);
            return this;
        }

        /** Sets {@code use_cc_style_default_rules}. Prepend Claude Code's built-in auto-mode rule set (1 hard-deny, 72 soft-deny, 17 allow, 21 environment slots) ahead of every configured rule. Defaults to true on the Anthropic Messages API and false elsewhere. */
        public Builder useCcStyleDefaultRules(boolean value) {
            Json.put(json, "use_cc_style_default_rules", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailModerationPolicyConfigArmor build() {

            return of(Json.copy(json));
        }
    }
}
