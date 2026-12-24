package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * What a tool search returned: the tools it found, or an error.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesToolSearchToolResultContent extends JsonValue {

    private MessagesToolSearchToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolSearchToolResultContent of(Object raw) {
        return raw == null ? null : new MessagesToolSearchToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesToolSearchToolResultError} form. */
    public static MessagesToolSearchToolResultContent of(MessagesToolSearchToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolSearchToolResultError}, or {@code null} when it has another form */
    public MessagesToolSearchToolResultError asMessagesToolSearchToolResultError() {
        return Json.<MessagesToolSearchToolResultError>as(raw(), MessagesToolSearchToolResultError::matches, MessagesToolSearchToolResultError::of);
    }

    /** Creates this value from its {@code MessagesToolSearchToolSearchResult} form. */
    public static MessagesToolSearchToolResultContent of(MessagesToolSearchToolSearchResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolSearchToolSearchResult}, or {@code null} when it has another form */
    public MessagesToolSearchToolSearchResult asMessagesToolSearchToolSearchResult() {
        return Json.<MessagesToolSearchToolSearchResult>as(raw(), MessagesToolSearchToolSearchResult::matches, MessagesToolSearchToolSearchResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
