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
public final class RealtimeModel extends JsonValue {

    private RealtimeModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RealtimeModel of(Object raw) {
        return raw == null ? null : new RealtimeModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeModality> inputModalities() {
        return getList("input_modalities", Json.list(RealtimeModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeModality> outputModalities() {
        return getList("output_modalities", Json.list(RealtimeModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeEndpoint> endpoints() {
        return getList("endpoints", Json.list(RealtimeEndpoint::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(List<RealtimeModality> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(RealtimeModality... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(RealtimeModality value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(UnaryOperator<RealtimeModality.Builder> spec) {
            Json.add(json, "input_modalities", spec.apply(RealtimeModality.builder()).build());
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(List<RealtimeModality> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(RealtimeModality... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(RealtimeModality value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(UnaryOperator<RealtimeModality.Builder> spec) {
            Json.add(json, "output_modalities", spec.apply(RealtimeModality.builder()).build());
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(List<RealtimeEndpoint> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(RealtimeEndpoint... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(RealtimeEndpoint value) {
            Json.add(json, "endpoints", value);
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(UnaryOperator<RealtimeEndpoint.Builder> spec) {
            Json.add(json, "endpoints", spec.apply(RealtimeEndpoint.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RealtimeModel build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
