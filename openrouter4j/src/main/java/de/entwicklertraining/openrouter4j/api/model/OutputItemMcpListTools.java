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
public final class OutputItemMcpListTools extends JsonValue {

    private OutputItemMcpListTools(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemMcpListTools of(Object raw) {
        return raw == null ? null : new OutputItemMcpListTools(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_list_tools") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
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
     * @return JSON field {@code server_label}, {@code null} (a list or map: empty) when absent
     */
    public String serverLabel() {
        return get("server_label", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputItemMcpListToolsToolsItem> tools() {
        return getList("tools", Json.list(OutputItemMcpListToolsToolsItem::of));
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
            json.put("type", "mcp_list_tools");
        }

        /** Sets {@code error}.  */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code server_label}.  */
        public Builder serverLabel(String value) {
            Json.put(json, "server_label", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<OutputItemMcpListToolsToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(OutputItemMcpListToolsToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(OutputItemMcpListToolsToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(UnaryOperator<OutputItemMcpListToolsToolsItem.Builder> spec) {
            Json.add(json, "tools", spec.apply(OutputItemMcpListToolsToolsItem.builder()).build());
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

        public OutputItemMcpListTools build() {

            Json.require(json, "id");

            Json.require(json, "server_label");

            Json.require(json, "tools");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
