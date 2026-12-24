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
public final class VaultRoutingTableSlackMemberLinksItem extends JsonValue {

    private VaultRoutingTableSlackMemberLinksItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTableSlackMemberLinksItem of(Object raw) {
        return raw == null ? null : new VaultRoutingTableSlackMemberLinksItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "holds_token") && Json.has(raw, "slack_user_id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code holds_token}, {@code null} (a list or map: empty) when absent
     */
    public Boolean holdsToken() {
        return get("holds_token", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code slack_user_id}, {@code null} (a list or map: empty) when absent
     */
    public String slackUserId() {
        return get("slack_user_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code holds_token}.  */
        public Builder holdsToken(Boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code holds_token}.  */
        public Builder holdsToken(boolean value) {
            Json.put(json, "holds_token", value);
            return this;
        }

        /** Sets {@code slack_user_id}.  */
        public Builder slackUserId(String value) {
            Json.put(json, "slack_user_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTableSlackMemberLinksItem build() {

            Json.require(json, "holds_token");

            Json.require(json, "slack_user_id");

            return of(Json.copy(json));
        }
    }
}
