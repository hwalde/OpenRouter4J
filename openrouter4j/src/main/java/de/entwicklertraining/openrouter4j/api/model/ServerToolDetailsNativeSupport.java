package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Endpoints whose provider runs this tool itself during inference. Zero for tools no provider runs natively.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ServerToolDetailsNativeSupport extends JsonValue {

    private ServerToolDetailsNativeSupport(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolDetailsNativeSupport of(Object raw) {
        return raw == null ? null : new ServerToolDetailsNativeSupport(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "endpoint_count") && Json.has(raw, "model_count") && Json.has(raw, "models") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code endpoint_count}, {@code null} (a list or map: empty) when absent
     */
    public Long endpointCount() {
        return get("endpoint_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code model_count}, {@code null} (a list or map: empty) when absent
     */
    public Long modelCount() {
        return get("model_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public List<ServerToolNativeModel> models() {
        return getList("models", Json.list(ServerToolNativeModel::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code endpoint_count}.  */
        public Builder endpointCount(Long value) {
            Json.put(json, "endpoint_count", value);
            return this;
        }

        /** Sets {@code endpoint_count}.  */
        public Builder endpointCount(long value) {
            Json.put(json, "endpoint_count", value);
            return this;
        }

        /** Sets {@code model_count}.  */
        public Builder modelCount(Long value) {
            Json.put(json, "model_count", value);
            return this;
        }

        /** Sets {@code model_count}.  */
        public Builder modelCount(long value) {
            Json.put(json, "model_count", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(List<ServerToolNativeModel> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(ServerToolNativeModel... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}.  */
        public Builder addModel(ServerToolNativeModel value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Adds one entry to {@code models}.  */
        public Builder addModel(UnaryOperator<ServerToolNativeModel.Builder> spec) {
            Json.add(json, "models", spec.apply(ServerToolNativeModel.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolDetailsNativeSupport build() {

            Json.require(json, "endpoint_count");

            Json.require(json, "model_count");

            Json.require(json, "models");

            return of(Json.copy(json));
        }
    }
}
