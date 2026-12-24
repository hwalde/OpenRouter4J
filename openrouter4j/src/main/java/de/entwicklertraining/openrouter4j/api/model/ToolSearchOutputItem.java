package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The tools a client-executed tool search loaded
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ToolSearchOutputItem extends JsonValue {

    private ToolSearchOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ToolSearchOutputItem of(Object raw) {
        return raw == null ? null : new ToolSearchOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tool_search_output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code execution}, {@code null} (a list or map: empty) when absent
     */
    public String execution() {
        return get("execution", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<ToolSearchOutputItemToolsItem> tools() {
        return getList("tools", Json.list(ToolSearchOutputItemToolsItem::of));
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
            json.put("type", "tool_search_output");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code execution}.  */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<ToolSearchOutputItemToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(ToolSearchOutputItemToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchOutputItemToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchOutputItemToolsItemObject value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(PreviewWebSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(Preview20250311WebSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(LegacyWebSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FileSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ComputerUseServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodeInterpreterServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodexLocalShellTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CustomTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(NamespaceTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdvisorServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SubagentServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(DatetimeServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FilesServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FusionServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SearchModelsServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebFetchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BashServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchServerTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchOutputItemToolsItemWithType value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerToolOpenRouter value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ClockTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(VideoReadTool value) {
            Json.add(json, "tools", ToolSearchOutputItemToolsItem.of(value));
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

        public ToolSearchOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "execution");

            Json.require(json, "tools");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
