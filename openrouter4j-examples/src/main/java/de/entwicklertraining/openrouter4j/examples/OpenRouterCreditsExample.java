package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterServiceUnavailableException;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchase;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchaseCreateRequest;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchaseGetRequest;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchasePaymentRequired;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditPurchaseResponse;
import de.entwicklertraining.openrouter4j.credits.OpenRouterCreditsResponse;

import java.math.BigDecimal;

/**
 * Demonstrates {@code GET /credits} (the total credits purchased and used on the
 * account, in USD) and the agent credit purchase surface
 * ({@code POST /credits/purchases} and {@code GET /credits/purchases/{id}},
 * Machine Payments Protocol).
 *
 * <p>OpenRouter requires a management key for all credit endpoints; a normal
 * inference key is rejected with HTTP 403 (surfaced as
 * {@code OpenRouterPermissionDeniedException}).
 */
public class OpenRouterCreditsExample {

    public static void main(String[] args) throws InterruptedException {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Read total credits purchased and used (GET /credits).
        OpenRouterCreditsResponse response = client.credits().execute();

        System.out.println("Total credits purchased (USD): " + response.totalCredits());
        System.out.println("Total usage (USD):             " + response.totalUsage());
        if (response.totalCredits() != null && response.totalUsage() != null) {
            System.out.println("Remaining (USD):               "
                    + (response.totalCredits() - response.totalUsage()));
        }

        // 2. Agent credit purchases (/credits/purchases, Machine Payments
        //    Protocol) - built without executing to show the two-step challenge
        //    + paid-retry wire shape and the polling request.
        //    Step 1: Unpaid request with a fresh Idempotency-Key -> answers
        //            HTTP 402 with a WWW-Authenticate: Payment ... challenge
        //            (read via OpenRouterCreditPurchasePaymentRequired.of(ex)).
        String idempotencyKey = "6f1f7f0e-2b1a-4f57-9a43-3c1f6f3e8b0d";
        OpenRouterCreditPurchaseCreateRequest unpaidRequest = client.credits().purchases()
                .buy(new BigDecimal("25.00"))
                .idempotencyKey(idempotencyKey)
                .build();
        System.out.println("\nUnpaid purchase request (" + unpaidRequest.getHttpMethod()
                + " " + unpaidRequest.getRelativeUrl() + "): " + unpaidRequest.getBody()
                + " [Idempotency-Key=" + unpaidRequest.idempotencyKey() + "]");

        //    Step 2: Retry the SAME request with the SAME Idempotency-Key and
        //            the signed credential in Payment-Authorization (or in
        //            Authorization: Payment ... when the management key is sent
        //            as X-Api-Key via .header("X-Api-Key", ...)) -> answers
        //            HTTP 202 Accepted with Location and Payment-Receipt headers.
        //            Never log the raw header map or credential value.
        OpenRouterCreditPurchaseCreateRequest paidRetry = client.credits().purchases()
                .buy("25.00")
                .idempotencyKey(idempotencyKey)
                .paymentAuthorization("Payment id=\"ch_example\", method=\"tempo\", credential=\"signed\"")
                .build();
        System.out.println("Paid retry ready:              Idempotency-Key="
                + paidRetry.idempotencyKey() + ", hasPaymentAuth="
                + (paidRetry.paymentAuthorization() != null));

        //    Step 3: Poll GET /credits/purchases/{id} until status is
        //            "credited" or "failed" (purchase.isTerminal()).
        OpenRouterCreditPurchaseGetRequest pollRequest = client.credits().purchases()
                .get("pi_3PqXyZ2eZvKYlo2C0abc1234")
                .build();
        System.out.println("Poll purchase request:         " + pollRequest.getHttpMethod()
                + " " + pollRequest.getRelativeUrl());

        //    Illustrative end-to-end 402 challenge / 202 polling / 503 recovery
        //    flow (not executed unless explicitly enabled):
        if (Boolean.getBoolean("openrouter.examples.runLiveCreditPurchase")) {
            try {
                OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> accepted =
                        client.credits().purchases()
                                .buy("25.00")
                                .idempotencyKey(idempotencyKey)
                                .execute();
                System.out.println("202 Location:        " + accepted.location());
                System.out.println("202 Payment-Receipt: " + accepted.paymentReceipt());
                OpenRouterCreditPurchase purchase = accepted.purchase();
                while (purchase != null && !purchase.isTerminal()) {
                    Thread.sleep(2_000L);
                    purchase = client.credits().purchases()
                            .get(purchase.id())
                            .execute()
                            .purchase();
                }
                if (purchase != null) {
                    System.out.println("Final status: " + purchase.status()
                            + " (credited=" + purchase.isCredited()
                            + ", failureReason=" + purchase.failureReason() + ")");
                }
            } catch (OpenRouterServiceUnavailableException ex) {
                // HTTP 503: outcome of a paid request may be unknown; poll the
                // purchase from Location or error.metadata.purchase_id before
                // paying again to avoid a double charge.
                String pollLocation = ex.getApiErrorContext() != null
                        ? ex.getApiErrorContext().header("Location")
                        : null;
                System.out.println("503 unknown outcome - poll before retrying: " + pollLocation);
            } catch (ApiClient.ApiClientException ex) {
                OpenRouterCreditPurchasePaymentRequired challenge =
                        OpenRouterCreditPurchasePaymentRequired.of(ex);
                if (challenge != null && Integer.valueOf(402).equals(challenge.status())) {
                    System.out.println("402 WWW-Authenticate: " + challenge.wwwAuthenticate());
                    System.out.println("402 setup guide:      " + challenge.setup());
                } else {
                    throw ex;
                }
            }
        }
    }
}
