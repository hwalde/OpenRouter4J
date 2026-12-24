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
public final class MessagesRequestContextManagementEditsItemClearToolUses20250919 extends JsonValue {

    private MessagesRequestContextManagementEditsItemClearToolUses20250919(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919 of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemClearToolUses20250919(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "clear_tool_uses_20250919") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code clear_at_least}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicInputTokensClearAtLeast clearAtLeast() {
        return get("clear_at_least", AnthropicInputTokensClearAtLeast::of);
    }

    /**
     *
     *
     * @return JSON field {@code clear_tool_inputs}, {@code null} (a list or map: empty) when absent
     */
    public MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs clearToolInputs() {
        return get("clear_tool_inputs", MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs::of);
    }

    /**
     *
     *
     * @return JSON field {@code exclude_tools}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludeTools() {
        return getList("exclude_tools", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code keep}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicToolUsesKeep keep() {
        return get("keep", AnthropicToolUsesKeep::of);
    }

    /**
     *
     *
     * @return JSON field {@code trigger}, {@code null} (a list or map: empty) when absent
     */
    public MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger trigger() {
        return get("trigger", MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger::of);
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
            json.put("type", "clear_tool_uses_20250919");
        }

        /** Sets {@code clear_at_least}.  */
        public Builder clearAtLeast(AnthropicInputTokensClearAtLeast value) {
            Json.put(json, "clear_at_least", value);
            return this;
        }

        /** Sets {@code clear_at_least}.  */
        public Builder clearAtLeast(UnaryOperator<AnthropicInputTokensClearAtLeast.Builder> spec) {
            Json.put(json, "clear_at_least", spec.apply(AnthropicInputTokensClearAtLeast.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code clear_at_least}. */
        public Builder clearAtLeastNull() {
            json.put("clear_at_least", JSONObject.NULL);
            return this;
        }

        /** Sets {@code clear_tool_inputs}.  */
        public Builder clearToolInputs(MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs value) {
            Json.put(json, "clear_tool_inputs", value);
            return this;
        }

        /** Sets {@code clear_tool_inputs}.  */
        public Builder clearToolInputs(Boolean value) {
            Json.put(json, "clear_tool_inputs", MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs.of(value));
            return this;
        }

        /** Sets {@code clear_tool_inputs}.  */
        public Builder clearToolInputs(boolean value) {
            Json.put(json, "clear_tool_inputs", MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs.of((Boolean) value));
            return this;
        }

        /** Sets {@code clear_tool_inputs}.  */
        public Builder clearToolInputs(List<String> value) {
            Json.put(json, "clear_tool_inputs", MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs.ofListString(value));
            return this;
        }

        /** Sets {@code clear_tool_inputs}.  */
        public Builder clearToolInputs(String... values) {
            Json.put(json, "clear_tool_inputs", MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs.ofListString(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code clear_tool_inputs}. */
        public Builder clearToolInputsNull() {
            json.put("clear_tool_inputs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code exclude_tools}.  */
        public Builder excludeTools(List<String> value) {
            Json.put(json, "exclude_tools", value);
            return this;
        }

        /** Sets {@code exclude_tools}.  */
        public Builder excludeTools(String... values) {
            Json.put(json, "exclude_tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code exclude_tools}.  */
        public Builder addExcludeTool(String value) {
            Json.add(json, "exclude_tools", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code exclude_tools}. */
        public Builder excludeToolsNull() {
            json.put("exclude_tools", JSONObject.NULL);
            return this;
        }

        /** Sets {@code keep}.  */
        public Builder keep(AnthropicToolUsesKeep value) {
            Json.put(json, "keep", value);
            return this;
        }

        /** Sets {@code keep}.  */
        public Builder keep(UnaryOperator<AnthropicToolUsesKeep.Builder> spec) {
            Json.put(json, "keep", spec.apply(AnthropicToolUsesKeep.builder()).build());
            return this;
        }

        /** Sets {@code trigger}.  */
        public Builder trigger(MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger value) {
            Json.put(json, "trigger", value);
            return this;
        }

        /** Sets {@code trigger}.  */
        public Builder trigger(AnthropicInputTokensTrigger value) {
            Json.put(json, "trigger", MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger.of(value));
            return this;
        }

        /** Sets {@code trigger}.  */
        public Builder trigger(AnthropicToolUsesTrigger value) {
            Json.put(json, "trigger", MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger.of(value));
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

        public MessagesRequestContextManagementEditsItemClearToolUses20250919 build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
