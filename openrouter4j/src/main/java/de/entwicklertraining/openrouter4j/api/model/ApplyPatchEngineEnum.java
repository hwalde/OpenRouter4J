package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Which apply_patch engine to use. "auto" (default) uses native passthrough when the endpoint advertises native apply_patch support, otherwise falls back to OpenRouter's HITL validator. "native" forces native passthrough — when the endpoint does not support native, the request falls back to HITL. "openrouter" always runs the HITL validator. Native passthrough streams the diff incrementally via `apply_patch_call_operation_diff.delta` events; HITL buffers the diff for atomic delivery as a single delta.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchEngineEnum extends JsonValue {
    public static final ApplyPatchEngineEnum AUTO = of("auto");
    public static final ApplyPatchEngineEnum NATIVE = of("native");
    public static final ApplyPatchEngineEnum OPENROUTER = of("openrouter");

    private ApplyPatchEngineEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchEngineEnum of(Object raw) {
        return raw == null ? null : new ApplyPatchEngineEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
