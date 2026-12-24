package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Present when the outcome of a paid request is unknown and its purchase is known.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreditPurchaseUnavailableResponseErrorMetadata extends JsonValue {

    private CreditPurchaseUnavailableResponseErrorMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreditPurchaseUnavailableResponseErrorMetadata of(Object raw) {
        return raw == null ? null : new CreditPurchaseUnavailableResponseErrorMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "purchase_id") && raw != null;
    }

    /**
     * The purchase to poll with `GET /api/v1/credits/purchases/{id}` before paying again.
     *
     * @return JSON field {@code purchase_id}, {@code null} (a list or map: empty) when absent
     */
    public String purchaseId() {
        return get("purchase_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code purchase_id}. The purchase to poll with `GET /api/v1/credits/purchases/{id}` before paying again. */
        public Builder purchaseId(String value) {
            Json.put(json, "purchase_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreditPurchaseUnavailableResponseErrorMetadata build() {

            Json.require(json, "purchase_id");

            return of(Json.copy(json));
        }
    }
}
