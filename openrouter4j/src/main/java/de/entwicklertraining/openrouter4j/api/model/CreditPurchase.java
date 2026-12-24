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
public final class CreditPurchase extends JsonValue {

    private CreditPurchase(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreditPurchase of(Object raw) {
        return raw == null ? null : new CreditPurchase(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "credit_amount_usd") && Json.has(raw, "failure_reason") && Json.has(raw, "id") && Json.has(raw, "network") && Json.has(raw, "platform_fee_usd") && Json.has(raw, "protocol") && Json.has(raw, "status") && Json.has(raw, "total_charged_usd") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code credit_amount_usd}, {@code null} (a list or map: empty) when absent
     */
    public String creditAmountUsd() {
        return get("credit_amount_usd", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code failure_reason}, {@code null} (a list or map: empty) when absent
     */
    public String failureReason() {
        return get("failure_reason", Json::string);
    }

    /**
     * Purchase id, the Stripe PaymentIntent that owns the deposit address.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code network}, {@code null} (a list or map: empty) when absent
     */
    public String network() {
        return get("network", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code platform_fee_usd}, {@code null} (a list or map: empty) when absent
     */
    public String platformFeeUsd() {
        return get("platform_fee_usd", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code protocol}, {@code null} (a list or map: empty) when absent
     */
    public String protocol() {
        return get("protocol", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code total_charged_usd}, {@code null} (a list or map: empty) when absent
     */
    public String totalChargedUsd() {
        return get("total_charged_usd", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code credit_amount_usd}.  */
        public Builder creditAmountUsd(String value) {
            Json.put(json, "credit_amount_usd", value);
            return this;
        }

        /** Sets {@code failure_reason}.  */
        public Builder failureReason(String value) {
            Json.put(json, "failure_reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code failure_reason}. */
        public Builder failureReasonNull() {
            json.put("failure_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Purchase id, the Stripe PaymentIntent that owns the deposit address. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code network}.  */
        public Builder network(String value) {
            Json.put(json, "network", value);
            return this;
        }

        /** Sets {@code platform_fee_usd}.  */
        public Builder platformFeeUsd(String value) {
            Json.put(json, "platform_fee_usd", value);
            return this;
        }

        /** Sets {@code protocol}.  */
        public Builder protocol(String value) {
            Json.put(json, "protocol", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code total_charged_usd}.  */
        public Builder totalChargedUsd(String value) {
            Json.put(json, "total_charged_usd", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreditPurchase build() {

            Json.require(json, "created_at");

            Json.require(json, "credit_amount_usd");

            Json.require(json, "failure_reason");

            Json.require(json, "id");

            Json.require(json, "network");

            Json.require(json, "platform_fee_usd");

            Json.require(json, "protocol");

            Json.require(json, "status");

            Json.require(json, "total_charged_usd");

            return of(Json.copy(json));
        }
    }
}
