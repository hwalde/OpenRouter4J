package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A timestamp supplied to the model while reasoning.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CurrentTimeReminderItem extends JsonValue {

    private CurrentTimeReminderItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CurrentTimeReminderItem of(Object raw) {
        return raw == null ? null : new CurrentTimeReminderItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "current_time_reminder") && raw != null;
    }

    /**
     * Replay the original ISO 8601 timestamp with all fractional digits.
     *
     * @return JSON field {@code current_time}, {@code null} (a list or map: empty) when absent
     */
    public String currentTime() {
        return get("current_time", Json::string);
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
            json.put("type", "current_time_reminder");
        }

        /** Sets {@code current_time}. Replay the original ISO 8601 timestamp with all fractional digits. */
        public Builder currentTime(String value) {
            Json.put(json, "current_time", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public CurrentTimeReminderItem build() {

            Json.require(json, "current_time");

            Json.require(json, "id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
