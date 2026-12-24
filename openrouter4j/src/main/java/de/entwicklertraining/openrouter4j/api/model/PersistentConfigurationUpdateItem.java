package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Append after a tool result to renew the active turn for another 24 hours.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentConfigurationUpdateItem extends JsonValue {

    private PersistentConfigurationUpdateItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentConfigurationUpdateItem of(Object raw) {
        return raw == null ? null : new PersistentConfigurationUpdateItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "configuration_update") && raw != null;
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
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public PersistentReasoningUpdate reasoning() {
        return get("reasoning", PersistentReasoningUpdate::of);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public PersistentConfigurationUpdateTools tools() {
        return get("tools", PersistentConfigurationUpdateTools::of);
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
            json.put("type", "configuration_update");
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

        /** Sets {@code reasoning}.  */
        public Builder reasoning(PersistentReasoningUpdate value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<PersistentReasoningUpdate.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(PersistentReasoningUpdate.builder()).build());
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(PersistentConfigurationUpdateTools value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(UnaryOperator<PersistentConfigurationUpdateTools.Builder> spec) {
            Json.put(json, "tools", spec.apply(PersistentConfigurationUpdateTools.builder()).build());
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

        public PersistentConfigurationUpdateItem build() {

            Json.require(json, "reasoning");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
