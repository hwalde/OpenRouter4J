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
public final class ImageInputModality extends JsonValue {
    public static final ImageInputModality TEXT = of("text");
    public static final ImageInputModality IMAGE = of("image");
    public static final ImageInputModality FILE = of("file");
    public static final ImageInputModality AUDIO = of("audio");
    public static final ImageInputModality VIDEO = of("video");

    private ImageInputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageInputModality of(Object raw) {
        return raw == null ? null : new ImageInputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
