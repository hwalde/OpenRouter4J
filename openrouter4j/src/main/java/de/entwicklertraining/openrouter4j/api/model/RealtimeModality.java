package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One input or output modality. Further fields such as supported_inputs and supported_parameters are in the raw JSON.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class RealtimeModality extends JsonValue {

    private RealtimeModality(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RealtimeModality of(Object raw) {
        return raw == null ? null : new RealtimeModality(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     * The kind of modality, for example audio or text.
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

        /** Sets {@code type}. The kind of modality, for example audio or text. */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RealtimeModality build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
