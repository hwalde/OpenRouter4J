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
public final class OutputComputerCallItem extends JsonValue {

    private OutputComputerCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputComputerCallItem of(Object raw) {
        return raw == null ? null : new OutputComputerCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "computer_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public Object action() {
        return get("action", Json::any);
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
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code pending_safety_checks}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputComputerCallItemPendingSafetyChecksItem> pendingSafetyChecks() {
        return getList("pending_safety_checks", Json.list(OutputComputerCallItemPendingSafetyChecksItem::of));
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
            json.put("type", "computer_call");
        }

        /** Sets {@code action}.  */
        public Builder action(Object value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code action}. */
        public Builder actionNull() {
            json.put("action", JSONObject.NULL);
            return this;
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code pending_safety_checks}.  */
        public Builder pendingSafetyChecks(List<OutputComputerCallItemPendingSafetyChecksItem> value) {
            Json.put(json, "pending_safety_checks", value);
            return this;
        }

        /** Sets {@code pending_safety_checks}.  */
        public Builder pendingSafetyChecks(OutputComputerCallItemPendingSafetyChecksItem... values) {
            Json.put(json, "pending_safety_checks", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code pending_safety_checks}.  */
        public Builder addPendingSafetyCheck(OutputComputerCallItemPendingSafetyChecksItem value) {
            Json.add(json, "pending_safety_checks", value);
            return this;
        }

        /** Adds one entry to {@code pending_safety_checks}.  */
        public Builder addPendingSafetyCheck(UnaryOperator<OutputComputerCallItemPendingSafetyChecksItem.Builder> spec) {
            Json.add(json, "pending_safety_checks", spec.apply(OutputComputerCallItemPendingSafetyChecksItem.builder()).build());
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

        public OutputComputerCallItem build() {

            Json.require(json, "call_id");

            Json.require(json, "pending_safety_checks");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
