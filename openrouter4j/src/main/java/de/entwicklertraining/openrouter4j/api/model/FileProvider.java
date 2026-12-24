package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Store or read this file on the named provider using your own API key for it. Omit to use OpenRouter storage.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FileProvider extends JsonValue {
    public static final FileProvider OPENAI = of("openai");
    public static final FileProvider ANTHROPIC = of("anthropic");

    private FileProvider(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileProvider of(Object raw) {
        return raw == null ? null : new FileProvider(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
