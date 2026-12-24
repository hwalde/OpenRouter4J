package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Weight precision the deployment runs at; `unknown` when not stated.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointQuantization extends JsonValue {
    public static final PrivateEndpointQuantization INT4 = of("int4");
    public static final PrivateEndpointQuantization INT8 = of("int8");
    public static final PrivateEndpointQuantization FP4 = of("fp4");
    public static final PrivateEndpointQuantization MXFP4 = of("mxfp4");
    public static final PrivateEndpointQuantization NVFP4 = of("nvfp4");
    public static final PrivateEndpointQuantization FP6 = of("fp6");
    public static final PrivateEndpointQuantization FP8 = of("fp8");
    public static final PrivateEndpointQuantization MXFP8 = of("mxfp8");
    public static final PrivateEndpointQuantization FP16 = of("fp16");
    public static final PrivateEndpointQuantization BF16 = of("bf16");
    public static final PrivateEndpointQuantization FP32 = of("fp32");
    public static final PrivateEndpointQuantization UNKNOWN = of("unknown");

    private PrivateEndpointQuantization(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointQuantization of(Object raw) {
        return raw == null ? null : new PrivateEndpointQuantization(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
