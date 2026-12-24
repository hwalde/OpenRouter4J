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
public final class ImageGenerationStatus extends JsonValue {
    public static final ImageGenerationStatus IN_PROGRESS = of("in_progress");
    public static final ImageGenerationStatus COMPLETED = of("completed");
    public static final ImageGenerationStatus GENERATING = of("generating");
    public static final ImageGenerationStatus FAILED = of("failed");

    private ImageGenerationStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationStatus of(Object raw) {
        return raw == null ? null : new ImageGenerationStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
