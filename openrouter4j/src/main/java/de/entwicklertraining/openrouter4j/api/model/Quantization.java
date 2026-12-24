package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Quantization extends JsonValue {
    public static final Quantization INT4 = of("int4");
    public static final Quantization INT8 = of("int8");
    public static final Quantization FP4 = of("fp4");
    public static final Quantization MXFP4 = of("mxfp4");
    public static final Quantization NVFP4 = of("nvfp4");
    public static final Quantization FP6 = of("fp6");
    public static final Quantization FP8 = of("fp8");
    public static final Quantization MXFP8 = of("mxfp8");
    public static final Quantization FP16 = of("fp16");
    public static final Quantization BF16 = of("bf16");
    public static final Quantization FP32 = of("fp32");
    public static final Quantization UNKNOWN = of("unknown");

    private Quantization(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Quantization of(Object raw) {
        return raw == null ? null : new Quantization(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
