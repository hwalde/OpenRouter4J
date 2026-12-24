package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The output from the generation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationContentDataOutput extends JsonValue {

    private GenerationContentDataOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentDataOutput of(Object raw) {
        return raw == null ? null : new GenerationContentDataOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion") && Json.has(raw, "reasoning") && raw != null;
    }

    /**
     * The completion output
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * Reasoning/thinking output, if any
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public String reasoning() {
        return get("reasoning", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completion}. The completion output */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code completion}. */
        public Builder completionNull() {
            json.put("completion", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}. Reasoning/thinking output, if any */
        public Builder reasoning(String value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationContentDataOutput build() {

            Json.require(json, "completion");

            Json.require(json, "reasoning");

            return of(Json.copy(json));
        }
    }
}
