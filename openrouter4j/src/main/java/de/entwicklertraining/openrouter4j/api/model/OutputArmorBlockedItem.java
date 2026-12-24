package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A client tool call that OpenRouter Armor blocked. Emitted in place of the call when `plugins[armor].output_mode` is `custom_item`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputArmorBlockedItem extends JsonValue {

    private OutputArmorBlockedItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputArmorBlockedItem of(Object raw) {
        return raw == null ? null : new OutputArmorBlockedItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "status", "completed") && Json.is(raw, "type", "openrouter:armor_blocked") && raw != null;
    }

    /**
     * The arguments exactly as the model wrote them.
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     * The call id the model chose. Use it to find this call in `safeguard_results`.
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     * The rule that blocked the call, in the same `[Rule Name]` form as `safeguard_results`.
     *
     * @return JSON field {@code explanation}, {@code null} (a list or map: empty) when absent
     */
    public String explanation() {
        return get("explanation", Json::string);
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
     * The name of the tool the model called.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * The namespace the tool belongs to, for namespaced tools such as MCP. Absent for a plain function tool.
     *
     * @return JSON field {@code namespace}, {@code null} (a list or map: empty) when absent
     */
    public String namespace() {
        return get("namespace", Json::string);
    }

    /**
     * The error text the model received as the result of this call. Sending this item back replays that text to the model.
     *
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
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
            json.put("status", "completed");
            json.put("type", "openrouter:armor_blocked");
        }

        /** Sets {@code arguments}. The arguments exactly as the model wrote them. */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sets {@code call_id}. The call id the model chose. Use it to find this call in `safeguard_results`. */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code explanation}. The rule that blocked the call, in the same `[Rule Name]` form as `safeguard_results`. */
        public Builder explanation(String value) {
            Json.put(json, "explanation", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}. The name of the tool the model called. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code namespace}. The namespace the tool belongs to, for namespaced tools such as MCP. Absent for a plain function tool. */
        public Builder namespace(String value) {
            Json.put(json, "namespace", value);
            return this;
        }

        /** Sets {@code reason}. The error text the model received as the result of this call. Sending this item back replays that text to the model. */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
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

        public OutputArmorBlockedItem build() {

            Json.require(json, "arguments");

            Json.require(json, "call_id");

            Json.require(json, "explanation");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "reason");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
