package de.entwicklertraining.openrouter4j.api;

import com.sun.net.httpserver.HttpServer;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterAppAttribution;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterNotFoundException;
import de.entwicklertraining.openrouter4j.OpenRouterToolDefinition;
import de.entwicklertraining.openrouter4j.OpenRouterToolResult;
import de.entwicklertraining.openrouter4j.api.model.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Behaviour every generated operation shares, shown on one representative each. */
class GeneratedApiTest {

    private HttpServer server;
    private OpenRouterClient client;
    private String seenMethod;
    private String seenUri;
    private String seenType;
    private byte[] seenBody;
    private int status = 200;
    private volatile long delay;
    private String answerType = "application/json";
    private byte[] answer = "{}".getBytes(StandardCharsets.UTF_8);

    @BeforeEach
    void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", exchange -> {
            seenMethod = exchange.getRequestMethod();
            seenUri = exchange.getRequestURI().toString();
            seenType = exchange.getRequestHeaders().getFirst("Content-Type");
            seenBody = exchange.getRequestBody().readAllBytes();
            if (delay > 0) {
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            exchange.getResponseHeaders().set("Content-Type", answerType);
            exchange.sendResponseHeaders(status, answer.length == 0 ? -1 : answer.length);
            if (answer.length > 0) {
                exchange.getResponseBody().write(answer);
            }
            exchange.close();
        });
        server.start();
        client = new OpenRouterClient(ApiClientSettings.builder().build(), null,
                "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1");
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    private static void assertBody(String actual, String expected) {
        assertThat(new JSONObject(actual).similar(new JSONObject(expected))).as(actual).isTrue();
    }

    @Test
    void fluentRequestProducesExactlyTheFieldsThatWereSet() {
        String body = client.rerank().model("cohere/rerank-v3.5").query("q").documents("A", "B").topN(2)
                .provider(p -> p.order("Cohere").allowFallbacks(false))
                .build().getBody();
        assertBody(body, """
                {"model":"cohere/rerank-v3.5","query":"q","documents":["A","B"],"top_n":2,
                 "provider":{"order":["Cohere"],"allow_fallbacks":false}}""");
    }

    @Test
    void unionListsKeepTextAndObjects() {
        String body = client.rerank().model("m").query("q")
                .documents(CreateRerankBodyDocumentsItem.of("A"),
                        CreateRerankBodyDocumentsItem.of(CreateRerankBodyDocumentsItemObject.builder()
                                .text("B").image("https://x/y.png").build()))
                .build().getBody();
        assertThat(new JSONObject(body).getJSONArray("documents")
                .similar(new JSONArray("[\"A\",{\"text\":\"B\",\"image\":\"https://x/y.png\"}]"))).isTrue();
    }

    @Test
    void missingRequiredFieldFailsBeforeSending() {
        assertThatThrownBy(() -> client.rerank().model("m").query("q").build())
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("documents");
    }

    @Test
    void nullMeansUnsetAndExplicitNullIsSeparate() {
        assertThat(new JSONObject(client.keys().update("h").limit(5).limit((Double) null).build().getBody()).has("limit"))
                .isFalse();
        assertThat(new JSONObject(client.keys().update("h").limitNull().build().getBody()).isNull("limit")).isTrue();
        assertThat(client.keys().update("h").limitNull().build().getBody()).contains("\"limit\":null");
    }

    @Test
    void unknownFieldsCanBeSentAndRead() {
        assertBody(client.keys().create().name("n").set("brand_new", List.of(1, 2)).build().getBody(),
                "{\"name\":\"n\",\"brand_new\":[1,2]}");
        answer = "{\"data\":[{\"id\":\"a/b\",\"brand_new\":7}]}".getBytes(StandardCharsets.UTF_8);
        assertThat(client.models().execute().data().get(0).field("brand_new")).isEqualTo(7);
    }

    @Test
    void executeSendsAndReadsTypedAnswer() {
        answer = "{\"data\":[{\"id\":\"openai/x\",\"context_length\":128,\"name\":5}]}".getBytes(StandardCharsets.UTF_8);
        GetModelsResponse response = client.models().category("programming").execute();
        assertThat(seenMethod).isEqualTo("GET");
        assertThat(seenUri).isEqualTo("/api/v1/models?category=programming");
        assertThat(response.data()).hasSize(1);
        assertThat(response.data().get(0).id()).isEqualTo("openai/x");
        assertThat(response.data().get(0).contextLength()).isEqualTo(128L);
        assertThat(response.data().get(0).name()).as("wrong JSON type reads as null").isNull();
    }

    @Test
    void createdAndEmptyAnswersAreNotErrors() {
        status = 201;
        answer = "{\"data\":{\"name\":\"n\"},\"key\":\"k\"}".getBytes(StandardCharsets.UTF_8);
        assertThat(client.keys().create().name("n").execute().key()).isEqualTo("k");
        status = 204;
        answer = new byte[0];
        assertThat(client.vault().delete("s").execute().getJson().isEmpty()).isTrue();
        assertThat(seenMethod).isEqualTo("DELETE");
    }

    @Test
    void pathSegmentsAreEncodedAndDotSegmentsRejected() {
        assertThat(client.keys().get("a/b c").build().getRelativeUrl()).isEqualTo("/keys/a%2Fb%20c");
        assertThatThrownBy(() -> client.keys().get("..").build()).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void binaryAnswersKeepTheirBytes() {
        answerType = "audio/mpeg";
        answer = new byte[]{0, (byte) 0xff, 10, 13, (byte) 0x80};
        assertThat(client.audio().speech().model("m").input("hi").voice("v").execute().bytes()).isEqualTo(answer);
    }

    @Test
    void textAnswersAreReadable() {
        answerType = "text/markdown";
        answer = "# Guide".getBytes(StandardCharsets.UTF_8);
        assertThat(client.creditPurchases().guide().execute().text()).isEqualTo("# Guide");
    }

    @Test
    void uploadIsSentAsMultipart() {
        client.files().upload().file(Upload.of("abc".getBytes(StandardCharsets.UTF_8), "a.txt")).execute();
        assertThat(seenType).startsWith("multipart/form-data; boundary=");
        assertThat(new String(seenBody, StandardCharsets.UTF_8))
                .contains("name=\"file\"; filename=\"a.txt\"").contains("\r\n\r\nabc\r\n--");
        assertThatThrownBy(() -> Upload.of(new byte[1], "a\"\r\nX: y")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client.files().upload().build()).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void formIsUrlEncoded() {
        client.exchangeWorkloadIdentityToken().subjectToken("a.b+c").federationPolicyId("p 1").execute();
        assertThat(seenType).isEqualTo("application/x-www-form-urlencoded");
        assertThat(new String(seenBody, StandardCharsets.UTF_8)).contains("subject_token=a.b%2Bc")
                .contains("federation_policy_id=p+1").contains("grant_type=").contains("subject_token_type=");
    }

    @Test
    void alphaOperationsLeaveTheV1Base() {
        client.alphaDecisions().model("m").state("s").questions(java.util.Map.of()).execute();
        assertThat(seenUri).isEqualTo("/api/alpha/decisions");
        client.decisions().model("m").state("s").questions(java.util.Map.of()).execute();
        assertThat(seenUri).isEqualTo("/api/v1/decisions");
    }

    @Test
    void streamingDeliversEveryEventAndSetsTheFlag() {
        answerType = "text/event-stream";
        answer = "data: {\"a\":1}\n\ndata: {\"a\":2}\n\ndata: [DONE]\n\n".getBytes(StandardCharsets.UTF_8);
        List<String> events = new ArrayList<>();
        client.images().generate().model("m").prompt("p").stream(recorder(events)).execute();
        assertThat(new JSONObject(new String(seenBody, StandardCharsets.UTF_8)).getBoolean("stream")).isTrue();
        assertThat(events).containsExactly("{\"a\":1}", "{\"a\":2}", "complete");

        // the handwritten builders take the same path
        events.clear();
        client.messages().model("m").maxTokens(5).addMessage("user", "hi").stream(recorder(events)).execute();
        assertThat(events).containsExactly("{\"a\":1}", "{\"a\":2}", "complete");
        events.clear();
        client.responses().model("m").input("hi").stream(recorder(events)).executeWithRetry();
        assertThat(events).containsExactly("{\"a\":1}", "{\"a\":2}", "complete");
        events.clear();
        answer = "data: {\"choices\":[{\"delta\":{\"content\":\"x\"}}]}\n\ndata: [DONE]\n\n".getBytes(StandardCharsets.UTF_8);
        client.chat().completion().model("m").addMessage("user", "hi").stream(recorder(events)).execute();
        assertThat(events).containsExactly("x", "complete");
    }

    @Test
    void messagesStreamCompletesAtMessageStopWithoutDoneSentinel() {
        answerType = "text/event-stream";
        String delta = "{\"type\":\"content_block_delta\",\"delta\":{\"type\":\"text_delta\",\"text\":\"message_stop\"}}";
        String stop = "{\"type\":\"message_stop\"}";
        answer = ("event: content_block_delta\ndata: " + delta + "\n\nevent: message_stop\ndata: " + stop + "\n\n")
                .getBytes(StandardCharsets.UTF_8);
        List<String> events = new ArrayList<>();
        client.messages().model("m").maxTokens(5).addMessage("user", "hi").stream(recorder(events)).execute();
        assertThat(events).hasSize(3).endsWith(stop, "complete");
        assertThat(new JSONObject(events.get(0)).similar(new JSONObject(delta))).isTrue();
    }

    @Test
    void messagesStreamCutOffBeforeMessageStopStillFails() {
        answerType = "text/event-stream";
        answer = "data: {\"type\":\"message_delta\"}\n\n".getBytes(StandardCharsets.UTF_8);
        List<String> events = new ArrayList<>();
        client.messages().model("m").maxTokens(5).addMessage("user", "hi").stream(recorder(events)).execute();
        assertThat(events).containsExactly("{\"type\":\"message_delta\"}", "error");
    }

    @Test
    void sessionAndCacheHeadersAreSentAsHeaders() {
        var request = client.embeddings().model("m").input("hi").xSessionId("s-1")
                .xOpenRouterCache("true").xOpenRouterCacheTTL(60L).xOpenRouterCacheClear("true").build();
        assertThat(request.getAdditionalHeaders()).containsEntry("x-session-id", "s-1")
                .containsEntry("X-OpenRouter-Cache", "true")
                .containsEntry("X-OpenRouter-Cache-TTL", "60")
                .containsEntry("X-OpenRouter-Cache-Clear", "true");
        assertThat(new JSONObject(request.getBody()).keySet()).containsExactlyInAnyOrder("model", "input");
        for (var other : List.of(client.rerank().xSessionId("s-2").model("m").query("q").addDocument("d").build(),
                client.audio().speech().xSessionId("s-2").model("m").input("i").voice("v").build(),
                client.audio().transcriptions().xSessionId("s-2").model("m").inputAudio(de.entwicklertraining.openrouter4j.api.model.STTInputAudio.of(java.util.Map.of("data", "a", "format", "wav"))).build(),
                client.videos().generate().xSessionId("s-2").model("m").prompt("p").build(),
                client.images().generate().xSessionId("s-2").model("m").prompt("p").build(),
                client.images().generateOpenAiCompatible().xSessionId("s-2").model("m").prompt("p").build())) {
            assertThat(other.getAdditionalHeaders()).containsEntry("x-session-id", "s-2");
        }
    }

    @Test
    void sessionAndCacheHeadersAreAbsentUnlessSet() {
        String[] names = {"x-session-id", "X-OpenRouter-Cache", "X-OpenRouter-Cache-TTL", "X-OpenRouter-Cache-Clear"};
        assertThat(client.embeddings().model("m").input("hi").build().getAdditionalHeaders()).doesNotContainKeys(names);
        assertThat(client.embeddings().model("m").input("hi").xSessionId("s").xSessionId(null)
                .xOpenRouterCacheTTL(60L).xOpenRouterCacheTTL(null).build().getAdditionalHeaders())
                .doesNotContainKeys(names);
        for (var other : List.of(client.rerank().model("m").query("q").addDocument("d").build(),
                client.audio().speech().model("m").input("i").voice("v").build(),
                client.audio().transcriptions().model("m").inputAudio(de.entwicklertraining.openrouter4j.api.model.STTInputAudio.of(java.util.Map.of("data", "a", "format", "wav"))).build(),
                client.videos().generate().model("m").prompt("p").build(),
                client.images().generate().model("m").prompt("p").build(),
                client.images().generateOpenAiCompatible().model("m").prompt("p").build())) {
            assertThat(other.getAdditionalHeaders()).doesNotContainKeys(names);
        }
    }

    @Test
    void messagesStreamCompletesOnceWhenDoneFollowsMessageStop() {
        answerType = "text/event-stream";
        answer = "data: {\"type\":\"message_stop\"}\n\ndata: [DONE]\n\n".getBytes(StandardCharsets.UTF_8);
        List<String> events = new ArrayList<>();
        client.messages().model("m").maxTokens(5).addMessage("user", "hi").stream(recorder(events)).execute();
        assertThat(events).containsExactly("{\"type\":\"message_stop\"}", "complete");
    }

    @Test
    void realtimeModelsAreListedAndLookedUpOnTheAlphaBase() {
        answer = ("{\"data\":[{\"id\":\"openai/r\",\"input_modalities\":[{\"type\":\"audio\"}],"
                + "\"endpoints\":[{\"provider_slug\":\"p\",\"protocol\":\"x\",\"event_schema\":\"e\","
                + "\"delegation_modes\":[\"client\"]}]}]}").getBytes(StandardCharsets.UTF_8);
        var model = client.realtime().models().execute().data().get(0);
        assertThat(seenUri).isEqualTo("/api/alpha/realtime/models");
        assertThat(model.inputModalities().get(0).type()).isEqualTo("audio");
        assertThat(model.endpoints().get(0).eventSchema()).isEqualTo("e");
        assertThat(model.endpoints().get(0).delegationModes()).containsExactly("client");

        answer = "{\"id\":\"openai/r\"}".getBytes(StandardCharsets.UTF_8);
        assertThat(client.realtime().model("openai/r").execute().id()).isEqualTo("openai/r");
        assertThat(seenUri).isEqualTo("/api/alpha/realtime/models/openai/r");
    }

    private static StreamingResponseHandler<String> recorder(List<String> events) {
        return new StreamingResponseHandler<>() {
            @Override
            public void onData(String data) {
                events.add(data);
            }

            @Override
            public void onComplete() {
                events.add("complete");
            }

            @Override
            public void onError(Throwable error) {
                events.add("error");
            }
        };
    }

    @Test
    void batchOptionsPrecedeTheRequestList() {
        String body = Json.text(new JSONObject().put("requests", new JSONArray().put(1)).put("callback_url", "u").put("model", "m"));
        assertThat(body).isEqualTo("{\"callback_url\":\"u\",\"model\":\"m\",\"requests\":[1]}");
    }

    @Test
    void discriminatorIsSetAndChecked() {
        ChatContentItems part = ChatContentItems.of(ChatContentText.builder().text("hi").build());
        assertThat(new JSONObject(part.toString()).getString("type")).isEqualTo("text");
        assertThat(part.asChatContentText().text()).isEqualTo("hi");
        assertThat(part.asChatContentImage()).as("other variant").isNull();
    }

    @Test
    void entriesCanBeAddedOneByOne() {
        assertBody(client.rerank().model("m").query("q").addDocument("A").addDocument("B").build().getBody(),
                "{\"model\":\"m\",\"query\":\"q\",\"documents\":[\"A\",\"B\"]}");
        assertBody(client.decisions().model("m").state("s")
                        .addQuestion("ok", DecisionsNoulQuestion.builder().instructions("i").build()).build().getBody(),
                "{\"model\":\"m\",\"state\":\"s\",\"questions\":{\"ok\":{\"type\":\"noul\",\"instructions\":\"i\"}}}");
    }

    @Test
    void aBuiltValueDoesNotChangeWithItsBuilder() {
        ProviderPreferences.Builder builder = ProviderPreferences.builder().addOrder("A");
        ProviderPreferences first = builder.build();
        builder.addOrder("B").zdr(true);
        assertThat(first.toString()).isEqualTo("{\"order\":[\"A\"]}");
    }

    @Test
    void absentListsReadAsEmpty() {
        assertThat(client.models().execute().data()).isEmpty();
    }

    @Test
    void repeatedQueryParametersAreSentOncePerValue() {
        assertThat(client.batches().list().status("completed", "failed").build().getRelativeUrl())
                .isEqualTo("/batches?status=completed&status=failed");
    }

    @Test
    void unionReadsOnlyTheFormItHas() {
        EmbeddingsInput tokens = EmbeddingsInput.of((Object) List.of(1.5, 2));
        assertThat(tokens.asListString()).isNull();
        assertThat(tokens.asString()).isNull();
        assertThat(tokens.asListDouble()).containsExactly(1.5, 2.0);
    }

    @Test
    void messagesKeepTheOrderOfTheCalls() {
        String body = client.chat().completion().model("m")
                .messages(ChatMessages.of(ChatSystemMessage.builder().content("FIRST").build()))
                .addMessage("user", "SECOND").build().getBody();
        JSONArray messages = new JSONObject(body).getJSONArray("messages");
        assertThat(messages.getJSONObject(0).getString("content")).isEqualTo("FIRST");
        assertThat(messages.getJSONObject(1).getString("content")).isEqualTo("SECOND");
    }

    @Test
    void valuesSetTwiceAreReportedInsteadOfGuessed() {
        assertThatThrownBy(() -> client.chat().completion().model("m").addMessage("user", "x")
                .temperatureNull().temperature(0.5).build())
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("temperature is set twice");
        assertThatThrownBy(() -> client.chat().completion().model("m").addMessage("user", "x")
                .provider(p -> p.order("A")).provider("B").build()).hasMessageContaining("provider.order is set twice");
        assertThatThrownBy(() -> client.responses().model("m").input(Inputs.of("a")).input("b").build())
                .hasMessageContaining("input is set twice");
        assertThatThrownBy(() -> client.messages().model("m").maxTokens(1).addMessage("user", "a")
                .messages(MessagesMessageParam.builder().role("user").content("b").build()).build())
                .hasMessageContaining("messages is set twice");
    }

    @Test
    void setReplacesThePresetModelAndAddsMessages() {
        JSONObject body = new JSONObject(client.chat().completion().set("model", "m").addMessage("user", "a")
                .set("messages", List.of(new JSONObject().put("role", "user").put("content", "b"))).build().getBody());
        assertThat(body.getString("model")).isEqualTo("m");
        assertThat(body.getJSONArray("messages").length()).isEqualTo(2);
        assertThat(new JSONObject(client.responses().set("model", "m").input("a").build().getBody()).getString("model"))
                .isEqualTo("m");
        JSONObject anthropic = new JSONObject(client.messages().set("model", "m").set("max_tokens", 5)
                .addMessage("user", "a").build().getBody());
        assertThat(anthropic.getString("model")).isEqualTo("m");
        assertThat(anthropic.getInt("max_tokens")).isEqualTo(5);
    }

    @Test
    void streamingTimeoutIsTheSameExceptionWithAndWithoutTools() {
        delay = 2500;
        answerType = "text/event-stream";
        for (boolean withTool : new boolean[]{false, true}) {
            var chat = client.chat().completion().model("m").addMessage("user", "x").maxExecutionTimeInSeconds(1)
                    .stream(recorder(new ArrayList<>()));
            if (withTool) {
                chat.addTool(tool());
            }
            assertThatThrownBy(chat::execute).isInstanceOf(OpenRouterClient.ApiTimeoutException.class);
        }
    }

    private static OpenRouterToolDefinition tool() {
        return OpenRouterToolDefinition.builder("t").description("d").callback(c -> OpenRouterToolResult.of(new JSONObject())).build();
    }

    @Test
    void streamingThrowsTheSameExceptions() {
        status = 404;
        answer = "{\"error\":{\"message\":\"no\",\"code\":404}}".getBytes(StandardCharsets.UTF_8);
        assertThatThrownBy(() -> client.messages().model("m").maxTokens(1).addMessage("user", "x")
                .stream(recorder(new ArrayList<>())).execute()).isInstanceOf(OpenRouterNotFoundException.class);
        assertThatThrownBy(() -> client.chat().completion().model("m").addMessage("user", "x")
                .stream(recorder(new ArrayList<>())).execute()).isInstanceOf(OpenRouterNotFoundException.class);
        assertThatThrownBy(() -> client.chat().completion().model("m").addMessage("user", "x").addTool(tool())
                .stream(recorder(new ArrayList<>())).execute()).isInstanceOf(OpenRouterNotFoundException.class);
        assertThatThrownBy(() -> client.chat().completion().model("m").addMessage("user", "x").addTool(tool())
                .stream(recorder(new ArrayList<>())).executeWithExponentialBackoff())
                .isInstanceOf(OpenRouterNotFoundException.class);
    }

    @Test
    void updatesAndActionsWithoutBodyReachTheServer() {
        client.keys().update("h").disabled(true).execute();
        assertThat(seenMethod).isEqualTo("PATCH");
        assertBody(new String(seenBody, StandardCharsets.UTF_8), "{\"disabled\":true}");
        client.workspaces().upsertBudget("w", "monthly").limitUsd(5).execute();
        assertThat(seenMethod).isEqualTo("PUT");
        client.batches().cancel("b").execute();
        assertThat(seenMethod).isEqualTo("POST");
        assertThat(seenBody).isEmpty();
    }

    @Test
    void numericFiltersTakeNumbers() {
        assertThat(client.models().minPrice(0.5).build().getRelativeUrl()).isEqualTo("/models?min_price=0.5");
        assertThat(client.models().minPrice(10).build().getRelativeUrl()).isEqualTo("/models?min_price=10");
    }

    @Test
    void clientAppAttributionReachesEveryRequestAndCanBeOverridden() {
        client.appAttribution(OpenRouterAppAttribution.builder().httpReferer("https://a").appTitle("T").build());
        assertThat(client.models().build().getAdditionalHeaders())
                .containsEntry("HTTP-Referer", "https://a").containsEntry("X-OpenRouter-Title", "T");
        assertThat(client.models().header("http-referer", "https://b").build().getAdditionalHeaders())
                .containsEntry("http-referer", "https://b").doesNotContainKey("HTTP-Referer");
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "x").build().getAdditionalHeaders())
                .containsEntry("X-OpenRouter-Title", "T");
        assertThat(client.responses().model("m").input("x").build().getAdditionalHeaders())
                .containsEntry("X-OpenRouter-Title", "T");
    }

    // ---- typed fields on the handwritten builders ------------------------------------------------------------------

    @Test
    void typedFieldsJoinTheHandwrittenChatBody() {
        String body = client.chat().completion().model("m").addMessage("system", "s")
                .messages(ChatMessages.of(ChatUserMessage.builder().content("hi").build()))
                .addMessage("assistant", "a")
                .build().getBody();
        assertThat(new JSONObject(body).getJSONArray("messages").length()).isEqualTo(3);
        assertThat(body).contains("\"content\":\"hi\"");
    }

    @Test
    void typedFieldsJoinMessagesAndResponses() {
        JSONObject messages = new JSONObject(client.messages().model("m").maxTokens(5)
                .messages(MessagesMessageParam.builder().role("user").content("hi").build()).build().getBody());
        assertThat(messages.getJSONArray("messages").getJSONObject(0).getString("content")).isEqualTo("hi");
        JSONObject responses = new JSONObject(client.responses().model("m")
                .input(Inputs.of("hi")).build().getBody());
        assertThat(responses.getString("input")).isEqualTo("hi");
    }

    @Test
    void typedProviderMergesWithHandwrittenProviderOptions() {
        JSONObject body = new JSONObject(client.chat().completion().model("m").addMessage("user", "hi")
                .requireParameters(true).provider(p -> p.zdr(true)).build().getBody());
        assertThat(body.getJSONObject("provider").similar(new JSONObject("{\"require_parameters\":true,\"zdr\":true}")))
                .isTrue();
    }
}
