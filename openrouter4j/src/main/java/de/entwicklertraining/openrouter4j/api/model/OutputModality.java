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
public final class OutputModality extends JsonValue {
    public static final OutputModality TEXT = of("text");
    public static final OutputModality IMAGE = of("image");
    public static final OutputModality EMBEDDINGS = of("embeddings");
    public static final OutputModality AUDIO = of("audio");
    public static final OutputModality VIDEO = of("video");
    public static final OutputModality RERANK = of("rerank");
    public static final OutputModality DECISIONS = of("decisions");
    public static final OutputModality SPEECH = of("speech");
    public static final OutputModality TRANSCRIPTION = of("transcription");

    private OutputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputModality of(Object raw) {
        return raw == null ? null : new OutputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
