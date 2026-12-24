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
public final class AnthropicImageMimeType extends JsonValue {
    public static final AnthropicImageMimeType IMAGE_JPEG = of("image/jpeg");
    public static final AnthropicImageMimeType IMAGE_PNG = of("image/png");
    public static final AnthropicImageMimeType IMAGE_GIF = of("image/gif");
    public static final AnthropicImageMimeType IMAGE_WEBP = of("image/webp");

    private AnthropicImageMimeType(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicImageMimeType of(Object raw) {
        return raw == null ? null : new AnthropicImageMimeType(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
