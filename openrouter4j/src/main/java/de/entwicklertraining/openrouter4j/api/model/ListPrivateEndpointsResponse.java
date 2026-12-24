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
public final class ListPrivateEndpointsResponse extends JsonValue {

    private ListPrivateEndpointsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListPrivateEndpointsResponse of(Object raw) {
        return raw == null ? null : new ListPrivateEndpointsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<PrivateEndpointListItem> data() {
        return get("data", Json.list(PrivateEndpointListItem::of));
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
        public Builder data(List<PrivateEndpointListItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(PrivateEndpointListItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListPrivateEndpointsResponse build() {

            Json.require(json, "data");

            return of(json);
        }
    }
}
