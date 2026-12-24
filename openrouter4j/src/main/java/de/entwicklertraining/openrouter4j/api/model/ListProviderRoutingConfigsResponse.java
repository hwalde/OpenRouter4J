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
public final class ListProviderRoutingConfigsResponse extends JsonValue {

    private ListProviderRoutingConfigsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListProviderRoutingConfigsResponse of(Object raw) {
        return raw == null ? null : new ListProviderRoutingConfigsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     * Routing configurations that the management key can access
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderRoutingConfigSummary> data() {
        return getList("data", Json.list(ProviderRoutingConfigSummary::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. Routing configurations that the management key can access */
        public Builder data(List<ProviderRoutingConfigSummary> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. Routing configurations that the management key can access */
        public Builder data(ProviderRoutingConfigSummary... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. Routing configurations that the management key can access */
        public Builder addData(ProviderRoutingConfigSummary value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. Routing configurations that the management key can access */
        public Builder addData(UnaryOperator<ProviderRoutingConfigSummary.Builder> spec) {
            Json.add(json, "data", spec.apply(ProviderRoutingConfigSummary.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListProviderRoutingConfigsResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
