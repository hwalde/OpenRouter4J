package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Selects the reasoning mode. `standard` is the default; `pro` engages deeper reasoning on models that support it, billed at standard token rates. Only supported by OpenAI GPT-5.6 and newer.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningMode extends JsonValue {
    public static final ReasoningMode STANDARD = of("standard");
    public static final ReasoningMode PRO = of("pro");

    private ReasoningMode(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningMode of(Object raw) {
        return raw == null ? null : new ReasoningMode(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
