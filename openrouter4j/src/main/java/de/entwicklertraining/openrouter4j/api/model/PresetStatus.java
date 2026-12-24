package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The status of a preset.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PresetStatus extends JsonValue {
    public static final PresetStatus ACTIVE = of("active");
    public static final PresetStatus DISABLED = of("disabled");
    public static final PresetStatus ARCHIVED = of("archived");

    private PresetStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PresetStatus of(Object raw) {
        return raw == null ? null : new PresetStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
