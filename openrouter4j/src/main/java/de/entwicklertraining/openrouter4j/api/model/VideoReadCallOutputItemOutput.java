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
public final class VideoReadCallOutputItemOutput extends JsonValue {

    private VideoReadCallOutputItemOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadCallOutputItemOutput of(Object raw) {
        return raw == null ? null : new VideoReadCallOutputItemOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code VideoReadResult} form. */
    public static VideoReadCallOutputItemOutput of(VideoReadResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoReadResult}, or {@code null} when it has another form */
    public VideoReadResult asVideoReadResult() {
        return Json.<VideoReadResult>as(raw(), VideoReadResult::matches, VideoReadResult::of);
    }

    /** Creates this value from its {@code String} form. */
    public static VideoReadCallOutputItemOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
