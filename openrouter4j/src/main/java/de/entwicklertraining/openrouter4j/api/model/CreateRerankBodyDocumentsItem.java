package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A document to rerank. Either a plain string, or a structured object with optional `text` and/or `image`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankBodyDocumentsItem extends JsonValue {

    private CreateRerankBodyDocumentsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankBodyDocumentsItem of(Object raw) {
        return raw == null ? null : new CreateRerankBodyDocumentsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static CreateRerankBodyDocumentsItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code CreateRerankBodyDocumentsItemObject} form. */
    public static CreateRerankBodyDocumentsItem of(CreateRerankBodyDocumentsItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreateRerankBodyDocumentsItemObject}, or {@code null} when it has another form */
    public CreateRerankBodyDocumentsItemObject asCreateRerankBodyDocumentsItemObject() {
        return Json.<CreateRerankBodyDocumentsItemObject>as(raw(), CreateRerankBodyDocumentsItemObject::matches, CreateRerankBodyDocumentsItemObject::of);
    }
}
