package de.entwicklertraining.openrouter4j.credits;

import com.sun.net.httpserver.HttpServer;
import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.api.base.ApiErrorContext;
import de.entwicklertraining.api.base.ApiHttpConfiguration;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterServiceUnavailableException;
import de.entwicklertraining.openrouter4j.audio.OpenRouterSpeechResponse;
import de.entwicklertraining.openrouter4j.presets.OpenRouterPresetDeleteResponse;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.io.OutputStream;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests the credits and agent credit purchases ({@code /credits/purchases},
 * Machine Payments Protocol) request shapes, header emission/absence, response
 * accessors, and 402/202/204/503 HTTP fixtures.
 */
class OpenRouterCreditsTest {

    private OpenRouterClient client() {
        return new OpenRouterClient();
    }

    @Test
    void requestUsesGetMethodOnCreditsUrlWithoutBody() {
        OpenRouterCreditsRequest request = new OpenRouterCreditsRequest.Builder(client()).build();

        assertThat(request.getRelativeUrl()).isEqualTo("/credits");
        assertThat(request.getHttpMethod()).isEqualTo("GET");
        assertThat(request.getBody()).isNull();
    }

    @Test
    void accessorsAreSurfaced() {
        OpenRouterCreditsResponse response = responseOf("""
                {"data": {"total_credits": 100.5, "total_usage": 25.75}}
                """);

        assertThat(response.totalCredits()).isEqualTo(100.5);
        assertThat(response.totalUsage()).isEqualTo(25.75);
        assertThat(response.data()).isNotNull();
    }

    @Test
    void accessorsReturnNullWhenAbsent() {
        OpenRouterCreditsResponse response = responseOf("{}");

        assertThat(response.totalCredits()).isNull();
        assertThat(response.totalUsage()).isNull();
        assertThat(response.data()).isNull();
    }

    @Test
    void accessorsSwallowMalformedBodies() {
        OpenRouterCreditsResponse response = responseOf("{\"data\": \"not-an-object\"}");

        assertThat(response.totalCredits()).isNull();
        assertThat(response.totalUsage()).isNull();
        assertThat(response.data()).isNull();
    }

    // ------------------------------------------------------------------
    // Agent credit purchases (/credits/purchases, MPP)

    @Test
    void purchaseCreateRequestEmitsExactUrlMethodBodyAndOptionalHeaders() {
        OpenRouterCreditPurchaseCreateRequest minimal = client().credits().purchases()
                .buy("25.00")
                .build();
        assertThat(minimal.getRelativeUrl()).isEqualTo("/credits/purchases");
        assertThat(minimal.getHttpMethod()).isEqualTo("POST");
        JSONObject minimalBody = new JSONObject(minimal.getBody());
        assertThat(minimalBody.keySet()).containsExactly("credit_amount_usd");
        assertThat(minimalBody.getString("credit_amount_usd")).isEqualTo("25.00");
        assertThat(minimal.creditAmountUsd()).isEqualTo("25.00");
        assertThat(minimal.idempotencyKey()).isNull();
        assertThat(minimal.paymentAuthorization()).isNull();
        assertThat(minimal.getAdditionalHeaders())
                .doesNotContainKey("Idempotency-Key")
                .doesNotContainKey("Payment-Authorization");

        // String integer form passes through verbatim ("25")
        assertThat(new JSONObject(client().credits().purchases().buy("25").build().getBody())
                .getString("credit_amount_usd")).isEqualTo("25");

        // BigDecimal normalisation: "99" -> "99.00", "25.000" -> "25.00"
        assertThat(new JSONObject(client().credits().purchases().buy(new BigDecimal("99")).build().getBody())
                .getString("credit_amount_usd")).isEqualTo("99.00");
        assertThat(new JSONObject(client().credits().purchases().buy(new BigDecimal("25.000")).build().getBody())
                .getString("credit_amount_usd")).isEqualTo("25.00");

        // BigDecimal and double overloads + client.creditPurchases() alias + no-arg buy()
        OpenRouterCreditPurchaseCreateRequest fromBigDecimal = client().creditPurchases()
                .buy(new BigDecimal("10.5"))
                .idempotencyKey("6f1f7f0e-2b1a-4f57-9a43-3c1f6f3e8b0d")
                .paymentAuthorization("Payment id=\"ch_1\", method=\"tempo\", credential=\"sig\"")
                .header("X-Api-Key", "sk-or-v1-example-mgmt-key-not-real")
                .build();
        assertThat(new JSONObject(fromBigDecimal.getBody()).toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("credit_amount_usd", "10.50"));
        assertThat(fromBigDecimal.creditAmountUsd()).isEqualTo("10.50");
        assertThat(fromBigDecimal.idempotencyKey()).isEqualTo("6f1f7f0e-2b1a-4f57-9a43-3c1f6f3e8b0d");
        assertThat(fromBigDecimal.paymentAuthorization())
                .isEqualTo("Payment id=\"ch_1\", method=\"tempo\", credential=\"sig\"");
        assertThat(fromBigDecimal.getAdditionalHeaders())
                .containsEntry("Idempotency-Key", "6f1f7f0e-2b1a-4f57-9a43-3c1f6f3e8b0d")
                .containsEntry("Payment-Authorization", "Payment id=\"ch_1\", method=\"tempo\", credential=\"sig\"")
                .containsEntry("X-Api-Key", "sk-or-v1-example-mgmt-key-not-real");

        OpenRouterCreditPurchaseCreateRequest fromDouble = client().credits().purchases()
                .buy(50.0)
                .build();
        assertThat(new JSONObject(fromDouble.getBody()).getString("credit_amount_usd"))
                .isEqualTo("50.00");

        OpenRouterCreditPurchaseCreateRequest fromNoArg = client().credits().purchases()
                .buy()
                .creditAmountUsd("12.34")
                .creditAmountUsd(new BigDecimal("99"))
                .creditAmountUsd(7.25)
                .build();
        assertThat(new JSONObject(fromNoArg.getBody()).getString("credit_amount_usd"))
                .isEqualTo("7.25");
    }

