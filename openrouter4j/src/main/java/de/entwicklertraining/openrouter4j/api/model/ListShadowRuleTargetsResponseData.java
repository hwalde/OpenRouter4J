package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The targets the workspace rules may pin.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListShadowRuleTargetsResponseData extends JsonValue {

    private ListShadowRuleTargetsResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListShadowRuleTargetsResponseData of(Object raw) {
        return raw == null ? null : new ListShadowRuleTargetsResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * BYOK credentials usable in the workspace whose allowed lists admit the workspace shadow key.
     *
     * @return JSON field {@code byok_keys}, or {@code null} when absent
     */
    public List<ShadowRuleByokKeyTarget> byokKeys() {
        return get("byok_keys", Json.list(ShadowRuleByokKeyTarget::of));
    }

    /**
     * Private endpoints granted to your organization, public endpoints serving `model` when given, and public endpoints the workspace rules already pin.
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public List<ShadowRuleEndpointTarget> endpoints() {
        return get("endpoints", Json.list(ShadowRuleEndpointTarget::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code byok_keys}. BYOK credentials usable in the workspace whose allowed lists admit the workspace shadow key. */
        public Builder byokKeys(List<ShadowRuleByokKeyTarget> value) {
            Json.put(json, "byok_keys", value);
            return this;
        }

        /** Sets {@code byok_keys}. BYOK credentials usable in the workspace whose allowed lists admit the workspace shadow key. */
        public Builder byokKeys(ShadowRuleByokKeyTarget... values) {
            Json.put(json, "byok_keys", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code endpoints}. Private endpoints granted to your organization, public endpoints serving `model` when given, and public endpoints the workspace rules already pin. */
        public Builder endpoints(List<ShadowRuleEndpointTarget> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}. Private endpoints granted to your organization, public endpoints serving `model` when given, and public endpoints the workspace rules already pin. */
        public Builder endpoints(ShadowRuleEndpointTarget... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListShadowRuleTargetsResponseData build() {

            Json.require(json, "byok_keys");

            Json.require(json, "endpoints");

            return of(json);
        }
    }
}
