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
public final class ContextCompressionPlugin extends JsonValue {

    private ContextCompressionPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContextCompressionPlugin of(Object raw) {
        return raw == null ? null : new ContextCompressionPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "context-compression") && raw != null;
    }

    /**
     * Set to false to disable the context-compression plugin for this request. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public ContextCompressionEngine engine() {
        return get("engine", ContextCompressionEngine::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "context-compression");
        }

        /** Sets {@code enabled}. Set to false to disable the context-compression plugin for this request. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable the context-compression plugin for this request. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(ContextCompressionEngine value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", ContextCompressionEngine.of(value));
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContextCompressionPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
