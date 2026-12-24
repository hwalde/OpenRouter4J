package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A specific version of a preset, containing config and optional system prompt.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PresetDesignatedVersion extends JsonValue {

    private PresetDesignatedVersion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PresetDesignatedVersion of(Object raw) {
        return raw == null ? null : new PresetDesignatedVersion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "config") && Json.has(raw, "created_at") && Json.has(raw, "creator_id") && Json.has(raw, "id") && Json.has(raw, "preset_id") && Json.has(raw, "system_prompt") && Json.has(raw, "updated_at") && Json.has(raw, "version") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> config() {
        return getMap("config", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code creator_id}, {@code null} (a list or map: empty) when absent
     */
    public String creatorId() {
        return get("creator_id", Json::string);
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
     * @return JSON field {@code preset_id}, {@code null} (a list or map: empty) when absent
     */
    public String presetId() {
        return get("preset_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code system_prompt}, {@code null} (a list or map: empty) when absent
     */
    public String systemPrompt() {
        return get("system_prompt", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code version}, {@code null} (a list or map: empty) when absent
     */
    public Long version() {
        return get("version", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code config}.  */
        public Builder config(Map<String, Object> value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(org.json.JSONObject value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Adds one entry to {@code config}.  */
        public Builder addConfig(String key, Object value) {
            Json.entry(json, "config", key, value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code creator_id}.  */
        public Builder creatorId(String value) {
            Json.put(json, "creator_id", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code preset_id}.  */
        public Builder presetId(String value) {
            Json.put(json, "preset_id", value);
            return this;
        }

        /** Sets {@code system_prompt}.  */
        public Builder systemPrompt(String value) {
            Json.put(json, "system_prompt", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code system_prompt}. */
        public Builder systemPromptNull() {
            json.put("system_prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}.  */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code version}.  */
        public Builder version(Long value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets {@code version}.  */
        public Builder version(long value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PresetDesignatedVersion build() {

            Json.require(json, "config");

            Json.require(json, "created_at");

            Json.require(json, "creator_id");

            Json.require(json, "id");

            Json.require(json, "preset_id");

            Json.require(json, "system_prompt");

            Json.require(json, "updated_at");

            Json.require(json, "version");

            return of(Json.copy(json));
        }
    }
}
