package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A message routed between agents in a multi-agent session
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AgentMessageItem extends JsonValue {

    private AgentMessageItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AgentMessageItem of(Object raw) {
        return raw == null ? null : new AgentMessageItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "agent_message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code agent}, {@code null} (a list or map: empty) when absent
     */
    public AgentMessageItemAgent agent() {
        return get("agent", AgentMessageItemAgent::of);
    }

    /**
     *
     *
     * @return JSON field {@code author}, {@code null} (a list or map: empty) when absent
     */
    public String author() {
        return get("author", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<AgentMessageItemContentItem> content() {
        return getList("content", Json.list(AgentMessageItemContentItem::of));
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
     * @return JSON field {@code recipient}, {@code null} (a list or map: empty) when absent
     */
    public String recipient() {
        return get("recipient", Json::string);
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
            json.put("type", "agent_message");
        }

        /** Sets {@code agent}.  */
        public Builder agent(AgentMessageItemAgent value) {
            Json.put(json, "agent", value);
            return this;
        }

        /** Sets {@code agent}.  */
        public Builder agent(UnaryOperator<AgentMessageItemAgent.Builder> spec) {
            Json.put(json, "agent", spec.apply(AgentMessageItemAgent.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code agent}. */
        public Builder agentNull() {
            json.put("agent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code author}.  */
        public Builder author(String value) {
            Json.put(json, "author", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AgentMessageItemContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AgentMessageItemContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AgentMessageItemContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(InputText value) {
            Json.add(json, "content", AgentMessageItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AgentMessageItemContentItemObject value) {
            Json.add(json, "content", AgentMessageItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AgentMessageItemContentItemEncryptedContent value) {
            Json.add(json, "content", AgentMessageItemContentItem.of(value));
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

        /** Sets {@code recipient}.  */
        public Builder recipient(String value) {
            Json.put(json, "recipient", value);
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

        public AgentMessageItem build() {

            Json.require(json, "author");

            Json.require(json, "content");

            Json.require(json, "recipient");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
