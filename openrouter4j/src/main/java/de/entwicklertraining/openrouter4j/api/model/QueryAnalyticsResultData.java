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
public final class QueryAnalyticsResultData extends JsonValue {

    private QueryAnalyticsResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsResultData of(Object raw) {
        return raw == null ? null : new QueryAnalyticsResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "metadata") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cachedAt}, {@code null} (a list or map: empty) when absent
     */
    public Double cachedAt() {
        return get("cachedAt", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<Object> data() {
        return getList("data", Json.list(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsResultDataMetadata metadata() {
        return get("metadata", QueryAnalyticsResultDataMetadata::of);
    }

    /**
     * Warnings about filter resolution issues (e.g. unresolvable api_key_id hashes). The query still runs normally; these inform the caller that some filter values could not be resolved.
     *
     * @return JSON field {@code warnings}, {@code null} (a list or map: empty) when absent
     */
    public List<String> warnings() {
        return getList("warnings", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cachedAt}.  */
        public Builder cachedAt(Double value) {
            Json.put(json, "cachedAt", value);
            return this;
        }

        /** Sets {@code cachedAt}.  */
        public Builder cachedAt(double value) {
            Json.put(json, "cachedAt", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(List<Object> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(Object... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(Object value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(QueryAnalyticsResultDataMetadata value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(UnaryOperator<QueryAnalyticsResultDataMetadata.Builder> spec) {
            Json.put(json, "metadata", spec.apply(QueryAnalyticsResultDataMetadata.builder()).build());
            return this;
        }

        /** Sets {@code warnings}. Warnings about filter resolution issues (e.g. unresolvable api_key_id hashes). The query still runs normally; these inform the caller that some filter values could not be resolved. */
        public Builder warnings(List<String> value) {
            Json.put(json, "warnings", value);
            return this;
        }

        /** Sets {@code warnings}. Warnings about filter resolution issues (e.g. unresolvable api_key_id hashes). The query still runs normally; these inform the caller that some filter values could not be resolved. */
        public Builder warnings(String... values) {
            Json.put(json, "warnings", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code warnings}. Warnings about filter resolution issues (e.g. unresolvable api_key_id hashes). The query still runs normally; these inform the caller that some filter values could not be resolved. */
        public Builder addWarning(String value) {
            Json.add(json, "warnings", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsResultData build() {

            Json.require(json, "data");

            Json.require(json, "metadata");

            return of(Json.copy(json));
        }
    }
}
