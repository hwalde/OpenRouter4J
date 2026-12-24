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
public final class ProviderRoutingListRefWithKey extends JsonValue {

    private ProviderRoutingListRefWithKey(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingListRefWithKey of(Object raw) {
        return raw == null ? null : new ProviderRoutingListRefWithKey(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "level", "model") && raw != null;
    }

    /**
     * Model permaslug key in the models map
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    /**
     * Per-model provider list
     *
     * @return JSON field {@code level}, {@code null} (a list or map: empty) when absent
     */
    public String level() {
        return get("level", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("level", "model");
        }

        /** Sets {@code key}. Model permaslug key in the models map */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code level}. Per-model provider list */
        public Builder level(String value) {
            Json.put(json, "level", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingListRefWithKey build() {

            Json.require(json, "key");

            Json.require(json, "level");

            return of(Json.copy(json));
        }
    }
}
