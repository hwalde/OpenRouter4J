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
public final class ProviderRoutingProblemWithCode5List extends JsonValue {

    private ProviderRoutingProblemWithCode5List(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingProblemWithCode5List of(Object raw) {
        return raw == null ? null : new ProviderRoutingProblemWithCode5List(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "level", "default") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code level}, {@code null} (a list or map: empty) when absent
     */
    public String level() {
        return get("level", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("level", "default");
        }

        /** Sets {@code level}.  */
        public Builder level(String value) {
            Json.put(json, "level", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingProblemWithCode5List build() {

            Json.require(json, "level");

            return of(Json.copy(json));
        }
    }
}
