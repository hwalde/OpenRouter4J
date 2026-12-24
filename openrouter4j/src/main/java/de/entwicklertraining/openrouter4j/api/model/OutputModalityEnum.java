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
public final class OutputModalityEnum extends JsonValue {
    public static final OutputModalityEnum TEXT = of("text");
    public static final OutputModalityEnum IMAGE = of("image");

    private OutputModalityEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputModalityEnum of(Object raw) {
        return raw == null ? null : new OutputModalityEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
