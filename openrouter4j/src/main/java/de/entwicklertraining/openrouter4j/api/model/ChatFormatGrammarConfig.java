package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Custom grammar response format
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatFormatGrammarConfig extends JsonValue {

    private ChatFormatGrammarConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFormatGrammarConfig of(Object raw) {
        return raw == null ? null : new ChatFormatGrammarConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "grammar") && raw != null;
    }

    /**
     * Custom grammar for text generation
     *
     * @return JSON field {@code grammar}, {@code null} (a list or map: empty) when absent
     */
    public String grammar() {
        return get("grammar", Json::string);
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
            json.put("type", "grammar");
        }

        /** Sets {@code grammar}. Custom grammar for text generation */
        public Builder grammar(String value) {
            Json.put(json, "grammar", value);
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

        public ChatFormatGrammarConfig build() {

            Json.require(json, "grammar");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
