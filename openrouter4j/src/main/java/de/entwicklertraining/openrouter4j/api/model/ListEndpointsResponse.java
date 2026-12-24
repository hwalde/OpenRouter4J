package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * List of available endpoints for a model
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListEndpointsResponse extends JsonValue {

    private ListEndpointsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListEndpointsResponse of(Object raw) {
        return raw == null ? null : new ListEndpointsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "architecture") && Json.has(raw, "created") && Json.has(raw, "description") && Json.has(raw, "endpoints") && Json.has(raw, "id") && Json.has(raw, "name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code architecture}, {@code null} (a list or map: empty) when absent
     */
    public ListEndpointsResponseArchitecture architecture() {
        return get("architecture", ListEndpointsResponseArchitecture::of);
    }

    /**
     * Unix timestamp of when the model was created
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     * Description of the model
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * List of available endpoints for this model
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<PublicEndpoint> endpoints() {
        return getList("endpoints", Json.list(PublicEndpoint::of));
    }

    /**
     * Unique identifier for the model
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Display name of the model
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code architecture}.  */
        public Builder architecture(ListEndpointsResponseArchitecture value) {
            Json.put(json, "architecture", value);
            return this;
        }

        /** Sets {@code architecture}.  */
        public Builder architecture(UnaryOperator<ListEndpointsResponseArchitecture.Builder> spec) {
            Json.put(json, "architecture", spec.apply(ListEndpointsResponseArchitecture.builder()).build());
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code description}. Description of the model */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code endpoints}. List of available endpoints for this model */
        public Builder endpoints(List<PublicEndpoint> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}. List of available endpoints for this model */
        public Builder endpoints(PublicEndpoint... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code endpoints}. List of available endpoints for this model */
        public Builder addEndpoint(PublicEndpoint value) {
            Json.add(json, "endpoints", value);
            return this;
        }

        /** Adds one entry to {@code endpoints}. List of available endpoints for this model */
        public Builder addEndpoint(UnaryOperator<PublicEndpoint.Builder> spec) {
            Json.add(json, "endpoints", spec.apply(PublicEndpoint.builder()).build());
            return this;
        }

        /** Sets {@code id}. Unique identifier for the model */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}. Display name of the model */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListEndpointsResponse build() {

            Json.require(json, "architecture");

            Json.require(json, "created");

            Json.require(json, "description");

            Json.require(json, "endpoints");

            Json.require(json, "id");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}
