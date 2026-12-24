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
public final class ListObservabilityDestinationsResponse extends JsonValue {

    private ListObservabilityDestinationsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListObservabilityDestinationsResponse of(Object raw) {
        return raw == null ? null : new ListObservabilityDestinationsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * List of observability destinations.
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<ObservabilityDestination> data() {
        return get("data", Json.list(ObservabilityDestination::of));
    }

    /**
     * Total number of destinations matching the filters.
     *
     * @return JSON field {@code total_count}, or {@code null} when absent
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

        /** Sets {@code data}. List of observability destinations. */
        public Builder data(List<ObservabilityDestination> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of observability destinations. */
        public Builder data(ObservabilityDestination... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code total_count}. Total number of destinations matching the filters. */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}. Total number of destinations matching the filters. */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListObservabilityDestinationsResponse build() {

            Json.require(json, "data");

            Json.require(json, "total_count");

            return of(json);
        }
    }
}
