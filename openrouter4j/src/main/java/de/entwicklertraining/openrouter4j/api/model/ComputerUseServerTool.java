package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Computer use preview tool configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ComputerUseServerTool extends JsonValue {

    private ComputerUseServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ComputerUseServerTool of(Object raw) {
        return raw == null ? null : new ComputerUseServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "computer_use_preview") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code display_height}, {@code null} (a list or map: empty) when absent
     */
    public Long displayHeight() {
        return get("display_height", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code display_width}, {@code null} (a list or map: empty) when absent
     */
    public Long displayWidth() {
        return get("display_width", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code environment}, {@code null} (a list or map: empty) when absent
     */
    public String environment() {
        return get("environment", Json::string);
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
            json.put("type", "computer_use_preview");
        }

        /** Sets {@code display_height}.  */
        public Builder displayHeight(Long value) {
            Json.put(json, "display_height", value);
            return this;
        }

        /** Sets {@code display_height}.  */
        public Builder displayHeight(long value) {
            Json.put(json, "display_height", value);
            return this;
        }

        /** Sets {@code display_width}.  */
        public Builder displayWidth(Long value) {
            Json.put(json, "display_width", value);
            return this;
        }

        /** Sets {@code display_width}.  */
        public Builder displayWidth(long value) {
            Json.put(json, "display_width", value);
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(String value) {
            Json.put(json, "environment", value);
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

        public ComputerUseServerTool build() {

            Json.require(json, "display_height");

            Json.require(json, "display_width");

            Json.require(json, "environment");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
