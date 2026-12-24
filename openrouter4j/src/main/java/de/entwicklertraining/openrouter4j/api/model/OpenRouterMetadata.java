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
public final class OpenRouterMetadata extends JsonValue {

    private OpenRouterMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenRouterMetadata of(Object raw) {
        return raw == null ? null : new OpenRouterMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "attempt") && Json.has(raw, "endpoints") && Json.has(raw, "is_byok") && Json.has(raw, "region") && Json.has(raw, "requested") && Json.has(raw, "strategy") && Json.has(raw, "summary") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code attempt}, {@code null} (a list or map: empty) when absent
     */
    public Long attempt() {
        return get("attempt", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code attempts}, {@code null} (a list or map: empty) when absent
     */
    public List<RouterAttempt> attempts() {
        return getList("attempts", Json.list(RouterAttempt::of));
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public EndpointsMetadata endpoints() {
        return get("endpoints", EndpointsMetadata::of);
    }

    /**
     * Milliseconds measured for the generation, from dispatching the upstream request until its response body ended. Divide the completion token count by this for throughput. Absent when no upstream request was dispatched.
     *
     * @return JSON field {@code generation_time}, {@code null} (a list or map: empty) when absent
     */
    public Long generationTime() {
        return get("generation_time", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code is_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByok() {
        return get("is_byok", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code params}, {@code null} (a list or map: empty) when absent
     */
    public RouterParams params() {
        return get("params", RouterParams::of);
    }

    /**
     *
     *
     * @return JSON field {@code pipeline}, {@code null} (a list or map: empty) when absent
     */
    public List<PipelineStage> pipeline() {
        return getList("pipeline", Json.list(PipelineStage::of));
    }

    /**
     *
     *
     * @return JSON field {@code region}, {@code null} (a list or map: empty) when absent
     */
    public String region() {
        return get("region", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code requested}, {@code null} (a list or map: empty) when absent
     */
    public String requested() {
        return get("requested", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code strategy}, {@code null} (a list or map: empty) when absent
     */
    public RoutingStrategy strategy() {
        return get("strategy", RoutingStrategy::of);
    }

    /**
     *
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public String summary() {
        return get("summary", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code attempt}.  */
        public Builder attempt(Long value) {
            Json.put(json, "attempt", value);
            return this;
        }

        /** Sets {@code attempt}.  */
        public Builder attempt(long value) {
            Json.put(json, "attempt", value);
            return this;
        }

        /** Sets {@code attempts}.  */
        public Builder attempts(List<RouterAttempt> value) {
            Json.put(json, "attempts", value);
            return this;
        }

        /** Sets {@code attempts}.  */
        public Builder attempts(RouterAttempt... values) {
            Json.put(json, "attempts", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code attempts}.  */
        public Builder addAttempt(RouterAttempt value) {
            Json.add(json, "attempts", value);
            return this;
        }

        /** Adds one entry to {@code attempts}.  */
        public Builder addAttempt(UnaryOperator<RouterAttempt.Builder> spec) {
            Json.add(json, "attempts", spec.apply(RouterAttempt.builder()).build());
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(EndpointsMetadata value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(UnaryOperator<EndpointsMetadata.Builder> spec) {
            Json.put(json, "endpoints", spec.apply(EndpointsMetadata.builder()).build());
            return this;
        }

        /** Sets {@code generation_time}. Milliseconds measured for the generation, from dispatching the upstream request until its response body ended. Divide the completion token count by this for throughput. Absent when no upstream request was dispatched. */
        public Builder generationTime(Long value) {
            Json.put(json, "generation_time", value);
            return this;
        }

        /** Sets {@code generation_time}. Milliseconds measured for the generation, from dispatching the upstream request until its response body ended. Divide the completion token count by this for throughput. Absent when no upstream request was dispatched. */
        public Builder generationTime(long value) {
            Json.put(json, "generation_time", value);
            return this;
        }

        /** Sets {@code is_byok}.  */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}.  */
        public Builder isByok(boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code params}.  */
        public Builder params(RouterParams value) {
            Json.put(json, "params", value);
            return this;
        }

        /** Sets {@code params}.  */
        public Builder params(UnaryOperator<RouterParams.Builder> spec) {
            Json.put(json, "params", spec.apply(RouterParams.builder()).build());
            return this;
        }

        /** Sets {@code pipeline}.  */
        public Builder pipeline(List<PipelineStage> value) {
            Json.put(json, "pipeline", value);
            return this;
        }

        /** Sets {@code pipeline}.  */
        public Builder pipeline(PipelineStage... values) {
            Json.put(json, "pipeline", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code pipeline}.  */
        public Builder addPipeline(PipelineStage value) {
            Json.add(json, "pipeline", value);
            return this;
        }

        /** Adds one entry to {@code pipeline}.  */
        public Builder addPipeline(UnaryOperator<PipelineStage.Builder> spec) {
            Json.add(json, "pipeline", spec.apply(PipelineStage.builder()).build());
            return this;
        }

        /** Sets {@code region}.  */
        public Builder region(String value) {
            Json.put(json, "region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code region}. */
        public Builder regionNull() {
            json.put("region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code requested}.  */
        public Builder requested(String value) {
            Json.put(json, "requested", value);
            return this;
        }

        /** Sets {@code strategy}.  */
        public Builder strategy(RoutingStrategy value) {
            Json.put(json, "strategy", value);
            return this;
        }

        /** Sets {@code strategy}.  */
        public Builder strategy(String value) {
            Json.put(json, "strategy", RoutingStrategy.of(value));
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(String value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenRouterMetadata build() {

            Json.require(json, "attempt");

            Json.require(json, "endpoints");

            Json.require(json, "is_byok");

            Json.require(json, "region");

            Json.require(json, "requested");

            Json.require(json, "strategy");

            Json.require(json, "summary");

            return of(Json.copy(json));
        }
    }
}
