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
public final class AnthropicMessageOutputConfig extends JsonValue {

    private AnthropicMessageOutputConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicMessageOutputConfig of(Object raw) {
        return raw == null ? null : new AnthropicMessageOutputConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicOutputEffort effort() {
        return get("effort", AnthropicOutputEffort::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code effort}.  */
        public Builder effort(AnthropicOutputEffort value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sets {@code effort}.  */
        public Builder effort(String value) {
            Json.put(json, "effort", AnthropicOutputEffort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code effort}. */
        public Builder effortNull() {
            json.put("effort", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicMessageOutputConfig build() {

            return of(Json.copy(json));
        }
    }
}
