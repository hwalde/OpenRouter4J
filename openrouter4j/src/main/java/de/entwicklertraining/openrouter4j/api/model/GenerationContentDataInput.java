package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The input to the generation — either a prompt string or an array of messages
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationContentDataInput extends JsonValue {

    private GenerationContentDataInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentDataInput of(Object raw) {
        return raw == null ? null : new GenerationContentDataInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code GenerationContentDataInputWithPrompt} form. */
    public static GenerationContentDataInput of(GenerationContentDataInputWithPrompt value) {
        return of((Object) value);
    }

    /** @return this value as {@code GenerationContentDataInputWithPrompt}, or {@code null} when it has another form */
    public GenerationContentDataInputWithPrompt asGenerationContentDataInputWithPrompt() {
        return Json.<GenerationContentDataInputWithPrompt>as(raw(), GenerationContentDataInputWithPrompt::matches, GenerationContentDataInputWithPrompt::of);
    }

    /** Creates this value from its {@code GenerationContentDataInputWithMessages} form. */
    public static GenerationContentDataInput of(GenerationContentDataInputWithMessages value) {
        return of((Object) value);
    }

    /** @return this value as {@code GenerationContentDataInputWithMessages}, or {@code null} when it has another form */
    public GenerationContentDataInputWithMessages asGenerationContentDataInputWithMessages() {
        return Json.<GenerationContentDataInputWithMessages>as(raw(), GenerationContentDataInputWithMessages::matches, GenerationContentDataInputWithMessages::of);
    }
}
