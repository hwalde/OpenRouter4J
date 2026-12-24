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
public final class MessagesDeltaEventDelta extends JsonValue {

    private MessagesDeltaEventDelta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesDeltaEventDelta of(Object raw) {
        return raw == null ? null : new MessagesDeltaEventDelta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "container") && Json.has(raw, "stop_details") && Json.has(raw, "stop_reason") && Json.has(raw, "stop_sequence") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code container}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicContainer container() {
        return get("container", AnthropicContainer::of);
    }

    /**
     *
     *
     * @return JSON field {@code safeguard_results}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicSafeguardResult> safeguardResults() {
        return getList("safeguard_results", Json.list(AnthropicSafeguardResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code stop_details}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicRefusalStopDetails stopDetails() {
        return get("stop_details", AnthropicRefusalStopDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code stop_reason}, {@code null} (a list or map: empty) when absent
     */
    public ORAnthropicStopReason stopReason() {
        return get("stop_reason", ORAnthropicStopReason::of);
    }

    /**
     *
     *
     * @return JSON field {@code stop_sequence}, {@code null} (a list or map: empty) when absent
     */
    public String stopSequence() {
        return get("stop_sequence", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code container}.  */
        public Builder container(AnthropicContainer value) {
            Json.put(json, "container", value);
            return this;
        }

        /** Sets {@code container}.  */
        public Builder container(UnaryOperator<AnthropicContainer.Builder> spec) {
            Json.put(json, "container", spec.apply(AnthropicContainer.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code container}. */
        public Builder containerNull() {
            json.put("container", JSONObject.NULL);
            return this;
        }

        /** Sets {@code safeguard_results}.  */
        public Builder safeguardResults(List<AnthropicSafeguardResult> value) {
            Json.put(json, "safeguard_results", value);
            return this;
        }

        /** Sets {@code safeguard_results}.  */
        public Builder safeguardResults(AnthropicSafeguardResult... values) {
            Json.put(json, "safeguard_results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}.  */
        public Builder addSafeguardResult(AnthropicSafeguardResult value) {
            Json.add(json, "safeguard_results", value);
            return this;
        }

        /** Adds one entry to {@code safeguard_results}.  */
        public Builder addSafeguardResult(UnaryOperator<AnthropicSafeguardResult.Builder> spec) {
            Json.add(json, "safeguard_results", spec.apply(AnthropicSafeguardResult.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code safeguard_results}. */
        public Builder safeguardResultsNull() {
            json.put("safeguard_results", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_details}.  */
        public Builder stopDetails(AnthropicRefusalStopDetails value) {
            Json.put(json, "stop_details", value);
            return this;
        }

        /** Sets {@code stop_details}.  */
        public Builder stopDetails(UnaryOperator<AnthropicRefusalStopDetails.Builder> spec) {
            Json.put(json, "stop_details", spec.apply(AnthropicRefusalStopDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_details}. */
        public Builder stopDetailsNull() {
            json.put("stop_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_reason}.  */
        public Builder stopReason(ORAnthropicStopReason value) {
            Json.put(json, "stop_reason", value);
            return this;
        }

        /** Sets {@code stop_reason}.  */
        public Builder stopReason(String value) {
            Json.put(json, "stop_reason", ORAnthropicStopReason.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_reason}. */
        public Builder stopReasonNull() {
            json.put("stop_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_sequence}.  */
        public Builder stopSequence(String value) {
            Json.put(json, "stop_sequence", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_sequence}. */
        public Builder stopSequenceNull() {
            json.put("stop_sequence", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesDeltaEventDelta build() {

            Json.require(json, "container");

            Json.require(json, "stop_details");

            Json.require(json, "stop_reason");

            Json.require(json, "stop_sequence");

            return of(Json.copy(json));
        }
    }
}
