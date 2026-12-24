package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Buy credits with a machine payment: {@code POST /credits/purchases}
 *
 * <p>Starts an agent credit purchase paid with a Machine Payments Protocol (MPP) credential. Open USD (OUSD) is the default token on Tempo when available. Bridged USDC (USDC.e) is an alternative, and card is available when offered. Discover currencies in `x-payment-info.offers`; select a runtime challenge by its `request.currency` contract address, not a purchase-body field. The first call answers `402` with one `WWW-Authenticate: Payment ...` challenge per payment option; pay one of them and retry the same request, same `Idempotency-Key`, with the signed credential in `Payment-Authorization: Payment ...` (or in `Authorization: Payment ...` when the management key is sent as `X-Api-Key`). A paid request answers `202`: the transfer was broadcast or the card was charged, and the payment is still being confirmed, so credits arrive asynchronously. Poll the URL in the `Location` header, `GET /api/v1/credits/purchases/{id}`, until `status` is `credited` or `failed`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateCreditsPurchasesRequest extends OpenRouterRequest<CreateCreditsPurchasesResponse> {

    private final String url;
    private final String body;

    private CreateCreditsPurchasesRequest(Builder b) {
        super(b);
        this.url = "/credits/purchases" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public CreateCreditsPurchasesResponse createResponse(String responseBody) {
        return new CreateCreditsPurchasesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateCreditsPurchasesRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code credit_amount_usd}. Credits to buy, in USD with at most two decimals. The platform fee is added on top and shown in the challenge and the receipt. */
        public Builder creditAmountUsd(String value) {
            Json.put(json, "credit_amount_usd", value);
            return this;
        }

        /** Header {@code idempotency-key}. Identifies the purchase. Send the same value on the unpaid request and on the paid retry; use a new value for a new purchase. */
        public Builder idempotencyKey(String value) {
            return header("idempotency-key", value == null ? null : String.valueOf(value));
        }

        /** Header {@code Payment-Authorization}. Machine Payments Protocol credential of the second call. The specification names this header only in its text. */
        public Builder paymentAuthorization(String value) {
            return header("Payment-Authorization", value == null ? null : String.valueOf(value));
        }

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public CreateCreditsPurchasesRequest build() {
            if (whole == null) {

                Json.require(json, "credit_amount_usd");

            }

            if (headers.keySet().stream().noneMatch("idempotency-key"::equalsIgnoreCase)) {
                throw new IllegalStateException("idempotency-key is required");
            }

            return new CreateCreditsPurchasesRequest(this);
        }

        @Override
        public CreateCreditsPurchasesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateCreditsPurchasesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateCreditsPurchasesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
