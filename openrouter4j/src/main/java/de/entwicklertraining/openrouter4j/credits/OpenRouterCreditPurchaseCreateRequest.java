package de.entwicklertraining.openrouter4j.credits;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterErrorMetadata;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.OpenRouterServiceUnavailableException;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Starts an agent credit purchase paid with a Machine Payments Protocol (MPP)
 * credential (USDC on Tempo, or a card when offered):
 * {@code POST https://openrouter.ai/api/v1/credits/purchases} (operationId
 * {@code createCreditsPurchases}).
 *
 * <p><strong>Two-step MPP payment and async polling flow:</strong>
 * <ol>
 *   <li><b>Unpaid call (HTTP 402 challenge):</b> send the request with a fresh
 *       {@link Builder#idempotencyKey(String)} (1-255 characters; marked
 *       required in the OpenAPI spec). The first unpaid call answers HTTP
 *       {@code 402 Payment Required} with an {@code application/problem+json}
 *       body ({@link OpenRouterCreditPurchasePaymentRequired}) and one
 *       {@code WWW-Authenticate: Payment ...} challenge header per offered
 *       payment option ({@code method="tempo"} for USDC on Tempo, and
 *       {@code method="stripe"} when card payment is offered), plus a
 *       {@code Link: <...>; rel="help"} header pointing to the setup guide.
 *       Because HTTP 402 is not registered as a dedicated exception type in
 *       {@link OpenRouterClient}, it arrives as
 *       {@code ApiClient.ApiClientException}; inspect the challenge via
 *       {@link OpenRouterCreditPurchasePaymentRequired#of(Throwable)}.</li>
 *   <li><b>Paid retry (HTTP 202 Accepted):</b> pay one of the challenges and
 *       retry the <em>same</em> request with the <em>same</em>
 *       {@code Idempotency-Key} (use a new key only for a new purchase) and the
 *       signed credential in {@code Payment-Authorization: Payment ...} via
 *       {@link Builder#paymentAuthorization(String)} (or in
 *       {@code Authorization: Payment ...} when the management key is sent as
 *       {@code X-Api-Key} via {@link Builder#header(String, String)}). A paid
 *       request answers HTTP {@code 202 Accepted}: the transfer was broadcast
 *       or the card was charged and Stripe is still screening/confirming, so
 *       credits arrive asynchronously.</li>
 *   <li><b>Polling until terminal status:</b> read the purchase id from
 *       {@code response.purchase().id()} or the {@code Location} response
 *       header ({@link OpenRouterCreditPurchaseResponse#location()},
 *       {@code GET /api/v1/credits/purchases/{id}}) and poll
 *       {@code client.credits().purchases().get(id)} until
 *       {@link OpenRouterCreditPurchase#status()} is {@code "credited"} or
 *       {@code "failed"} ({@link OpenRouterCreditPurchase#isTerminal()}).</li>
 * </ol>
 *
 * <p><strong>Traps:</strong>
 * <ul>
 *   <li><b>Same {@code Idempotency-Key} on retry:</b> the unpaid call and the
 *       paid retry must carry the exact same {@code Idempotency-Key} header;
 *       sending a different key starts a second purchase instead of completing
 *       the challenged one.</li>
 *   <li><b>HTTP 503 unknown-outcome recovery:</b> when a paid request fails
 *       with HTTP {@code 503 Service Unavailable}
 *       ({@link OpenRouterServiceUnavailableException}) and the purchase is
 *       already known server-side, the error response carries a
 *       {@code Location} header
 *       ({@code ex.getApiErrorContext().header("Location")}) and
 *       {@code error.metadata.purchase_id}
 *       ({@link OpenRouterErrorMetadata#errorMetadata()}). Poll that purchase
 *       via {@code client.credits().purchases().get(purchaseId)} before paying
 *       again to avoid a double charge.</li>
 *   <li><b>Response-header caveat (api-base 2.3.0):</b> {@code api-base}
 *       retains response headers on both {@code 202} responses
 *       ({@link OpenRouterCreditPurchaseResponse#location()},
 *       {@link OpenRouterCreditPurchaseResponse#paymentReceipt()}) and error
 *       contexts ({@code WWW-Authenticate}, {@code Link}, {@code Location}),
 *       but collapses each header name to its first value
 *       ({@code List.get(0)}). If the server emits multiple separate
 *       {@code WWW-Authenticate} header lines rather than a single
 *       comma-folded value, only the first challenge header is retained.</li>
 *   <li><b>Management key required:</b> only management keys can create or
 *       inspect credit purchases; an inference key is rejected with HTTP 403.</li>
 *   <li><b>Agent skill and setup markdown documents:</b> the spec also lists
 *       three unauthenticated {@code text/markdown} endpoints at
 *       {@code GET /credits/purchases} (operationId
 *       {@code getCreditPurchasesSetupGuide}),
 *       {@code GET /credits/purchases/SKILL.md} (operationId
 *       {@code listCreditsPurchasesSKILL.md}) and
 *       {@code GET /credits/purchases/setup} (operationId
 *       {@code listCreditsPurchasesSetup}) that serve human/agent setup
 *       instructions as raw Markdown (not JSON).</li>
 * </ul>
 */
public final class OpenRouterCreditPurchaseCreateRequest
        extends OpenRouterRequest<OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest>> {

    /**
     * Header {@code Idempotency-Key}: identifies the purchase across the unpaid
     * challenge call and the paid retry (1-255 characters).
     */
    public static final String HEADER_IDEMPOTENCY_KEY = "Idempotency-Key";

    /**
     * Header {@code Payment-Authorization}: carries the signed Machine Payments
     * Protocol credential (e.g. {@code "Payment ..."}) on the paid retry when
     * the management key remains in {@code Authorization: Bearer ...}.
     */
    public static final String HEADER_PAYMENT_AUTHORIZATION = "Payment-Authorization";

    private static final Pattern USD_AMOUNT_PATTERN = Pattern.compile("^\\d+(\\.\\d{1,2})?$");

    private final OpenRouterClient client;
    private final String creditAmountUsd;
    private final Map<String, String> customHeaders;

    private OpenRouterCreditPurchaseCreateRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.creditAmountUsd = builder.creditAmountUsd;
        this.customHeaders = Collections.unmodifiableMap(new LinkedHashMap<>(builder.customHeaders));
        this.customHeaders.forEach(this::setHeader);
    }

    private static String findHeaderCaseInsensitive(Map<String, String> headers, String name) {
        for (Map.Entry<String, String> e : headers.entrySet()) {
            if (e.getKey() != null && e.getKey().equalsIgnoreCase(name)) {
                return e.getValue();
            }
        }
        return null;
    }

    /**
     * Returns the configured {@code credit_amount_usd} body field (USD with at
     * most two decimals, e.g. {@code "25.00"}).
     *
     * @return the credit amount in USD
     */
    public String creditAmountUsd() {
        return creditAmountUsd;
    }

    /**
     * Returns the configured {@code Idempotency-Key} header value
     * (case-insensitive lookup), or {@code null} when unset.
     *
     * @return the idempotency key header, or {@code null}
     */
    public String idempotencyKey() {
        return findHeaderCaseInsensitive(customHeaders, HEADER_IDEMPOTENCY_KEY);
    }

    /**
     * Returns the configured {@code Payment-Authorization} header value
     * (case-insensitive lookup), or {@code null} when unset.
     *
     * @return the payment authorization header, or {@code null}
     */
    public String paymentAuthorization() {
        return findHeaderCaseInsensitive(customHeaders, HEADER_PAYMENT_AUTHORIZATION);
    }

    @Override
    public String getRelativeUrl() {
        return "/credits/purchases";
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return new JSONObject()
                .put("credit_amount_usd", creditAmountUsd)
                .toString();
    }

    @Override
    public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> createResponse(
            String responseBody) {
        JSONObject parsed = (responseBody == null || responseBody.isBlank())
                ? new JSONObject()
                : new JSONObject(responseBody);
        return new OpenRouterCreditPurchaseResponse<>(parsed, this);
    }

    static String validateAndFormatUsd(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("credit_amount_usd must not be null or blank");
        }
        if (!USD_AMOUNT_PATTERN.matcher(raw).matches()) {
            throw new IllegalArgumentException(
                    "credit_amount_usd must be a positive USD decimal string with at most two decimal places (e.g. \"25.00\"), got: "
                            + raw);
        }
        BigDecimal bd = new BigDecimal(raw);
        if (bd.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "credit_amount_usd must be greater than zero, got: " + raw);
        }
        return raw;
    }

    static String validateAndFormatUsd(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("credit_amount_usd must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "credit_amount_usd must be greater than zero, got: " + amount);
        }
        BigDecimal stripped = amount.stripTrailingZeros();
        if (stripped.scale() > 2) {
            throw new IllegalArgumentException(
                    "credit_amount_usd must have at most two decimal places, got: " + amount.toPlainString());
        }
        int targetScale = Math.max(2, amount.scale());
        if (targetScale > 2) {
            targetScale = 2;
        }
        return amount.setScale(targetScale, RoundingMode.UNNECESSARY).toPlainString();
    }

    static String validateAndFormatUsd(double amount) {
        if (!Double.isFinite(amount) || amount <= 0.0) {
            throw new IllegalArgumentException(
                    "credit_amount_usd must be a finite positive number, got: " + amount);
        }
        return validateAndFormatUsd(BigDecimal.valueOf(amount));
    }

    /**
     * Builder for {@link OpenRouterCreditPurchaseCreateRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterCreditPurchaseCreateRequest> {

        private final OpenRouterClient client;
        private String creditAmountUsd;
        private final Map<String, String> customHeaders = new LinkedHashMap<>();

        /**
         * Creates a builder bound to the given client. Set the USD amount via
         * {@link #creditAmountUsd(String)}, {@link #creditAmountUsd(BigDecimal)}
         * or {@link #creditAmountUsd(double)} before calling {@link #build()}.
         *
         * @param client the client used to send the request
         */
        public Builder(OpenRouterClient client) {
            super(client);
            this.client = client;
        }

        /**
         * Creates a builder bound to the given client with the given USD credit
         * amount string (e.g. {@code "25.00"}).
         *
         * @param client          the client used to send the request
         * @param creditAmountUsd credits to buy in USD with at most two decimal
         *                        places (validated loudly)
         */
        public Builder(OpenRouterClient client, String creditAmountUsd) {
            super(client);
            this.client = client;
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
        }

        /**
         * Creates a builder bound to the given client with the given USD credit
         * amount (formatted to two decimal places, e.g. {@code "25.00"}).
         *
         * @param client          the client used to send the request
         * @param creditAmountUsd credits to buy in USD with at most two decimal
         *                        places (validated loudly)
         */
        public Builder(OpenRouterClient client, BigDecimal creditAmountUsd) {
            super(client);
            this.client = client;
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
        }

        /**
         * Creates a builder bound to the given client with the given USD credit
         * amount (formatted to two decimal places, e.g. {@code "25.00"}).
         *
         * @param client          the client used to send the request
         * @param creditAmountUsd credits to buy in USD with at most two decimal
         *                        places (validated loudly)
         */
        public Builder(OpenRouterClient client, double creditAmountUsd) {
            super(client);
            this.client = client;
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
        }

        /**
         * Sets the required JSON field {@code credit_amount_usd}: credits to buy
         * in USD with at most two decimals (e.g. {@code "25.00"}). The platform
         * fee is added on top and shown in the challenge and receipt.
         *
         * @param creditAmountUsd positive USD decimal string with at most two
         *                        decimals (validated loudly)
         * @return this builder
         */
        public Builder creditAmountUsd(String creditAmountUsd) {
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
            return this;
        }

        /**
         * Sets the required JSON field {@code credit_amount_usd} from a
         * {@link BigDecimal} (formatted to two decimal places, e.g.
         * {@code "25.00"}). Values with more than two decimal places or
         * {@code <= 0} are rejected loudly.
         *
         * @param creditAmountUsd positive USD amount with at most two decimal places
         * @return this builder
         */
        public Builder creditAmountUsd(BigDecimal creditAmountUsd) {
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
            return this;
        }

        /**
         * Sets the required JSON field {@code credit_amount_usd} from a
         * {@code double} (formatted to two decimal places, e.g. {@code "25.00"}).
         * Non-finite values, values {@code <= 0}, or values with more than two
         * decimal places are rejected loudly.
         *
         * @param creditAmountUsd positive USD amount with at most two decimal places
         * @return this builder
         */
        public Builder creditAmountUsd(double creditAmountUsd) {
            this.creditAmountUsd = validateAndFormatUsd(creditAmountUsd);
            return this;
        }

        private void removeHeaderCaseInsensitive(String name) {
            customHeaders.keySet().removeIf(k -> k != null && k.equalsIgnoreCase(name));
        }

        private void putHeaderCaseInsensitive(String name, String value) {
            removeHeaderCaseInsensitive(name);
            customHeaders.put(name, value);
        }

        /**
         * Sets the {@code Idempotency-Key} request header (1-255 characters, no
         * CR/LF; passing {@code null} removes a previously set header,
         * case-insensitively).
         * <p>
         * Trap: the OpenAPI spec marks {@code Idempotency-Key} required on
         * {@code POST /credits/purchases}. Send the <em>same</em> value on the
         * initial unpaid request (which answers HTTP 402 with the
         * {@code WWW-Authenticate} challenge) and on the paid retry; use a new
         * value only when starting a new purchase.
         *
         * @param idempotencyKey the idempotency key (1-255 characters), or
         *                       {@code null} to unset
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            if (idempotencyKey == null) {
                removeHeaderCaseInsensitive(HEADER_IDEMPOTENCY_KEY);
                return this;
            }
            if (idempotencyKey.isEmpty() || idempotencyKey.length() > 255) {
                throw new IllegalArgumentException(
                        "idempotency key must be 1 to 255 characters");
            }
            if (idempotencyKey.indexOf('\r') >= 0 || idempotencyKey.indexOf('\n') >= 0) {
                throw new IllegalArgumentException(
                        "idempotency key must not contain CR or LF");
            }
            putHeaderCaseInsensitive(HEADER_IDEMPOTENCY_KEY, idempotencyKey);
            return this;
        }

        /**
         * Sets the {@code Payment-Authorization} request header carrying the
         * signed Machine Payments Protocol credential on the paid retry (e.g.
         * {@code "Payment ..."}; passing {@code null} removes a previously set
         * header, case-insensitively).
         * <p>
         * Alternative header form: when the management API key is sent in
         * {@code X-Api-Key}, the signed MPP credential may instead be sent in
         * {@code Authorization: Payment ...} via {@link #header(String, String)}
         * ({@link OpenRouterClient} suppresses its global
         * {@code Authorization: Bearer ...} header for that exchange so only the
         * per-request {@code Authorization} header travels on the wire).
         *
         * @param paymentAuthorization the signed MPP credential header value,
         *                             or {@code null} to unset
         * @return this builder
         */
        public Builder paymentAuthorization(String paymentAuthorization) {
            if (paymentAuthorization == null) {
                removeHeaderCaseInsensitive(HEADER_PAYMENT_AUTHORIZATION);
                return this;
            }
            if (paymentAuthorization.isBlank()) {
                throw new IllegalArgumentException(
                        "paymentAuthorization must not be blank");
            }
            if (paymentAuthorization.indexOf('\r') >= 0 || paymentAuthorization.indexOf('\n') >= 0) {
                throw new IllegalArgumentException(
                        "paymentAuthorization must not contain CR or LF");
            }
            putHeaderCaseInsensitive(HEADER_PAYMENT_AUTHORIZATION, paymentAuthorization);
            return this;
        }

        /**
         * Sets an arbitrary HTTP header on this request (verbatim escape hatch,
         * e.g. {@code header("X-Api-Key", managementKey)} and
         * {@code header("Authorization", "Payment ...")} for the alternative
         * MPP credential layout; {@link OpenRouterClient} suppresses its global
         * {@code Authorization: Bearer ...} header for that exchange when a
         * per-request {@code Authorization} header is present). Header names are
         * matched case-insensitively when replacing or removing; passing
         * {@code null} as {@code value} removes a previously set header of that
         * name.
         *
         * @param name  the header name (non-blank, no CR/LF)
         * @param value the header value (no CR/LF), or {@code null} to remove
         * @return this builder
         */
        public Builder header(String name, String value) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Header name must not be blank");
            }
            if (name.indexOf('\r') >= 0 || name.indexOf('\n') >= 0) {
                throw new IllegalArgumentException("Header name must not contain CR or LF");
            }
            if (value == null) {
                removeHeaderCaseInsensitive(name);
                return this;
            }
            if (value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0) {
                throw new IllegalArgumentException("Header value must not contain CR or LF");
            }
            putHeaderCaseInsensitive(name, value);
            return this;
        }

        @Override
        public OpenRouterCreditPurchaseCreateRequest build() {
            if (creditAmountUsd == null || creditAmountUsd.isEmpty()) {
                throw new IllegalStateException(
                        "credit_amount_usd is required to create a credit purchase");
            }
            return new OpenRouterCreditPurchaseCreateRequest(this);
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
