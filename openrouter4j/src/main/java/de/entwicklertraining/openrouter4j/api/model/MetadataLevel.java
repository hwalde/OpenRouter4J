package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Opt-in level for surfacing routing metadata on the response under `openrouter_metadata`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MetadataLevel extends JsonValue {
    public static final MetadataLevel DISABLED = of("disabled");
    public static final MetadataLevel ENABLED = of("enabled");

    private MetadataLevel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MetadataLevel of(Object raw) {
        return raw == null ? null : new MetadataLevel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
