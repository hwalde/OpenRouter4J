package de.entwicklertraining.openrouter4j.credits;

import de.entwicklertraining.api.base.ApiErrorContext;
import org.json.JSONObject;

/**
 * Typed view of the HTTP {@code 402 Payment Required} challenge returned by an
 * unpaid {@code POST /credits/purchases} call (schema
 * {@code CreditPurchasePaymentRequired}, media type
 * {@code application/problem+json}), paired with the {@code WWW-Authenticate}
 * and {@code Link} response headers of the failed HTTP exchange.
 *
 * <p><strong>How to obtain:</strong> {@code OpenRouterClient} does not register
 * a dedicated exception subclass for HTTP 402, so an unpaid purchase call throws
 * {@code ApiClient.ApiClientException}. Pass that exception to
 * {@link #of(Throwable)} to inspect the RFC 9457 problem body and the
 * {@code WWW-Authenticate} challenge header:
 * <pre>{@code
 * try {
 *     client.credits().purchases().buy("25.00").idempotencyKey(key).execute();
 * } catch (ApiClient.ApiClientException ex) {
 *     OpenRouterCreditPurchasePaymentRequired challenge =
 *             OpenRouterCreditPurchasePaymentRequired.of(ex);
 *     if (challenge != null && Integer.valueOf(402).equals(challenge.status())) {
 *         String wwwAuth = challenge.wwwAuthenticate();
 *         String setupUrl = challenge.setup();
 *     }
 * }
 * }</pre>
 *
 * <p><strong>Header caveat (api-base 2.3.0):</strong> {@link ApiErrorContext}
 * stores one string value per header name ({@code List.get(0)}). The OpenRouter
 * spec notes that {@code 402} carries one {@code WWW-Authenticate: Payment ...}
 * challenge per offered payment method ({@code method="tempo"} for USDC on
 * Tempo and, when cards are offered, {@code method="stripe"} for a card). When
 * the server sends those as separate {@code WWW-Authenticate} header lines
 * rather than comma-folding them into one header value, {@code api-base}
 * retains only the first header line in {@link #wwwAuthenticate()}.
 *
 * <p>All accessors follow the swallow-and-return-{@code null} convention without
 * coercing wrong-typed scalars.
 */
public final class OpenRouterCreditPurchasePaymentRequired {

    private final JSONObject json;
    private final String wwwAuthenticate;
    private final String link;

    /**
     * Creates a view from a parsed {@code CreditPurchasePaymentRequired} JSON
     * body without response headers.
     *
     * @param json the parsed problem+json body (may be {@code null})
     */
    public OpenRouterCreditPurchasePaymentRequired(JSONObject json) {
        this(json, null, null);
    }

    /**
     * Creates a view from a parsed {@code CreditPurchasePaymentRequired} JSON
     * body and the {@code WWW-Authenticate} / {@code Link} error response
     * headers.
     *
     * @param json            the parsed problem+json body (may be {@code null})
     * @param wwwAuthenticate the {@code WWW-Authenticate} response header (may be {@code null})
     * @param link            the {@code Link} response header (may be {@code null})
     */
    public OpenRouterCreditPurchasePaymentRequired(
            JSONObject json, String wwwAuthenticate, String link) {
        this.json = json == null ? null : new JSONObject(json.toString());
        this.wwwAuthenticate = wwwAuthenticate;
        this.link = link;
    }

    /**
     * Extracts the {@code 402 Payment Required} challenge view from any thrown
     * error that carries an {@link ApiErrorContext} (walking the cause chain via
     * {@link ApiErrorContext#of(Throwable)}), or returns {@code null} when the
     * throwable carries no {@link ApiErrorContext}.
     * <p>
     * Note: this factory returns a non-null view for <em>any</em> HTTP error
     * that carries an {@link ApiErrorContext} (for example HTTP 403 or 503).
     * Check {@link #status()} (or {@code ex.getApiErrorContext().statusCode() == 402})
     * before treating the exception as a 402 payment challenge.
     *
     * @param throwable the thrown exception
     * @return the challenge view, or {@code null} when no HTTP error context is present
     */
    public static OpenRouterCreditPurchasePaymentRequired of(Throwable throwable) {
        ApiErrorContext context = ApiErrorContext.of(throwable);
        if (context == null) {
            return null;
        }
        return fromContext(context);
    }

