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
public final class ListInternConnectionsResultDataItem extends JsonValue {

    private ListInternConnectionsResultDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListInternConnectionsResultDataItem of(Object raw) {
        return raw == null ? null : new ListInternConnectionsResultDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "key") && raw != null;
    }

    /**
     *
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

        /** Sets {@code key}.  */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListInternConnectionsResultDataItem build() {

            Json.require(json, "key");

            return of(Json.copy(json));
        }
    }
}
