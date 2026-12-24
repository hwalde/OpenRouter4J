package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Evaluates every client tool call the model emits against a rule stack (hard-deny, soft-deny, allow) before it reaches the caller. The stack merges the workspace guardrail, this plugin, and any Anthropic `safeguards`; on endpoints that support Anthropic's `dangerous-tool-use` beta the evaluation is native, elsewhere it is one decisions call per tool call. Evaluation is not billed during the beta. Verdicts are reported as `safeguard_results`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ArmorPlugin extends JsonValue {

    private ArmorPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorPlugin of(Object raw) {
        return raw == null ? null : new ArmorPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "armor") && raw != null;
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
     * Set to false to disable Armor for this request. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     * Run provider-native server tools (web search, code execution, ...) through the agent loop so Armor evaluates them too. Defaults to false: native passthrough stands and such calls are reported `skipped`.
     *
     * @return JSON field {@code evaluate_native_tools}, {@code null} (a list or map: empty) when absent
     */
    public Boolean evaluateNativeTools() {
        return get("evaluate_native_tools", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
     * How a blocked call reaches the caller. `text` (the default): the call is withheld and an `&lt;openrouter_armor_blocked&gt;` marker stands in assistant text. `custom_item` (Responses API only): the call is withheld and an `openrouter:armor_blocked` output item carries its id, name, arguments and the rule that fired. `claude_code_compatibility` (Messages API only; the default when the request carries a `dangerous_tool_use` safeguard, i.e. the client speaks Claude Code's protocol): the `tool_use` stays in `content[]` and the verdict is `flagged` in `safeguard_results`, so the client withholds execution and writes the error tool result as under the native classifier. Under `text` and `custom_item` the model received a failure result in the loop and continued in the same request; under `claude_code_compatibility` the turn ends on the flagged call and the model continues on the next request, after the client's denial.
     *
     * @return JSON field {@code output_mode}, {@code null} (a list or map: empty) when absent
     */
    public String outputMode() {
        return get("output_mode", Json::string);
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
            json.put("id", "armor");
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

        /** Sets {@code enabled}. Set to false to disable Armor for this request. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable Armor for this request. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code evaluate_native_tools}. Run provider-native server tools (web search, code execution, ...) through the agent loop so Armor evaluates them too. Defaults to false: native passthrough stands and such calls are reported `skipped`. */
        public Builder evaluateNativeTools(Boolean value) {
            Json.put(json, "evaluate_native_tools", value);
            return this;
        }

        /** Sets {@code evaluate_native_tools}. Run provider-native server tools (web search, code execution, ...) through the agent loop so Armor evaluates them too. Defaults to false: native passthrough stands and such calls are reported `skipped`. */
        public Builder evaluateNativeTools(boolean value) {
            Json.put(json, "evaluate_native_tools", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        /** Sets {@code output_mode}. How a blocked call reaches the caller. `text` (the default): the call is withheld and an `&lt;openrouter_armor_blocked&gt;` marker stands in assistant text. `custom_item` (Responses API only): the call is withheld and an `openrouter:armor_blocked` output item carries its id, name, arguments and the rule that fired. `claude_code_compatibility` (Messages API only; the default when the request carries a `dangerous_tool_use` safeguard, i.e. the client speaks Claude Code's protocol): the `tool_use` stays in `content[]` and the verdict is `flagged` in `safeguard_results`, so the client withholds execution and writes the error tool result as under the native classifier. Under `text` and `custom_item` the model received a failure result in the loop and continued in the same request; under `claude_code_compatibility` the turn ends on the flagged call and the model continues on the next request, after the client's denial. */
        public Builder outputMode(String value) {
            Json.put(json, "output_mode", value);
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

        public ArmorPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
