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
public final class AnthropicThinkingBlockBinding extends JsonValue {

    private AnthropicThinkingBlockBinding(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicThinkingBlockBinding of(Object raw) {
        return raw == null ? null : new AnthropicThinkingBlockBinding(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Deprecated: legacy alias of prefix_mismatch_behavior. Send only one of the two.
     *
     * @return JSON field {@code mismatch_behavior}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String mismatchBehavior() {
        return get("mismatch_behavior", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code prefix_mismatch_behavior}, {@code null} (a list or map: empty) when absent
     */
    public String prefixMismatchBehavior() {
        return get("prefix_mismatch_behavior", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code mismatch_behavior}. Deprecated: legacy alias of prefix_mismatch_behavior. Send only one of the two. */
        @Deprecated
        public Builder mismatchBehavior(String value) {
            Json.put(json, "mismatch_behavior", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code mismatch_behavior}. */
        public Builder mismatchBehaviorNull() {
            json.put("mismatch_behavior", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prefix_mismatch_behavior}.  */
        public Builder prefixMismatchBehavior(String value) {
            Json.put(json, "prefix_mismatch_behavior", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prefix_mismatch_behavior}. */
        public Builder prefixMismatchBehaviorNull() {
            json.put("prefix_mismatch_behavior", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicThinkingBlockBinding build() {

            return of(Json.copy(json));
        }
    }
}
