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
public final class CreateKeysResult extends JsonValue {

    private CreateKeysResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateKeysResult of(Object raw) {
        return raw == null ? null : new CreateKeysResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "key") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CreateKeysResultData data() {
        return get("data", CreateKeysResultData::of);
    }

    /**
     * The actual API key string (only shown once)
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(CreateKeysResultData value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<CreateKeysResultData.Builder> spec) {
            Json.put(json, "data", spec.apply(CreateKeysResultData.builder()).build());
            return this;
        }

        /** Sets {@code key}. The actual API key string (only shown once) */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateKeysResult build() {

            Json.require(json, "data");

            Json.require(json, "key");

            return of(Json.copy(json));
        }
    }
}
