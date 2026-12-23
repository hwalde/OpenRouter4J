package de.entwicklertraining.openrouter4j.credits;

import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * Response of {@code POST /credits/purchases} (HTTP 202 Accepted) and
 * {@code GET /credits/purchases/{id}} (HTTP 200 OK): wraps the
 * {@code CreditPurchaseResponse} envelope ({@code {"data": ...}}) and exposes
 * the HTTP response headers delivered on the purchase exchange.
 *
 * <p>On a paid {@code POST /credits/purchases} (HTTP 202), {@link #location()}
 * reads the {@code Location} response header naming the polling URL
 * ({@code /api/v1/credits/purchases/{id}}) and {@link #paymentReceipt()} reads
 * the {@code Payment-Receipt} response header (the Tempo transaction hash for
 * USDC or the Stripe PaymentIntent ID for a card; absent when an earlier
 * request already paid this purchase).
 *
 * <p>All accessors follow the swallow-and-return-{@code null} convention.
 *
 * @param <T> the request type that produced this response
 */
public final class OpenRouterCreditPurchaseResponse<T extends OpenRouterRequest<?>>
        extends OpenRouterResponse<T> {

    /**
     * Creates the credit purchase response view.
     *
     * @param json    the parsed response body (may be {@code null})
     * @param request the originating request
     */
    public OpenRouterCreditPurchaseResponse(JSONObject json, T request) {
        super(json == null ? new JSONObject() : json, request);
    }

    /**
     * Returns the raw {@code data} object of the response, or {@code null}
     * when absent or not a JSON object.
     *
     * @return the raw {@code data} object, or {@code null}
     */
    public JSONObject data() {
        if (json == null) {
            return null;
        }
        try {
            return json.optJSONObject("data");
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Returns the typed {@link OpenRouterCreditPurchase} view over the
     * {@code data} object, or {@code null} when {@code data} is absent or
     * not an object.
     *
     * @return the purchase view, or {@code null}
     */
    public OpenRouterCreditPurchase purchase() {
        JSONObject d = data();
        return d == null ? null : new OpenRouterCreditPurchase(d);
    }

    /**
     * Returns the {@code Location} response header delivered on a {@code 202}
     * purchase response (e.g.
     * {@code "/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234"}), or
     * {@code null} when the response carried no {@code Location} header.
     *
     * @return the {@code Location} header value, or {@code null}
     */
    public String location() {
        return getResponseHeader("Location");
    }

    /**
     * Returns the {@code Payment-Receipt} response header delivered on the
     * {@code 202} response of the request that paid the purchase (the Tempo
     * transaction hash for USDC, or the PaymentIntent ID for a card), or
     * {@code null} when absent (for example on {@code GET /credits/purchases/{id}}
     * or when an earlier idempotent request already paid the purchase).
     *
     * @return the {@code Payment-Receipt} header value, or {@code null}
     */
    public String paymentReceipt() {
        return getResponseHeader("Payment-Receipt");
    }
}
