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
public final class AnthropicDocumentBlockParamSourceContentContent extends JsonValue {

    private AnthropicDocumentBlockParamSourceContentContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlockParamSourceContentContent of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlockParamSourceContentContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static AnthropicDocumentBlockParamSourceContentContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<AnthropicDocumentBlockParamSourceContentContentObjectListItem>} form. */
    public static AnthropicDocumentBlockParamSourceContentContent ofListAnthropicDocumentBlockParamSourceContentContentObjectListItem(List<AnthropicDocumentBlockParamSourceContentContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AnthropicDocumentBlockParamSourceContentContentObjectListItem>}, or {@code null} when it has another form */
    public List<AnthropicDocumentBlockParamSourceContentContentObjectListItem> asListAnthropicDocumentBlockParamSourceContentContentObjectListItem() {
        return Json.<List<AnthropicDocumentBlockParamSourceContentContentObjectListItem>>as(raw(), Json.isList(AnthropicDocumentBlockParamSourceContentContentObjectListItem::matches), Json.list(AnthropicDocumentBlockParamSourceContentContentObjectListItem::of));
    }
}
