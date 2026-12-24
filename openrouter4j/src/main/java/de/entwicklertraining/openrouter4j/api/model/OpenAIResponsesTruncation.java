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
public final class OpenAIResponsesTruncation extends JsonValue {
    public static final OpenAIResponsesTruncation AUTO = of("auto");
    public static final OpenAIResponsesTruncation DISABLED = of("disabled");

    private OpenAIResponsesTruncation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesTruncation of(Object raw) {
        return raw == null ? null : new OpenAIResponsesTruncation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
