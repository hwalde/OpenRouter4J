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
public final class DecisionsEvidenceSourcePathItem extends JsonValue {

    private DecisionsEvidenceSourcePathItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsEvidenceSourcePathItem of(Object raw) {
        return raw == null ? null : new DecisionsEvidenceSourcePathItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static DecisionsEvidenceSourcePathItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Long} form. */
    public static DecisionsEvidenceSourcePathItem of(Long value) {
        return of((Object) value);
    }

    /** @return this value as {@code Long}, or {@code null} when it has another form */
    public Long asLong() {
        return Json.<Long>as(raw(), Json::isNumber, Json::integer);
    }
}
