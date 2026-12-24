package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Citation or file annotation on an assistant message
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatAnnotation extends JsonValue {

    private ChatAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatAnnotation of(Object raw) {
        return raw == null ? null : new ChatAnnotation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatFileAnnotation} form. */
    public static ChatAnnotation of(ChatFileAnnotation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFileAnnotation}, or {@code null} when it has another form */
    public ChatFileAnnotation asChatFileAnnotation() {
        return Json.<ChatFileAnnotation>as(raw(), ChatFileAnnotation::matches, ChatFileAnnotation::of);
    }

    /** Creates this value from its {@code ChatUrlCitationAnnotation} form. */
    public static ChatAnnotation of(ChatUrlCitationAnnotation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatUrlCitationAnnotation}, or {@code null} when it has another form */
    public ChatUrlCitationAnnotation asChatUrlCitationAnnotation() {
        return Json.<ChatUrlCitationAnnotation>as(raw(), ChatUrlCitationAnnotation::matches, ChatUrlCitationAnnotation::of);
    }

    /** Creates this value from its {@code ChatWebSearchCitationAnnotation} form. */
    public static ChatAnnotation of(ChatWebSearchCitationAnnotation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatWebSearchCitationAnnotation}, or {@code null} when it has another form */
    public ChatWebSearchCitationAnnotation asChatWebSearchCitationAnnotation() {
        return Json.<ChatWebSearchCitationAnnotation>as(raw(), ChatWebSearchCitationAnnotation::matches, ChatWebSearchCitationAnnotation::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
