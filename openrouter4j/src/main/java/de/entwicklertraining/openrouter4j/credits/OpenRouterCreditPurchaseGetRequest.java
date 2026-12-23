package de.entwicklertraining.openrouter4j.credits;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Reads one agent credit purchase of the calling account from its Stripe
 * PaymentIntent:
 * {@code GET https://openrouter.ai/api/v1/credits/purchases/{id}} (operationId
 * {@code listCreditsPurchases}).
 *
 * <p><strong>Polling endpoint:</strong> after a paid
 * {@link OpenRouterCreditPurchaseCreateRequest} answers HTTP {@code 202} (or
 * after an HTTP {@code 503} whose {@code Location} header /
 * {@code error.metadata.purchase_id} names a purchase with an unknown outcome),
 * poll this endpoint until {@link OpenRouterCreditPurchase#status()} is
 * {@code "credited"} or {@code "failed"}
 * ({@link OpenRouterCreditPurchase#isTerminal()}).
 *
 * <p>Traps:
 * <ul>
 *   <li><b>Management key required:</b> only management keys can inspect credit
 *       purchases; an inference key is rejected with HTTP 403.</li>
 *   <li><b>Path segment validation:</b> {@code id} (the Stripe PaymentIntent ID,
 *       schema pattern {@code ^pi_[A-Za-z0-9]{1,64}$}) is URL-encoded into the
 *       path; {@code null}, blank and dot-segment ({@code "."} / {@code ".."})
 *       values are rejected loudly at {@link Builder#build()}.</li>
 * </ul>
 */
public final class OpenRouterCreditPurchaseGetRequest
        extends OpenRouterRequest<OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest>> {

    private final OpenRouterClient client;
    private final String id;

    private OpenRouterCreditPurchaseGetRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.id = builder.id;
    }

    /**
     * Returns the URL-encoded purchase {@code id} path segment.
     *
     * @return the URL-encoded purchase id
     */
    public String id() {
        return URLEncoder.encode(id, StandardCharsets.UTF_8);
    }

    @Override
    public String getRelativeUrl() {
        return "/credits/purchases/" + URLEncoder.encode(id, StandardCharsets.UTF_8);
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    /**
     * GET requests carry no body.
     *
     * @return always {@code null}
     */
    @Override
    public String getBody() {
        return null;
    }

    @Override
    public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> createResponse(
            String responseBody) {
        JSONObject parsed = (responseBody == null || responseBody.isBlank())
                ? new JSONObject()
                : new JSONObject(responseBody);
        return new OpenRouterCreditPurchaseResponse<>(parsed, this);
    }

    /**
     * Starting point for building an {@link OpenRouterCreditPurchaseGetRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterCreditPurchaseGetRequest> {

        private final OpenRouterClient client;
        private final String id;

        /**
         * Creates a builder bound to the given client and purchase id.
         *
         * @param client the client used to send the request
         * @param id     the purchase id (Stripe PaymentIntent ID, e.g.
         *               {@code "pi_3PqXyZ2eZvKYlo2C0abc1234"})
         */
        public Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;
        }

        @Override
        public OpenRouterCreditPurchaseGetRequest build() {
            if (id == null || id.isBlank()) {
                throw new IllegalStateException("id is required to get a credit purchase");
            }
            if (".".equals(id) || "..".equals(id)) {
                throw new IllegalStateException(
                        "id of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterCreditPurchaseGetRequest(this);
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
