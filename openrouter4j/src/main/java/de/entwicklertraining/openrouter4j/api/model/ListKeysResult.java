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
public final class ListKeysResult extends JsonValue {

    private ListKeysResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListKeysResult of(Object raw) {
        return raw == null ? null : new ListKeysResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     * List of API keys
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ListKeysResultDataItem> data() {
        return getList("data", Json.list(ListKeysResultDataItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. List of API keys */
        public Builder data(List<ListKeysResultDataItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of API keys */
        public Builder data(ListKeysResultDataItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. List of API keys */
        public Builder addData(ListKeysResultDataItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of API keys */
        public Builder addData(UnaryOperator<ListKeysResultDataItem.Builder> spec) {
            Json.add(json, "data", spec.apply(ListKeysResultDataItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListKeysResult build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
