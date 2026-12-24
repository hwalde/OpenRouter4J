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
public final class ServerToolOutputName extends JsonValue {

    private ServerToolOutputName(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolOutputName of(Object raw) {
        return raw == null ? null : new ServerToolOutputName(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "api_format") && Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code api_format}, {@code null} (a list or map: empty) when absent
     */
    public String apiFormat() {
        return get("api_format", Json::string);
    }

    /**
     * Anthropic Messages `server_tool_use` block `name`, when the call surfaces as one
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Output item `type` on Responses, content block `type` on Anthropic Messages, `reasoning_details[].type` on Chat Completions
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
        }

        /** Sets {@code api_format}.  */
        public Builder apiFormat(String value) {
            Json.put(json, "api_format", value);
            return this;
        }

        /** Sets {@code name}. Anthropic Messages `server_tool_use` block `name`, when the call surfaces as one */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code type}. Output item `type` on Responses, content block `type` on Anthropic Messages, `reasoning_details[].type` on Chat Completions */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolOutputName build() {

            Json.require(json, "api_format");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
