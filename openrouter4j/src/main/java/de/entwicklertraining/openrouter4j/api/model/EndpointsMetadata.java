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
public final class EndpointsMetadata extends JsonValue {

    private EndpointsMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EndpointsMetadata of(Object raw) {
        return raw == null ? null : new EndpointsMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "available") && Json.has(raw, "total") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code available}, {@code null} (a list or map: empty) when absent
     */
    public List<EndpointInfo> available() {
        return getList("available", Json.list(EndpointInfo::of));
    }

    /**
     *
     *
     * @return JSON field {@code total}, {@code null} (a list or map: empty) when absent
     */
    public Long total() {
        return get("total", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code available}.  */
        public Builder available(List<EndpointInfo> value) {
            Json.put(json, "available", value);
            return this;
        }

        /** Sets {@code available}.  */
        public Builder available(EndpointInfo... values) {
            Json.put(json, "available", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code available}.  */
        public Builder addAvailable(EndpointInfo value) {
            Json.add(json, "available", value);
            return this;
        }

        /** Adds one entry to {@code available}.  */
        public Builder addAvailable(UnaryOperator<EndpointInfo.Builder> spec) {
            Json.add(json, "available", spec.apply(EndpointInfo.builder()).build());
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(Long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public EndpointsMetadata build() {

            Json.require(json, "available");

            Json.require(json, "total");

            return of(Json.copy(json));
        }
    }
}
