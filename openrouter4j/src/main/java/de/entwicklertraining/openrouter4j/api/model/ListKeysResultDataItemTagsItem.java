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
public final class ListKeysResultDataItemTagsItem extends JsonValue {

    private ListKeysResultDataItemTagsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListKeysResultDataItemTagsItem of(Object raw) {
        return raw == null ? null : new ListKeysResultDataItemTagsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "key") && Json.has(raw, "value") && raw != null;
    }

    /**
     * Tag key, as it was entered.
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    /**
     * Tag value, as it was entered, or null when the tag is just a key.
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public String value() {
        return get("value", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code key}. Tag key, as it was entered. */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code value}. Tag value, as it was entered, or null when the tag is just a key. */
        public Builder value(String value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code value}. */
        public Builder valueNull() {
            json.put("value", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListKeysResultDataItemTagsItem build() {

            Json.require(json, "key");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}
