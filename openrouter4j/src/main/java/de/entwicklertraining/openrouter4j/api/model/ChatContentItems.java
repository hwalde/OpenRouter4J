package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Content part for chat completion messages
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatContentItems extends JsonValue {

    private ChatContentItems(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentItems of(Object raw) {
        return raw == null ? null : new ChatContentItems(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatContentText} form. */
    public static ChatContentItems of(ChatContentText value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatContentText}, or {@code null} when it has another form */
    public ChatContentText asChatContentText() {
        return Json.<ChatContentText>as(raw(), ChatContentText::matches, ChatContentText::of);
    }

    /** Creates this value from its {@code ChatContentImage} form. */
    public static ChatContentItems of(ChatContentImage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatContentImage}, or {@code null} when it has another form */
    public ChatContentImage asChatContentImage() {
        return Json.<ChatContentImage>as(raw(), ChatContentImage::matches, ChatContentImage::of);
    }

    /** Creates this value from its {@code ChatContentAudio} form. */
    public static ChatContentItems of(ChatContentAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatContentAudio}, or {@code null} when it has another form */
    public ChatContentAudio asChatContentAudio() {
        return Json.<ChatContentAudio>as(raw(), ChatContentAudio::matches, ChatContentAudio::of);
    }

    /** Creates this value from its {@code LegacyChatContentVideo} form. */
    public static ChatContentItems of(LegacyChatContentVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code LegacyChatContentVideo}, or {@code null} when it has another form */
    public LegacyChatContentVideo asLegacyChatContentVideo() {
        return Json.<LegacyChatContentVideo>as(raw(), LegacyChatContentVideo::matches, LegacyChatContentVideo::of);
    }

    /** Creates this value from its {@code ChatContentVideo} form. */
    public static ChatContentItems of(ChatContentVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatContentVideo}, or {@code null} when it has another form */
    public ChatContentVideo asChatContentVideo() {
        return Json.<ChatContentVideo>as(raw(), ChatContentVideo::matches, ChatContentVideo::of);
    }

    /** Creates this value from its {@code ChatContentFile} form. */
    public static ChatContentItems of(ChatContentFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatContentFile}, or {@code null} when it has another form */
    public ChatContentFile asChatContentFile() {
        return Json.<ChatContentFile>as(raw(), ChatContentFile::matches, ChatContentFile::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
