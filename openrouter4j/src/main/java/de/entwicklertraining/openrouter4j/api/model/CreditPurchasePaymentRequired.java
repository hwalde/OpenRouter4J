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
public final class CreditPurchasePaymentRequired extends JsonValue {

    private CreditPurchasePaymentRequired(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreditPurchasePaymentRequired of(Object raw) {
        return raw == null ? null : new CreditPurchasePaymentRequired(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "setup") && Json.has(raw, "status") && Json.has(raw, "title") && Json.has(raw, "type") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code challengeId}, {@code null} (a list or map: empty) when absent
     */
    public String challengeId() {
        return get("challengeId", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code detail}, {@code null} (a list or map: empty) when absent
     */
    public String detail() {
        return get("detail", Json::string);
    }

    /**
     * The agent setup guide, `GET /api/v1/credits/purchases/setup`.
     *
     * @return JSON field {@code setup}, {@code null} (a list or map: empty) when absent
     */
    public String setup() {
        return get("setup", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public Double status() {
        return get("status", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code title}, {@code null} (a list or map: empty) when absent
     */
    public String title() {
        return get("title", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code challengeId}.  */
        public Builder challengeId(String value) {
            Json.put(json, "challengeId", value);
            return this;
        }

        /** Sets {@code detail}.  */
        public Builder detail(String value) {
            Json.put(json, "detail", value);
            return this;
        }

        /** Sets {@code setup}. The agent setup guide, `GET /api/v1/credits/purchases/setup`. */
        public Builder setup(String value) {
            Json.put(json, "setup", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(Double value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(double value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreditPurchasePaymentRequired build() {

            Json.require(json, "setup");

            Json.require(json, "status");

            Json.require(json, "title");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
