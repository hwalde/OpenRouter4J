package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The provider sorting strategy (price, throughput, latency)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderSortConfig extends JsonValue {

    private ProviderSortConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderSortConfig of(Object raw) {
        return raw == null ? null : new ProviderSortConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * The provider sorting strategy (price, throughput, latency)
     *
     * @return JSON field {@code by}, {@code null} (a list or map: empty) when absent
     */
    public String by() {
        return get("by", Json::string);
    }

    /**
     * Partitioning strategy for sorting: "model" (default) groups endpoints by model before sorting (fallback models remain fallbacks), "none" sorts all endpoints together regardless of model.
     *
     * @return JSON field {@code partition}, {@code null} (a list or map: empty) when absent
     */
    public String partition() {
        return get("partition", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code by}. The provider sorting strategy (price, throughput, latency) */
        public Builder by(String value) {
            Json.put(json, "by", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code by}. */
        public Builder byNull() {
            json.put("by", JSONObject.NULL);
            return this;
        }

        /** Sets {@code partition}. Partitioning strategy for sorting: "model" (default) groups endpoints by model before sorting (fallback models remain fallbacks), "none" sorts all endpoints together regardless of model. */
        public Builder partition(String value) {
            Json.put(json, "partition", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code partition}. */
        public Builder partitionNull() {
            json.put("partition", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderSortConfig build() {

            return of(Json.copy(json));
        }
    }
}
