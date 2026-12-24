package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tokenizer type used by the model
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelGroup extends JsonValue {
    public static final ModelGroup ROUTER = of("Router");
    public static final ModelGroup MEDIA = of("Media");
    public static final ModelGroup OTHER = of("Other");
    public static final ModelGroup GPT = of("GPT");
    public static final ModelGroup CLAUDE = of("Claude");
    public static final ModelGroup GEMINI = of("Gemini");
    public static final ModelGroup GEMMA = of("Gemma");
    public static final ModelGroup GROK = of("Grok");
    public static final ModelGroup COHERE = of("Cohere");
    public static final ModelGroup NOVA = of("Nova");
    public static final ModelGroup QWEN = of("Qwen");
    public static final ModelGroup YI = of("Yi");
    public static final ModelGroup DEEPSEEK = of("DeepSeek");
    public static final ModelGroup MISTRAL = of("Mistral");
    public static final ModelGroup LLAMA2 = of("Llama2");
    public static final ModelGroup LLAMA3 = of("Llama3");
    public static final ModelGroup LLAMA4 = of("Llama4");
    public static final ModelGroup PALM = of("PaLM");
    public static final ModelGroup RWKV = of("RWKV");
    public static final ModelGroup QWEN3 = of("Qwen3");

    private ModelGroup(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelGroup of(Object raw) {
        return raw == null ? null : new ModelGroup(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
