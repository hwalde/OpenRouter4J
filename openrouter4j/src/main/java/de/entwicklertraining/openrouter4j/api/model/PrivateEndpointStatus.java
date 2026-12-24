package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Lifecycle state. `draft` endpoints are not routable until validated and activated; `disabled` endpoints are activated but temporarily not routable.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointStatus extends JsonValue {
    public static final PrivateEndpointStatus DRAFT = of("draft");
    public static final PrivateEndpointStatus ACTIVE = of("active");
    public static final PrivateEndpointStatus DISABLED = of("disabled");

    private PrivateEndpointStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointStatus of(Object raw) {
        return raw == null ? null : new PrivateEndpointStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
