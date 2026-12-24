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
public final class InputModality extends JsonValue {
    public static final InputModality TEXT = of("text");
    public static final InputModality IMAGE = of("image");
    public static final InputModality FILE = of("file");
    public static final InputModality AUDIO = of("audio");
    public static final InputModality VIDEO = of("video");

    private InputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputModality of(Object raw) {
        return raw == null ? null : new InputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
