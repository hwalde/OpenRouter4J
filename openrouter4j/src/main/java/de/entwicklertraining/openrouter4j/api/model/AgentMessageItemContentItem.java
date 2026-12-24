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
public final class AgentMessageItemContentItem extends JsonValue {

    private AgentMessageItemContentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AgentMessageItemContentItem of(Object raw) {
        return raw == null ? null : new AgentMessageItemContentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code InputText} form. */
    public static AgentMessageItemContentItem of(InputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputText}, or {@code null} when it has another form */
    public InputText asInputText() {
        return Json.<InputText>as(raw(), InputText::matches, InputText::of);
    }

    /** Creates this value from its {@code AgentMessageItemContentItemObject} form. */
    public static AgentMessageItemContentItem of(AgentMessageItemContentItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code AgentMessageItemContentItemObject}, or {@code null} when it has another form */
    public AgentMessageItemContentItemObject asAgentMessageItemContentItemObject() {
        return Json.<AgentMessageItemContentItemObject>as(raw(), AgentMessageItemContentItemObject::matches, AgentMessageItemContentItemObject::of);
    }

    /** Creates this value from its {@code AgentMessageItemContentItemEncryptedContent} form. */
    public static AgentMessageItemContentItem of(AgentMessageItemContentItemEncryptedContent value) {
        return of((Object) value);
    }

    /** @return this value as {@code AgentMessageItemContentItemEncryptedContent}, or {@code null} when it has another form */
    public AgentMessageItemContentItemEncryptedContent asAgentMessageItemContentItemEncryptedContent() {
        return Json.<AgentMessageItemContentItemEncryptedContent>as(raw(), AgentMessageItemContentItemEncryptedContent::matches, AgentMessageItemContentItemEncryptedContent::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
