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
public final class VideoMetadataCallOutputItemOutput extends JsonValue {

    private VideoMetadataCallOutputItemOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoMetadataCallOutputItemOutput of(Object raw) {
        return raw == null ? null : new VideoMetadataCallOutputItemOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code VideoMetadata} form. */
    public static VideoMetadataCallOutputItemOutput of(VideoMetadata value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoMetadata}, or {@code null} when it has another form */
    public VideoMetadata asVideoMetadata() {
        return Json.<VideoMetadata>as(raw(), VideoMetadata::matches, VideoMetadata::of);
    }

    /** Creates this value from its {@code String} form. */
    public static VideoMetadataCallOutputItemOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
