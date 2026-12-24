package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Controls which reasoning is available to the model. `auto` uses the model default (same as omitting); `all_turns` includes reasoning from earlier turns passed in input; `current_turn` limits to the current turn only. Only supported by OpenAI GPT-5.6 and newer.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningContext extends JsonValue {
    public static final ReasoningContext AUTO = of("auto");
    public static final ReasoningContext ALL_TURNS = of("all_turns");
    public static final ReasoningContext CURRENT_TURN = of("current_turn");

    private ReasoningContext(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningContext of(Object raw) {
        return raw == null ? null : new ReasoningContext(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
