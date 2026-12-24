package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Related API endpoints and resources for this model.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelLinks extends JsonValue {

    private ModelLinks(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelLinks of(Object raw) {
        return raw == null ? null : new ModelLinks(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "details") && raw != null;
    }

    /**
     * URL for the model details/endpoints API
     *
     * @return JSON field {@code details}, {@code null} (a list or map: empty) when absent
     */
    public String details() {
        return get("details", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code details}. URL for the model details/endpoints API */
        public Builder details(String value) {
            Json.put(json, "details", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelLinks build() {

            Json.require(json, "details");

            return of(Json.copy(json));
        }
    }
}
