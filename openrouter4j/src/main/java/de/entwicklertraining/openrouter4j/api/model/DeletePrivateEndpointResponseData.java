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
public final class DeletePrivateEndpointResponseData extends JsonValue {

    private DeletePrivateEndpointResponseData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeletePrivateEndpointResponseData of(Object raw) {
        return raw == null ? null : new DeletePrivateEndpointResponseData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && raw != null;
    }

    /**
     * Stable identifier of the private endpoint.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}. Stable identifier of the private endpoint. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeletePrivateEndpointResponseData build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
