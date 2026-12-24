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
public final class ListBYOKKeysResponse extends JsonValue {

    private ListBYOKKeysResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListBYOKKeysResponse of(Object raw) {
        return raw == null ? null : new ListBYOKKeysResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "total_count") && raw != null;
    }

    /**
     * List of BYOK credentials.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BYOKKey> data() {
        return getList("data", Json.list(BYOKKey::of));
    }

    /**
     * Total number of BYOK credentials matching the filters.
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return get("total_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. List of BYOK credentials. */
        public Builder data(List<BYOKKey> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of BYOK credentials. */
        public Builder data(BYOKKey... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. List of BYOK credentials. */
        public Builder addData(BYOKKey value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of BYOK credentials. */
        public Builder addData(UnaryOperator<BYOKKey.Builder> spec) {
            Json.add(json, "data", spec.apply(BYOKKey.builder()).build());
            return this;
        }

        /** Sets {@code total_count}. Total number of BYOK credentials matching the filters. */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}. Total number of BYOK credentials matching the filters. */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListBYOKKeysResponse build() {

            Json.require(json, "data");

            Json.require(json, "total_count");

            return of(Json.copy(json));
        }
    }
}
