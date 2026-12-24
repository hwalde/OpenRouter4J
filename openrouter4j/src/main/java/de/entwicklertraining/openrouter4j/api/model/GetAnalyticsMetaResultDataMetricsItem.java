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
public final class GetAnalyticsMetaResultDataMetricsItem extends JsonValue {

    private GetAnalyticsMetaResultDataMetricsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetAnalyticsMetaResultDataMetricsItem of(Object raw) {
        return raw == null ? null : new GetAnalyticsMetaResultDataMetricsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "display_format") && Json.has(raw, "display_label") && Json.has(raw, "is_rate") && Json.has(raw, "name") && raw != null;
    }

    /**
     * How this metric value should be formatted for display (e.g. percent → multiply by 100 and append %, currency → prefix with $)
     *
     * @return JSON field {@code display_format}, {@code null} (a list or map: empty) when absent
     */
    public String displayFormat() {
        return get("display_format", Json::string);
    }

    /**
     * Human-readable label
     *
     * @return JSON field {@code display_label}, {@code null} (a list or map: empty) when absent
     */
    public String displayLabel() {
        return get("display_label", Json::string);
    }

    /**
     * Whether this metric is a rate/ratio (averaged, not summed)
     *
     * @return JSON field {@code is_rate}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isRate() {
        return get("is_rate", Json::bool);
    }

    /**
     * Metric identifier used in query requests
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code display_format}. How this metric value should be formatted for display (e.g. percent → multiply by 100 and append %, currency → prefix with $) */
        public Builder displayFormat(String value) {
            Json.put(json, "display_format", value);
            return this;
        }

        /** Sets {@code display_label}. Human-readable label */
        public Builder displayLabel(String value) {
            Json.put(json, "display_label", value);
            return this;
        }

        /** Sets {@code is_rate}. Whether this metric is a rate/ratio (averaged, not summed) */
        public Builder isRate(Boolean value) {
            Json.put(json, "is_rate", value);
            return this;
        }

        /** Sets {@code is_rate}. Whether this metric is a rate/ratio (averaged, not summed) */
        public Builder isRate(boolean value) {
            Json.put(json, "is_rate", value);
            return this;
        }

        /** Sets {@code name}. Metric identifier used in query requests */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetAnalyticsMetaResultDataMetricsItem build() {

            Json.require(json, "display_format");

            Json.require(json, "display_label");

            Json.require(json, "is_rate");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}
