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
public final class ImageStreamingResponseData extends JsonValue {

    private ImageStreamingResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageStreamingResponseData of(Object raw) {
        return raw == null ? null : new ImageStreamingResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ImageGenPartialImageEvent} form. */
    public static ImageStreamingResponseData of(ImageGenPartialImageEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenPartialImageEvent}, or {@code null} when it has another form */
    public ImageGenPartialImageEvent asImageGenPartialImageEvent() {
        return Json.<ImageGenPartialImageEvent>as(raw(), ImageGenPartialImageEvent::matches, ImageGenPartialImageEvent::of);
    }

    /** Creates this value from its {@code ImageGenTextChunkEvent} form. */
    public static ImageStreamingResponseData of(ImageGenTextChunkEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenTextChunkEvent}, or {@code null} when it has another form */
    public ImageGenTextChunkEvent asImageGenTextChunkEvent() {
        return Json.<ImageGenTextChunkEvent>as(raw(), ImageGenTextChunkEvent::matches, ImageGenTextChunkEvent::of);
    }

    /** Creates this value from its {@code ImageGenCompletedEvent} form. */
    public static ImageStreamingResponseData of(ImageGenCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenCompletedEvent}, or {@code null} when it has another form */
    public ImageGenCompletedEvent asImageGenCompletedEvent() {
        return Json.<ImageGenCompletedEvent>as(raw(), ImageGenCompletedEvent::matches, ImageGenCompletedEvent::of);
    }

    /** Creates this value from its {@code ImageGenStreamErrorEvent} form. */
    public static ImageStreamingResponseData of(ImageGenStreamErrorEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenStreamErrorEvent}, or {@code null} when it has another form */
    public ImageGenStreamErrorEvent asImageGenStreamErrorEvent() {
        return Json.<ImageGenStreamErrorEvent>as(raw(), ImageGenStreamErrorEvent::matches, ImageGenStreamErrorEvent::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
