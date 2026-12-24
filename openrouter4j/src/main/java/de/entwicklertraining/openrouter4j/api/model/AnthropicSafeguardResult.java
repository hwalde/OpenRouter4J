package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The outcome of a server-side safeguard, keyed by tool-use id where applicable
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicSafeguardResult extends JsonValue {

    private AnthropicSafeguardResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicSafeguardResult of(Object raw) {
        return raw == null ? null : new AnthropicSafeguardResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "status") && Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicSafeguardResultStatus status() {
        return get("status", AnthropicSafeguardResultStatus::of);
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
        }

        /** Sets {@code status}.  */
        public Builder status(AnthropicSafeguardResultStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(UnaryOperator<AnthropicSafeguardResultStatus.Builder> spec) {
            Json.put(json, "status", spec.apply(AnthropicSafeguardResultStatus.builder()).build());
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

        public AnthropicSafeguardResult build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