    @Test
    void purchaseCreateRequestUnsetsHeadersCaseInsensitivelyAndValidatesInputsLoudly() {
        OpenRouterCreditPurchaseCreateRequest unset = client().credits().purchases()
                .buy("25.00")
                .idempotencyKey("key-1")
                .idempotencyKey(null)
                .paymentAuthorization("Payment abc")
                .paymentAuthorization(null)
                .header("X-Custom", "val")
                .header("x-custom", null)
                .build();
        assertThat(unset.idempotencyKey()).isNull();
        assertThat(unset.paymentAuthorization()).isNull();
        assertThat(unset.getAdditionalHeaders())
                .doesNotContainKey("Idempotency-Key")
                .doesNotContainKey("Payment-Authorization")
                .doesNotContainKey("X-Custom")
                .doesNotContainKey("x-custom");

        // Case-insensitive replacement between header(...) and typed methods
        OpenRouterCreditPurchaseCreateRequest replacedCaseInsensitively = client().credits().purchases()
                .buy("25.00")
                .header("idempotency-key", "lower-first")
                .idempotencyKey("canonical-second")
                .build();
        assertThat(replacedCaseInsensitively.idempotencyKey()).isEqualTo("canonical-second");
        assertThat(replacedCaseInsensitively.getAdditionalHeaders())
                .containsOnlyKeys("Idempotency-Key")
                .containsEntry("Idempotency-Key", "canonical-second");

        // Boundary idempotency keys: 1 and 255 characters accepted
        assertThat(client().credits().purchases().buy("1.00").idempotencyKey("a").build().idempotencyKey())
                .isEqualTo("a");
        String maxKey = "k".repeat(255);
        assertThat(client().credits().purchases().buy("1.00").idempotencyKey(maxKey).build().idempotencyKey())
                .isEqualTo(maxKey);

        // Loud validation on missing/invalid USD amounts
        assertThatThrownBy(() -> client().credits().purchases().buy().build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("credit_amount_usd");
        assertThatThrownBy(() -> client().credits().purchases().buy((String) null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("0.00"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("-5.00"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("25.123"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("abc"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy((BigDecimal) null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(new BigDecimal("1.999")))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(0.0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(-1.0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(Double.NaN))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy(Double.POSITIVE_INFINITY))
                .isInstanceOf(IllegalArgumentException.class);

        // Loud validation on headers (empty, > 255, CR/LF)
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").idempotencyKey(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").idempotencyKey("k".repeat(256)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").idempotencyKey("bad\r\nkey"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").paymentAuthorization("   "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").paymentAuthorization("Payment\nboom"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").header(" ", "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").header("Bad\rName", "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().credits().purchases().buy("10.00").header("X-Ok", "bad\nval"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void purchaseGetRequestEncodesIdAndRejectsBlankOrDotSegments() {
        OpenRouterCreditPurchaseGetRequest request = client().credits().purchases()
                .get("pi_3PqXyZ2eZvKYlo2C0abc1234")
                .build();
        assertThat(request.getRelativeUrl()).isEqualTo("/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
        assertThat(request.getHttpMethod()).isEqualTo("GET");
        assertThat(request.getBody()).isNull();
        assertThat(request.id()).isEqualTo("pi_3PqXyZ2eZvKYlo2C0abc1234");

        OpenRouterCreditPurchaseGetRequest encoded = client().credits().purchases()
                .get("pi_with space/slash")
                .build();
        assertThat(encoded.getRelativeUrl()).isEqualTo("/credits/purchases/pi_with+space%2Fslash");
        assertThat(encoded.id()).isEqualTo("pi_with+space%2Fslash");

        assertThatThrownBy(() -> client().credits().purchases().get(null).build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("id");
        assertThatThrownBy(() -> client().credits().purchases().get("   ").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("id");
        assertThatThrownBy(() -> client().credits().purchases().get(".").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("\".\"");
        assertThatThrownBy(() -> client().credits().purchases().get("..").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("\"..\"");
    }

    @Test
    void purchaseResponseAndViewSurfaceAllDocumentedFieldsHeadersAndSwallowMalformedData() {
        OpenRouterCreditPurchaseCreateRequest req = client().credits().purchases().buy("25.00").build();
        OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> resp = req.createResponse("""
                {
                  "data": {
                    "id": "pi_3PqXyZ2eZvKYlo2C0abc1234",
                    "status": "processing",
                    "credit_amount_usd": "25.00",
                    "platform_fee_usd": "1.38",
                    "total_charged_usd": "26.38",
                    "protocol": "mpp",
                    "network": "tempo",
                    "failure_reason": null,
                    "created_at": "2026-11-14T05:00:00Z"
                  }
                }
                """);
        resp.setResponseHeaders(Map.of(
                "Location", "/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234",
                "Payment-Receipt", "0x8f3c2b1a9e7d6c5b4a39281706f5e4d3c2b1a09f8e7d6c5b4a39281706f5e4d3"));

        assertThat(resp.location()).isEqualTo("/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
        assertThat(resp.paymentReceipt())
                .isEqualTo("0x8f3c2b1a9e7d6c5b4a39281706f5e4d3c2b1a09f8e7d6c5b4a39281706f5e4d3");
        OpenRouterCreditPurchase purchase = resp.purchase();
        assertThat(purchase).isNotNull();
        assertThat(purchase.id()).isEqualTo("pi_3PqXyZ2eZvKYlo2C0abc1234");
        assertThat(purchase.status()).isEqualTo("processing");
        assertThat(purchase.isTerminal()).isFalse();
        assertThat(purchase.isCredited()).isFalse();
        assertThat(purchase.isFailed()).isFalse();
        assertThat(purchase.creditAmountUsd()).isEqualTo("25.00");
        assertThat(purchase.platformFeeUsd()).isEqualTo("1.38");
        assertThat(purchase.totalChargedUsd()).isEqualTo("26.38");
        assertThat(purchase.protocol()).isEqualTo("mpp");
        assertThat(purchase.network()).isEqualTo("tempo");
        assertThat(purchase.failureReason()).isNull();
        assertThat(purchase.createdAt()).isEqualTo("2026-11-14T05:00:00Z");

        // Terminal states: credited and failed
        OpenRouterCreditPurchase credited = new OpenRouterCreditPurchase(
                new JSONObject().put("status", "credited"));
        assertThat(credited.isTerminal()).isTrue();
        assertThat(credited.isCredited()).isTrue();
        assertThat(credited.isFailed()).isFalse();

        OpenRouterCreditPurchase failed = new OpenRouterCreditPurchase(
                new JSONObject().put("status", "failed").put("failure_reason", "insufficient_funds"));
        assertThat(failed.isTerminal()).isTrue();
        assertThat(failed.isCredited()).isFalse();
        assertThat(failed.isFailed()).isTrue();
        assertThat(failed.failureReason()).isEqualTo("insufficient_funds");

        // Detached copy semantics on OpenRouterCreditPurchase
        JSONObject raw = new JSONObject().put("id", "pi_1").put("status", "awaiting_payment");
        OpenRouterCreditPurchase detached = new OpenRouterCreditPurchase(raw);
        raw.put("id", "mutated");
        detached.json().put("id", "mutated_again");
        assertThat(detached.id()).isEqualTo("pi_1");

        // Swallow paths: null/empty body, non-object data, wrong-typed scalars (no coercion)
        assertThat(req.createResponse("").purchase()).isNull();
        assertThat(req.createResponse("{}").purchase()).isNull();
        assertThat(req.createResponse("{\"data\": 123}").purchase()).isNull();
        assertThat(req.createResponse("{}").location()).isNull();
        assertThat(req.createResponse("{}").paymentReceipt()).isNull();

        OpenRouterCreditPurchase wrongTypes = new OpenRouterCreditPurchase(new JSONObject("""
                {
                  "id": 123,
                  "status": true,
                  "credit_amount_usd": 25.0,
                  "platform_fee_usd": [],
                  "total_charged_usd": {},
                  "protocol": 99,
                  "network": false,
                  "failure_reason": 404,
                  "created_at": 1700000000
                }
                """));
        assertThat(wrongTypes.id()).isNull();
        assertThat(wrongTypes.status()).isNull();
        assertThat(wrongTypes.isTerminal()).isFalse();
        assertThat(wrongTypes.creditAmountUsd()).isNull();
        assertThat(wrongTypes.platformFeeUsd()).isNull();
        assertThat(wrongTypes.totalChargedUsd()).isNull();
        assertThat(wrongTypes.protocol()).isNull();
        assertThat(wrongTypes.network()).isNull();
        assertThat(wrongTypes.failureReason()).isNull();
        assertThat(wrongTypes.createdAt()).isNull();
        assertThat(new OpenRouterCreditPurchase(null).id()).isNull();
    }

    @Test
    void paymentRequired402ChallengeAnd202PollingFlowAgainstLocalHttpFixtures() throws Exception {
        AtomicReference<List<String>> capturedAuthHeaders = new AtomicReference<>();
        AtomicReference<List<String>> capturedXApiKeyHeaders = new AtomicReference<>();
        AtomicReference<List<String>> capturedRefererHeaders = new AtomicReference<>();
        AtomicReference<List<String>> concurrentGetAuthHeaders = new AtomicReference<>();
        java.util.concurrent.CountDownLatch slowOverrideEntered = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.CountDownLatch releaseSlowOverride = new java.util.concurrent.CountDownLatch(1);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.setExecutor(java.util.concurrent.Executors.newCachedThreadPool());
        try {
            server.createContext("/api/v1/presets/no-content-slug", exchange -> {
                exchange.getResponseHeaders().add("X-Generation-Id", "gen_204");
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
            });
            server.createContext("/api/v1/audio/speech", exchange -> {
                byte[] audio = new byte[]{1, 2, 3, 4};
                exchange.getResponseHeaders().add("X-Generation-Id", "gen_audio_202");
                exchange.sendResponseHeaders(202, audio.length);
                try (OutputStream out = exchange.getResponseBody()) {
                    out.write(audio);
                }
            });
            AtomicReference<List<String>> capturedAlphaAuthHeaders = new AtomicReference<>();
            AtomicReference<List<String>> capturedAlphaProbeHeaders = new AtomicReference<>();
            server.createContext("/api/alpha/decisions", exchange -> {
                capturedAlphaAuthHeaders.set(exchange.getRequestHeaders().get("Authorization"));
                capturedAlphaProbeHeaders.set(exchange.getRequestHeaders().get("X-Probe"));
                String body = """
                        {
                          "id": "gen-dec-1",
                          "model": "typesafe/jev-1.14",
                          "provider": "TypeSafe",
                          "answers": {"ok": {"type": "noul", "noul": 0.9}},
                          "usage": {"input_tokens": 10, "output_tokens": 0, "cost": 0.00001}
                        }
                        """;
                byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream out = exchange.getResponseBody()) {
                    out.write(bytes);
                }
            });
            AtomicReference<List<String>> capturedStreamAuthHeaders = new AtomicReference<>();
            server.createContext("/api/v1/chat/completions", exchange -> {
                capturedStreamAuthHeaders.set(exchange.getRequestHeaders().get("Authorization"));
                exchange.getResponseHeaders().add("Content-Type", "text/event-stream");
                String sse = "data: {\"id\":\"gen-1\",\"model\":\"openai/gpt-4o-mini\",\"choices\":[{\"index\":0,\"delta\":{\"role\":\"assistant\",\"content\":\"hi\"},\"finish_reason\":\"stop\"}]}\n\n"
                        + "data: [DONE]\n\n";
                byte[] bytes = sse.getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream out = exchange.getResponseBody()) {
                    out.write(bytes);
                }
            });
            server.createContext("/api/v1/credits/purchases", exchange -> {
                capturedAuthHeaders.set(exchange.getRequestHeaders().get("Authorization"));
                capturedXApiKeyHeaders.set(exchange.getRequestHeaders().get("X-Api-Key"));
                capturedRefererHeaders.set(exchange.getRequestHeaders().get("HTTP-Referer"));
                String path = exchange.getRequestURI().getPath();
                if (path.endsWith("/pi_concurrent_check")) {
                    concurrentGetAuthHeaders.set(exchange.getRequestHeaders().get("Authorization"));
                }
                if (path.endsWith("/pi_3PqXyZ2eZvKYlo2C0abc1234") || path.endsWith("/pi_concurrent_check")) {
                    String body = """
                            {
                              "data": {
                                "id": "pi_3PqXyZ2eZvKYlo2C0abc1234",
                                "status": "credited",
                                "credit_amount_usd": "25.00",
                                "platform_fee_usd": "1.38",
                                "total_charged_usd": "26.38",
                                "protocol": "mpp",
                                "network": "tempo",
                                "failure_reason": null,
                                "created_at": "2026-11-14T05:00:00Z"
                              }
                            }
                            """;
                    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
                    exchange.sendResponseHeaders(200, bytes.length);
                    try (OutputStream out = exchange.getResponseBody()) {
                        out.write(bytes);
                    }
                    return;
                }
                String paymentAuth = exchange.getRequestHeaders().getFirst("Payment-Authorization");
                String authHeader = exchange.getRequestHeaders().getFirst("Authorization");
                String idemKey = exchange.getRequestHeaders().getFirst("Idempotency-Key");
                if ("slow-concurrent-override".equals(idemKey)) {
                    slowOverrideEntered.countDown();
                    try {
                        releaseSlowOverride.await(5, java.util.concurrent.TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                if ("simulate-503".equals(idemKey)) {
                    exchange.getResponseHeaders().add(
                            "Location", "/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
                    String body = """
                            {
                              "error": {
                                "code": 503,
                                "message": "The payment transfer could not be confirmed; poll the purchase before retrying",
                                "metadata": {
                                  "purchase_id": "pi_3PqXyZ2eZvKYlo2C0abc1234"
                                }
                              }
                            }
                            """;
                    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
                    exchange.sendResponseHeaders(503, bytes.length);
                    try (OutputStream out = exchange.getResponseBody()) {
                        out.write(bytes);
                    }
                    return;
                }
                boolean hasPaymentCredential = paymentAuth != null
                        || (authHeader != null && authHeader.startsWith("Payment "));
                if (!hasPaymentCredential) {
                    exchange.getResponseHeaders().add(
                            "WWW-Authenticate",
                            "Payment id=\"ch_tempo_1\", method=\"tempo\", intent=\"charge\", amount=\"26.38\"");
                    exchange.getResponseHeaders().add(
                            "Link",
                            "<https://openrouter.ai/api/v1/credits/purchases/setup>; rel=\"help\"");
                    String problemBody = """
                            {
                              "type": "https://paymentauth.org/problems/payment-required",
                              "title": "Payment Required",
                              "status": 402,
                              "detail": "Sign an MPP credential to complete the credit purchase.",
                              "challengeId": "ch_tempo_1",
                              "setup": "https://openrouter.ai/api/v1/credits/purchases/setup"
                            }
                            """;
                    byte[] bytes = problemBody.getBytes(StandardCharsets.UTF_8);
                    exchange.sendResponseHeaders(402, bytes.length);
                    try (OutputStream out = exchange.getResponseBody()) {
                        out.write(bytes);
                    }
                } else {
                    exchange.getResponseHeaders().add(
                            "Location", "/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
                    exchange.getResponseHeaders().add(
                            "Payment-Receipt", "0x8f3c2b1a9e7d6c5b4a39281706f5e4d3c2b1a09f8e7d6c5b4a39281706f5e4d3");
                    String acceptedBody = """
                            {
                              "data": {
                                "id": "pi_3PqXyZ2eZvKYlo2C0abc1234",
                                "status": "processing",
                                "credit_amount_usd": "25.00",
                                "platform_fee_usd": "1.38",
                                "total_charged_usd": "26.38",
                                "protocol": "mpp",
                                "network": "tempo",
                                "failure_reason": null,
                                "created_at": "2026-11-14T05:00:00Z"
                              }
                            }
                            """;
                    byte[] bytes = acceptedBody.getBytes(StandardCharsets.UTF_8);
                    exchange.sendResponseHeaders(202, bytes.length);
                    try (OutputStream out = exchange.getResponseBody()) {
                        out.write(bytes);
                    }
                }
            });
            server.start();
            String baseUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1";
            OpenRouterClient localClient = new OpenRouterClient(
                    ApiClientSettings.builder().maxRetries(1).build(),
                    ApiHttpConfiguration.builder()
                            .header("Authorization", "Bearer sk-or-v1-example-key-not-real")
                            .header("HTTP-Referer", "https://example.test")
                            .build(),
                    baseUrl);

            // Step 1: Unpaid request -> 402 Payment Required challenge
            String idempotencyKey = "6f1f7f0e-2b1a-4f57-9a43-3c1f6f3e8b0d";
            ApiClient.ApiClientException unpaidEx = org.junit.jupiter.api.Assertions.assertThrows(
                    ApiClient.ApiClientException.class,
                    () -> localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey(idempotencyKey)
                            .execute());
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-example-key-not-real");

            OpenRouterCreditPurchasePaymentRequired challenge =
                    OpenRouterCreditPurchasePaymentRequired.of(unpaidEx);
            assertThat(challenge).isNotNull();
            assertThat(challenge.status()).isEqualTo(402);
            assertThat(challenge.type()).isEqualTo("https://paymentauth.org/problems/payment-required");
            assertThat(challenge.title()).isEqualTo("Payment Required");
            assertThat(challenge.detail()).isEqualTo("Sign an MPP credential to complete the credit purchase.");
            assertThat(challenge.challengeId()).isEqualTo("ch_tempo_1");
            assertThat(challenge.setup()).isEqualTo("https://openrouter.ai/api/v1/credits/purchases/setup");
            assertThat(challenge.wwwAuthenticate())
                    .isEqualTo("Payment id=\"ch_tempo_1\", method=\"tempo\", intent=\"charge\", amount=\"26.38\"");
            assertThat(challenge.link())
                    .isEqualTo("<https://openrouter.ai/api/v1/credits/purchases/setup>; rel=\"help\"");
            assertThat(challenge.json()).isNotNull();

            // Step 2a: Paid retry with Payment-Authorization header -> 202 Accepted
            OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> accepted =
                    localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey(idempotencyKey)
                            .paymentAuthorization("Payment id=\"ch_tempo_1\", method=\"tempo\", credential=\"signed\"")
                            .execute();
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-example-key-not-real");
            assertThat(accepted.location())
                    .isEqualTo("/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
            assertThat(accepted.paymentReceipt())
                    .isEqualTo("0x8f3c2b1a9e7d6c5b4a39281706f5e4d3c2b1a09f8e7d6c5b4a39281706f5e4d3");
            assertThat(accepted.purchase()).isNotNull();
            assertThat(accepted.purchase().status()).isEqualTo("processing");
            assertThat(accepted.purchase().isTerminal()).isFalse();

            // Step 2b: Paid retry with alternative X-Api-Key + Authorization: Payment ... layout:
            // the client's global Authorization: Bearer header must be suppressed for that call
            // so only a single Authorization header ("Payment ...") reaches the server, and
            // restored for subsequent calls.
            OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest> acceptedViaAuthOverride =
                    localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey(idempotencyKey)
                            .header("X-Api-Key", "sk-or-v1-example-mgmt-key-not-real")
                            .header("Authorization", "Payment id=\"ch_tempo_1\", method=\"tempo\", credential=\"signed\"")
                            .execute();
            assertThat(acceptedViaAuthOverride.purchase()).isNotNull();
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Payment id=\"ch_tempo_1\", method=\"tempo\", credential=\"signed\"");
            assertThat(capturedXApiKeyHeaders.get())
                    .containsExactly("sk-or-v1-example-mgmt-key-not-real");
            assertThat(capturedRefererHeaders.get())
                    .containsExactly("https://example.test");

            // Step 2c: Concurrency & exception-restore checks on Authorization override:
            // while an Authorization-override request is in flight on another thread,
            // a concurrent ordinary request on the same client must still send
            // "Authorization: Bearer ...". And when an Authorization-override request
            // fails (503), the global Authorization header must still be restored.
            java.util.concurrent.CompletableFuture<OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseCreateRequest>> inFlightOverride =
                    java.util.concurrent.CompletableFuture.supplyAsync(() -> localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey("slow-concurrent-override")
                            .header("X-Api-Key", "sk-or-v1-example-mgmt-key-not-real")
                            .header("Authorization", "Payment id=\"ch_tempo_1\", method=\"tempo\", credential=\"signed\"")
                            .execute());
            assertThat(slowOverrideEntered.await(5, java.util.concurrent.TimeUnit.SECONDS)).isTrue();
            OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> concurrentGet =
                    localClient.credits().purchases()
                            .get("pi_concurrent_check")
                            .execute();
            assertThat(concurrentGet.purchase()).isNotNull();
            assertThat(concurrentGetAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-example-key-not-real");
            releaseSlowOverride.countDown();
            assertThat(inFlightOverride.get(5, java.util.concurrent.TimeUnit.SECONDS).purchase()).isNotNull();

            org.junit.jupiter.api.Assertions.assertThrows(
                    OpenRouterServiceUnavailableException.class,
                    () -> localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey("simulate-503")
                            .header("X-Api-Key", "sk-or-v1-example-mgmt-key-not-real")
                            .header("Authorization", "Payment id=\"ch_tempo_1\", credential=\"signed\"")
                            .execute());
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Payment id=\"ch_tempo_1\", credential=\"signed\"");

            // Step 3: Poll GET /credits/purchases/{id} -> 200 OK with terminal status "credited"
            // (and verify the global Authorization: Bearer header was restored after Step 2b)
            OpenRouterCreditPurchaseResponse<OpenRouterCreditPurchaseGetRequest> polled =
                    localClient.credits().purchases()
                            .get(accepted.purchase().id())
                            .execute();
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-example-key-not-real");
            assertThat(polled.purchase()).isNotNull();
            assertThat(polled.purchase().status()).isEqualTo("credited");
            assertThat(polled.purchase().isTerminal()).isTrue();
            assertThat(polled.purchase().isCredited()).isTrue();

            // Step 4: 503 unknown-outcome response exposes Location header and error.metadata.purchase_id
            OpenRouterServiceUnavailableException ex503 = org.junit.jupiter.api.Assertions.assertThrows(
                    OpenRouterServiceUnavailableException.class,
                    () -> localClient.credits().purchases()
                            .buy("25.00")
                            .idempotencyKey("simulate-503")
                            .paymentAuthorization("Payment id=\"ch_tempo_1\", credential=\"signed\"")
                            .execute());
            assertThat(ex503.getApiErrorContext().header("Location"))
                    .isEqualTo("/api/v1/credits/purchases/pi_3PqXyZ2eZvKYlo2C0abc1234");
            assertThat(ex503.errorMetadata()).isNotNull();
            assertThat(ex503.errorMetadata().getString("purchase_id"))
                    .isEqualTo("pi_3PqXyZ2eZvKYlo2C0abc1234");

            // Step 5: 204 No Content (empty body) and 202 binary response through OpenRouterClient.runRequest
            OpenRouterPresetDeleteResponse delete204 = localClient.presets()
                    .delete("no-content-slug")
                    .execute();
            assertThat(delete204.preset()).isNull();
            assertThat(delete204.generationIdHeader()).isEqualTo("gen_204");

            OpenRouterSpeechResponse binary202 = localClient.audio().speech()
                    .model("openai/gpt-4o-mini-tts")
                    .input("hello")
                    .voice("alloy")
                    .execute();
            assertThat(binary202.bytes()).containsExactly(1, 2, 3, 4);
            assertThat(binary202.generationIdHeader()).isEqualTo("gen_audio_202");

            // Step 6: Verify buildHttpConfig preserves user requestModifiers (and their ordering
            // AFTER the client's global Authorization modifier so a caller modifier can override
            // Authorization or add custom headers), preserves streaming settings, authenticates
            // SSE streaming requests, and keeps explicit credentials on the lazy alphaClient()
            // even when OPENROUTER_API_KEY is set in the environment.
            OpenRouterClient customConfigClient = new OpenRouterClient(
                    ApiClientSettings.builder().maxRetries(1).build(),
                    ApiHttpConfiguration.builder()
                            .header("authorization", "Bearer sk-or-v1-explicit-client-key-not-real")
                            .requestModifiers(List.of(reqBuilder -> reqBuilder.setHeader("X-Probe", "probe-1")))
                            .streamingEnabled(false)
                            .streamingFormat(de.entwicklertraining.api.base.streaming.StreamingFormat.JSON_LINES)
                            .streamingHeaders(Map.of("X-Stream-Custom", "stream-val"))
                            .build(),
                    baseUrl);
            java.lang.reflect.Field httpConfigField = ApiClient.class.getDeclaredField("httpConfig");
            httpConfigField.setAccessible(true);
            ApiHttpConfiguration rebuiltConfig = (ApiHttpConfiguration) httpConfigField.get(customConfigClient);
            assertThat(rebuiltConfig.isStreamingEnabled()).isFalse();
            assertThat(rebuiltConfig.getDefaultStreamingFormat())
                    .isEqualTo(de.entwicklertraining.api.base.streaming.StreamingFormat.JSON_LINES);
            assertThat(rebuiltConfig.getStreamingHeaders())
                    .containsEntry("X-Stream-Custom", "stream-val");

            customConfigClient.decisions()
                    .model("typesafe/jev-1.14")
                    .state("state text")
                    .question("ok", de.entwicklertraining.openrouter4j.decisions.OpenRouterDecisionQuestion.noul("is ok?"))
                    .execute();
            assertThat(capturedAlphaAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-explicit-client-key-not-real");
            assertThat(capturedAlphaProbeHeaders.get())
                    .containsExactly("probe-1");

            // Caller request modifier that rotates/overrides Authorization runs AFTER the
            // client's global Authorization modifier and therefore wins:
            OpenRouterClient rotatingAuthClient = new OpenRouterClient(
                    ApiClientSettings.builder().maxRetries(1).build(),
                    ApiHttpConfiguration.builder()
                            .header("Authorization", "Bearer sk-or-v1-initial-key-not-real")
                            .requestModifiers(List.of(
                                    reqBuilder -> reqBuilder.setHeader("Authorization", "Bearer sk-or-v1-rotated-key-not-real")))
                            .build(),
                    baseUrl);
            rotatingAuthClient.credits().purchases().get("pi_3PqXyZ2eZvKYlo2C0abc1234").execute();
            assertThat(capturedAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-rotated-key-not-real");

            // Streaming chat completion sends the global Authorization: Bearer header:
            localClient.chat().completion()
                    .model("openai/gpt-4o-mini")
                    .addMessage("user", "hi")
                    .stream(new de.entwicklertraining.api.base.streaming.StreamingResponseHandler<String>() {
                        @Override
                        public void onData(String chunk) {
                        }

                        @Override
                        public void onComplete() {
                        }

                        @Override
                        public void onError(Throwable throwable) {
                        }
                    })
                    .executeAsync()
                    .get(5, java.util.concurrent.TimeUnit.SECONDS);
            assertThat(capturedStreamAuthHeaders.get())
                    .containsExactly("Bearer sk-or-v1-example-key-not-real");
        } finally {
            server.stop(0);
        }

        // Swallow paths on OpenRouterCreditPurchasePaymentRequired
        assertThat(OpenRouterCreditPurchasePaymentRequired.of(null)).isNull();
        assertThat(OpenRouterCreditPurchasePaymentRequired.of(new RuntimeException("no ctx"))).isNull();
        assertThat(OpenRouterCreditPurchasePaymentRequired.fromContext(null)).isNull();

        OpenRouterCreditPurchasePaymentRequired nonJson = OpenRouterCreditPurchasePaymentRequired.fromContext(
                new ApiErrorContext(402, "not-json", Map.of()));
        assertThat(nonJson.json()).isNull();
        assertThat(nonJson.type()).isNull();
        assertThat(nonJson.status()).isNull();
        assertThat(nonJson.wwwAuthenticate()).isNull();

        OpenRouterCreditPurchasePaymentRequired wrongScalarTypes = new OpenRouterCreditPurchasePaymentRequired(
                new JSONObject("""
                        {
                          "type": 1,
                          "title": false,
                          "status": "402",
                          "setup": [],
                          "detail": {},
                          "challengeId": 99
                        }
                        """));
        assertThat(wrongScalarTypes.type()).isNull();
        assertThat(wrongScalarTypes.title()).isNull();
        assertThat(wrongScalarTypes.status()).isNull();
        assertThat(wrongScalarTypes.setup()).isNull();
        assertThat(wrongScalarTypes.detail()).isNull();
        assertThat(wrongScalarTypes.challengeId()).isNull();
    }

    private OpenRouterCreditsResponse responseOf(String json) {
        OpenRouterCreditsRequest request = new OpenRouterCreditsRequest.Builder(client()).build();
        return request.createResponse(json);
    }
}
