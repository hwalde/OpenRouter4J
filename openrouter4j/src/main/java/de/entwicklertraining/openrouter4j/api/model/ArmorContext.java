package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The Armor context: Claude Code's `classifier_context` (v1), with `auto_mode.{hard_deny,soft_deny,allow}` rules as strings or `{ id, instructions, threshold? }` objects and `auto_mode.environment` entries as `"Name: value"` strings or `{ name, value }` objects. `threshold` applies when Armor evaluates; when the provider evaluates natively (Anthropic dangerous-tool-use beta) rules are judged at the provider's own boundary.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ArmorContext extends JsonValue {

    private ArmorContext(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorContext of(Object raw) {
        return raw == null ? null : new ArmorContext(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "v") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code auto_mode}, {@code null} (a list or map: empty) when absent
     */
    public ArmorAutoMode autoMode() {
        return get("auto_mode", ArmorAutoMode::of);
    }

    /**
     *
     *
     * @return JSON field {@code v}, {@code null} (a list or map: empty) when absent
     */
    public Double v() {
        return get("v", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code auto_mode}.  */
        public Builder autoMode(ArmorAutoMode value) {
            Json.put(json, "auto_mode", value);
            return this;
        }

        /** Sets {@code auto_mode}.  */
        public Builder autoMode(UnaryOperator<ArmorAutoMode.Builder> spec) {
            Json.put(json, "auto_mode", spec.apply(ArmorAutoMode.builder()).build());
            return this;
        }

        /** Sets {@code v}.  */
        public Builder v(Double value) {
            Json.put(json, "v", value);
            return this;
        }

        /** Sets {@code v}.  */
        public Builder v(double value) {
            Json.put(json, "v", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ArmorContext build() {

            Json.require(json, "v");

            return of(Json.copy(json));
        }
    }
}
