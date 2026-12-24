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
public final class ImageOutputModality extends JsonValue {
    public static final ImageOutputModality TEXT = of("text");
    public static final ImageOutputModality IMAGE = of("image");
    public static final ImageOutputModality EMBEDDINGS = of("embeddings");
    public static final ImageOutputModality AUDIO = of("audio");
    public static final ImageOutputModality VIDEO = of("video");
    public static final ImageOutputModality RERANK = of("rerank");
    public static final ImageOutputModality DECISIONS = of("decisions");
    public static final ImageOutputModality SPEECH = of("speech");
    public static final ImageOutputModality TRANSCRIPTION = of("transcription");

    private ImageOutputModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageOutputModality of(Object raw) {
        return raw == null ? null : new ImageOutputModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
