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
public final class ActivityResponse extends JsonValue {

    private ActivityResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ActivityResponse of(Object raw) {
        return raw == null ? null : new ActivityResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     * List of activity items
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ActivityItem> data() {
        return getList("data", Json.list(ActivityItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. List of activity items */
        public Builder data(List<ActivityItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of activity items */
        public Builder data(ActivityItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. List of activity items */
        public Builder addData(ActivityItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. List of activity items */
        public Builder addData(UnaryOperator<ActivityItem.Builder> spec) {
            Json.add(json, "data", spec.apply(ActivityItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ActivityResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
