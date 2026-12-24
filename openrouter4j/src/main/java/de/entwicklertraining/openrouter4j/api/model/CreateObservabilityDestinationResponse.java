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
public final class CreateObservabilityDestinationResponse extends JsonValue {

    private CreateObservabilityDestinationResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateObservabilityDestinationResponse of(Object raw) {
        return raw == null ? null : new CreateObservabilityDestinationResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     * The newly created observability destination.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityDestination data() {
        return get("data", ObservabilityDestination::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityDestination value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityArizeDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityBraintrustDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityClickhouseDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityDatadogDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityGrafanaDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityLangfuseDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityLangsmithDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityNewrelicDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityOpikDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityOtelCollectorDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityPosthogDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityRampDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityS3Destination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilitySentryDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilitySnowflakeDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityWeaveDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets {@code data}. The newly created observability destination. */
        public Builder data(ObservabilityWebhookDestination value) {
            Json.put(json, "data", ObservabilityDestination.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateObservabilityDestinationResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
