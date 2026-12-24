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
public final class FusionAnalysisResultContradictionsItem extends JsonValue {

    private FusionAnalysisResultContradictionsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionAnalysisResultContradictionsItem of(Object raw) {
        return raw == null ? null : new FusionAnalysisResultContradictionsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "stances") && Json.has(raw, "topic") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code stances}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionAnalysisResultContradictionsItemStancesItem> stances() {
        return getList("stances", Json.list(FusionAnalysisResultContradictionsItemStancesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code topic}, {@code null} (a list or map: empty) when absent
     */
    public String topic() {
        return get("topic", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code stances}.  */
        public Builder stances(List<FusionAnalysisResultContradictionsItemStancesItem> value) {
            Json.put(json, "stances", value);
            return this;
        }

        /** Sets {@code stances}.  */
        public Builder stances(FusionAnalysisResultContradictionsItemStancesItem... values) {
            Json.put(json, "stances", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code stances}.  */
        public Builder addStance(FusionAnalysisResultContradictionsItemStancesItem value) {
            Json.add(json, "stances", value);
            return this;
        }

        /** Adds one entry to {@code stances}.  */
        public Builder addStance(UnaryOperator<FusionAnalysisResultContradictionsItemStancesItem.Builder> spec) {
            Json.add(json, "stances", spec.apply(FusionAnalysisResultContradictionsItemStancesItem.builder()).build());
            return this;
        }

        /** Sets {@code topic}.  */
        public Builder topic(String value) {
            Json.put(json, "topic", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionAnalysisResultContradictionsItem build() {

            Json.require(json, "stances");

            Json.require(json, "topic");

            return of(Json.copy(json));
        }
    }
}
