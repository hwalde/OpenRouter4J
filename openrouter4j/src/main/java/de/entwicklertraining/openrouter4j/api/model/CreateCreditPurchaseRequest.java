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
public final class CreateCreditPurchaseRequest extends JsonValue {

    private CreateCreditPurchaseRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateCreditPurchaseRequest of(Object raw) {
        return raw == null ? null : new CreateCreditPurchaseRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "credit_amount_usd") && raw != null;
    }

    /**
     * Credits to buy, in USD with at most two decimals. The platform fee is added on top and shown in the challenge and the receipt.
     *
     * @return JSON field {@code credit_amount_usd}, {@code null} (a list or map: empty) when absent
     */
    public String creditAmountUsd() {
        return get("credit_amount_usd", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code credit_amount_usd}. Credits to buy, in USD with at most two decimals. The platform fee is added on top and shown in the challenge and the receipt. */
        public Builder creditAmountUsd(String value) {
            Json.put(json, "credit_amount_usd", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateCreditPurchaseRequest build() {

            Json.require(json, "credit_amount_usd");

            return of(Json.copy(json));
        }
    }
}
