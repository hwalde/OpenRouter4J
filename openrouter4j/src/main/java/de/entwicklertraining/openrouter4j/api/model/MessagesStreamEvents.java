package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Union of all possible streaming events
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesStreamEvents extends JsonValue {

    private MessagesStreamEvents(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesStreamEvents of(Object raw) {
        return raw == null ? null : new MessagesStreamEvents(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesStartEvent} form. */
    public static MessagesStreamEvents of(MessagesStartEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesStartEvent}, or {@code null} when it has another form */
    public MessagesStartEvent asMessagesStartEvent() {
        return Json.<MessagesStartEvent>as(raw(), MessagesStartEvent::matches, MessagesStartEvent::of);
    }

    /** Creates this value from its {@code MessagesDeltaEvent} form. */
    public static MessagesStreamEvents of(MessagesDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesDeltaEvent}, or {@code null} when it has another form */
    public MessagesDeltaEvent asMessagesDeltaEvent() {
        return Json.<MessagesDeltaEvent>as(raw(), MessagesDeltaEvent::matches, MessagesDeltaEvent::of);
    }

    /** Creates this value from its {@code MessagesStopEvent} form. */
    public static MessagesStreamEvents of(MessagesStopEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesStopEvent}, or {@code null} when it has another form */
    public MessagesStopEvent asMessagesStopEvent() {
        return Json.<MessagesStopEvent>as(raw(), MessagesStopEvent::matches, MessagesStopEvent::of);
    }

    /** Creates this value from its {@code MessagesContentBlockStartEvent} form. */
    public static MessagesStreamEvents of(MessagesContentBlockStartEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockStartEvent}, or {@code null} when it has another form */
    public MessagesContentBlockStartEvent asMessagesContentBlockStartEvent() {
        return Json.<MessagesContentBlockStartEvent>as(raw(), MessagesContentBlockStartEvent::matches, MessagesContentBlockStartEvent::of);
    }

    /** Creates this value from its {@code MessagesContentBlockDeltaEvent} form. */
    public static MessagesStreamEvents of(MessagesContentBlockDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockDeltaEvent}, or {@code null} when it has another form */
    public MessagesContentBlockDeltaEvent asMessagesContentBlockDeltaEvent() {
        return Json.<MessagesContentBlockDeltaEvent>as(raw(), MessagesContentBlockDeltaEvent::matches, MessagesContentBlockDeltaEvent::of);
    }

    /** Creates this value from its {@code MessagesContentBlockStopEvent} form. */
    public static MessagesStreamEvents of(MessagesContentBlockStopEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesContentBlockStopEvent}, or {@code null} when it has another form */
    public MessagesContentBlockStopEvent asMessagesContentBlockStopEvent() {
        return Json.<MessagesContentBlockStopEvent>as(raw(), MessagesContentBlockStopEvent::matches, MessagesContentBlockStopEvent::of);
    }

    /** Creates this value from its {@code MessagesPingEvent} form. */
    public static MessagesStreamEvents of(MessagesPingEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesPingEvent}, or {@code null} when it has another form */
    public MessagesPingEvent asMessagesPingEvent() {
        return Json.<MessagesPingEvent>as(raw(), MessagesPingEvent::matches, MessagesPingEvent::of);
    }

    /** Creates this value from its {@code MessagesErrorEvent} form. */
    public static MessagesStreamEvents of(MessagesErrorEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesErrorEvent}, or {@code null} when it has another form */
    public MessagesErrorEvent asMessagesErrorEvent() {
        return Json.<MessagesErrorEvent>as(raw(), MessagesErrorEvent::matches, MessagesErrorEvent::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
