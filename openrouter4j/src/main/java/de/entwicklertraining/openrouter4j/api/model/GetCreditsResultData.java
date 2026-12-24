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
public final class GetCreditsResultData extends JsonValue {

    private GetCreditsResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetCreditsResultData of(Object raw) {
        return raw == null ? null : new GetCreditsResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "total_credits") && Json.has(raw, "total_usage") && raw != null;
    }

    /**
     * Total credits across active (unexpired, non-exhausted) credit pool grants; omitted when the account has none. Grants may expire or carry model, provider, or author restrictions.
     *
     * @return JSON field {@code grant_credits}, {@code null} (a list or map: empty) when absent
     */
    public Double grantCredits() {
        return get("grant_credits", Json::number);
    }

    /**
     * Total credits used across active (unexpired, non-exhausted) credit pool grants, including pending reservations; omitted when the account has none.
     *
     * @return JSON field {@code grant_usage}, {@code null} (a list or map: empty) when absent
     */
    public Double grantUsage() {
        return get("grant_usage", Json::number);
    }

    /**
     * Total credits purchased
     *
     * @return JSON field {@code total_credits}, {@code null} (a list or map: empty) when absent
     */
    public Double totalCredits() {
        return get("total_credits", Json::number);
    }

    /**
     * Total credits used
     *
     * @return JSON field {@code total_usage}, {@code null} (a list or map: empty) when absent
     */
    public Double totalUsage() {
        return get("total_usage", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code grant_credits}. Total credits across active (unexpired, non-exhausted) credit pool grants; omitted when the account has none. Grants may expire or carry model, provider, or author restrictions. */
        public Builder grantCredits(Double value) {
            Json.put(json, "grant_credits", value);
            return this;
        }

        /** Sets {@code grant_credits}. Total credits across active (unexpired, non-exhausted) credit pool grants; omitted when the account has none. Grants may expire or carry model, provider, or author restrictions. */
        public Builder grantCredits(double value) {
            Json.put(json, "grant_credits", value);
            return this;
        }

        /** Sets {@code grant_usage}. Total credits used across active (unexpired, non-exhausted) credit pool grants, including pending reservations; omitted when the account has none. */
        public Builder grantUsage(Double value) {
            Json.put(json, "grant_usage", value);
            return this;
        }

        /** Sets {@code grant_usage}. Total credits used across active (unexpired, non-exhausted) credit pool grants, including pending reservations; omitted when the account has none. */
        public Builder grantUsage(double value) {
            Json.put(json, "grant_usage", value);
            return this;
        }

        /** Sets {@code total_credits}. Total credits purchased */
        public Builder totalCredits(Double value) {
            Json.put(json, "total_credits", value);
            return this;
        }

        /** Sets {@code total_credits}. Total credits purchased */
        public Builder totalCredits(double value) {
            Json.put(json, "total_credits", value);
            return this;
        }

        /** Sets {@code total_usage}. Total credits used */
        public Builder totalUsage(Double value) {
            Json.put(json, "total_usage", value);
            return this;
        }

        /** Sets {@code total_usage}. Total credits used */
        public Builder totalUsage(double value) {
            Json.put(json, "total_usage", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetCreditsResultData build() {

            Json.require(json, "total_credits");

            Json.require(json, "total_usage");

            return of(Json.copy(json));
        }
    }
}
