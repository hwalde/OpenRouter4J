package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Output of a sandbox-executed `openrouter:bash` call from a prior assistant turn. Accepted on replay and dropped before the provider request — Anthropic has no equivalent block.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesBashToolResultBlock extends JsonValue {

    private MessagesBashToolResultBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesBashToolResultBlock of(Object raw) {
        return raw == null ? null : new MessagesBashToolResultBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter_bash_tool_result") && raw != null;
    }

    /**
     * The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed.
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> content() {
        return getMap("content", Json.map(Json::any));
    }

    /**
     * Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API.
     *
     * @return JSON field {@code files}, {@code null} (a list or map: empty) when absent
     */
    public List<MessagesBashToolResultBlockFilesItem> files() {
        return getList("files", Json.list(MessagesBashToolResultBlockFilesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code tool_use_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolUseId() {
        return get("tool_use_id", Json::string);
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
            json.put("type", "openrouter_bash_tool_result");
        }

        /** Sets {@code container_id}. The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed. */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(Map<String, Object> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(org.json.JSONObject value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(String key, Object value) {
            Json.entry(json, "content", key, value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(List<MessagesBashToolResultBlockFilesItem> value) {
            Json.put(json, "files", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(MessagesBashToolResultBlockFilesItem... values) {
            Json.put(json, "files", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(MessagesBashToolResultBlockFilesItem value) {
            Json.add(json, "files", value);
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(UnaryOperator<MessagesBashToolResultBlockFilesItem.Builder> spec) {
            Json.add(json, "files", spec.apply(MessagesBashToolResultBlockFilesItem.builder()).build());
            return this;
        }

        /** Sets {@code tool_use_id}.  */
        public Builder toolUseId(String value) {
            Json.put(json, "tool_use_id", value);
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

        public MessagesBashToolResultBlock build() {

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
