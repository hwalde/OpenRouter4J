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
public final class SpeechTurn extends JsonValue {

    private SpeechTurn(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechTurn of(Object raw) {
        return raw == null ? null : new SpeechTurn(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "text") && raw != null;
    }

    /**
     * Delivery instructions for this turn, such as tone, pacing, or emotion. Overrides the top-level `instructions`.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     * Text to synthesize
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     * Voice for this turn. Defaults to the top-level `voice`.
     *
     * @return JSON field {@code voice}, {@code null} (a list or map: empty) when absent
     */
    public String voice() {
        return get("voice", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code instructions}. Delivery instructions for this turn, such as tone, pacing, or emotion. Overrides the top-level `instructions`. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code text}. Text to synthesize */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code voice}. Voice for this turn. Defaults to the top-level `voice`. */
        public Builder voice(String value) {
            Json.put(json, "voice", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechTurn build() {

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
