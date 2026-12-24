package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text output configuration including format and verbosity
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TextExtendedConfig extends JsonValue {

    private TextExtendedConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TextExtendedConfig of(Object raw) {
        return raw == null ? null : new TextExtendedConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public Formats format() {
        return get("format", Formats::of);
    }

    /**
     *
     *
     * @return JSON field {@code verbosity}, {@code null} (a list or map: empty) when absent
     */
    public String verbosity() {
        return get("verbosity", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code format}.  */
        public Builder format(Formats value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(FormatTextConfig value) {
            Json.put(json, "format", Formats.of(value));
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(FormatJsonObjectConfig value) {
            Json.put(json, "format", Formats.of(value));
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(FormatJsonSchemaConfig value) {
            Json.put(json, "format", Formats.of(value));
            return this;
        }

        /** Sets {@code verbosity}.  */
        public Builder verbosity(String value) {
            Json.put(json, "verbosity", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code verbosity}. */
        public Builder verbosityNull() {
            json.put("verbosity", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TextExtendedConfig build() {

            return of(Json.copy(json));
        }
    }
}
