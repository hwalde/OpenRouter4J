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
public final class UnifiedBenchmarksResponse extends JsonValue {

    private UnifiedBenchmarksResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksResponse of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "meta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<UnifiedBenchmarksResponseDataItem> data() {
        return getList("data", Json.list(UnifiedBenchmarksResponseDataItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarksMeta meta() {
        return get("meta", UnifiedBenchmarksMeta::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<UnifiedBenchmarksResponseDataItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnifiedBenchmarksResponseDataItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnifiedBenchmarksResponseDataItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnifiedBenchmarksAAItem value) {
            Json.add(json, "data", UnifiedBenchmarksResponseDataItem.of(value));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnifiedBenchmarksDAItem value) {
            Json.add(json, "data", UnifiedBenchmarksResponseDataItem.of(value));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnifiedBenchmarksORItem value) {
            Json.add(json, "data", UnifiedBenchmarksResponseDataItem.of(value));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnifiedBenchmarksSearchItem value) {
            Json.add(json, "data", UnifiedBenchmarksResponseDataItem.of(value));
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(UnifiedBenchmarksMeta value) {
            Json.put(json, "meta", value);
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(UnaryOperator<UnifiedBenchmarksMeta.Builder> spec) {
            Json.put(json, "meta", spec.apply(UnifiedBenchmarksMeta.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksResponse build() {

            Json.require(json, "data");

            Json.require(json, "meta");

            return of(Json.copy(json));
        }
    }
}
