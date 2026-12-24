package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Additional tools made available to the model at this point in the input
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AdditionalToolsItem extends JsonValue {

    private AdditionalToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AdditionalToolsItem of(Object raw) {
        return raw == null ? null : new AdditionalToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "additional_tools") && raw != null;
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
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<AdditionalToolsItemToolsItem> tools() {
        return getList("tools", Json.list(AdditionalToolsItemToolsItem::of));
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
            json.put("type", "additional_tools");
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

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<AdditionalToolsItemToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(AdditionalToolsItemToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdditionalToolsItemToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdditionalToolsItemToolsItemObject value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(PreviewWebSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(Preview20250311WebSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(LegacyWebSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FileSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ComputerUseServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodeInterpreterServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodexLocalShellTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CustomTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(NamespaceTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdvisorServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SubagentServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(DatetimeServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FilesServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FusionServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SearchModelsServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebFetchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BashServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchServerTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdditionalToolsItemToolsItemWithType value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerToolOpenRouter value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ClockTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(VideoReadTool value) {
            Json.add(json, "tools", AdditionalToolsItemToolsItem.of(value));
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

        public AdditionalToolsItem build() {

            Json.require(json, "role");

            Json.require(json, "tools");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
