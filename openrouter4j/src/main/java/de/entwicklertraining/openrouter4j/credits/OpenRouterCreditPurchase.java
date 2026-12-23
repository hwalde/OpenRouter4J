package de.entwicklertraining.openrouter4j.credits;

import org.json.JSONObject;

/**
 * Typed view of an agent credit purchase record (schema {@code CreditPurchase})
 * returned in the {@code data} envelope of {@code POST /credits/purchases}
 * (HTTP 202) and {@code GET /credits/purchases/{id}} (HTTP 200).
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}
 * convention without string-coercing wrong-typed scalars: an absent field,
 * an explicit JSON {@code null}, or a value of the wrong JSON type yields
 * {@code null}.
 *
 * <p><strong>Polling lifecycle:</strong> a newly paid purchase answers HTTP 202
 * while the payment is still being confirmed. Poll
 * {@code GET /credits/purchases/{id}} (via
 * {@code client.credits().purchases().get(id)}) until {@link #status()} reaches
 * a terminal state ({@code "credited"} or {@code "failed"}; see
 * {@link #isTerminal()}).
 */
public final class OpenRouterCreditPurchase {

    private final JSONObject json;

    /**
     * Creates a view over a {@code CreditPurchase} JSON object. A {@code null}
     * reference is treated as an empty JSON object so accessors safely answer
     * {@code null}.
     *
     * @param json the raw {@code data} object of the credit purchase response
     */
    public OpenRouterCreditPurchase(JSONObject json) {
        this.json = json == null ? new JSONObject() : new JSONObject(json.toString());
    }

    /**
     * Returns a detached copy of the underlying {@code CreditPurchase} JSON
     * object (never {@code null}).
     *
     * @return the raw JSON object
     */
    public JSONObject json() {
        return new JSONObject(json.toString());
    }

    /**
     * JSON field {@code id}: the purchase identifier (the Stripe PaymentIntent
     * ID, e.g. {@code "pi_3PqXyZ2eZvKYlo2C0abc1234"}).
     *
     * @return the purchase id, or {@code null} when absent or not a string
     */
    public String id() {
        return optStringScalar("id");
    }

    /**
     * JSON field {@code status}: the purchase lifecycle status.
     * <p>
     * Documented values (the schema marks this enum open with
     * {@code x-speakeasy-unknown-values: allow}):
     * <ul>
     *   <li>{@code "awaiting_payment"} - initial unpaid state</li>
     *   <li>{@code "processing"} - payment broadcast/charged; awaiting confirmation</li>
     *   <li>{@code "credited"} - terminal success; credits have been minted</li>
     *   <li>{@code "failed"} - terminal failure; inspect {@link #failureReason()}</li>
     * </ul>
     *
     * @return the status string, or {@code null} when absent or not a string
     */
    public String status() {
        return optStringScalar("status");
    }

    /**
     * Returns {@code true} when {@link #status()} is one of the documented
     * terminal states ({@code "credited"} or {@code "failed"}).
     *
     * @return {@code true} if polling has reached a terminal state
     */
    public boolean isTerminal() {
        String s = status();
        return "credited".equals(s) || "failed".equals(s);
    }

    /**
     * Returns {@code true} when {@link #status()} is {@code "credited"}.
     *
     * @return {@code true} if the credits have been minted
     */
    public boolean isCredited() {
        return "credited".equals(status());
    }

    /**
     * Returns {@code true} when {@link #status()} is {@code "failed"}.
     *
     * @return {@code true} if the purchase failed
     */
    public boolean isFailed() {
        return "failed".equals(status());
    }

    /**
     * JSON field {@code credit_amount_usd}: the net credits purchased, formatted
     * as a USD decimal string (e.g. {@code "25.00"}).
     *
     * @return the credit amount in USD, or {@code null} when absent or not a string
     */
    public String creditAmountUsd() {
        return optStringScalar("credit_amount_usd");
    }

    /**
     * JSON field {@code platform_fee_usd}: the platform fee added on top of
     * {@link #creditAmountUsd()}, formatted as a USD decimal string.
     *
     * @return the platform fee in USD, or {@code null} when absent or not a string
     */
    public String platformFeeUsd() {
        return optStringScalar("platform_fee_usd");
    }

    /**
     * JSON field {@code total_charged_usd}: the total amount charged
     * ({@code credit_amount_usd + platform_fee_usd}), formatted as a USD
     * decimal string.
     *
     * @return the total charged in USD, or {@code null} when absent or not a string
     */
    public String totalChargedUsd() {
        return optStringScalar("total_charged_usd");
    }

    /**
     * JSON field {@code protocol}: the payment protocol used (e.g. {@code "mpp"}).
     *
     * @return the payment protocol, or {@code null} when absent or not a string
     */
    public String protocol() {
        return optStringScalar("protocol");
    }

    /**
     * JSON field {@code network}: the settlement network (e.g. {@code "tempo"}
     * or {@code "stripe"}).
     *
     * @return the settlement network, or {@code null} when absent or not a string
     */
    public String network() {
        return optStringScalar("network");
    }

    /**
     * JSON field {@code failure_reason}: the reason the purchase failed when
     * {@link #status()} is {@code "failed"}, or {@code null} when the purchase
     * has not failed or the field is absent.
     *
     * @return the failure reason, or {@code null}
     */
    public String failureReason() {
        return optStringScalar("failure_reason");
    }

    /**
     * JSON field {@code created_at}: the ISO-8601 timestamp when the purchase
     * was created.
     *
     * @return the creation timestamp, or {@code null} when absent or not a string
     */
    public String createdAt() {
        return optStringScalar("created_at");
    }

    private String optStringScalar(String key) {
        Object value = json.opt(key);
        return value instanceof String s ? s : null;
    }
}
