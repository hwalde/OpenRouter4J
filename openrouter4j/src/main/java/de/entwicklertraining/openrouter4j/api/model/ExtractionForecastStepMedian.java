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
public final class ExtractionForecastStepMedian extends JsonValue {

    private ExtractionForecastStepMedian(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionForecastStepMedian of(Object raw) {
        return raw == null ? null : new ExtractionForecastStepMedian(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code Double} form. */
    public static ExtractionForecastStepMedian of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }

    /** Creates this value from its {@code String} form. */
    public static ExtractionForecastStepMedian of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
