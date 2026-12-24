package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Return a signed summary of the conversation for replay in a later request.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicOnDemandCompaction extends JsonValue {

    private AnthropicOnDemandCompaction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicOnDemandCompaction of(Object raw) {
        return raw == null ? null : new AnthropicOnDemandCompaction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "summarize") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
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
            json.put("type", "summarize");
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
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

        public AnthropicOnDemandCompaction build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
