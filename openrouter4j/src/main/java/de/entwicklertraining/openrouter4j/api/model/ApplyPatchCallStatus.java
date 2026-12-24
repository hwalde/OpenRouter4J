package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Lifecycle state of an `apply_patch_call` output item.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchCallStatus extends JsonValue {
    public static final ApplyPatchCallStatus IN_PROGRESS = of("in_progress");
    public static final ApplyPatchCallStatus COMPLETED = of("completed");

    private ApplyPatchCallStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchCallStatus of(Object raw) {
        return raw == null ? null : new ApplyPatchCallStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
