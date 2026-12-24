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
public final class InputsObjectListItemMessageContentObjectListItem extends JsonValue {

    private InputsObjectListItemMessageContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputsObjectListItemMessageContentObjectListItem of(Object raw) {
        return raw == null ? null : new InputsObjectListItemMessageContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ResponseOutputText} form. */
    public static InputsObjectListItemMessageContentObjectListItem of(ResponseOutputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code ResponseOutputText}, or {@code null} when it has another form */
    public ResponseOutputText asResponseOutputText() {
        return Json.<ResponseOutputText>as(raw(), ResponseOutputText::matches, ResponseOutputText::of);
    }

    /** Creates this value from its {@code OpenAIResponsesRefusalContent} form. */
    public static InputsObjectListItemMessageContentObjectListItem of(OpenAIResponsesRefusalContent value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIResponsesRefusalContent}, or {@code null} when it has another form */
    public OpenAIResponsesRefusalContent asOpenAIResponsesRefusalContent() {
        return Json.<OpenAIResponsesRefusalContent>as(raw(), OpenAIResponsesRefusalContent::matches, OpenAIResponsesRefusalContent::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
