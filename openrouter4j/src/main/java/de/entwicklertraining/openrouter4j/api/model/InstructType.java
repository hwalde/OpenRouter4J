package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Instruction format type
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InstructType extends JsonValue {
    public static final InstructType NONE = of("none");
    public static final InstructType AIROBOROS = of("airoboros");
    public static final InstructType ALPACA = of("alpaca");
    public static final InstructType ALPACA_MODIF = of("alpaca-modif");
    public static final InstructType CHATML = of("chatml");
    public static final InstructType CLAUDE = of("claude");
    public static final InstructType CODE_LLAMA = of("code-llama");
    public static final InstructType GEMMA = of("gemma");
    public static final InstructType LLAMA2 = of("llama2");
    public static final InstructType LLAMA3 = of("llama3");
    public static final InstructType MISTRAL = of("mistral");
    public static final InstructType NEMOTRON = of("nemotron");
    public static final InstructType NEURAL = of("neural");
    public static final InstructType OPENCHAT = of("openchat");
    public static final InstructType PHI3 = of("phi3");
    public static final InstructType RWKV = of("rwkv");
    public static final InstructType VICUNA = of("vicuna");
    public static final InstructType ZEPHYR = of("zephyr");
    public static final InstructType DEEPSEEK_R1 = of("deepseek-r1");
    public static final InstructType DEEPSEEK_V3_1 = of("deepseek-v3.1");
    public static final InstructType QWQ = of("qwq");
    public static final InstructType QWEN3 = of("qwen3");

    private InstructType(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InstructType of(Object raw) {
        return raw == null ? null : new InstructType(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
