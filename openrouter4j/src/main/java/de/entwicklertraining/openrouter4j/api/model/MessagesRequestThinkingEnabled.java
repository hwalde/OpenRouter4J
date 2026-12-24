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
public final class MessagesRequestThinkingEnabled extends JsonValue {

    private MessagesRequestThinkingEnabled(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestThinkingEnabled of(Object raw) {
        return raw == null ? null : new MessagesRequestThinkingEnabled(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "enabled") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code block_binding}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicThinkingBlockBinding blockBinding() {
        return get("block_binding", AnthropicThinkingBlockBinding::of);
    }

    /**
     *
     *
     * @return JSON field {@code budget_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long budgetTokens() {
        return get("budget_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code display}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicThinkingDisplay display() {
        return get("display", AnthropicThinkingDisplay::of);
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
            json.put("type", "enabled");
        }

        /** Sets {@code block_binding}.  */
        public Builder blockBinding(AnthropicThinkingBlockBinding value) {
            Json.put(json, "block_binding", value);
            return this;
        }

        /** Sets {@code block_binding}.  */
        public Builder blockBinding(UnaryOperator<AnthropicThinkingBlockBinding.Builder> spec) {
            Json.put(json, "block_binding", spec.apply(AnthropicThinkingBlockBinding.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code block_binding}. */
        public Builder blockBindingNull() {
            json.put("block_binding", JSONObject.NULL);
            return this;
        }

        /** Sets {@code budget_tokens}.  */
        public Builder budgetTokens(Long value) {
            Json.put(json, "budget_tokens", value);
            return this;
        }

        /** Sets {@code budget_tokens}.  */
        public Builder budgetTokens(long value) {
            Json.put(json, "budget_tokens", value);
            return this;
        }

        /** Sets {@code display}.  */
        public Builder display(AnthropicThinkingDisplay value) {
            Json.put(json, "display", value);
            return this;
        }

        /** Sets {@code display}.  */
        public Builder display(String value) {
            Json.put(json, "display", AnthropicThinkingDisplay.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code display}. */
        public Builder displayNull() {
            json.put("display", JSONObject.NULL);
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

        public MessagesRequestThinkingEnabled build() {

            Json.require(json, "budget_tokens");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
