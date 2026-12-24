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
public final class ProviderRoutingProblemWithCode5 extends JsonValue {

    private ProviderRoutingProblemWithCode5(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingProblemWithCode5 of(Object raw) {
        return raw == null ? null : new ProviderRoutingProblemWithCode5(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "code", "model_not_served") && raw != null;
    }

    /**
     * An allowed model in the workspace guardrail has no per-model list and no matching entry in default.
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code list}, {@code null} (a list or map: empty) when absent
     */
    public ProviderRoutingProblemWithCode5List list() {
        return get("list", ProviderRoutingProblemWithCode5List::of);
    }

    /**
     * Allowed model ID from the workspace guardrail
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("code", "model_not_served");
        }

        /** Sets {@code code}. An allowed model in the workspace guardrail has no per-model list and no matching entry in default. */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code list}.  */
        public Builder list(ProviderRoutingProblemWithCode5List value) {
            Json.put(json, "list", value);
            return this;
        }

        /** Sets {@code list}.  */
        public Builder list(UnaryOperator<ProviderRoutingProblemWithCode5List.Builder> spec) {
            Json.put(json, "list", spec.apply(ProviderRoutingProblemWithCode5List.builder()).build());
            return this;
        }

        /** Sets {@code model}. Allowed model ID from the workspace guardrail */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingProblemWithCode5 build() {

            Json.require(json, "code");

            Json.require(json, "list");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
