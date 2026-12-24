package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Why the check failed.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointCheckReason extends JsonValue {
    public static final PrivateEndpointCheckReason DATABASE_ERROR = of("database_error");
    public static final PrivateEndpointCheckReason ENDPOINT_LIMIT_REACHED = of("endpoint_limit_reached");
    public static final PrivateEndpointCheckReason INVALID_BASE_URL = of("invalid_base_url");
    public static final PrivateEndpointCheckReason MODEL_NOT_FOUND = of("model_not_found");
    public static final PrivateEndpointCheckReason PROVIDER_NOT_FOUND = of("provider_not_found");
    public static final PrivateEndpointCheckReason ENDPOINT_NOT_FOUND = of("endpoint_not_found");
    public static final PrivateEndpointCheckReason WORKSPACE_NOT_FOUND = of("workspace_not_found");
    public static final PrivateEndpointCheckReason NO_BYOK_KEY = of("no_byok_key");
    public static final PrivateEndpointCheckReason KEY_DECRYPTION_FAILED = of("key_decryption_failed");
    public static final PrivateEndpointCheckReason UPSTREAM_ERROR = of("upstream_error");
    public static final PrivateEndpointCheckReason INVALID_RESPONSE = of("invalid_response");
    public static final PrivateEndpointCheckReason INVALID_STREAM = of("invalid_stream");
    public static final PrivateEndpointCheckReason MISSING_USAGE = of("missing_usage");
    public static final PrivateEndpointCheckReason MODEL_MISMATCH = of("model_mismatch");
    public static final PrivateEndpointCheckReason NOT_VALIDATED = of("not_validated");
    public static final PrivateEndpointCheckReason VALIDATION_STALE = of("validation_stale");

    private PrivateEndpointCheckReason(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointCheckReason of(Object raw) {
        return raw == null ? null : new PrivateEndpointCheckReason(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
