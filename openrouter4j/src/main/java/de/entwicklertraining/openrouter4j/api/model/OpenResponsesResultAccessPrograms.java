package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Access program the upstream provider reported for this response (OpenAI `access_programs`). `null` when the provider reported none, including OpenAI's implicit Standard program.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenResponsesResultAccessPrograms extends JsonValue {

    private OpenResponsesResultAccessPrograms(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenResponsesResultAccessPrograms of(Object raw) {
        return raw == null ? null : new OpenResponsesResultAccessPrograms(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cyber") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cyber}, {@code null} (a list or map: empty) when absent
     */
    public String cyber() {
        return get("cyber", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cyber}.  */
        public Builder cyber(String value) {
            Json.put(json, "cyber", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenResponsesResultAccessPrograms build() {

            Json.require(json, "cyber");

            return of(Json.copy(json));
        }
    }
}
