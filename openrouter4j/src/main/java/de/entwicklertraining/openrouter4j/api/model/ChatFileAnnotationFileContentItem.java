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
public final class ChatFileAnnotationFileContentItem extends JsonValue {

    private ChatFileAnnotationFileContentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFileAnnotationFileContentItem of(Object raw) {
        return raw == null ? null : new ChatFileAnnotationFileContentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatFileAnnotationFileContentItemText} form. */
    public static ChatFileAnnotationFileContentItem of(ChatFileAnnotationFileContentItemText value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFileAnnotationFileContentItemText}, or {@code null} when it has another form */
    public ChatFileAnnotationFileContentItemText asChatFileAnnotationFileContentItemText() {
        return Json.<ChatFileAnnotationFileContentItemText>as(raw(), ChatFileAnnotationFileContentItemText::matches, ChatFileAnnotationFileContentItemText::of);
    }

    /** Creates this value from its {@code ChatFileAnnotationFileContentItemImageUrl} form. */
    public static ChatFileAnnotationFileContentItem of(ChatFileAnnotationFileContentItemImageUrl value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFileAnnotationFileContentItemImageUrl}, or {@code null} when it has another form */
    public ChatFileAnnotationFileContentItemImageUrl asChatFileAnnotationFileContentItemImageUrl() {
        return Json.<ChatFileAnnotationFileContentItemImageUrl>as(raw(), ChatFileAnnotationFileContentItemImageUrl::matches, ChatFileAnnotationFileContentItemImageUrl::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
