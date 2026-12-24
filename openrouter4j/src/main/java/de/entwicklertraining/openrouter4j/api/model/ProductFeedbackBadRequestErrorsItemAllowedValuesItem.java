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
public final class ProductFeedbackBadRequestErrorsItemAllowedValuesItem extends JsonValue {

    private ProductFeedbackBadRequestErrorsItemAllowedValuesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProductFeedbackBadRequestErrorsItemAllowedValuesItem of(Object raw) {
        return raw == null ? null : new ProductFeedbackBadRequestErrorsItemAllowedValuesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ProductFeedbackBadRequestErrorsItemAllowedValuesItem of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Double} form. */
    public static ProductFeedbackBadRequestErrorsItemAllowedValuesItem of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }

    /** Creates this value from its {@code Boolean} form. */
    public static ProductFeedbackBadRequestErrorsItemAllowedValuesItem of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), Json::isBoolean, Json::bool);
    }
}
