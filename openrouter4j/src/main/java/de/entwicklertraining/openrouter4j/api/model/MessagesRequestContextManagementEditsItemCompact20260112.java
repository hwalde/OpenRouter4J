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
public final class MessagesRequestContextManagementEditsItemCompact20260112 extends JsonValue {

    private MessagesRequestContextManagementEditsItemCompact20260112(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemCompact20260112 of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemCompact20260112(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "compact_20260112") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code pause_after_compaction}, {@code null} (a list or map: empty) when absent
     */
    public Boolean pauseAfterCompaction() {
        return get("pause_after_compaction", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code trigger}, {@code null} (a list or map: empty) when absent
     */
    public MessagesRequestContextManagementEditsItemCompact20260112TriggerObject trigger() {
        return get("trigger", MessagesRequestContextManagementEditsItemCompact20260112TriggerObject::of);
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
            json.put("type", "compact_20260112");
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code instructions}. */
        public Builder instructionsNull() {
            json.put("instructions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pause_after_compaction}.  */
        public Builder pauseAfterCompaction(Boolean value) {
            Json.put(json, "pause_after_compaction", value);
            return this;
        }

        /** Sets {@code pause_after_compaction}.  */
        public Builder pauseAfterCompaction(boolean value) {
            Json.put(json, "pause_after_compaction", value);
            return this;
        }

        /** Sets {@code trigger}.  */
        public Builder trigger(MessagesRequestContextManagementEditsItemCompact20260112TriggerObject value) {
            Json.put(json, "trigger", value);
            return this;
        }

        /** Sets {@code trigger}.  */
        public Builder trigger(UnaryOperator<MessagesRequestContextManagementEditsItemCompact20260112TriggerObject.Builder> spec) {
            Json.put(json, "trigger", spec.apply(MessagesRequestContextManagementEditsItemCompact20260112TriggerObject.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code trigger}. */
        public Builder triggerNull() {
            json.put("trigger", JSONObject.NULL);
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

        public MessagesRequestContextManagementEditsItemCompact20260112 build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
