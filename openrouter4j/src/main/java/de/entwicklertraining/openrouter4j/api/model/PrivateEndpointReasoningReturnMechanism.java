package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Where the upstream puts reasoning tokens in its response: `reasoning` and `reasoning-content` are response fields, `content-string` is inline in the message, `none` returns no reasoning. `null` uses the provider default.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointReasoningReturnMechanism extends JsonValue {
    public static final PrivateEndpointReasoningReturnMechanism CONTENT_STRING = of("content-string");
    public static final PrivateEndpointReasoningReturnMechanism REASONING_CONTENT = of("reasoning-content");
    public static final PrivateEndpointReasoningReturnMechanism REASONING = of("reasoning");
    public static final PrivateEndpointReasoningReturnMechanism NONE = of("none");

    private PrivateEndpointReasoningReturnMechanism(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointReasoningReturnMechanism of(Object raw) {
        return raw == null ? null : new PrivateEndpointReasoningReturnMechanism(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
