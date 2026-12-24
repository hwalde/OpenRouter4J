package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A timestamp detail level for verbose_json transcription responses.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTTimestampGranularity extends JsonValue {
    public static final STTTimestampGranularity WORD = of("word");
    public static final STTTimestampGranularity SEGMENT = of("segment");

    private STTTimestampGranularity(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTTimestampGranularity of(Object raw) {
        return raw == null ? null : new STTTimestampGranularity(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
