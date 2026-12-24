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
public final class MessagesContentBlockDeltaEventDeltaCitationsDelta extends JsonValue {

    private MessagesContentBlockDeltaEventDeltaCitationsDelta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDelta of(Object raw) {
        return raw == null ? null : new MessagesContentBlockDeltaEventDeltaCitationsDelta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "citations_delta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code citation}, {@code null} (a list or map: empty) when absent
     */
    public MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation citation() {
        return get("citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "citations_delta");
        }

        /** Sets {@code citation}.  */
        public Builder citation(MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation value) {
            Json.put(json, "citation", value);
            return this;
        }

        /** Sets {@code citation}.  */
        public Builder citation(AnthropicCitationCharLocation value) {
            Json.put(json, "citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation.of(value));
            return this;
        }

        /** Sets {@code citation}.  */
        public Builder citation(AnthropicCitationPageLocation value) {
            Json.put(json, "citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation.of(value));
            return this;
        }

        /** Sets {@code citation}.  */
        public Builder citation(AnthropicCitationContentBlockLocation value) {
            Json.put(json, "citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation.of(value));
            return this;
        }

        /** Sets {@code citation}.  */
        public Builder citation(AnthropicCitationWebSearchResultLocation value) {
            Json.put(json, "citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation.of(value));
            return this;
        }

        /** Sets {@code citation}.  */
        public Builder citation(AnthropicCitationSearchResultLocation value) {
            Json.put(json, "citation", MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesContentBlockDeltaEventDeltaCitationsDelta build() {

            Json.require(json, "citation");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
