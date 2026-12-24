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
public final class ListToolsResponse extends JsonValue {

    private ListToolsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListToolsResponse of(Object raw) {
        return raw == null ? null : new ListToolsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<ServerTool> data() {
        return get("data", Json.list(ServerTool::of));
    }

    /**
     *
     *
     * @return JSON field {@code links}, or {@code null} when absent
     */
    public ListToolsResponseLinks links() {
        return get("links", ListToolsResponseLinks::of);
    }

    /**
     * Total number of tools
     *
     * @return JSON field {@code total_count}, or {@code null} when absent
     */
    public Long totalCount() {
        return get("total_count", Json::integer);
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
        public Builder data(List<ServerTool> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ServerTool... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(ListToolsResponseLinks value) {
            Json.put(json, "links", value);
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(UnaryOperator<ListToolsResponseLinks.Builder> spec) {
            Json.put(json, "links", spec.apply(ListToolsResponseLinks.builder()).build());
            return this;
        }

        /** Sets {@code total_count}. Total number of tools */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}. Total number of tools */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListToolsResponse build() {

            Json.require(json, "data");

            Json.require(json, "links");

            Json.require(json, "total_count");

            return of(json);
        }
    }
}
