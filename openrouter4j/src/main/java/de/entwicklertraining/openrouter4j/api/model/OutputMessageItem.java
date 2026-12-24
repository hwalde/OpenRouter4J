package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An output message item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputMessageItem extends JsonValue {

    private OutputMessageItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputMessageItem of(Object raw) {
        return raw == null ? null : new OutputMessageItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "assistant") && Json.is(raw, "type", "message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputMessageContentItem> content() {
        return getList("content", Json.list(OutputMessageContentItem::of));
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
     * The phase of an assistant message. Use `commentary` for an intermediate assistant message and `final_answer` for the final assistant message. For follow-up requests with models like `gpt-5.3-codex` and later, preserve and resend phase on all assistant messages. Omitting it can degrade performance. Not used for user messages.
     *
     * @return JSON field {@code phase}, {@code null} (a list or map: empty) when absent
     */
    public String phase() {
        return get("phase", Json::string);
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
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("role", "assistant");
            json.put("type", "message");
        }

        /** Sets {@code content}.  */
        public Builder content(List<OutputMessageContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(OutputMessageContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(OutputMessageContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ResponseOutputText value) {
            Json.add(json, "content", OutputMessageContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(OpenAIResponsesRefusalContent value) {
            Json.add(json, "content", OutputMessageContentItem.of(value));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code phase}. The phase of an assistant message. Use `commentary` for an intermediate assistant message and `final_answer` for the final assistant message. For follow-up requests with models like `gpt-5.3-codex` and later, preserve and resend phase on all assistant messages. Omitting it can degrade performance. Not used for user messages. */
        public Builder phase(String value) {
            Json.put(json, "phase", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code phase}. */
        public Builder phaseNull() {
            json.put("phase", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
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

        public OutputMessageItem build() {

            Json.require(json, "content");

            Json.require(json, "id");

            Json.require(json, "role");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