    /**
     * Extracts the challenge view directly from an {@link ApiErrorContext}, or
     * returns {@code null} when {@code context} is {@code null}.
     *
     * @param context the error context
     * @return the challenge view, or {@code null}
     */
    public static OpenRouterCreditPurchasePaymentRequired fromContext(ApiErrorContext context) {
        if (context == null) {
            return null;
        }
        JSONObject parsed = parseBody(context.responseBody());
        return new OpenRouterCreditPurchasePaymentRequired(
                parsed,
                context.header("WWW-Authenticate"),
                context.header("Link"));
    }

    /**
     * Returns a detached copy of the parsed {@code application/problem+json}
     * body, or {@code null} when the error body was absent or not valid JSON.
     *
     * @return the problem+json body, or {@code null}
     */
    public JSONObject json() {
        return json == null ? null : new JSONObject(json.toString());
    }

    /**
     * JSON field {@code type}: the RFC 9457 problem type URI (e.g.
     * {@code "https://paymentauth.org/problems/payment-required"}).
     *
     * @return the problem type URI, or {@code null} when absent or not a string
     */
    public String type() {
        return optStringScalar("type");
    }

    /**
     * JSON field {@code title}: short human-readable summary of the problem type.
     *
     * @return the title, or {@code null} when absent or not a string
     */
    public String title() {
        return optStringScalar("title");
    }

    /**
     * JSON field {@code status}: the HTTP status code reported in the problem
     * object ({@code 402}).
     *
     * @return the status code, or {@code null} when absent or not a number
     */
    public Integer status() {
        if (json == null) {
            return null;
        }
        Object value = json.opt("status");
        return value instanceof Number n ? n.intValue() : null;
    }

    /**
     * JSON field {@code setup}: URL of the agent setup guide
     * ({@code "https://openrouter.ai/api/v1/credits/purchases/setup"}).
     *
     * @return the setup guide URL, or {@code null} when absent or not a string
     */
    public String setup() {
        return optStringScalar("setup");
    }

    /**
     * JSON field {@code detail}: human-readable explanation specific to this
     * occurrence of the problem, or {@code null} when absent.
     *
     * @return the detail message, or {@code null}
     */
    public String detail() {
        return optStringScalar("detail");
    }

    /**
     * JSON field {@code challengeId}: the challenge identifier when present in
     * the problem body, or {@code null} when absent.
     *
     * @return the challenge id, or {@code null}
     */
    public String challengeId() {
        return optStringScalar("challengeId");
    }

    /**
     * Returns the {@code WWW-Authenticate} error response header carrying the
     * Machine Payments Protocol challenge (e.g.
     * {@code Payment id="...", method="tempo", intent="charge", ...}), or
     * {@code null} when the header was absent.
     * <p>
     * Trap: {@code api-base 2.3.0} collapses each response header name to its
     * first header line ({@code List.get(0)}); if the server emits multiple
     * separate {@code WWW-Authenticate} header lines instead of a single
     * comma-folded header, only the first line is returned here.
     *
     * @return the {@code WWW-Authenticate} header value, or {@code null}
     */
    public String wwwAuthenticate() {
        return wwwAuthenticate;
    }

    /**
     * Returns the {@code Link} error response header pointing to the agent
     * setup guide (e.g.
     * {@code <https://openrouter.ai/api/v1/credits/purchases/setup>; rel="help"}),
     * or {@code null} when the header was absent.
     *
     * @return the {@code Link} header value, or {@code null}
     */
    public String link() {
        return link;
    }

    private String optStringScalar(String key) {
        if (json == null) {
            return null;
        }
        Object value = json.opt(key);
        return value instanceof String s ? s : null;
    }

    private static JSONObject parseBody(String responseBody) {
        if (responseBody == null) {
            return null;
        }
        try {
            return new JSONObject(responseBody);
        } catch (RuntimeException | StackOverflowError malformed) {
            return null;
        }
    }
}
