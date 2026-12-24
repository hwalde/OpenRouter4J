package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Pagination links
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelsListResponseLinks extends JsonValue {

    private ModelsListResponseLinks(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelsListResponseLinks of(Object raw) {
        return raw == null ? null : new ModelsListResponseLinks(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "next") && raw != null;
    }

    /**
     * URL for the next page of results, or null if this is the last page
     *
     * @return JSON field {@code next}, {@code null} (a list or map: empty) when absent
     */
    public String next() {
        return get("next", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code next}. URL for the next page of results, or null if this is the last page */
        public Builder next(String value) {
            Json.put(json, "next", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code next}. */
        public Builder nextNull() {
            json.put("next", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelsListResponseLinks build() {

            Json.require(json, "next");

            return of(Json.copy(json));
        }
    }
}
