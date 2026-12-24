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
public final class UpdateApiKeyTagRequest extends JsonValue {

    private UpdateApiKeyTagRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateApiKeyTagRequest of(Object raw) {
        return raw == null ? null : new UpdateApiKeyTagRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Approved values for the key, at most 100. Replaces the stored list as a whole.
     *
     * @return JSON field {@code allowed_values}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedValues() {
        return getList("allowed_values", Json.list(Json::string));
    }

    /**
     * When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization.
     *
     * @return JSON field {@code is_values_locked}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isValuesLocked() {
        return get("is_values_locked", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder allowedValues(List<String> value) {
            Json.put(json, "allowed_values", value);
            return this;
        }

        /** Sets {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder allowedValues(String... values) {
            Json.put(json, "allowed_values", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_values}. Approved values for the key, at most 100. Replaces the stored list as a whole. */
        public Builder addAllowedValue(String value) {
            Json.add(json, "allowed_values", value);
            return this;
        }

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. */
        public Builder isValuesLocked(Boolean value) {
            Json.put(json, "is_values_locked", value);
            return this;
        }

        /** Sets {@code is_values_locked}. When true, members may give this key only a value from `allowed_values`. Locking a key applies across the whole organization. */
        public Builder isValuesLocked(boolean value) {
            Json.put(json, "is_values_locked", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateApiKeyTagRequest build() {

            return of(Json.copy(json));
        }
    }
}
