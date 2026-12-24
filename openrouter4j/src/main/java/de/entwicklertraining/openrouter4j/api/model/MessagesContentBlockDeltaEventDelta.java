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
public final class MessagesContentBlockDeltaEventDelta extends JsonValue {

    private MessagesContentBlockDeltaEventDelta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockDeltaEventDelta of(Object raw) {
        return raw == null ? null : new MessagesContentBlockDeltaEventDelta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaTextDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaTextDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaTextDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaTextDelta asMessagesContentBlockDeltaEventDeltaTextDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaTextDelta>as(raw(), MessagesContentBlockDeltaEventDeltaTextDelta::matches, MessagesContentBlockDeltaEventDeltaTextDelta::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaInputJsonDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaInputJsonDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaInputJsonDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaInputJsonDelta asMessagesContentBlockDeltaEventDeltaInputJsonDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaInputJsonDelta>as(raw(), MessagesContentBlockDeltaEventDeltaInputJsonDelta::matches, MessagesContentBlockDeltaEventDeltaInputJsonDelta::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaThinkingDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaThinkingDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaThinkingDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaThinkingDelta asMessagesContentBlockDeltaEventDeltaThinkingDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaThinkingDelta>as(raw(), MessagesContentBlockDeltaEventDeltaThinkingDelta::matches, MessagesContentBlockDeltaEventDeltaThinkingDelta::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaSignatureDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaSignatureDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaSignatureDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaSignatureDelta asMessagesContentBlockDeltaEventDeltaSignatureDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaSignatureDelta>as(raw(), MessagesContentBlockDeltaEventDeltaSignatureDelta::matches, MessagesContentBlockDeltaEventDeltaSignatureDelta::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaCitationsDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaCitationsDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaCitationsDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaCitationsDelta asMessagesContentBlockDeltaEventDeltaCitationsDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaCitationsDelta>as(raw(), MessagesContentBlockDeltaEventDeltaCitationsDelta::matches, MessagesContentBlockDeltaEventDeltaCitationsDelta::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEventDeltaCompactionDelta} form. */
    public static MessagesContentBlockDeltaEventDelta of(MessagesContentBlockDeltaEventDeltaCompactionDelta value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEventDeltaCompactionDelta}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEventDeltaCompactionDelta asMessagesContentBlockDeltaEventDeltaCompactionDelta() {
        return Json.<MessagesContentBlockDeltaEventDeltaCompactionDelta>as(raw(), MessagesContentBlockDeltaEventDeltaCompactionDelta::matches, MessagesContentBlockDeltaEventDeltaCompactionDelta::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
