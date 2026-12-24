package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which message roles to scan for prompt injection. Only applies to the regex-prompt-injection builtin. Defaults to all_messages.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PromptInjectionScanScope extends JsonValue {
    public static final PromptInjectionScanScope USER_ONLY = of("user_only");
    public static final PromptInjectionScanScope ALL_MESSAGES = of("all_messages");

    private PromptInjectionScanScope(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PromptInjectionScanScope of(Object raw) {
        return raw == null ? null : new PromptInjectionScanScope(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
