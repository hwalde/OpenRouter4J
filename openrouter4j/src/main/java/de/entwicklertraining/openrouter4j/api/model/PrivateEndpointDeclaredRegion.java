package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Where you attest this deployment processes data. `global` means not regional; `null` means undeclared.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointDeclaredRegion extends JsonValue {
    public static final PrivateEndpointDeclaredRegion GLOBAL = of("global");
    public static final PrivateEndpointDeclaredRegion EUROPE = of("europe");
    public static final PrivateEndpointDeclaredRegion US = of("us");

    private PrivateEndpointDeclaredRegion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointDeclaredRegion of(Object raw) {
        return raw == null ? null : new PrivateEndpointDeclaredRegion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
