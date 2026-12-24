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
        return Json.has(raw, "data") && Json.has(raw, "total_count") && raw != null;
    }

    /**
     * List of observability destinations.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityDestination> data() {
        return getList("data", Json.list(ObservabilityDestination::of));
    }

    /**
     * Total number of destinations matching the filters.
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

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityDestination value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityArizeDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityBraintrustDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityClickhouseDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityDatadogDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityGrafanaDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityLangfuseDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityLangsmithDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityNewrelicDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityOpikDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityOtelCollectorDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityPosthogDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityRampDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityS3Destination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilitySentryDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilitySnowflakeDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityWeaveDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Adds one entry to {@code data}. List of observability destinations. */
        public Builder addData(ObservabilityWebhookDestination value) {
            Json.add(json, "data", ObservabilityDestination.of(value));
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

            return of(Json.copy(json));
        }
    }
}
