package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Anthropic message with OpenRouter extensions
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesMessageParam extends JsonValue {

    private MessagesMessageParam(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParam of(Object raw) {
        return raw == null ? null : new MessagesMessageParam(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "content") && Json.has(raw, "role") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code clear_at}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicSystemClearAt clearAt() {
        return get("clear_at", AnthropicSystemClearAt::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public MessagesMessageParamContent content() {
        return get("content", MessagesMessageParamContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code output_config}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicMessageOutputConfig outputConfig() {
        return get("output_config", AnthropicMessageOutputConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code clear_at}.  */
        public Builder clearAt(AnthropicSystemClearAt value) {
            Json.put(json, "clear_at", value);
            return this;
        }

        /** Sets {@code clear_at}.  */
        public Builder clearAt(String value) {
            Json.put(json, "clear_at", AnthropicSystemClearAt.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code clear_at}. */
        public Builder clearAtNull() {
            json.put("clear_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(MessagesMessageParamContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", MessagesMessageParamContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<MessagesMessageParamContentObjectListItem> value) {
            Json.put(json, "content", MessagesMessageParamContent.ofListMessagesMessageParamContentObjectListItem(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(MessagesMessageParamContentObjectListItem... values) {
            Json.put(json, "content", MessagesMessageParamContent.ofListMessagesMessageParamContentObjectListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code output_config}.  */
        public Builder outputConfig(AnthropicMessageOutputConfig value) {
            Json.put(json, "output_config", value);
            return this;
        }

        /** Sets {@code output_config}.  */
        public Builder outputConfig(UnaryOperator<AnthropicMessageOutputConfig.Builder> spec) {
            Json.put(json, "output_config", spec.apply(AnthropicMessageOutputConfig.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output_config}. */
        public Builder outputConfigNull() {
            json.put("output_config", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesMessageParam build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}
