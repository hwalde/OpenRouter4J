package de.entwicklertraining.openrouter4j.chat.completion;

import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterAppAttribution;
import de.entwicklertraining.openrouter4j.OpenRouterCacheMarker;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterDatetimeServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterDeferredToolsControl;
import de.entwicklertraining.openrouter4j.OpenRouterDeferredToolsSearchStrategy;
import de.entwicklertraining.openrouter4j.OpenRouterGenericPlugin;
import de.entwicklertraining.openrouter4j.OpenRouterGenericServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterImageConfig;
import de.entwicklertraining.openrouter4j.OpenRouterImageDetail;
import de.entwicklertraining.openrouter4j.OpenRouterVideoProcessing;
import de.entwicklertraining.openrouter4j.OpenRouterJsonSchema;
import de.entwicklertraining.openrouter4j.OpenRouterPercentileCutoffs;
import de.entwicklertraining.openrouter4j.OpenRouterPlugin;
import de.entwicklertraining.openrouter4j.OpenRouterServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterStopCondition;
import de.entwicklertraining.openrouter4j.OpenRouterToolDefinition;
import de.entwicklertraining.openrouter4j.OpenRouterToolResult;
import de.entwicklertraining.openrouter4j.OpenRouterToolSearchServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterTraceConfig;
import de.entwicklertraining.openrouter4j.OpenRouterWebFetchServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterWebSearchPlugin;
import de.entwicklertraining.openrouter4j.OpenRouterWebSearchServerTool;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OpenRouterChatCompletionRequestTest {

    private OpenRouterChatCompletionRequest.Builder baseBuilder() {
        return OpenRouterChatCompletionRequest.builder(new OpenRouterClient())
                .model("test/model")
                .addMessage("user", "Hello");
    }

    private JSONObject bodyOf(OpenRouterChatCompletionRequest.Builder builder) {
        return new JSONObject(builder.build().getBody());
    }

    @Test
    void noProviderObjectWhenNothingIsSet() {
        JSONObject body = bodyOf(baseBuilder());
        assertThat(body.has("provider")).isFalse();
    }

    @Test
    void providerObjectWithOrderOnly() {
        JSONObject body = bodyOf(baseBuilder().provider("alibaba", "deepseek"));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getJSONArray("order").toList()).containsExactly("alibaba", "deepseek");
        assertThat(provider.has("require_parameters")).isFalse();
        assertThat(provider.has("allow_fallbacks")).isFalse();
    }

    @Test
    void providerObjectWithRequireParametersOnly() {
        JSONObject body = bodyOf(baseBuilder().requireParameters(true));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getBoolean("require_parameters")).isTrue();
        assertThat(provider.has("order")).isFalse();
        assertThat(provider.has("allow_fallbacks")).isFalse();
    }

    @Test
    void providerObjectWithAllowFallbacksOnly() {
        JSONObject body = bodyOf(baseBuilder().allowFallbacks(false));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getBoolean("allow_fallbacks")).isFalse();
        assertThat(provider.has("order")).isFalse();
        assertThat(provider.has("require_parameters")).isFalse();
    }

    @Test
    void providerObjectWithAllOptionsCombined() {
        JSONObject body = bodyOf(baseBuilder()
                .provider("alibaba")
                .requireParameters(true)
                .allowFallbacks(false));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getJSONArray("order").toList()).containsExactly("alibaba");
        assertThat(provider.getBoolean("require_parameters")).isTrue();
        assertThat(provider.getBoolean("allow_fallbacks")).isFalse();
    }

    @Test
    void explicitFalseRequireParametersIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().requireParameters(false));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getBoolean("require_parameters")).isFalse();
    }

    @Test
    void explicitTrueAllowFallbacksIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().allowFallbacks(true));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getBoolean("allow_fallbacks")).isTrue();
    }

    @Test
    void requestAccessorsExposeProviderRoutingOptions() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .provider("alibaba")
                .requireParameters(true)
                .allowFallbacks(false)
                .build();

        assertThat(request.providers()).containsExactly("alibaba");
        assertThat(request.requireParameters()).isTrue();
        assertThat(request.allowFallbacks()).isFalse();
    }

    @Test
    void unsetProviderRoutingOptionsAreNull() {
        OpenRouterChatCompletionRequest request = baseBuilder().build();

        assertThat(request.requireParameters()).isNull();
        assertThat(request.allowFallbacks()).isNull();
    }

    @Test
    void noReasoningKeyWhenNothingIsSet() {
        JSONObject body = bodyOf(baseBuilder());
        assertThat(body.has("reasoning")).isFalse();
    }

    @Test
    void reasoningMaxTokensUsesCurrentApiFormat() {
        JSONObject body = bodyOf(baseBuilder().reasoningMaxTokens(1024));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getInt("max_tokens")).isEqualTo(1024);
        assertThat(reasoning.has("type")).isFalse();
        assertThat(reasoning.has("budget")).isFalse();
    }

    @Test
    void legacyThinkingMethodAlsoEmitsCurrentFormat() {
        JSONObject body = bodyOf(baseBuilder().thinking(512));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getInt("max_tokens")).isEqualTo(512);
        assertThat(reasoning.has("type")).isFalse();
        assertThat(reasoning.has("budget")).isFalse();
    }

    @Test
    void reasoningEffortIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().reasoningEffort("high"));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getString("effort")).isEqualTo("high");
        assertThat(reasoning.has("max_tokens")).isFalse();
    }

    @Test
    void reasoningExcludeAndEnabledAreEmitted() {
        JSONObject body = bodyOf(baseBuilder()
                .reasoningEffort("low")
                .reasoningExclude(true)
                .reasoningEnabled(false));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getString("effort")).isEqualTo("low");
        assertThat(reasoning.getBoolean("exclude")).isTrue();
        assertThat(reasoning.getBoolean("enabled")).isFalse();
    }

    @Test
    void reasoningAccessorsExposeOptions() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .reasoningEffort("high")
                .reasoningMaxTokens(2048)
                .reasoningExclude(true)
                .reasoningEnabled(true)
                .build();

        assertThat(request.reasoningEffort()).isEqualTo("high");
        assertThat(request.reasoningMaxTokens()).isEqualTo(2048);
        assertThat(request.reasoningExclude()).isTrue();
        assertThat(request.reasoningEnabled()).isTrue();
        // The deprecated alias must keep returning the same value
        assertThat(request.thinkingBudget()).isEqualTo(2048);
    }

    @Test
    void unsetReasoningOptionsAreNull() {
        OpenRouterChatCompletionRequest request = baseBuilder().build();

        assertThat(request.reasoningEffort()).isNull();
        assertThat(request.reasoningMaxTokens()).isNull();
        assertThat(request.reasoningExclude()).isNull();
        assertThat(request.reasoningEnabled()).isNull();
    }

    @Test
    void reasoningIsPropagatedToToolLoopFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .reasoningEffort("high")
                .reasoningMaxTokens(1024)
                .reasoningExclude(true)
                .requireParameters(true)
                .allowFallbacks(true)
                .build();

        // The real copy path used by the tool-call loop between turns.
        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getString("effort")).isEqualTo("high");
        assertThat(reasoning.getInt("max_tokens")).isEqualTo(1024);
        assertThat(reasoning.getBoolean("exclude")).isTrue();
        // Regression guard for the copy lists (defect D1): provider routing flags
        // must survive into follow-up requests of the tool-call loop.
        assertThat(body.getJSONObject("provider").getBoolean("require_parameters")).isTrue();
        assertThat(body.getJSONObject("provider").getBoolean("allow_fallbacks")).isTrue();
    }

    @Test
    void allNewOptionsArePropagatedToStreamingFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .reasoningEnabled(false)
                .reasoningEffort("minimal")
                .reasoningMaxTokens(512)
                .reasoningExclude(true)
                .reasoningSummary("concise")
                .maxCompletionTokens(2048)
                .toolChoiceFunction("get_weather")
                .frequencyPenalty(0.5)
                .seed(42)
                .requireParameters(true)
                .allowFallbacks(true)
                .serviceTier("flex")
                .prediction("known prefix of the answer")
                .cacheControl("1h")
                .promptCacheKey("conversation-42")
                .promptCacheOptions("explicit")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));

        JSONObject body = new JSONObject(next.getBody());
        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getBoolean("enabled")).isFalse();
        assertThat(reasoning.getString("effort")).isEqualTo("minimal");
        assertThat(reasoning.getInt("max_tokens")).isEqualTo(512);
        assertThat(reasoning.getBoolean("exclude")).isTrue();
        assertThat(body.getInt("max_completion_tokens")).isEqualTo(2048);
        assertThat(body.getJSONObject("tool_choice").getJSONObject("function").getString("name"))
                .isEqualTo("get_weather");
        assertThat(body.getDouble("frequency_penalty")).isEqualTo(0.5);
        assertThat(body.getInt("seed")).isEqualTo(42);
        assertThat(body.getJSONObject("provider").getBoolean("require_parameters")).isTrue();
        assertThat(body.getJSONObject("provider").getBoolean("allow_fallbacks")).isTrue();
        assertThat(body.getJSONObject("reasoning").getString("summary")).isEqualTo("concise");
        assertThat(body.getString("service_tier")).isEqualTo("flex");
        assertThat(body.getJSONObject("prediction").getString("content"))
                .isEqualTo("known prefix of the answer");
        assertThat(body.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(body.getString("prompt_cache_key")).isEqualTo("conversation-42");
        assertThat(body.getJSONObject("prompt_cache_options").getString("mode")).isEqualTo("explicit");
    }

    @Test
    void maxCompletionTokensIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().maxCompletionTokens(2048));

        assertThat(body.getInt("max_completion_tokens")).isEqualTo(2048);
        assertThat(body.has("max_tokens")).isFalse();
    }

    @Test
    void deprecatedMaxTokensStillEmitted() {
        JSONObject body = bodyOf(baseBuilder().maxOutputTokens(1024));

        assertThat(body.getInt("max_tokens")).isEqualTo(1024);
        assertThat(body.has("max_completion_tokens")).isFalse();
    }

    @Test
    void bothMaxTokenVariantsAreEmittedVerbatimWhenBothSet() {
        JSONObject body = bodyOf(baseBuilder()
                .maxCompletionTokens(2048)
                .maxOutputTokens(1024));

        assertThat(body.getInt("max_completion_tokens")).isEqualTo(2048);
        assertThat(body.getInt("max_tokens")).isEqualTo(1024);
    }

    @Test
    void noMaxTokenKeysWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("max_tokens")).isFalse();
        assertThat(body.has("max_completion_tokens")).isFalse();
    }

    @Test
    void maxCompletionTokensAccessorAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .maxCompletionTokens(2048)
                .maxOutputTokens(1024)
                .build();

        assertThat(initial.maxCompletionTokens()).isEqualTo(2048);

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getInt("max_completion_tokens")).isEqualTo(2048);
        assertThat(body.getInt("max_tokens")).isEqualTo(1024);
    }

    private OpenRouterChatCompletionRequest.Builder builderWithTool() {
        return baseBuilder().addTool(OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather of a city")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("temperature", "20 degrees")))
                .build());
    }

    @Test
    void namedToolChoiceEmitsObjectForm() {
        JSONObject body = bodyOf(builderWithTool().toolChoiceFunction("get_weather"));

        JSONObject toolChoice = body.getJSONObject("tool_choice");
        assertThat(toolChoice.getString("type")).isEqualTo("function");
        assertThat(toolChoice.getJSONObject("function").getString("name")).isEqualTo("get_weather");
    }

    @Test
    void stringToolChoiceKeywordsStillEmitPlainString() {
        JSONObject body = bodyOf(builderWithTool().toolChoice("required"));

        assertThat(body.getString("tool_choice")).isEqualTo("required");
    }

    @Test
    void namedToolChoiceWinsOverStringForm() {
        JSONObject body = bodyOf(builderWithTool()
                .toolChoice("auto")
                .toolChoiceFunction("get_weather"));

        assertThat(body.getJSONObject("tool_choice").getJSONObject("function").getString("name"))
                .isEqualTo("get_weather");
    }

    @Test
    void noToolChoiceEmittedWithoutTools() {
        JSONObject stringForm = bodyOf(baseBuilder().toolChoice("auto"));
        JSONObject namedForm = bodyOf(baseBuilder().toolChoiceFunction("get_weather"));

        assertThat(stringForm.has("tool_choice")).isFalse();
        assertThat(namedForm.has("tool_choice")).isFalse();
    }

    @Test
    void namedToolChoiceAccessorAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .toolChoiceFunction("get_weather")
                .build();

        assertThat(initial.toolChoiceFunction()).isEqualTo("get_weather");

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(new JSONObject(next.getBody()).getJSONObject("tool_choice")
                .getJSONObject("function").getString("name")).isEqualTo("get_weather");
    }

    @Test
    void noSamplingKeysWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("frequency_penalty")).isFalse();
        assertThat(body.has("presence_penalty")).isFalse();
        assertThat(body.has("repetition_penalty")).isFalse();
        assertThat(body.has("seed")).isFalse();
        assertThat(body.has("min_p")).isFalse();
        assertThat(body.has("top_a")).isFalse();
        assertThat(body.has("logit_bias")).isFalse();
        assertThat(body.has("logprobs")).isFalse();
        assertThat(body.has("top_logprobs")).isFalse();
    }

    @Test
    void allSamplingParametersAreEmitted() {
        JSONObject body = bodyOf(baseBuilder()
                .frequencyPenalty(0.5)
                .presencePenalty(-1.0)
                .repetitionPenalty(1.2)
                .seed(42)
                .minP(0.05)
                .topA(0.75)
                .logprobs(true)
                .topLogprobs(5));

        assertThat(body.getDouble("frequency_penalty")).isEqualTo(0.5);
        assertThat(body.getDouble("presence_penalty")).isEqualTo(-1.0);
        assertThat(body.getDouble("repetition_penalty")).isEqualTo(1.2);
        assertThat(body.getInt("seed")).isEqualTo(42);
        assertThat(body.getDouble("min_p")).isEqualTo(0.05);
        assertThat(body.getDouble("top_a")).isEqualTo(0.75);
        assertThat(body.getBoolean("logprobs")).isTrue();
        assertThat(body.getInt("top_logprobs")).isEqualTo(5);
    }

    @Test
    void logitBiasIsEmittedAsTokenIdToObject() {
        JSONObject body = bodyOf(baseBuilder()
                .addLogitBias(50256, -100.0)
                .addLogitBias(1234, 0.5));

        JSONObject logitBias = body.getJSONObject("logit_bias");
        assertThat(logitBias.getDouble("50256")).isEqualTo(-100.0);
        assertThat(logitBias.getDouble("1234")).isEqualTo(0.5);
    }

    @Test
    void logitBiasMapReplacesPreviousEntries() {
        JSONObject body = bodyOf(baseBuilder()
                .addLogitBias(1, 1.0)
                .logitBias(Map.of(2, 2.0)));

        JSONObject logitBias = body.getJSONObject("logit_bias");
        assertThat(logitBias.has("1")).isFalse();
        assertThat(logitBias.getDouble("2")).isEqualTo(2.0);
    }

    @Test
    void samplingAccessorsExposeOptions() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .frequencyPenalty(0.5)
                .presencePenalty(-1.0)
                .repetitionPenalty(1.2)
                .seed(42)
                .minP(0.05)
                .topA(0.75)
                .addLogitBias(50256, -100.0)
                .logprobs(true)
                .topLogprobs(5)
                .build();

        assertThat(request.frequencyPenalty()).isEqualTo(0.5);
        assertThat(request.presencePenalty()).isEqualTo(-1.0);
        assertThat(request.repetitionPenalty()).isEqualTo(1.2);
        assertThat(request.seed()).isEqualTo(42);
        assertThat(request.minP()).isEqualTo(0.05);
        assertThat(request.topA()).isEqualTo(0.75);
        assertThat(request.logitBias()).containsEntry(50256, -100.0);
        assertThat(request.logprobs()).isTrue();
        assertThat(request.topLogprobs()).isEqualTo(5);
    }

    @Test
    void samplingParametersArePropagatedToFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .frequencyPenalty(0.5)
                .presencePenalty(-1.0)
                .repetitionPenalty(1.2)
                .seed(42)
                .minP(0.05)
                .topA(0.75)
                .addLogitBias(50256, -100.0)
                .logprobs(true)
                .topLogprobs(5)
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getDouble("frequency_penalty")).isEqualTo(0.5);
        assertThat(body.getDouble("presence_penalty")).isEqualTo(-1.0);
        assertThat(body.getDouble("repetition_penalty")).isEqualTo(1.2);
        assertThat(body.getInt("seed")).isEqualTo(42);
        assertThat(body.getDouble("min_p")).isEqualTo(0.05);
        assertThat(body.getDouble("top_a")).isEqualTo(0.75);
        assertThat(body.getJSONObject("logit_bias").getDouble("50256")).isEqualTo(-100.0);
        assertThat(body.getBoolean("logprobs")).isTrue();
        assertThat(body.getInt("top_logprobs")).isEqualTo(5);
    }

    // ------------------------------------------------------------------
    // App attribution headers

    @Test
    void attributionHeadersAreEmittedPerRequest() {
    OpenRouterChatCompletionRequest request = baseBuilder()
            .httpReferer("https://myapp.example")
            .appTitle("My App")
            .appCategories("code", "chat")
            .build();

    Map<String, String> headers = request.getAdditionalHeaders();
    assertThat(headers.get("HTTP-Referer")).isEqualTo("https://myapp.example");
    assertThat(headers.get("X-OpenRouter-Title")).isEqualTo("My App");
    assertThat(headers.get("X-OpenRouter-Categories")).isEqualTo("code,chat");
    }

    @Test
    void noAttributionHeadersWhenUnset() {
    OpenRouterChatCompletionRequest request = baseBuilder().build();
    Map<String, String> headers = request.getAdditionalHeaders();
    assertThat(headers.containsKey("HTTP-Referer")).isFalse();
    assertThat(headers.containsKey("X-OpenRouter-Title")).isFalse();
    assertThat(headers.containsKey("X-OpenRouter-Categories")).isFalse();
    }

    @Test
    void clientLevelAttributionIsUsedAsFallback() {
    OpenRouterClient client = new OpenRouterClient();
    client.appAttribution(OpenRouterAppAttribution.builder()
            .httpReferer("https://client.example")
            .appTitle("Client App")
            .categories("client-cat")
            .build());

    OpenRouterChatCompletionRequest request = OpenRouterChatCompletionRequest.builder(client)
            .model("test/model")
            .addMessage("user", "Hello")
            .build();

    Map<String, String> headers = request.getAdditionalHeaders();
    assertThat(headers.get("HTTP-Referer")).isEqualTo("https://client.example");
    assertThat(headers.get("X-OpenRouter-Title")).isEqualTo("Client App");
    assertThat(headers.get("X-OpenRouter-Categories")).isEqualTo("client-cat");
    }

    @Test
    void perRequestAttributionWinsOverClientLevel() {
    OpenRouterClient client = new OpenRouterClient();
    client.appAttribution(OpenRouterAppAttribution.builder()
            .httpReferer("https://client.example")
            .appTitle("Client App")
            .build());

    OpenRouterChatCompletionRequest request = OpenRouterChatCompletionRequest.builder(client)
            .model("test/model")
            .addMessage("user", "Hello")
            .httpReferer("https://request.example")
            .appTitle("Request App")
            .build();

    Map<String, String> headers = request.getAdditionalHeaders();
    assertThat(headers.get("HTTP-Referer")).isEqualTo("https://request.example");
    assertThat(headers.get("X-OpenRouter-Title")).isEqualTo("Request App");
    }

    @Test
    void moreThanTwoCategoriesAreRejected() {
    assertThatThrownBy(() -> baseBuilder().appCategories("a", "b", "c"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> OpenRouterAppAttribution.builder()
            .addCategory("a").addCategory("b").addCategory("c").build())
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void attributionAccessorsExposeOptions() {
    OpenRouterChatCompletionRequest request = baseBuilder()
            .httpReferer("https://myapp.example")
            .appTitle("My App")
            .appCategories("code")
            .build();

    assertThat(request.httpReferer()).isEqualTo("https://myapp.example");
    assertThat(request.appTitle()).isEqualTo("My App");
    assertThat(request.appCategories()).containsExactly("code");
    assertThat(request.appCategories()).isNotNull();
    }

    // ------------------------------------------------------------------
    // Model fallback list

    @Test
    void modelsListIsEmitted() {
    JSONObject body = bodyOf(baseBuilder().models("model/a", "model/b"));
    assertThat(body.getJSONArray("models").toList()).containsExactly("model/a", "model/b");
    assertThat(body.has("model")).isTrue();
    }

    @Test
    void noModelsKeyWhenUnset() {
    assertThat(bodyOf(baseBuilder()).has("models")).isFalse();
    assertThat(bodyOf(baseBuilder().models(new String[0])).has("models")).isFalse();
    }

    @Test
    void modelsAccessorAndPropagation() throws Exception {
    OpenRouterChatCompletionRequest initial = baseBuilder()
            .model("model/primary")
            .models("model/a", "model/b")
            .build();

    assertThat(initial.models()).containsExactly("model/a", "model/b");
    assertThat(initial.model()).isEqualTo("model/primary");

    var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
    OpenRouterChatCompletionRequest next = handler.buildNextRequest(
            initial,
            List.of(new JSONObject().put("role", "user").put("content", "continue")));

    JSONObject body = new JSONObject(next.getBody());
    assertThat(body.getJSONArray("models").toList()).containsExactly("model/a", "model/b");
    assertThat(body.getString("model")).isEqualTo("model/primary");
    }

    // ------------------------------------------------------------------
    // Observability: metadata, user, session_id, metadata opt-in

    @Test
    void observabilityFieldsAreEmitted() {
    Map<String, String> meta = new HashMap<>();
    meta.put("request_id", "abc-123");
    meta.put("tenant", "acme");

    JSONObject body = bodyOf(baseBuilder()
            .metadata(meta)
            .user("end-user-42")
            .sessionId("session-abc"));

    assertThat(body.getJSONObject("metadata").getString("request_id")).isEqualTo("abc-123");
    assertThat(body.getJSONObject("metadata").getString("tenant")).isEqualTo("acme");
    assertThat(body.getString("user")).isEqualTo("end-user-42");
    assertThat(body.getString("session_id")).isEqualTo("session-abc");
    }

    @Test
    void noObservabilityKeysWhenUnset() {
    JSONObject body = bodyOf(baseBuilder());
    assertThat(body.has("metadata")).isFalse();
    assertThat(body.has("user")).isFalse();
    assertThat(body.has("session_id")).isFalse();
    }

    @Test
    void sessionIdAlsoSetsHeader() {
    OpenRouterChatCompletionRequest request = baseBuilder().sessionId("session-abc").build();
    assertThat(request.getAdditionalHeaders().get("x-session-id")).isEqualTo("session-abc");
    assertThat(new JSONObject(request.getBody()).getString("session_id")).isEqualTo("session-abc");
    }

    @Test
    void noSessionHeaderWhenUnset() {
    assertThat(baseBuilder().build().getAdditionalHeaders().containsKey("x-session-id")).isFalse();
    }

    @Test
    void metadataInResponseOptInSetsHeader() {
    OpenRouterChatCompletionRequest optedIn = baseBuilder().metadataInResponse(true).build();
    assertThat(optedIn.getAdditionalHeaders().get("X-OpenRouter-Metadata")).isEqualTo("enabled");
    assertThat(optedIn.metadataInResponse()).isTrue();

    OpenRouterChatCompletionRequest optedOut = baseBuilder().metadataInResponse(false).build();
    assertThat(optedOut.getAdditionalHeaders().containsKey("X-OpenRouter-Metadata")).isFalse();
    assertThat(optedIn.getBody()).doesNotContain("X-OpenRouter-Metadata");
    }

    @Test
    void metadataValidationRejectsLimitViolations() {
    Map<String, String> tooMany = new HashMap<>();
    for (int i = 0; i < 17; i++) {
        tooMany.put("key" + i, "v");
    }
    assertThatThrownBy(() -> baseBuilder().metadata(tooMany))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().metadata(Map.of("k".repeat(65), "v")))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().metadata(Map.of("k", "v".repeat(513))))
            .isInstanceOf(IllegalArgumentException.class);
    var builder = baseBuilder();
    for (int i = 0; i < 16; i++) {
    builder.addMetadata("key" + i, "v");
    }
    assertThatThrownBy(() -> builder.addMetadata("one-too-many", "v"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("16");
    }

    @Test
    void observabilityAccessorsExposeOptions() {
    OpenRouterChatCompletionRequest request = baseBuilder()
            .addMetadata("k", "v")
            .user("end-user-42")
            .sessionId("session-abc")
            .metadataInResponse(true)
            .build();

    assertThat(request.metadata()).containsEntry("k", "v");
    assertThat(request.metadata()).isNotNull();
    assertThat(request.user()).isEqualTo("end-user-42");
    assertThat(request.sessionId()).isEqualTo("session-abc");
    assertThat(request.metadataInResponse()).isTrue();
    }

    // --- Response caching headers ---

    @Test
    void responseCacheHeaderIsEmittedPerFlag() {
    assertThat(baseBuilder().responseCache(true).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache", "true");
    assertThat(baseBuilder().responseCache(false).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache", "false");
    assertThat(baseBuilder().build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache");
    assertThat(baseBuilder().responseCache(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache");
    }

    @Test
    void responseCacheClearHeaderEmitsOnlyTrue() {
    assertThat(baseBuilder().responseCacheClear(true).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-Clear", "true");
    assertThat(baseBuilder().responseCacheClear(false).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-Clear");
    assertThat(baseBuilder().responseCacheClear(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-Clear");
    }

    @Test
    void responseCacheTtlHeaderIsEmittedAndRangeValidated() {
    assertThat(baseBuilder().responseCacheTtl(600).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "600");
    assertThat(baseBuilder().responseCacheTtl(1).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "1");
    assertThat(baseBuilder().responseCacheTtl(86400).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "86400");
    assertThat(baseBuilder().responseCacheTtl(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-TTL");
    assertThat(baseBuilder().build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-TTL");
    assertThatThrownBy(() -> baseBuilder().responseCacheTtl(0))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().responseCacheTtl(-5))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().responseCacheTtl(86401))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void lastWriterWinsBetweenHatchAndCacheMethods() {
    assertThat(baseBuilder()
            .responseCache(true)
            .header("X-OpenRouter-Cache", "custom")
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache", "custom");
    assertThat(baseBuilder()
            .header("X-OpenRouter-Cache", "x")
            .responseCache(null)
            .build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache");
    assertThat(baseBuilder()
            .responseCacheTtl(600)
            .header("X-OpenRouter-Cache-TTL", "120")
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "120");
    assertThat(baseBuilder()
            .header("X-OpenRouter-Cache", "x")
            .responseCache(true)
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache", "true");
    assertThat(baseBuilder()
            .header("X-OpenRouter-Cache-TTL", "120")
            .responseCacheTtl(600)
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "600");
    assertThat(baseBuilder()
            .responseCacheClear(true)
            .header("X-OpenRouter-Cache-Clear", "x")
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-Clear", "x");
    assertThat(baseBuilder()
            .header("X-OpenRouter-Cache-Clear", "x")
            .responseCacheClear(true)
            .build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-Clear", "true");
    }

    @Test
    void headerEscapeHatchSendsAndRemovesCustomHeaders() {
    assertThat(baseBuilder().header("X-Custom-Header", "v").build().getAdditionalHeaders())
            .containsEntry("X-Custom-Header", "v");
    assertThat(baseBuilder()
            .header("X-Custom-Header", "v")
            .header("X-Custom-Header", null)
            .build().getAdditionalHeaders())
            .doesNotContainKey("X-Custom-Header");
    assertThatThrownBy(() -> baseBuilder().header(null, "v"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("  ", "v"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Bad\r\nName", "v"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Bad\rName", "v"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Bad\nName", "v"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Name", "bad\r\nvalue"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Name", "bad\rvalue"))
            .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> baseBuilder().header("X-Name", "bad\nvalue"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void setThenUnsetRemovesCacheHeadersAgain() {
    assertThat(baseBuilder().responseCache(true).responseCache(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache");
    assertThat(baseBuilder().responseCache(true).responseCache(false).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache", "false");
    assertThat(baseBuilder().responseCacheClear(true).responseCacheClear(false).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-Clear");
    assertThat(baseBuilder().responseCacheClear(true).responseCacheClear(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-Clear");
    assertThat(baseBuilder().responseCacheTtl(600).responseCacheTtl(null).build().getAdditionalHeaders())
            .doesNotContainKey("X-OpenRouter-Cache-TTL");
    assertThat(baseBuilder().responseCacheTtl(600).responseCacheTtl(30).build().getAdditionalHeaders())
            .containsEntry("X-OpenRouter-Cache-TTL", "30");
    }

    @Test
    void customHeadersWinOverDerivedHeaders() {
    OpenRouterChatCompletionRequest request = baseBuilder()
            .metadataInResponse(true)
            .header("X-OpenRouter-Metadata", "disabled")
            .build();
    assertThat(request.getAdditionalHeaders().get("X-OpenRouter-Metadata")).isEqualTo("disabled");
    }

    @Test
    void cacheAndCustomHeadersSurviveTheToolLoop() throws Exception {
    OpenRouterChatCompletionRequest initial = baseBuilder()
            .responseCache(true)
            .responseCacheClear(true)
            .responseCacheTtl(120)
            .header("X-Custom-Header", "carried")
            .build();

    var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
    OpenRouterChatCompletionRequest next = handler.buildNextRequest(
            initial,
            List.of(new JSONObject().put("role", "assistant").put("content", "ok")));

    Map<String, String> headers = next.getAdditionalHeaders();
    assertThat(headers).containsEntry("X-OpenRouter-Cache", "true");
    assertThat(headers).containsEntry("X-OpenRouter-Cache-Clear", "true");
    assertThat(headers).containsEntry("X-OpenRouter-Cache-TTL", "120");
    assertThat(headers).containsEntry("X-Custom-Header", "carried");

    OpenRouterChatCompletionRequest nextStream = handler.buildStreamingRequest(
            initial,
            List.of(new JSONObject().put("role", "assistant").put("content", "ok")),
            new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                @Override public void onData(String chunk) { }
                @Override public void onComplete() { }
                @Override public void onError(Throwable error) { }
            }));
    Map<String, String> streamHeaders = nextStream.getAdditionalHeaders();
    assertThat(streamHeaders).containsEntry("X-OpenRouter-Cache", "true");
    assertThat(streamHeaders).containsEntry("X-OpenRouter-Cache-Clear", "true");
    assertThat(streamHeaders).containsEntry("X-OpenRouter-Cache-TTL", "120");
    assertThat(streamHeaders).containsEntry("X-Custom-Header", "carried");
    }

    // ------------------------------------------------------------------
    // Provider preferences (extended provider object)

    @Test
    void newProviderPreferencesAreEmitted() {
    JSONObject body = bodyOf(baseBuilder()
            .dataCollection("deny")
            .ignoreProviders("provider1", "provider2")
            .onlyProviders("provider3")
            .maxPrice("0.5", "1.5", "2.5", "3.5")
            .quantizations("int4", "fp8")
            .sort("latency")
            .enforceDistillableText(true));

    JSONObject provider = body.getJSONObject("provider");
    assertThat(provider.getString("data_collection")).isEqualTo("deny");
    assertThat(provider.getJSONArray("ignore").toList()).containsExactly("provider1", "provider2");
    assertThat(provider.getJSONArray("only").toList()).containsExactly("provider3");
    JSONObject maxPrice = provider.getJSONObject("max_price");
    assertThat(maxPrice.getString("prompt")).isEqualTo("0.5");
    assertThat(maxPrice.getString("completion")).isEqualTo("1.5");
    assertThat(maxPrice.getString("image")).isEqualTo("2.5");
    assertThat(maxPrice.getString("audio")).isEqualTo("3.5");
    assertThat(provider.getJSONArray("quantizations").toList()).containsExactly("int4", "fp8");
    assertThat(provider.getString("sort")).isEqualTo("latency");
    assertThat(provider.getBoolean("enforce_distillable_text")).isTrue();
    }

    @Test
    void providerObjectEmittedWhenOnlyNewPreferenceSet() {
    assertThat(bodyOf(baseBuilder().dataCollection("deny")).getJSONObject("provider")
            .getString("data_collection")).isEqualTo("deny");
    assertThat(bodyOf(baseBuilder().sort("price")).getJSONObject("provider")
            .getString("sort")).isEqualTo("price");
    assertThat(bodyOf(baseBuilder().maxPrice("0.5", "1.5")).getJSONObject("provider")
            .getJSONObject("max_price").getString("prompt")).isEqualTo("0.5");
    }

    @Test
    void maxPriceTwoArgFormLeavesImageAudioUnset() {
    JSONObject maxPrice = bodyOf(baseBuilder().maxPrice("0.5", "1.5"))
            .getJSONObject("provider").getJSONObject("max_price");
    assertThat(maxPrice.has("image")).isFalse();
    assertThat(maxPrice.has("audio")).isFalse();
    }

    @Test
    void noProviderObjectWhenNothingIsSetIncludingNewPreferences() {
    JSONObject body = bodyOf(baseBuilder());
    assertThat(body.has("provider")).isFalse();
    }

    @Test
    void explicitFalseEnforceDistillableTextIsSerialized() {
    JSONObject provider = bodyOf(baseBuilder().enforceDistillableText(false))
            .getJSONObject("provider");
    assertThat(provider.getBoolean("enforce_distillable_text")).isFalse();
    }

    @Test
    void providerPreferenceAccessorsExposeOptions() {
    OpenRouterChatCompletionRequest request = baseBuilder()
            .dataCollection("allow")
            .addIgnoreProvider("p1")
            .addOnlyProvider("p2")
            .maxPrice("0.5", "1.5")
            .quantizations("int4")
            .sort("throughput")
            .enforceDistillableText(false)
            .build();

    assertThat(request.dataCollection()).isEqualTo("allow");
    assertThat(request.ignoreProviders()).containsExactly("p1");
    assertThat(request.onlyProviders()).containsExactly("p2");
    assertThat(request.maxPricePrompt()).isEqualTo("0.5");
    assertThat(request.maxPriceCompletion()).isEqualTo("1.5");
    assertThat(request.maxPriceImage()).isNull();
    assertThat(request.maxPriceAudio()).isNull();
    assertThat(request.quantizations()).containsExactly("int4");
    assertThat(request.sort()).isEqualTo("throughput");
    assertThat(request.enforceDistillableText()).isFalse();
    }

    @Test
    void unsetProviderPreferencesAreEmptyOrNull() {
    OpenRouterChatCompletionRequest request = baseBuilder().build();
    assertThat(request.dataCollection()).isNull();
    assertThat(request.ignoreProviders()).isEmpty();
    assertThat(request.onlyProviders()).isEmpty();
    assertThat(request.maxPricePrompt()).isNull();
    assertThat(request.maxPriceCompletion()).isNull();
    assertThat(request.maxPriceImage()).isNull();
    assertThat(request.maxPriceAudio()).isNull();
    assertThat(request.quantizations()).isEmpty();
    assertThat(request.sort()).isNull();
    assertThat(request.enforceDistillableText()).isNull();
    }

    // ------------------------------------------------------------------
    // Plugins, modalities, image_config

    @Test
    void webPluginIsSerializedWithExplicitFieldsOnly() {
        JSONObject body = bodyOf(baseBuilder()
                .addPlugin(OpenRouterWebSearchPlugin.builder()
                        .maxResults(5)
                        .engine("exa")
                        .searchPrompt("Search the web")
                        .build()));

        assertThat(body.has("plugins")).isTrue();
        assertThat(body.getJSONArray("plugins").length()).isEqualTo(1);
        JSONObject plugin = body.getJSONArray("plugins").getJSONObject(0);
        assertThat(plugin.getString("id")).isEqualTo("web");
        assertThat(plugin.getInt("max_results")).isEqualTo(5);
        assertThat(plugin.getString("engine")).isEqualTo("exa");
        assertThat(plugin.getString("search_prompt")).isEqualTo("Search the web");
        assertThat(plugin.has("enabled")).isFalse();
        assertThat(plugin.has("mode")).isFalse();
        assertThat(plugin.has("include_domains")).isFalse();
        assertThat(plugin.has("exclude_domains")).isFalse();
        assertThat(plugin.has("user_location")).isFalse();
    }

    @Test
    void webPluginWithAllFieldsIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().plugins(
                OpenRouterWebSearchPlugin.builder()
                        .enabled(false)
                        .engine("native")
                        .maxResults(3)
                        .maxUses(2)
                        .mode("deep")
                        .searchPrompt("prompt")
                        .includeDomains(List.of("example.com"))
                        .excludeDomains(List.of("*.substack.com"))
                        .userLocation(OpenRouterWebSearchPlugin.UserLocation.builder()
                                .city("Cologne")
                                .country("DE")
                                .build())
                        .build()));

        JSONObject plugin = body.getJSONArray("plugins").getJSONObject(0);
        assertThat(plugin.getString("id")).isEqualTo("web");
        assertThat(plugin.getBoolean("enabled")).isFalse();
        assertThat(plugin.getString("engine")).isEqualTo("native");
        assertThat(plugin.getInt("max_results")).isEqualTo(3);
        assertThat(plugin.getInt("max_uses")).isEqualTo(2);
        assertThat(plugin.getString("mode")).isEqualTo("deep");
        assertThat(plugin.getString("search_prompt")).isEqualTo("prompt");
        assertThat(plugin.getJSONArray("include_domains").toList()).containsExactly("example.com");
        assertThat(plugin.getJSONArray("exclude_domains").toList()).containsExactly("*.substack.com");
        JSONObject location = plugin.getJSONObject("user_location");
        assertThat(location.getString("type")).isEqualTo("approximate");
        assertThat(location.getString("city")).isEqualTo("Cologne");
        assertThat(location.getString("country")).isEqualTo("DE");
        assertThat(location.has("region")).isFalse();
        assertThat(location.has("timezone")).isFalse();
    }

    @Test
    void genericPluginIsSerializedVerbatim() {
        JSONObject body = bodyOf(baseBuilder().plugins(
                OpenRouterPlugin.of("file-parser").withOption("pdf", "some-parsing-engine")));

        assertThat(body.getJSONArray("plugins").length()).isEqualTo(1);
        JSONObject plugin = body.getJSONArray("plugins").getJSONObject(0);
        assertThat(plugin.getString("id")).isEqualTo("file-parser");
        assertThat(plugin.getString("pdf")).isEqualTo("some-parsing-engine");
    }

    @Test
    void pluginsAreOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());
        assertThat(body.has("plugins")).isFalse();
    }

    @Test
    void pluginsCanBeClearedWithEmptyList() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .addPlugin(OpenRouterPlugin.of("web"))
                .plugins(List.of())
                .build();
        assertThat(new JSONObject(request.getBody()).has("plugins")).isFalse();
        assertThat(request.plugins()).isEmpty();
    }

    @Test
    void modalitiesCanBeClearedWithEmptyList() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .modalities("text", "image")
                .modalities(List.of())
                .build();
        assertThat(new JSONObject(request.getBody()).has("modalities")).isFalse();
        assertThat(request.modalities()).isEmpty();
    }

    @Test
    void genericPluginRejectsIdOverride() {
        assertThatThrownBy(() -> OpenRouterPlugin.of("web").withOption("id", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new OpenRouterGenericPlugin("web", java.util.Map.of("id", "x")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void modalitiesAreSerializedAndOmittedWhenUnset() {
        assertThat(bodyOf(baseBuilder()).has("modalities")).isFalse();

        JSONObject body = bodyOf(baseBuilder().modalities("text", "image"));
        assertThat(body.getJSONArray("modalities").toList()).containsExactly("text", "image");
        assertThat(baseBuilder().modalities("text", "image").build().modalities())
                .containsExactly("text", "image");
    }

    @Test
    void imageConfigIsSerializedAndOmittedWhenUnset() {
        assertThat(bodyOf(baseBuilder()).has("image_config")).isFalse();

        JSONObject body = bodyOf(baseBuilder().imageConfig(OpenRouterImageConfig.builder()
                .numImages(2)
                .aspectRatio("16:9")
                .resolution("2K")
                .build()));

        JSONObject imageConfig = body.getJSONObject("image_config");
        assertThat(imageConfig.getInt("num_images")).isEqualTo(2);
        assertThat(imageConfig.getString("aspect_ratio")).isEqualTo("16:9");
        assertThat(imageConfig.getString("resolution")).isEqualTo("2K");
    }

    @Test
    void imageConfigSupportsArbitraryProviderOptions() {
        JSONObject body = bodyOf(baseBuilder().imageConfig(OpenRouterImageConfig.builder()
                .option("quality", "high")
                .build()));

        assertThat(body.getJSONObject("image_config").getString("quality")).isEqualTo("high");
    }

    // ------------------------------------------------------------------
    // Every new option must survive the tool-loop copy path (sync + streaming)

    @Test
    void allNewOptionsArePropagatedToSyncFollowUpRequests() throws Exception {
    OpenRouterChatCompletionRequest initial = builderWithTool()
            .models("model/a")
            .httpReferer("https://myapp.example")
            .appTitle("My App")
            .appCategories("code")
            .addMetadata("k", "v")
            .user("end-user-42")
            .sessionId("session-abc")
            .metadataInResponse(true)
            .dataCollection("deny")
            .ignoreProviders("p1")
            .onlyProviders("p2")
            .maxPrice("0.5", "1.5")
            .quantizations("int4")
            .sort("latency")
            .enforceDistillableText(true)
            .addPlugin(OpenRouterWebSearchPlugin.builder().maxResults(5).build())
            .modalities("text", "image")
            .imageConfig(OpenRouterImageConfig.builder().aspectRatio("1:1").build())
            .build();

    var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
    OpenRouterChatCompletionRequest next = handler.buildNextRequest(
            initial,
            List.of(new JSONObject().put("role", "user").put("content", "continue")));

    JSONObject body = new JSONObject(next.getBody());
    assertThat(body.getJSONArray("models").toList()).containsExactly("model/a");
    assertThat(body.getJSONObject("metadata").getString("k")).isEqualTo("v");
    assertThat(body.getString("user")).isEqualTo("end-user-42");
    assertThat(body.getString("session_id")).isEqualTo("session-abc");
    JSONObject provider = body.getJSONObject("provider");
    assertThat(provider.getString("data_collection")).isEqualTo("deny");
    assertThat(provider.getJSONArray("ignore").toList()).containsExactly("p1");
    assertThat(provider.getJSONArray("only").toList()).containsExactly("p2");
    assertThat(provider.getJSONObject("max_price").getString("prompt")).isEqualTo("0.5");
    assertThat(provider.getJSONArray("quantizations").toList()).containsExactly("int4");
    assertThat(provider.getString("sort")).isEqualTo("latency");
    assertThat(provider.getBoolean("enforce_distillable_text")).isTrue();
    assertThat(body.getJSONArray("plugins").getJSONObject(0).getString("id")).isEqualTo("web");
    assertThat(body.getJSONArray("plugins").getJSONObject(0).getInt("max_results")).isEqualTo(5);
    assertThat(body.getJSONArray("modalities").toList()).containsExactly("text", "image");
    assertThat(body.getJSONObject("image_config").getString("aspect_ratio")).isEqualTo("1:1");

    Map<String, String> headers = next.getAdditionalHeaders();
    assertThat(headers.get("HTTP-Referer")).isEqualTo("https://myapp.example");
    assertThat(headers.get("X-OpenRouter-Title")).isEqualTo("My App");
    assertThat(headers.get("X-OpenRouter-Categories")).isEqualTo("code");
    assertThat(headers.get("x-session-id")).isEqualTo("session-abc");
    assertThat(headers.get("X-OpenRouter-Metadata")).isEqualTo("enabled");
    }

    @Test
    void allAttributionAndRoutingOptionsArePropagatedToStreamingFollowUpRequests() throws Exception {
    OpenRouterChatCompletionRequest initial = builderWithTool()
            .models("model/a")
            .httpReferer("https://myapp.example")
            .appTitle("My App")
            .sessionId("session-abc")
            .metadataInResponse(true)
            .dataCollection("deny")
            .sort("latency")
            .addPlugin(OpenRouterPlugin.of("web"))
            .modalities("text")
            .imageConfig(OpenRouterImageConfig.builder().numImages(1).build())
            .build();

    var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
    OpenRouterChatCompletionRequest next = handler.buildStreamingRequest(
            initial,
            List.of(new JSONObject().put("role", "user").put("content", "continue")),
            new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                @Override public void onData(String chunk) { }
                @Override public void onComplete() { }
                @Override public void onError(Throwable error) { }
            }));

    assertThat(next.stream()).isTrue();
    assertThat(next.isStreamingEnabled()).isTrue();

    JSONObject body = new JSONObject(next.getBody());
    assertThat(body.getJSONArray("models").toList()).containsExactly("model/a");
    assertThat(body.getString("session_id")).isEqualTo("session-abc");
    assertThat(body.getJSONObject("provider").getString("data_collection")).isEqualTo("deny");
    assertThat(body.getJSONObject("provider").getString("sort")).isEqualTo("latency");
    assertThat(body.getJSONArray("plugins").getJSONObject(0).getString("id")).isEqualTo("web");
    assertThat(body.getJSONArray("modalities").toList()).containsExactly("text");
    assertThat(body.getJSONObject("image_config").getInt("num_images")).isEqualTo(1);

    Map<String, String> headers = next.getAdditionalHeaders();
    assertThat(headers.get("HTTP-Referer")).isEqualTo("https://myapp.example");
    assertThat(headers.get("X-OpenRouter-Title")).isEqualTo("My App");
    assertThat(headers.get("x-session-id")).isEqualTo("session-abc");
    assertThat(headers.get("X-OpenRouter-Metadata")).isEqualTo("enabled");
    }

    // ------------------------------------------------------------------
    // Server tools in the tools array, server-tool tool_choice, stop_server_tools_when

    @Test
    void serverToolIsEmittedIntoToolsArray() {
        JSONObject body = bodyOf(baseBuilder()
                .addServerTool(OpenRouterWebSearchServerTool.builder()
                        .maxResults(5)
                        .engine("exa")
                        .build()));

        assertThat(body.has("tools")).isTrue();
        assertThat(body.getJSONArray("tools").length()).isEqualTo(1);
        JSONObject tool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("openrouter:web_search");
        assertThat(tool.getJSONObject("parameters").getInt("max_results")).isEqualTo(5);
        assertThat(tool.getJSONObject("parameters").getString("engine")).isEqualTo("exa");
        assertThat(tool.getJSONObject("parameters").has("max_uses")).isFalse();
    }

    @Test
    void serverToolWithoutConfigurationEmitsTypeOnly() {
        JSONObject body = bodyOf(baseBuilder()
                .addServerTool(OpenRouterDatetimeServerTool.unconfigured()));

        JSONObject tool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("openrouter:datetime");
        assertThat(tool.has("parameters")).isFalse();
    }

    @Test
    void serverToolAndFunctionToolCanBeMixed() {
        JSONObject body = bodyOf(builderWithTool()
                .addServerTool(OpenRouterWebFetchServerTool.builder()
                        .maxUses(10)
                        .maxContentTokens(100_000)
                        .allowedDomains(List.of("example.com"))
                        .build())
                .addServerTool(OpenRouterServerTool.of("openrouter:bash")
                        .withOption("parameters", new JSONObject().put("engine", "openrouter"))));

        assertThat(body.getJSONArray("tools").length()).isEqualTo(3);
        JSONObject functionTool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(functionTool.getString("type")).isEqualTo("function");
        assertThat(functionTool.getJSONObject("function").getString("name")).isEqualTo("get_weather");
        JSONObject webFetch = body.getJSONArray("tools").getJSONObject(1);
        assertThat(webFetch.getString("type")).isEqualTo("openrouter:web_fetch");
        assertThat(webFetch.getJSONObject("parameters").getInt("max_uses")).isEqualTo(10);
        assertThat(webFetch.getJSONObject("parameters").getInt("max_content_tokens")).isEqualTo(100_000);
        assertThat(webFetch.getJSONObject("parameters").getJSONArray("allowed_domains").toList())
                .containsExactly("example.com");
        JSONObject bash = body.getJSONArray("tools").getJSONObject(2);
        assertThat(bash.getString("type")).isEqualTo("openrouter:bash");
        assertThat(bash.getJSONObject("parameters").getString("engine")).isEqualTo("openrouter");
    }

    @Test
    void genericServerToolEmitsVerbatim() {
        JSONObject body = bodyOf(baseBuilder()
                .addServerTool(OpenRouterServerTool.of("openrouter:subagent")
                        .withOption("model", "z-ai/glm-5.3-flash")
                        .withOption("description", "delegate")));

        JSONObject tool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("openrouter:subagent");
        assertThat(tool.getString("model")).isEqualTo("z-ai/glm-5.3-flash");
        assertThat(tool.getString("description")).isEqualTo("delegate");
    }

    @Test
    void genericServerToolRejectsTypeOverride() {
        assertThatThrownBy(() -> new OpenRouterGenericServerTool("openrouter:bash",
                java.util.Map.of("type", "function")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void toolChoiceAndParallelToolCallsEmittedWithServerToolsPresent() {
        JSONObject body = bodyOf(baseBuilder()
                .addServerTool(OpenRouterServerTool.of("openrouter:web_search"))
                .toolChoice("auto")
                .parallelToolCalls(true));

        assertThat(body.getString("tool_choice")).isEqualTo("auto");
        assertThat(body.getBoolean("parallel_tool_calls")).isTrue();
    }

    @Test
    void toolChoiceNotEmittedWithoutAnyTools() {
        JSONObject body = bodyOf(baseBuilder().toolChoice("auto").parallelToolCalls(true));
        assertThat(body.has("tools")).isFalse();
        assertThat(body.has("tool_choice")).isFalse();
        assertThat(body.has("parallel_tool_calls")).isFalse();
    }

    @Test
    void webSearchServerToolWithAllSettersIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder()
                        .engine("parallel")
                        .maxResults(5)
                        .maxTotalResults(50)
                        .maxUses(3)
                        .maxCharacters(2000)
                        .mode("advanced")
                        .searchContextSize("high")
                        .allowedDomains(List.of("example.com"))
                        .excludedDomains(List.of("*.ads.example.com"))
                        .option("future_key", "future_value")
                        .build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        assertThat(parameters.getString("engine")).isEqualTo("parallel");
        assertThat(parameters.getInt("max_results")).isEqualTo(5);
        assertThat(parameters.getInt("max_total_results")).isEqualTo(50);
        assertThat(parameters.getInt("max_uses")).isEqualTo(3);
        assertThat(parameters.getInt("max_characters")).isEqualTo(2000);
        assertThat(parameters.getString("mode")).isEqualTo("advanced");
        assertThat(parameters.getString("search_context_size")).isEqualTo("high");
        assertThat(parameters.getJSONArray("allowed_domains").toList()).containsExactly("example.com");
        assertThat(parameters.getJSONArray("excluded_domains").toList()).containsExactly("*.ads.example.com");
        assertThat(parameters.getString("future_key")).isEqualTo("future_value");
    }

    @Test
    void webSearchServerToolMaxUsesEmittedWhenSet() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder().maxUses(3).build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        assertThat(parameters.getInt("max_uses")).isEqualTo(3);
    }

    @Test
    void webSearchServerToolUserLocationIsEmittedWhenSet() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder()
                        .userLocation(OpenRouterWebSearchPlugin.UserLocation.builder()
                                .city("Paris")
                                .country("FR")
                                .region("IDF")
                                .timezone("Europe/Paris")
                                .build())
                        .build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        JSONObject userLocation = parameters.getJSONObject("user_location");
        assertThat(userLocation.keySet()).containsExactlyInAnyOrder(
                "type", "city", "country", "region", "timezone");
        assertThat(userLocation.getString("type")).isEqualTo("approximate");
        assertThat(userLocation.getString("city")).isEqualTo("Paris");
        assertThat(userLocation.getString("country")).isEqualTo("FR");
        assertThat(userLocation.getString("region")).isEqualTo("IDF");
        assertThat(userLocation.getString("timezone")).isEqualTo("Europe/Paris");
    }

    @Test
    void webSearchServerToolXSearchIsEmittedWhenSet() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder()
                        .xSearch(OpenRouterWebSearchServerTool.XSearchOptions.builder()
                                .allowedXHandles(List.of("openabor", "xai"))
                                .fromDate("2025-01-01")
                                .toDate("2025-12-31")
                                .enableImageUnderstanding(true)
                                .enableVideoUnderstanding(false)
                                .build())
                        .build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        JSONObject xSearch = parameters.getJSONObject("x_search");
        assertThat(xSearch.keySet()).containsExactlyInAnyOrder(
                "allowed_x_handles", "from_date", "to_date",
                "enable_image_understanding", "enable_video_understanding");
        assertThat(xSearch.getJSONArray("allowed_x_handles").toList())
                .containsExactly("openabor", "xai");
        assertThat(xSearch.has("excluded_x_handles")).isFalse();
        assertThat(xSearch.getString("from_date")).isEqualTo("2025-01-01");
        assertThat(xSearch.getString("to_date")).isEqualTo("2025-12-31");
        assertThat(xSearch.getBoolean("enable_image_understanding")).isTrue();
        assertThat(xSearch.getBoolean("enable_video_understanding")).isFalse();
    }

    @Test
    void webSearchServerToolXSearchOnlyConfiguredFieldsAreEmitted() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder()
                        .xSearch(OpenRouterWebSearchServerTool.XSearchOptions.builder()
                                .excludedXHandles(List.of("spam_bot"))
                                .build())
                        .build()));

        JSONObject xSearch = body.getJSONArray("tools").getJSONObject(0)
                .getJSONObject("parameters").getJSONObject("x_search");
        assertThat(xSearch.keySet()).containsExactly("excluded_x_handles");
        assertThat(xSearch.getJSONArray("excluded_x_handles").toList())
                .containsExactly("spam_bot");
    }

    @Test
    void webSearchServerToolXSearchEnableImageUnderstandingFalseIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder()
                        .xSearch(OpenRouterWebSearchServerTool.XSearchOptions.builder()
                                .enableImageUnderstanding(false)
                                .build())
                        .build()));

        JSONObject xSearch = body.getJSONArray("tools").getJSONObject(0)
                .getJSONObject("parameters").getJSONObject("x_search");
        assertThat(xSearch.getBoolean("enable_image_understanding")).isFalse();
    }

    @Test
    void webSearchServerToolUserLocationAndXSearchAreAbsentWhenUnset() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebSearchServerTool.builder().maxUses(3).build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        assertThat(parameters.has("user_location")).isFalse();
        assertThat(parameters.has("x_search")).isFalse();
    }

    @Test
    void webFetchServerToolWithAllSettersIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterWebFetchServerTool.builder()
                        .maxUses(10)
                        .maxContentTokens(100_000)
                        .allowedDomains(List.of("example.com"))
                        .blockedDomains(List.of("internal.example.com"))
                        .engine("exa")
                        .option("future_key", 42)
                        .build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        assertThat(parameters.getInt("max_uses")).isEqualTo(10);
        assertThat(parameters.getInt("max_content_tokens")).isEqualTo(100_000);
        assertThat(parameters.getJSONArray("allowed_domains").toList()).containsExactly("example.com");
        assertThat(parameters.getJSONArray("blocked_domains").toList()).containsExactly("internal.example.com");
        assertThat(parameters.getString("engine")).isEqualTo("exa");
        assertThat(parameters.getInt("future_key")).isEqualTo(42);
    }

    @Test
    void datetimeServerToolWithTimezoneAndOptionIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().addServerTool(
                OpenRouterDatetimeServerTool.builder()
                        .timezone("America/New_York")
                        .option("future_key", "future_value")
                        .build()));

        JSONObject parameters = body.getJSONArray("tools").getJSONObject(0).getJSONObject("parameters");
        assertThat(parameters.getString("timezone")).isEqualTo("America/New_York");
        assertThat(parameters.getString("future_key")).isEqualTo("future_value");
    }

    @Test
    void serverToolListVariantAndAddStopConditionVariantReachTheJson() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .serverTools(List.of(
                        OpenRouterWebSearchServerTool.builder().maxResults(2).build(),
                        OpenRouterServerTool.of("openrouter:datetime")))
                .addStopServerToolsWhen(OpenRouterStopCondition.stepCountIs(2))
                .build();

        assertThat(request.serverTools()).hasSize(2);

        JSONObject body = new JSONObject(request.getBody());
        assertThat(body.getJSONArray("tools").length()).isEqualTo(2);
        assertThat(body.getJSONArray("tools").getJSONObject(0)
                .getJSONObject("parameters").getInt("max_results")).isEqualTo(2);
        assertThat(body.getJSONArray("tools").getJSONObject(1).getString("type"))
                .isEqualTo("openrouter:datetime");
        assertThat(body.getJSONArray("stop_server_tools_when").getJSONObject(0).getInt("step_count"))
                .isEqualTo(2);
    }

    @Test
    void serverToolChoiceEmitsObjectForm() {
        JSONObject body = bodyOf(builderWithTool().toolChoiceServerTool("openrouter:web_search"));

        JSONObject toolChoice = body.getJSONObject("tool_choice");
        assertThat(toolChoice.getString("type")).isEqualTo("openrouter:web_search");
        assertThat(toolChoice.has("function")).isFalse();
    }

    @Test
    void serverToolChoiceFormWinsOverStringForm() {
        JSONObject body = bodyOf(builderWithTool()
                .toolChoice("auto")
                .toolChoiceServerTool("web_search"));

        assertThat(body.getJSONObject("tool_choice").getString("type")).isEqualTo("web_search");
    }

    @Test
    void namedFunctionChoiceWinsOverServerToolChoiceForm() {
        JSONObject body = bodyOf(builderWithTool()
                .toolChoiceServerTool("openrouter:web_search")
                .toolChoiceFunction("get_weather"));

        assertThat(body.getJSONObject("tool_choice").getJSONObject("function").getString("name"))
                .isEqualTo("get_weather");
    }

    @Test
    void serverToolChoiceNotEmittedWithoutTools() {
        JSONObject body = bodyOf(baseBuilder().toolChoiceServerTool("openrouter:web_search"));
        assertThat(body.has("tool_choice")).isFalse();
    }

    @Test
    void serverToolChoiceAccessorAndPropagation() {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .toolChoiceServerTool("openrouter:web_search")
                .build();

        assertThat(initial.toolChoiceServerTool()).isEqualTo("openrouter:web_search");

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(new JSONObject(next.getBody()).getJSONObject("tool_choice").getString("type"))
                .isEqualTo("openrouter:web_search");
    }

    @Test
    void stopServerToolsWhenIsEmittedWithTypedConditions() {
        JSONObject body = bodyOf(baseBuilder()
                .stopServerToolsWhen(
                        OpenRouterStopCondition.stepCountIs(5),
                        OpenRouterStopCondition.hasToolCall("finalize"),
                        OpenRouterStopCondition.maxTokensUsed(10_000),
                        OpenRouterStopCondition.maxCost(0.5),
                        OpenRouterStopCondition.finishReasonIs("length")));

        assertThat(body.has("stop_server_tools_when")).isTrue();
        JSONArray conditions = body.getJSONArray("stop_server_tools_when");
        assertThat(conditions.length()).isEqualTo(5);

        JSONObject stepCount = conditions.getJSONObject(0);
        assertThat(stepCount.getString("type")).isEqualTo("step_count_is");
        assertThat(stepCount.getInt("step_count")).isEqualTo(5);

        JSONObject hasToolCall = conditions.getJSONObject(1);
        assertThat(hasToolCall.getString("type")).isEqualTo("has_tool_call");
        assertThat(hasToolCall.getString("tool_name")).isEqualTo("finalize");

        JSONObject maxTokens = conditions.getJSONObject(2);
        assertThat(maxTokens.getString("type")).isEqualTo("max_tokens_used");
        assertThat(maxTokens.getLong("max_tokens")).isEqualTo(10_000L);

        JSONObject maxCost = conditions.getJSONObject(3);
        assertThat(maxCost.getString("type")).isEqualTo("max_cost");
        assertThat(maxCost.getDouble("max_cost_in_dollars")).isEqualTo(0.5);

        JSONObject finishReason = conditions.getJSONObject(4);
        assertThat(finishReason.getString("type")).isEqualTo("finish_reason_is");
        assertThat(finishReason.getString("reason")).isEqualTo("length");
    }

    @Test
    void rawStopConditionIsEmittedVerbatim() {
        JSONObject raw = new JSONObject()
                .put("type", "some_future_condition")
                .put("custom", "value");
        JSONObject body = bodyOf(baseBuilder().stopServerToolsWhen(List.of(OpenRouterStopCondition.raw(raw))));

        JSONObject condition = body.getJSONArray("stop_server_tools_when").getJSONObject(0);
        assertThat(condition.getString("type")).isEqualTo("some_future_condition");
        assertThat(condition.getString("custom")).isEqualTo("value");
    }

    @Test
    void rawStopConditionRequiresTypeField() {
        assertThatThrownBy(() -> OpenRouterStopCondition.raw(new JSONObject().put("custom", "value")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void stopServerToolsWhenIsOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());
        assertThat(body.has("stop_server_tools_when")).isFalse();
    }

    @Test
    void stopServerToolsWhenAccessorAndPropagation() {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .addServerTool(OpenRouterServerTool.of("openrouter:web_search"))
                .stopServerToolsWhen(OpenRouterStopCondition.stepCountIs(3))
                .build();

        assertThat(initial.serverTools()).hasSize(1);
        assertThat(initial.serverTools().get(0).type()).isEqualTo("openrouter:web_search");
        assertThat(initial.stopServerToolsWhen()).hasSize(1);

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getJSONArray("tools").getJSONObject(0).getString("type")).isEqualTo("function");
        assertThat(body.getJSONArray("tools").getJSONObject(1).getString("type"))
                .isEqualTo("openrouter:web_search");
        assertThat(body.getJSONArray("stop_server_tools_when").getJSONObject(0).getInt("step_count"))
                .isEqualTo(3);
    }

    @Test
    void serverToolsAndStopConditionsArePropagatedToStreamingFollowUpRequests() {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .addServerTool(OpenRouterWebSearchServerTool.builder().maxResults(3).build())
                .stopServerToolsWhen(OpenRouterStopCondition.maxCost(1.0))
                .toolChoiceServerTool("openrouter:web_search")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));

        assertThat(next.stream()).isTrue();

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getJSONArray("tools").getJSONObject(1).getString("type"))
                .isEqualTo("openrouter:web_search");
        assertThat(body.getJSONArray("stop_server_tools_when").getJSONObject(0).getDouble("max_cost_in_dollars"))
                .isEqualTo(1.0);
        assertThat(body.getJSONObject("tool_choice").getString("type")).isEqualTo("openrouter:web_search");
    }

    @Test
    void serviceTierIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().serviceTier("flex"));

        assertThat(body.getString("service_tier")).isEqualTo("flex");
    }

    @Test
    void serviceTierIsOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("service_tier")).isFalse();
    }

    @Test
    void serviceTierAccessorAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder().serviceTier("priority").build();

        assertThat(initial.serviceTier()).isEqualTo("priority");

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(new JSONObject(next.getBody()).getString("service_tier")).isEqualTo("priority");
    }

    @Test
    void predictionStringFormIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().prediction("The capital of France is"));

        JSONObject prediction = body.getJSONObject("prediction");
        assertThat(prediction.getString("type")).isEqualTo("content");
        assertThat(prediction.getString("content")).isEqualTo("The capital of France is");
    }

    @Test
    void predictionPartsFormIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().predictionParts("part one", "part two"));

        JSONObject prediction = body.getJSONObject("prediction");
        assertThat(prediction.getString("type")).isEqualTo("content");
        JSONArray content = prediction.getJSONArray("content");
        assertThat(content.length()).isEqualTo(2);
        assertThat(content.getJSONObject(0).getString("type")).isEqualTo("text");
        assertThat(content.getJSONObject(0).getString("text")).isEqualTo("part one");
        assertThat(content.getJSONObject(1).getString("text")).isEqualTo("part two");
    }

    @Test
    void predictionStringFormWinsOverPartsForm() {
        JSONObject body = bodyOf(baseBuilder()
                .predictionParts("part one")
                .prediction("single string"));

        assertThat(body.getJSONObject("prediction").getString("content")).isEqualTo("single string");
    }

    @Test
    void predictionIsOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("prediction")).isFalse();
    }

    @Test
    void predictionAccessorAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .prediction("The capital of France is")
                .build();

        assertThat(initial.predictionContent()).isEqualTo("The capital of France is");
        assertThat(initial.predictionParts()).isEmpty();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(new JSONObject(next.getBody()).getJSONObject("prediction").getString("content"))
                .isEqualTo("The capital of France is");
    }

    @Test
    void predictionPartsArePropagatedToFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .predictionParts("part one", "part two")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(next.predictionParts()).containsExactly("part one", "part two");
        JSONArray content = new JSONObject(next.getBody()).getJSONObject("prediction").getJSONArray("content");
        assertThat(content.getJSONObject(0).getString("text")).isEqualTo("part one");
        assertThat(content.getJSONObject(1).getString("text")).isEqualTo("part two");
    }

    @Test
    void emptyPredictionPartsListRemovesPreviouslyRegisteredParts() {
        JSONObject body = bodyOf(baseBuilder().predictionParts("part one").predictionParts(List.of()));

        assertThat(body.has("prediction")).isFalse();
    }

    @Test
    void promptCachingControlsAreEmitted() {
        JSONObject body = bodyOf(baseBuilder()
                .cacheControl("1h")
                .promptCacheKey("conversation-42")
                .promptCacheOptions("explicit", "30m"));

        assertThat(body.getJSONObject("cache_control").getString("type")).isEqualTo("ephemeral");
        assertThat(body.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(body.getString("prompt_cache_key")).isEqualTo("conversation-42");
        assertThat(body.getJSONObject("prompt_cache_options").getString("mode")).isEqualTo("explicit");
        assertThat(body.getJSONObject("prompt_cache_options").getString("ttl")).isEqualTo("30m");
    }

    @Test
    void cacheControlWithoutTtlOmitsTtlKey() {
        JSONObject body = bodyOf(baseBuilder().cacheControl());

        JSONObject cacheControl = body.getJSONObject("cache_control");
        assertThat(cacheControl.getString("type")).isEqualTo("ephemeral");
        assertThat(cacheControl.has("ttl")).isFalse();
    }

    @Test
    void promptCacheOptionsWithoutTtlOmitsTtlKey() {
        JSONObject body = bodyOf(baseBuilder().promptCacheOptions("explicit"));

        JSONObject options = body.getJSONObject("prompt_cache_options");
        assertThat(options.getString("mode")).isEqualTo("explicit");
        assertThat(options.has("ttl")).isFalse();
    }

    @Test
    void promptCachingControlsAreOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("cache_control")).isFalse();
        assertThat(body.has("prompt_cache_key")).isFalse();
        assertThat(body.has("prompt_cache_options")).isFalse();
    }

    @Test
    void promptCachingAccessorsAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .cacheControl("1h")
                .promptCacheKey("conversation-42")
                .promptCacheOptions("explicit")
                .build();

        assertThat(initial.cacheControlType()).isEqualTo("ephemeral");
        assertThat(initial.cacheControlTtl()).isEqualTo("1h");
        assertThat(initial.promptCacheKey()).isEqualTo("conversation-42");
        assertThat(initial.promptCacheOptionsMode()).isEqualTo("explicit");
        assertThat(initial.promptCacheOptionsTtl()).isNull();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(body.getString("prompt_cache_key")).isEqualTo("conversation-42");
        assertThat(body.getJSONObject("prompt_cache_options").getString("mode")).isEqualTo("explicit");
    }

    @Test
    void reasoningSummaryIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().reasoningSummary("detailed"));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getString("summary")).isEqualTo("detailed");
        // a lone summary must still produce exactly one reasoning object with no other keys
        assertThat(reasoning.length()).isEqualTo(1);
    }

    @Test
    void reasoningSummaryCoexistsWithOtherReasoningOptions() {
        JSONObject body = bodyOf(baseBuilder()
                .reasoningEffort("high")
                .reasoningSummary("concise"));

        JSONObject reasoning = body.getJSONObject("reasoning");
        assertThat(reasoning.getString("effort")).isEqualTo("high");
        assertThat(reasoning.getString("summary")).isEqualTo("concise");
        assertThat(reasoning.length()).isEqualTo(2);
    }

    @Test
    void reasoningSummaryIsOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("reasoning")).isFalse();
    }

    @Test
    void reasoningSummaryAccessorAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .reasoningEffort("high")
                .reasoningSummary("detailed")
                .build();

        assertThat(initial.reasoningSummary()).isEqualTo("detailed");

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject reasoning = new JSONObject(next.getBody()).getJSONObject("reasoning");
        assertThat(reasoning.getString("summary")).isEqualTo("detailed");
        assertThat(reasoning.getString("effort")).isEqualTo("high");
    }

    private JSONArray imageContentOf(JSONObject body) {
        JSONArray messages = body.getJSONArray("messages");
        for (int i = 0; i < messages.length(); i++) {
            JSONObject msg = messages.getJSONObject(i);
            if (msg.opt("content") instanceof JSONArray content && !content.isEmpty()) {
                return content;
            }
        }
        throw new AssertionError("no content-array message found");
    }

    @Test
    void imageDetailIsOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder().addImageByUrl("https://example.com/photo.png"));

        JSONArray content = imageContentOf(body);
        assertThat(content.getJSONObject(0).getJSONObject("image_url").has("detail")).isFalse();
    }

    @Test
    void imageDetailIsEmittedForUrlImages() {
        JSONObject body = bodyOf(baseBuilder()
                .addImageByUrl("https://example.com/photo.png", OpenRouterImageDetail.ORIGINAL));

        JSONObject imageUrl = imageContentOf(body).getJSONObject(0).getJSONObject("image_url");
        assertThat(imageUrl.getString("detail")).isEqualTo("original");
        assertThat(imageUrl.getString("url")).isEqualTo("https://example.com/photo.png");
    }

    @Test
    void imageDetailIsEmittedForBase64Images() throws Exception {
        Path image = Files.createTempFile("detail-test", ".png");
        Files.write(image, new byte[]{1, 2, 3, 4});
        try {
            JSONObject body = bodyOf(baseBuilder()
                    .addImageByBase64(image, OpenRouterImageDetail.LOW));

            JSONObject imageUrl = imageContentOf(body).getJSONObject(0).getJSONObject("image_url");
            assertThat(imageUrl.getString("detail")).isEqualTo("low");
            assertThat(imageUrl.getString("url")).startsWith("data:image/png;base64,");
        } finally {
            Files.deleteIfExists(image);
        }
    }

    @Test
    void imageDetailSurvivesToolLoopFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .addImageByUrl("https://example.com/photo.png", OpenRouterImageDetail.HIGH)
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        // The real tool-call loop keeps the original messages and appends to them.
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                new ArrayList<>(initial.messages()));

        JSONArray content = imageContentOf(new JSONObject(next.getBody()));
        assertThat(content.getJSONObject(0).getJSONObject("image_url").getString("detail"))
                .isEqualTo("high");
    }

    // ------------------------------------------------------------------
    // debug.echo_upstream_body, trace, provider.sort object form, performance thresholds

    @Test
    void debugEchoUpstreamBodyIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().stream(true).debugEchoUpstreamBody(true));

        assertThat(body.getJSONObject("debug").getBoolean("echo_upstream_body")).isTrue();
        assertThat(body.getBoolean("stream")).isTrue();
    }

    @Test
    void explicitFalseDebugEchoUpstreamBodyIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().debugEchoUpstreamBody(false));

        assertThat(body.getJSONObject("debug").getBoolean("echo_upstream_body")).isFalse();
    }

    @Test
    void noDebugKeyWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("debug")).isFalse();
    }

    @Test
    void traceIsEmittedWithKnownKeysAndCustomMetadata() {
        JSONObject body = bodyOf(baseBuilder().trace(OpenRouterTraceConfig.builder()
                .traceId("trace-123")
                .traceName("Order processing")
                .spanName("classify")
                .generationName("step-1")
                .parentSpanId("span-abc")
                .option("customer_segment", "enterprise")
                .option("attempt", 2)
                .build()));

        JSONObject trace = body.getJSONObject("trace");
        assertThat(trace.getString("trace_id")).isEqualTo("trace-123");
        assertThat(trace.getString("trace_name")).isEqualTo("Order processing");
        assertThat(trace.getString("span_name")).isEqualTo("classify");
        assertThat(trace.getString("generation_name")).isEqualTo("step-1");
        assertThat(trace.getString("parent_span_id")).isEqualTo("span-abc");
        assertThat(trace.getString("customer_segment")).isEqualTo("enterprise");
        assertThat(trace.getInt("attempt")).isEqualTo(2);
    }

    @Test
    void traceRejectsKnownKeysAsCustomMetadata() {
        for (String knownKey : new String[] {
                "trace_id", "trace_name", "span_name", "generation_name", "parent_span_id"}) {
            assertThatThrownBy(() -> OpenRouterTraceConfig.builder().option(knownKey, "x"))
                    .as("known key %s must be rejected as custom metadata", knownKey)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(knownKey);
        }
    }

    @Test
    void noTraceKeyWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("trace")).isFalse();
    }

    @Test
    void traceAccessorsExposeOptions() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .trace(OpenRouterTraceConfig.builder()
                        .traceId("t1")
                        .traceName("n1")
                        .spanName("s1")
                        .generationName("g1")
                        .parentSpanId("p1")
                        .option("custom", "meta")
                        .build())
                .build();

        assertThat(request.trace().traceId()).isEqualTo("t1");
        assertThat(request.trace().traceName()).isEqualTo("n1");
        assertThat(request.trace().spanName()).isEqualTo("s1");
        assertThat(request.trace().generationName()).isEqualTo("g1");
        assertThat(request.trace().parentSpanId()).isEqualTo("p1");
        assertThat(request.trace().option("custom")).isEqualTo("meta");
    }

    @Test
    void unsetTraceIsNull() {
        assertThat(baseBuilder().build().trace()).isNull();
    }

    @Test
    void sortObjectFormIsEmitted() {
        JSONObject sort = bodyOf(baseBuilder().sortBy("throughput", "none"))
                .getJSONObject("provider").getJSONObject("sort");

        assertThat(sort.getString("by")).isEqualTo("throughput");
        assertThat(sort.getString("partition")).isEqualTo("none");
    }

    @Test
    void sortObjectFormWinsOverPlainStringForm() {
        JSONObject sort = bodyOf(baseBuilder().sort("price").sortBy("latency", "model"))
                .getJSONObject("provider").getJSONObject("sort");

        assertThat(sort.getString("by")).isEqualTo("latency");
        assertThat(sort.getString("partition")).isEqualTo("model");
    }

    @Test
    void sortObjectFormWinsOverPlainStringFormIndependentOfCallOrder() {
        JSONObject sort = bodyOf(baseBuilder().sortBy("latency", "none").sort("price"))
                .getJSONObject("provider").getJSONObject("sort");

        assertThat(sort.getString("by")).isEqualTo("latency");
        assertThat(sort.getString("partition")).isEqualTo("none");
    }

    @Test
    void plainStringSortFormStillEmitted() {
        assertThat(bodyOf(baseBuilder().sort("price")).getJSONObject("provider")
                .getString("sort")).isEqualTo("price");
    }

    @Test
    void sortObjectFormRequiresPartition() {
        assertThatThrownBy(() -> baseBuilder().sortBy("throughput", null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("partition");
        assertThatThrownBy(() -> baseBuilder().sortBy("throughput", "  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void providerObjectEmittedWhenOnlySortObjectFormOrThresholdsSet() {
        assertThat(bodyOf(baseBuilder().sortBy("latency", "none")).has("provider")).isTrue();
        assertThat(bodyOf(baseBuilder().preferredMaxLatency(2.0)).getJSONObject("provider")
                .getDouble("preferred_max_latency")).isEqualTo(2.0);
        assertThat(bodyOf(baseBuilder().preferredMinThroughput(40.0)).getJSONObject("provider")
                .getDouble("preferred_min_throughput")).isEqualTo(40.0);
    }

    @Test
    void performanceThresholdCutoffsAreEmitted() {
        JSONObject provider = bodyOf(baseBuilder()
                .preferredMaxLatency(OpenRouterPercentileCutoffs.builder().p50(1.0).p90(3.5).build())
                .preferredMinThroughput(OpenRouterPercentileCutoffs.builder().p50(20.0).p99(10.0).build()))
                .getJSONObject("provider");

        JSONObject latency = provider.getJSONObject("preferred_max_latency");
        assertThat(latency.getDouble("p50")).isEqualTo(1.0);
        assertThat(latency.has("p75")).isFalse();
        assertThat(latency.getDouble("p90")).isEqualTo(3.5);
        assertThat(latency.has("p99")).isFalse();
        JSONObject throughput = provider.getJSONObject("preferred_min_throughput");
        assertThat(throughput.getDouble("p50")).isEqualTo(20.0);
        assertThat(throughput.getDouble("p99")).isEqualTo(10.0);
        assertThat(throughput.has("p75")).isFalse();
        assertThat(throughput.has("p90")).isFalse();
    }

    @Test
    void plainNumberThresholdsWinOverCutoffsForm() {
        JSONObject maxLatencyProvider = bodyOf(baseBuilder()
                .preferredMaxLatency(OpenRouterPercentileCutoffs.builder().p50(9.0).build())
                .preferredMaxLatency(2.5))
                .getJSONObject("provider");
        assertThat(maxLatencyProvider.getDouble("preferred_max_latency")).isEqualTo(2.5);

        JSONObject minThroughputProvider = bodyOf(baseBuilder()
                .preferredMinThroughput(OpenRouterPercentileCutoffs.builder().p50(1.0).build())
                .preferredMinThroughput(30.0))
                .getJSONObject("provider");
        assertThat(minThroughputProvider.getDouble("preferred_min_throughput")).isEqualTo(30.0);
    }

    @Test
    void plainNumberThresholdsWinOverCutoffsFormIndependentOfCallOrder() {
        JSONObject maxLatencyProvider = bodyOf(baseBuilder()
                .preferredMaxLatency(2.5)
                .preferredMaxLatency(OpenRouterPercentileCutoffs.builder().p50(9.0).build()))
                .getJSONObject("provider");
        assertThat(maxLatencyProvider.getDouble("preferred_max_latency")).isEqualTo(2.5);

        JSONObject minThroughputProvider = bodyOf(baseBuilder()
                .preferredMinThroughput(30.0)
                .preferredMinThroughput(OpenRouterPercentileCutoffs.builder().p50(1.0).build()))
                .getJSONObject("provider");
        assertThat(minThroughputProvider.getDouble("preferred_min_throughput")).isEqualTo(30.0);
    }

    @Test
    void sortAndThresholdKeysAbsentWhenProviderObjectExistsForAnotherReason() {
        JSONObject provider = bodyOf(baseBuilder().requireParameters(true))
                .getJSONObject("provider");

        assertThat(provider.has("sort")).isFalse();
        assertThat(provider.has("preferred_max_latency")).isFalse();
        assertThat(provider.has("preferred_min_throughput")).isFalse();
    }

    @Test
    void newOptionsAccessorsExposeOptions() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .debugEchoUpstreamBody(true)
                .sortBy("latency", "none")
                .preferredMaxLatency(2.0)
                .preferredMinThroughput(50.0)
                .build();

        assertThat(request.debugEchoUpstreamBody()).isTrue();
        assertThat(request.sortBy()).isEqualTo("latency");
        assertThat(request.sortPartition()).isEqualTo("none");
        assertThat(request.preferredMaxLatency()).isEqualTo(2.0);
        assertThat(request.preferredMinThroughput()).isEqualTo(50.0);
    }

    @Test
    void unsetNewOptionsAreNull() {
        OpenRouterChatCompletionRequest request = baseBuilder().build();

        assertThat(request.debugEchoUpstreamBody()).isNull();
        assertThat(request.trace()).isNull();
        assertThat(request.sortBy()).isNull();
        assertThat(request.sortPartition()).isNull();
        assertThat(request.preferredMaxLatency()).isNull();
        assertThat(request.preferredMaxLatencyCutoffs()).isNull();
        assertThat(request.preferredMinThroughput()).isNull();
        assertThat(request.preferredMinThroughputCutoffs()).isNull();
    }

    @Test
    void debugTraceSortObjectAndThresholdsArePropagatedToFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .debugEchoUpstreamBody(true)
                .trace(OpenRouterTraceConfig.builder()
                        .traceId("t-1")
                        .traceName("workflow")
                        .spanName("classify")
                        .generationName("step-1")
                        .parentSpanId("p-9")
                        .option("stage", "tool-loop")
                        .build())
                .sortBy("throughput", "none")
                .preferredMaxLatency(3.0)
                .preferredMinThroughput(OpenRouterPercentileCutoffs.builder().p50(20.0).p99(10.0).build())
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());

        OpenRouterChatCompletionRequest nextSync = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));
        JSONObject syncBody = new JSONObject(nextSync.getBody());
        assertThat(syncBody.getJSONObject("debug").getBoolean("echo_upstream_body")).isTrue();
        JSONObject trace = syncBody.getJSONObject("trace");
        assertThat(trace.getString("trace_id")).isEqualTo("t-1");
        assertThat(trace.getString("trace_name")).isEqualTo("workflow");
        assertThat(trace.getString("span_name")).isEqualTo("classify");
        assertThat(trace.getString("generation_name")).isEqualTo("step-1");
        assertThat(trace.getString("parent_span_id")).isEqualTo("p-9");
        assertThat(trace.getString("stage")).isEqualTo("tool-loop");
        JSONObject sort = syncBody.getJSONObject("provider").getJSONObject("sort");
        assertThat(sort.getString("by")).isEqualTo("throughput");
        assertThat(sort.getString("partition")).isEqualTo("none");
        assertThat(syncBody.getJSONObject("provider").getDouble("preferred_max_latency")).isEqualTo(3.0);
        JSONObject throughput = syncBody.getJSONObject("provider").getJSONObject("preferred_min_throughput");
        assertThat(throughput.getDouble("p50")).isEqualTo(20.0);
        assertThat(throughput.getDouble("p99")).isEqualTo(10.0);

        OpenRouterChatCompletionRequest nextStream = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));
        assertThat(nextStream.stream()).isTrue();
        JSONObject streamBody = new JSONObject(nextStream.getBody());
        assertThat(streamBody.getJSONObject("debug").getBoolean("echo_upstream_body")).isTrue();
        assertThat(streamBody.getJSONObject("trace").getString("stage")).isEqualTo("tool-loop");
        assertThat(streamBody.getJSONObject("provider").getJSONObject("sort").getString("partition"))
                .isEqualTo("none");
        assertThat(streamBody.getJSONObject("provider").getDouble("preferred_max_latency")).isEqualTo(3.0);
        assertThat(streamBody.getJSONObject("provider").getJSONObject("preferred_min_throughput").getDouble("p50"))
                .isEqualTo(20.0);
    }

    private OpenRouterJsonSchema sampleSchema() {
        return OpenRouterJsonSchema.objectSchema()
                .property("answer", OpenRouterJsonSchema.stringSchema("the answer"), true);
    }

    @Test
    void jsonSchemaKeepsHistoricalDefaultsWhenUnset() {
        JSONObject body = bodyOf(baseBuilder().responseSchema(sampleSchema()));

        JSONObject jsonSchema = body.getJSONObject("response_format").getJSONObject("json_schema");
        assertThat(jsonSchema.getString("name")).isEqualTo("response_schema");
        assertThat(jsonSchema.getBoolean("strict")).isTrue();
        assertThat(jsonSchema.has("description")).isFalse();
        assertThat(jsonSchema.has("schema")).isTrue();
    }

    @Test
    void jsonSchemaNameStrictDescriptionAreEmittedWhenConfigured() {
        JSONObject body = bodyOf(baseBuilder()
                .responseSchema(sampleSchema())
                .responseSchemaName("quiz_answer")
                .responseSchemaStrict(false)
                .responseSchemaDescription("Answer object for the quiz"));

        JSONObject jsonSchema = body.getJSONObject("response_format").getJSONObject("json_schema");
        assertThat(jsonSchema.getString("name")).isEqualTo("quiz_answer");
        assertThat(jsonSchema.getBoolean("strict")).isFalse();
        assertThat(jsonSchema.getString("description")).isEqualTo("Answer object for the quiz");
    }

    @Test
    void jsonSchemaAccessorsExposeConfiguredValues() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .responseSchema(sampleSchema())
                .responseSchemaName("quiz_answer")
                .responseSchemaStrict(false)
                .responseSchemaDescription("Answer object")
                .build();

        assertThat(request.responseSchemaName()).isEqualTo("quiz_answer");
        assertThat(request.responseSchemaStrict()).isFalse();
        assertThat(request.responseSchemaDescription()).isEqualTo("Answer object");

        OpenRouterChatCompletionRequest unset = baseBuilder().responseSchema(sampleSchema()).build();
        assertThat(unset.responseSchemaName()).isNull();
        assertThat(unset.responseSchemaStrict()).isNull();
        assertThat(unset.responseSchemaDescription()).isNull();
    }

    @Test
    void jsonSchemaOptionsArePropagatedToFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .responseSchema(sampleSchema())
                .responseSchemaName("quiz_answer")
                .responseSchemaStrict(false)
                .responseSchemaDescription("Answer object")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject jsonSchema = new JSONObject(next.getBody())
                .getJSONObject("response_format").getJSONObject("json_schema");
        assertThat(jsonSchema.getString("name")).isEqualTo("quiz_answer");
        assertThat(jsonSchema.getBoolean("strict")).isFalse();
        assertThat(jsonSchema.getString("description")).isEqualTo("Answer object");
    }

    @Test
    void blankSchemaDescriptionIsNotEmitted() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .responseSchema(sampleSchema())
                .responseSchemaDescription("   ")
                .build();
        JSONObject jsonSchema = new JSONObject(request.getBody())
                .getJSONObject("response_format").getJSONObject("json_schema");

        // The wire format drops blanks; the accessor still reports what was configured.
        assertThat(jsonSchema.has("description")).isFalse();
        assertThat(request.responseSchemaDescription()).isEqualTo("   ");
    }

    @Test
    void jsonSchemaAndZdrArePropagatedToStreamingFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .responseSchema(sampleSchema())
                .responseSchemaName("quiz_answer")
                .responseSchemaStrict(false)
                .zdr(true)
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));

        JSONObject body = new JSONObject(next.getBody());
        JSONObject jsonSchema = body.getJSONObject("response_format").getJSONObject("json_schema");
        assertThat(jsonSchema.getString("name")).isEqualTo("quiz_answer");
        assertThat(jsonSchema.getBoolean("strict")).isFalse();
        assertThat(body.getJSONObject("provider").getBoolean("zdr")).isTrue();
    }

    @Test
    void zdrIsEmittedInProviderObject() {
        JSONObject body = bodyOf(baseBuilder().zdr(true));

        assertThat(body.has("provider")).isTrue();
        assertThat(body.getJSONObject("provider").getBoolean("zdr")).isTrue();
    }

    @Test
    void noProviderObjectWhenZdrUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("provider")).isFalse();
    }

    @Test
    void zdrExplicitFalseIsSerialized() {
        JSONObject body = bodyOf(baseBuilder().zdr(false));

        assertThat(body.getJSONObject("provider").getBoolean("zdr")).isFalse();
    }

    @Test
    void zdrCoexistsWithOtherProviderOptions() {
        JSONObject body = bodyOf(baseBuilder()
                .zdr(true)
                .dataCollection("deny"));

        JSONObject provider = body.getJSONObject("provider");
        assertThat(provider.getBoolean("zdr")).isTrue();
        assertThat(provider.getString("data_collection")).isEqualTo("deny");
    }

    @Test
    void zdrIsPropagatedToFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool().zdr(true).build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        assertThat(new JSONObject(next.getBody()).getJSONObject("provider").getBoolean("zdr")).isTrue();
    }

    private OpenRouterDeferredToolsControl deferredToolsControl() {
        return OpenRouterDeferredToolsControl.builder()
                .protocol("v1")
                .profile("portable")
                .validation("runtime")
                .search(OpenRouterDeferredToolsSearchStrategy.bm25(5))
                .build();
    }

    @Test
    void deferredToolsIsEmittedOnlyWhenSet() {
        assertThat(bodyOf(baseBuilder()).has("deferred_tools")).isFalse();
        assertThat(baseBuilder().build().deferredTools()).isNull();

        OpenRouterDeferredToolsControl control = deferredToolsControl();
        OpenRouterChatCompletionRequest request = baseBuilder().deferredTools(control).build();

        JSONObject deferredTools = new JSONObject(request.getBody()).getJSONObject("deferred_tools");
        assertThat(deferredTools.keySet()).containsExactlyInAnyOrder("protocol", "profile", "validation", "search");
        assertThat(deferredTools.getString("protocol")).isEqualTo("v1");
        assertThat(deferredTools.getJSONObject("search").getString("type")).isEqualTo("bm25");
        assertThat(request.deferredTools()).isSameAs(control);
    }

    @Test
    void deferredToolsSetThenNullIsUnset() {
        OpenRouterChatCompletionRequest request = baseBuilder()
                .deferredTools(deferredToolsControl())
                .deferredTools((de.entwicklertraining.openrouter4j.OpenRouterDeferredToolsControl) null)
                .build();

        assertThat(new JSONObject(request.getBody()).has("deferred_tools")).isFalse();
        assertThat(request.deferredTools()).isNull();
    }

    @Test
    void deferredToolsIsPropagatedToToolLoopFollowUpRequests() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .deferredTools(OpenRouterDeferredToolsControl.builder()
                        .protocol("v1")
                        .profile("universal")
                        .validation("runtime")
                        .search(OpenRouterDeferredToolsSearchStrategy.custom("search_catalog", "tool_names", 5))
                        .minDeferredTools(3)
                        .build())
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());

        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));
        JSONObject deferredTools = new JSONObject(next.getBody()).getJSONObject("deferred_tools");
        assertThat(deferredTools.getString("profile")).isEqualTo("universal");
        assertThat(deferredTools.getInt("min_deferred_tools")).isEqualTo(3);
        assertThat(deferredTools.getJSONObject("search").getString("tool_id")).isEqualTo("search_catalog");

        OpenRouterChatCompletionRequest streamed = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));
        JSONObject streamedTools = new JSONObject(streamed.getBody()).getJSONObject("deferred_tools");
        assertThat(streamedTools.getString("profile")).isEqualTo("universal");
        assertThat(streamedTools.getJSONObject("search").getString("result_key")).isEqualTo("tool_names");
    }

    @Test
    void toolStrictIsEmittedOnToolFunction() {
        OpenRouterToolDefinition strictTool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .strict(true)
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .build();

        JSONObject tool = strictTool.toJson();
        assertThat(tool.getJSONObject("function").getBoolean("strict")).isTrue();
        assertThat(strictTool.strict()).isTrue();

        OpenRouterToolDefinition nonStrictTool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .strict(false)
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .build();
        assertThat(nonStrictTool.toJson().getJSONObject("function").getBoolean("strict")).isFalse();
    }

    @Test
    void toolStrictIsOmittedWhenUnset() {
        OpenRouterToolDefinition plainTool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .build();

        JSONObject function = plainTool.toJson().getJSONObject("function");
        assertThat(function.has("strict")).isFalse();
        assertThat(plainTool.strict()).isNull();
    }

    @Test
    void toolStrictSurvivesTheToolCallLoop() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .addTool(OpenRouterToolDefinition.builder("get_weather")
                        .description("Get the current weather")
                        .strict(true)
                        .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                        .build())
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONArray tools = new JSONObject(next.getBody()).getJSONArray("tools");
        assertThat(tools.getJSONObject(0).getJSONObject("function").getBoolean("strict")).isTrue();
    }

    @Test
    void toolCacheControlIsEmittedOnTheToolObject() {
        OpenRouterToolDefinition tool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .cacheControl("1h")
                .build();

        JSONObject json = tool.toJson();
        assertThat(json.getJSONObject("cache_control").getString("type")).isEqualTo("ephemeral");
        assertThat(json.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(tool.cacheControlType()).isEqualTo("ephemeral");
        assertThat(tool.cacheControlTtl()).isEqualTo("1h");

        OpenRouterChatCompletionRequest request = baseBuilder().addTool(tool).build();
        JSONArray tools = new JSONObject(request.getBody()).getJSONArray("tools");
        assertThat(tools.getJSONObject(0).getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
    }

    @Test
    void toolCacheControlWithoutTtlOmitsTtlKey() {
        OpenRouterToolDefinition tool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .cacheControl()
                .build();

        JSONObject cacheControl = tool.toJson().getJSONObject("cache_control");
        assertThat(cacheControl.getString("type")).isEqualTo("ephemeral");
        assertThat(cacheControl.has("ttl")).isFalse();
        assertThat(tool.cacheControlTtl()).isNull();
    }

    @Test
    void toolCacheControlIsOmittedWhenUnset() {
        OpenRouterToolDefinition tool = OpenRouterToolDefinition.builder("get_weather")
                .description("Get the current weather")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                .build();

        assertThat(tool.toJson().has("cache_control")).isFalse();
        assertThat(tool.cacheControlType()).isNull();
        assertThat(tool.cacheControlTtl()).isNull();
    }

    @Test
    void toolDeferLoadingIsEmittedOnTheFunctionObject() {
        OpenRouterToolDefinition deferredTool = OpenRouterToolDefinition.builder("search_archive")
                .description("Search the archive")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("hits", 0)))
                .deferLoading(true)
                .build();

        assertThat(deferredTool.toJson().getJSONObject("function").getBoolean("defer_loading")).isTrue();
        assertThat(deferredTool.deferLoading()).isTrue();

        OpenRouterChatCompletionRequest request = baseBuilder().addTool(deferredTool).build();
        JSONArray tools = new JSONObject(request.getBody()).getJSONArray("tools");
        assertThat(tools.getJSONObject(0).getJSONObject("function").getBoolean("defer_loading")).isTrue();
    }

    @Test
    void toolDeferLoadingExplicitFalseIsSerialized() {
        OpenRouterToolDefinition tool = OpenRouterToolDefinition.builder("search_archive")
                .description("Search the archive")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("hits", 0)))
                .deferLoading(false)
                .build();

        assertThat(tool.toJson().getJSONObject("function").getBoolean("defer_loading")).isFalse();
    }

    @Test
    void toolDeferLoadingIsOmittedWhenUnset() {
        OpenRouterToolDefinition tool = OpenRouterToolDefinition.builder("search_archive")
                .description("Search the archive")
                .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("hits", 0)))
                .build();

        assertThat(tool.toJson().getJSONObject("function").has("defer_loading")).isFalse();
        assertThat(tool.deferLoading()).isNull();
    }

    @Test
    void toolCacheControlAndDeferLoadingSurviveTheToolCallLoop() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .addTool(OpenRouterToolDefinition.builder("get_weather")
                        .description("Get the current weather")
                        .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")))
                        .cacheControl("1h")
                        .build())
                .addTool(OpenRouterToolDefinition.builder("search_archive")
                        .description("Search the archive")
                        .callback(ctx -> OpenRouterToolResult.of(new JSONObject().put("hits", 0)))
                        .deferLoading(true)
                        .build())
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONArray tools = new JSONObject(next.getBody()).getJSONArray("tools");
        assertThat(tools.getJSONObject(0).getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(tools.getJSONObject(1).getJSONObject("function").getBoolean("defer_loading")).isTrue();
    }

    @Test
    void toolSearchServerToolEmitsTypeAndConfiguredParameters() {
        OpenRouterToolSearchServerTool tool = OpenRouterToolSearchServerTool.builder()
                .maxResults(10)
                .build();

        assertThat(tool.type()).isEqualTo("openrouter:tool_search");
        JSONObject json = tool.toJson();
        assertThat(json.getString("type")).isEqualTo("openrouter:tool_search");
        assertThat(json.getJSONObject("parameters").getInt("max_results")).isEqualTo(10);
        assertThat(tool.maxResults()).isEqualTo(10);

        OpenRouterChatCompletionRequest request = baseBuilder().addServerTool(tool).build();
        JSONArray tools = new JSONObject(request.getBody()).getJSONArray("tools");
        assertThat(tools.getJSONObject(0).getString("type")).isEqualTo("openrouter:tool_search");
        assertThat(tools.getJSONObject(0).getJSONObject("parameters").getInt("max_results")).isEqualTo(10);
    }

    @Test
    void toolSearchServerToolWithoutOptionsOmitsParameters() {
        OpenRouterToolSearchServerTool tool = OpenRouterToolSearchServerTool.builder().build();

        JSONObject json = tool.toJson();
        assertThat(json.getString("type")).isEqualTo("openrouter:tool_search");
        assertThat(json.has("parameters")).isFalse();
        assertThat(tool.maxResults()).isNull();
    }

    @Test
    void toolSearchServerToolEscapeHatchOptionsAreEmittedVerbatim() {
        OpenRouterToolSearchServerTool tool = OpenRouterToolSearchServerTool.builder()
                .option("future_key", "future-value")
                .build();

        assertThat(tool.toJson().getJSONObject("parameters").getString("future_key")).isEqualTo("future-value");
    }

    @Test
    void cacheMarkerEmittingBothStylesProducesExactlyOneKey() {
        JSONObject cacheControl = OpenRouterCacheMarker.cacheControl("1h").toJson();
        assertThat(cacheControl.keySet()).containsExactly("cache_control");
        assertThat(cacheControl.getJSONObject("cache_control").getString("type")).isEqualTo("ephemeral");
        assertThat(cacheControl.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        assertThat(cacheControl.getJSONObject("cache_control").has("prompt_cache_breakpoint")).isFalse();

        JSONObject breakpoint = OpenRouterCacheMarker.promptCacheBreakpoint().toJson();
        assertThat(breakpoint.keySet()).containsExactly("prompt_cache_breakpoint");
        assertThat(breakpoint.getJSONObject("prompt_cache_breakpoint").getString("mode")).isEqualTo("explicit");
        assertThat(breakpoint.getJSONObject("prompt_cache_breakpoint").has("cache_control")).isFalse();
    }

    @Test
    void cacheMarkerWithoutTtlOmitsTtlKey() {
        JSONObject json = OpenRouterCacheMarker.cacheControl().toJson();

        assertThat(json.keySet()).containsExactly("cache_control");
        JSONObject cacheControl = json.getJSONObject("cache_control");
        assertThat(cacheControl.getString("type")).isEqualTo("ephemeral");
        assertThat(cacheControl.has("ttl")).isFalse();
    }

    @Test
    void cacheMarkerAccessorsReportTheConfiguredStyle() {
        OpenRouterCacheMarker cacheControl = OpenRouterCacheMarker.cacheControl("1h");
        assertThat(cacheControl.cacheControlType()).isEqualTo("ephemeral");
        assertThat(cacheControl.cacheControlTtl()).isEqualTo("1h");
        assertThat(cacheControl.breakpointMode()).isNull();

        OpenRouterCacheMarker cacheControlWithoutTtl = OpenRouterCacheMarker.cacheControl();
        assertThat(cacheControlWithoutTtl.cacheControlType()).isEqualTo("ephemeral");
        assertThat(cacheControlWithoutTtl.cacheControlTtl()).isNull();
        assertThat(cacheControlWithoutTtl.breakpointMode()).isNull();

        OpenRouterCacheMarker breakpoint = OpenRouterCacheMarker.promptCacheBreakpoint();
        assertThat(breakpoint.cacheControlType()).isNull();
        assertThat(breakpoint.cacheControlTtl()).isNull();
        assertThat(breakpoint.breakpointMode()).isEqualTo("explicit");
    }

    @Test
    void messageWithCacheControlMarkerIsEmittedAsContentPartsArray() {
        JSONObject body = bodyOf(baseBuilder()
                .addMessage("user", "HUGE STABLE TEXT", OpenRouterCacheMarker.cacheControl("1h")));

        JSONArray content = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content");
        assertThat(content.length()).isEqualTo(1);
        JSONObject part = content.getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("text");
        assertThat(part.getString("text")).isEqualTo("HUGE STABLE TEXT");
        assertThat(part.getJSONObject("cache_control").getString("type")).isEqualTo("ephemeral");
        assertThat(part.getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
    }

    @Test
    void messageWithPromptCacheBreakpointMarkerIsEmittedAsContentPartsArray() {
        JSONObject body = bodyOf(baseBuilder()
                .addMessage("user", "HUGE STABLE TEXT", OpenRouterCacheMarker.promptCacheBreakpoint()));

        JSONArray content = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content");
        JSONObject part = content.getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("text");
        assertThat(part.getJSONObject("prompt_cache_breakpoint").getString("mode")).isEqualTo("explicit");
        assertThat(part.has("cache_control")).isFalse();
    }

    @Test
    void messageWithoutMarkerKeepsThePlainStringContentForm() {
        JSONObject body = bodyOf(baseBuilder().addMessage("user", "plain", null));

        JSONObject message = body.getJSONArray("messages").getJSONObject(1);
        assertThat(message.getString("content")).isEqualTo("plain");
        assertThat(message.has("cache_control")).isFalse();
        assertThat(message.has("prompt_cache_breakpoint")).isFalse();
    }

    @Test
    void cacheMarkersSurviveTheToolCallLoop() throws Exception {
        OpenRouterChatCompletionRequest initial = builderWithTool()
                .addMessage("user", "HUGE STABLE TEXT", OpenRouterCacheMarker.cacheControl("1h"))
                .addMessage("user", "question", OpenRouterCacheMarker.promptCacheBreakpoint())
                .build();

        // The tool-call loop carries the conversation messages verbatim into the
        // follow-up request; simulate one follow-up turn.
        List<JSONObject> updatedMessages = new ArrayList<>(initial.messages());
        updatedMessages.add(new JSONObject()
                .put("role", "assistant")
                .put("tool_calls", new JSONArray().put(new JSONObject()
                        .put("id", "call_1")
                        .put("type", "function")
                        .put("function", new JSONObject()
                                .put("name", "get_weather")
                                .put("arguments", "{}")))));
        updatedMessages.add(new JSONObject()
                .put("role", "tool")
                .put("tool_call_id", "call_1")
                .put("content", "sunny"));

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(initial, updatedMessages);

        JSONArray messages = new JSONObject(next.getBody()).getJSONArray("messages");
        JSONArray first = messages.getJSONObject(1).getJSONArray("content");
        assertThat(first.getJSONObject(0).getJSONObject("cache_control").getString("ttl")).isEqualTo("1h");
        JSONArray second = messages.getJSONObject(2).getJSONArray("content");
        assertThat(second.getJSONObject(0).getJSONObject("prompt_cache_breakpoint").getString("mode"))
                .isEqualTo("explicit");
    }

    @Test
    void responseGrammarIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().responseGrammar("root ::= \"yes\" | \"no\""));

        JSONObject responseFormat = body.getJSONObject("response_format");
        assertThat(responseFormat.getString("type")).isEqualTo("grammar");
        assertThat(responseFormat.getString("grammar")).isEqualTo("root ::= \"yes\" | \"no\"");
    }

    @Test
    void responsePythonIsEmitted() {
        JSONObject body = bodyOf(baseBuilder().responsePython());

        JSONObject responseFormat = body.getJSONObject("response_format");
        assertThat(responseFormat.getString("type")).isEqualTo("python");
        assertThat(responseFormat.keySet()).containsExactly("type");
    }

    @Test
    void responseGrammarAndPythonAreOmittedWhenUnset() {
        JSONObject body = bodyOf(baseBuilder());

        assertThat(body.has("response_format")).isFalse();
    }

    @Test
    void responseFormatPrecedenceChain() {
        // responseSchema wins over everything
        JSONObject withSchema = bodyOf(baseBuilder()
                .responseGrammar("root ::= \"yes\"")
                .responsePython()
                .responseMimeType("json_object")
                .responseSchema(sampleSchema()));
        assertThat(withSchema.getJSONObject("response_format").getString("type")).isEqualTo("json_schema");

        // grammar wins over python and mime type
        JSONObject withGrammar = bodyOf(baseBuilder()
                .responseMimeType("json_object")
                .responsePython()
                .responseGrammar("root ::= \"yes\""));
        assertThat(withGrammar.getJSONObject("response_format").getString("type")).isEqualTo("grammar");

        // python wins over mime type
        JSONObject withPython = bodyOf(baseBuilder()
                .responseMimeType("json_object")
                .responsePython());
        assertThat(withPython.getJSONObject("response_format").getString("type")).isEqualTo("python");

        // plain mime type still works alone
        JSONObject withMime = bodyOf(baseBuilder().responseMimeType("json_object"));
        assertThat(withMime.getJSONObject("response_format").getString("type")).isEqualTo("json_object");
    }

    @Test
    void responseGrammarAndPythonAccessorsAndPropagation() throws Exception {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .responseGrammar("root ::= \"yes\" | \"no\"")
                .responsePython()
                .build();

        assertThat(initial.responseGrammar()).isEqualTo("root ::= \"yes\" | \"no\"");
        assertThat(initial.responsePython()).isTrue();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject body = new JSONObject(next.getBody());
        assertThat(body.getJSONObject("response_format").getString("type")).isEqualTo("grammar");
        assertThat(body.getJSONObject("response_format").getString("grammar")).isEqualTo("root ::= \"yes\" | \"no\"");
    }

    @Test
    void responsePythonAloneIsPropagatedToFollowUpRequests() throws Exception {
        // Python alone - a combined builder would let the grammar win on the
        // propagated request, which would not falsify a dropped copy of the flag.
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .responsePython()
                .build();

        assertThat(initial.responseGrammar()).isNull();
        assertThat(initial.responsePython()).isTrue();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")));

        JSONObject responseFormat = new JSONObject(next.getBody()).getJSONObject("response_format");
        assertThat(responseFormat.getString("type")).isEqualTo("python");
        assertThat(responseFormat.keySet()).containsExactly("type");
    }

    // --- File / input_audio / video_url content parts ---

    @Test
    void fileContentPartIsEmittedWithFileDataAndFilename() {
        JSONObject body = bodyOf(baseBuilder()
                .addFileByUrl("https://example.com/spec.pdf", "spec.pdf"));

        JSONObject part = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content").getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("file");
        assertThat(part.getJSONObject("file").getString("file_data")).isEqualTo("https://example.com/spec.pdf");
        assertThat(part.getJSONObject("file").getString("filename")).isEqualTo("spec.pdf");
    }

    @Test
    void fileContentPartWithoutFilenameOmitsFilenameKey() {
        JSONObject body = bodyOf(baseBuilder().addFileByUrl("data:application/pdf;base64,AAA", null));

        JSONObject file = body.getJSONArray("messages").getJSONObject(1)
                .getJSONArray("content").getJSONObject(0).getJSONObject("file");
        assertThat(file.has("filename")).isFalse();
        assertThat(file.getString("file_data")).isEqualTo("data:application/pdf;base64,AAA");
    }

    @Test
    void fileByIdContentPartIsEmittedWithFileId() {
        JSONObject body = bodyOf(baseBuilder().addFileById("file_abc123", null));

        JSONObject part = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content").getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("file");
        assertThat(part.getJSONObject("file").getString("file_id")).isEqualTo("file_abc123");
        assertThat(part.getJSONObject("file").has("file_data")).isFalse();
        assertThat(part.getJSONObject("file").has("filename")).isFalse();
    }

    @Test
    void audioContentPartIsEmittedWithDataAndFormat() {
        JSONObject body = bodyOf(baseBuilder().addAudioByBase64("QUJD", "wav"));

        JSONObject part = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content").getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("input_audio");
        assertThat(part.getJSONObject("input_audio").getString("data")).isEqualTo("QUJD");
        assertThat(part.getJSONObject("input_audio").getString("format")).isEqualTo("wav");
    }

    @Test
    void audioContentPartAcceptsEverySchemaFormat() {
        for (String format : List.of("wav", "mp3", "flac", "m4a", "ogg", "aiff", "aac", "pcm16", "pcm24")) {
            JSONObject body = bodyOf(baseBuilder().addAudioByBase64("QUJD", format));
            assertThat(body.getJSONArray("messages").getJSONObject(1)
                    .getJSONArray("content").getJSONObject(0)
                    .getJSONObject("input_audio").getString("format")).isEqualTo(format);
        }
    }

    @Test
    void audioContentPartWithUnknownFormatIsRejectedLoudly() {
        assertThatThrownBy(() -> baseBuilder().addAudioByBase64("QUJD", "ogg123"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unsupported audio format");
    }

    @Test
    void videoContentPartIsEmittedWithUrl() {
        JSONObject body = bodyOf(baseBuilder().addVideoByUrl("https://example.com/clip.mp4"));

        JSONObject part = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content").getJSONObject(0);
        assertThat(part.getString("type")).isEqualTo("video_url");
        assertThat(part.getJSONObject("video_url").getString("url")).isEqualTo("https://example.com/clip.mp4");
        assertThat(part.getJSONObject("video_url").has("processing")).isFalse();
    }

    @Test
    void videoContentPartProcessingIsEmittedOnlyWhenSet() {
        JSONObject agentic = bodyOf(baseBuilder()
                .addVideoByUrl("https://example.com/clip.mp4", OpenRouterVideoProcessing.AGENTIC));
        JSONObject agenticUrl = agentic.getJSONArray("messages").getJSONObject(1)
                .getJSONArray("content").getJSONObject(0).getJSONObject("video_url");
        assertThat(agenticUrl.getString("url")).isEqualTo("https://example.com/clip.mp4");
        assertThat(agenticUrl.getString("processing")).isEqualTo("agentic");

        JSONObject statik = bodyOf(baseBuilder()
                .addVideoByUrl("https://example.com/clip.mp4", OpenRouterVideoProcessing.STATIC));
        JSONObject staticUrl = statik.getJSONArray("messages").getJSONObject(1)
                .getJSONArray("content").getJSONObject(0).getJSONObject("video_url");
        assertThat(staticUrl.getString("processing")).isEqualTo("static");

        JSONObject unset = bodyOf(baseBuilder()
                .addVideoByUrl("https://example.com/clip.mp4", null));
        assertThat(unset.getJSONArray("messages").getJSONObject(1)
                .getJSONArray("content").getJSONObject(0).getJSONObject("video_url").has("processing"))
                .isFalse();
    }

    @Test
    void contentPartEscapeHatchIsEmittedVerbatim() {
        // The legacy input_video variant has no typed helper - the verbatim
        // escape hatch covers it.
        JSONObject legacyVideo = new JSONObject()
                .put("type", "input_video")
                .put("input_video", new JSONObject().put("data", "AAAA"));
        JSONObject body = bodyOf(baseBuilder().addContentPart(legacyVideo));

        JSONObject part = body.getJSONArray("messages").getJSONObject(1).getJSONArray("content").getJSONObject(0);
        assertThat(part.similar(legacyVideo)).isTrue();
    }

    @Test
    void fileAudioVideoContentPartsSurviveTheToolCallLoop() {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .addFileByUrl("https://example.com/spec.pdf", "spec.pdf")
                .addAudioByBase64("QUJD", "mp3")
                .addVideoByUrl("https://example.com/clip.mp4")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(initial, initial.messages());

        JSONArray messages = new JSONObject(next.getBody()).getJSONArray("messages");
        assertThat(messages.getJSONObject(1).getJSONArray("content").getJSONObject(0).getString("type")).isEqualTo("file");
        assertThat(messages.getJSONObject(2).getJSONArray("content").getJSONObject(0).getString("type")).isEqualTo("input_audio");
        assertThat(messages.getJSONObject(3).getJSONArray("content").getJSONObject(0).getString("type")).isEqualTo("video_url");
    }

    // --- Message name, developer role, configuration_update ---

    @Test
    void messageNameIsEmittedWhenSet() {
        JSONObject body = bodyOf(baseBuilder().addNamedMessage("user", "Alice", "Hello"));

        JSONObject msg = body.getJSONArray("messages").getJSONObject(1);
        assertThat(msg.getString("role")).isEqualTo("user");
        assertThat(msg.getString("name")).isEqualTo("Alice");
        assertThat(msg.getString("content")).isEqualTo("Hello");
    }

    @Test
    void messageNameIsOmittedWhenNull() {
        JSONObject body = bodyOf(baseBuilder().addNamedMessage("user", null, "Hello"));

        JSONObject msg = body.getJSONArray("messages").getJSONObject(1);
        assertThat(msg.has("name")).isFalse();
    }

    @Test
    void developerRoleIsEmittedByTypedHelper() {
        JSONObject body = bodyOf(baseBuilder().addDeveloperMessage("Always answer in English"));

        JSONObject msg = body.getJSONArray("messages").getJSONObject(1);
        assertThat(msg.getString("role")).isEqualTo("developer");
        assertThat(msg.getString("content")).isEqualTo("Always answer in English");
    }

    @Test
    void configurationUpdateIsEmittedOnContentlessSystemMessage() {
        JSONObject body = bodyOf(baseBuilder().addConfigurationUpdate("high"));

        JSONObject msg = body.getJSONArray("messages").getJSONObject(1);
        assertThat(msg.getString("role")).isEqualTo("system");
        assertThat(msg.getString("content")).isEqualTo("");
        assertThat(msg.getJSONObject("configuration_update").getJSONObject("reasoning").getString("effort"))
                .isEqualTo("high");
    }

    @Test
    void configurationUpdateWithBlankEffortIsRejectedLoudly() {
        assertThatThrownBy(() -> baseBuilder().addConfigurationUpdate(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void configurationUpdateSurvivesTheToolCallLoopAtItsPosition() {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .addConfigurationUpdate("high")
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        // The tool-call loop must not drop or reorder the update message.
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(initial, initial.messages());

        JSONArray messages = new JSONObject(next.getBody()).getJSONArray("messages");
        assertThat(messages).hasSize(2);
        // The update stays in its position (after the cached system/user prefix).
        assertThat(messages.getJSONObject(0).getString("content")).isEqualTo("Hello");
        assertThat(messages.getJSONObject(1).getString("role")).isEqualTo("system");
        assertThat(messages.getJSONObject(1).getString("content")).isEqualTo("");
        assertThat(messages.getJSONObject(1).getJSONObject("configuration_update")
                .getJSONObject("reasoning").getString("effort")).isEqualTo("high");
    }

    // --- Tool result messages with content-parts arrays ---

    @Test
    void toolResultWithLegacyObjectEmitsStringContent() {
        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        List<JSONObject> messages = new ArrayList<>();

        handler.addToolResultMessage(messages, "call_1",
                OpenRouterToolResult.of(new JSONObject().put("weather", "sunny")));

        assertThat(messages).hasSize(1);
        JSONObject msg = messages.get(0);
        assertThat(msg.getString("role")).isEqualTo("tool");
        assertThat(msg.getString("tool_call_id")).isEqualTo("call_1");
        // Unchanged wire format: the legacy object form is emitted as a string.
        assertThat(msg.get("content")).isInstanceOf(String.class);
        assertThat(msg.getString("content")).contains("weather");
    }

    @Test
    void toolResultWithContentPartsEmitsArrayContent() {
        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        List<JSONObject> messages = new ArrayList<>();

        handler.addToolResultMessage(messages, "call_2", OpenRouterToolResult.ofParts(
                OpenRouterToolResult.textPart("Screenshot of the dashboard:"),
                OpenRouterToolResult.imageUrlPart("https://example.com/shot.png")));

        JSONObject msg = messages.get(0);
        assertThat(msg.getString("role")).isEqualTo("tool");
        assertThat(msg.getString("tool_call_id")).isEqualTo("call_2");
        JSONArray content = msg.getJSONArray("content");
        assertThat(content.length()).isEqualTo(2);
        assertThat(content.getJSONObject(0).getString("type")).isEqualTo("text");
        assertThat(content.getJSONObject(0).getString("text")).isEqualTo("Screenshot of the dashboard:");
        assertThat(content.getJSONObject(1).getString("type")).isEqualTo("image_url");
        assertThat(content.getJSONObject(1).getJSONObject("image_url").getString("url"))
                .isEqualTo("https://example.com/shot.png");
    }

    @Test
    void toolResultImagePartCarriesDetailTier() {
        JSONObject part = OpenRouterToolResult.imageUrlPart("https://example.com/shot.png", OpenRouterImageDetail.HIGH);
        assertThat(part.getJSONObject("image_url").getString("detail")).isEqualTo("high");

        JSONObject withoutDetail = OpenRouterToolResult.imageUrlPart("https://example.com/shot.png");
        assertThat(withoutDetail.getJSONObject("image_url").has("detail")).isFalse();
    }

    @Test
    void toolResultOfPartsRejectsEmptyParts() {
        assertThatThrownBy(() -> OpenRouterToolResult.ofParts(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void toolResultMultiPartAndLegacyAccessors() {
        JSONObject text = OpenRouterToolResult.textPart("hi");
        OpenRouterToolResult multiPart = OpenRouterToolResult.ofParts(text);
        assertThat(multiPart.hasContentParts()).isTrue();
        assertThat(multiPart.contentParts()).containsExactly(text);
        assertThatThrownBy(() -> multiPart.contentParts().add(new JSONObject()))
                .isInstanceOf(UnsupportedOperationException.class);
        // content() is an informational view of the parts, never null.
        assertThat(multiPart.content().getJSONArray("content_parts").getJSONObject(0).getString("text"))
                .isEqualTo("hi");

        OpenRouterToolResult legacy = OpenRouterToolResult.of(new JSONObject().put("a", 1));
        assertThat(legacy.hasContentParts()).isFalse();
        assertThat(legacy.contentParts()).isNull();
        assertThat(legacy.content().getInt("a")).isEqualTo(1);
    }

    @Test
    void toolResultStaysTheOneComponentRecordOf1x() {
        // 1.5.0 shipped `record OpenRouterToolResult(JSONObject content)`. Losing the record
        // (or changing its component list) breaks record patterns at compile time and code
        // typed against java.lang.Record at class-load time, so both are pinned here.
        assertThat(OpenRouterToolResult.class.isRecord()).isTrue();
        var components = OpenRouterToolResult.class.getRecordComponents();
        assertThat(components).hasSize(1);
        assertThat(components[0].getName()).isEqualTo("content");
        assertThat(components[0].getType()).isEqualTo(JSONObject.class);

        JSONObject payload = new JSONObject().put("a", 1);
        Object legacy = new OpenRouterToolResult(payload);
        assertThat(legacy instanceof OpenRouterToolResult(JSONObject c) && c == payload).isTrue();
        assertThat(legacy).hasToString("OpenRouterToolResult[content={\"a\":1}]");

        Object multiPart = OpenRouterToolResult.ofParts(OpenRouterToolResult.textPart("hi"));
        assertThat(multiPart instanceof OpenRouterToolResult(JSONObject c) && c.has("content_parts")).isTrue();
    }

    @Test
    void toolResultMultiPartFormSurvivesRecordCopyAndEquality() {
        JSONObject text = OpenRouterToolResult.textPart("hi");
        OpenRouterToolResult multiPart = OpenRouterToolResult.ofParts(text);

        // Rebuilding the record from its component (e.g. after deconstruction) keeps the form.
        OpenRouterToolResult copy = new OpenRouterToolResult(multiPart.content());
        assertThat(copy.hasContentParts()).isTrue();
        assertThat(copy).isEqualTo(multiPart).hasSameHashCodeAs(multiPart);
        // An independently built result with the same parts is equal AND hashes equally
        // (equals/hashCode contract - HashSet/HashMap lookups depend on it).
        assertThat(OpenRouterToolResult.ofParts(List.of(text))).isEqualTo(multiPart).hasSameHashCodeAs(multiPart);
        // Record toString of the one component; key order inside a JSONObject is unspecified.
        assertThat(multiPart.toString())
                .startsWith("OpenRouterToolResult[content={\"content_parts\":[{")
                .contains("\"text\":\"hi\"")
                .endsWith("}]}]");

        // A hand-built look-alike is NOT the multi-part form: only ofParts(...) emits an array.
        OpenRouterToolResult lookAlike = new OpenRouterToolResult(
                new JSONObject().put("content_parts", new JSONArray().put(text)));
        assertThat(lookAlike.hasContentParts()).isFalse();
        List<JSONObject> messages = new ArrayList<>();
        OpenRouterChatCompletionCallHandler.addToolResultMessage(messages, "call_3", lookAlike);
        assertThat(messages.get(0).get("content")).isInstanceOf(String.class);
    }

    @Test
    void toolResultMultiPartViewIsNotTheSourceOfTheWire() {
        OpenRouterToolResult multiPart = OpenRouterToolResult.ofParts(OpenRouterToolResult.textPart("hi"));

        // content() is informational only: tampering with the view must not change what is sent.
        multiPart.content().put("content_parts", new JSONArray());

        List<JSONObject> messages = new ArrayList<>();
        OpenRouterChatCompletionCallHandler.addToolResultMessage(messages, "call_4", multiPart);
        JSONArray content = messages.get(0).getJSONArray("content");
        assertThat(content.length()).isEqualTo(1);
        assertThat(content.getJSONObject(0).getString("text")).isEqualTo("hi");
    }

    // --- Preset-based chat completions ---

    @Test
    void presetSlugIsEmittedAsBodyField() {
        JSONObject body = bodyOf(baseBuilder().preset("email-copywriter"));

        assertThat(body.getString("preset")).isEqualTo("@preset/email-copywriter");
    }

    @Test
    void presetPrefixIsNotDoubledAndAnEmptySlugIsRejected() {
        assertThat(bodyOf(baseBuilder().preset("@preset/email-copywriter")).getString("preset"))
                .isEqualTo("@preset/email-copywriter");
        assertThatThrownBy(() -> baseBuilder().preset("@preset/")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void presetKeyIsAbsentWhenNotSet() {
        assertThat(bodyOf(baseBuilder()).has("preset")).isFalse();
    }

    @Test
    void presetRequestKeepsChatCompletionsUrlAndBodyShape() {
        OpenRouterChatCompletionRequest request = baseBuilder().preset("email-copywriter").build();

        // Preset inference runs on the ordinary endpoint; the body fields
        // merge server-side (request fields win, preset fields fill the rest).
        assertThat(request.getRelativeUrl()).isEqualTo("/chat/completions");
        JSONObject body = new JSONObject(request.getBody());
        assertThat(body.getString("preset")).isEqualTo("@preset/email-copywriter");
        assertThat(body.has("model")).isTrue();
        assertThat(body.has("messages")).isTrue();
    }

    @Test
    void presetDoesNotSuppressTheModelField() {
        // Documented trap: setting a preset does not remove the model (the builder default
        // when model(...) is never called), and request fields override the preset's - so
        // the preset's stored model only applies via the "@preset/slug" model reference.
        JSONObject defaulted = new JSONObject(OpenRouterChatCompletionRequest.builder(new OpenRouterClient())
                .preset("email-copywriter")
                .addMessage("user", "Hello")
                .build().getBody());
        assertThat(defaulted.getString("preset")).isEqualTo("@preset/email-copywriter");
        assertThat(defaulted.getString("model")).isEqualTo("deepseek/deepseek-v4-flash-0731");

        JSONObject presetModel = bodyOf(baseBuilder().model("@preset/email-copywriter"));
        assertThat(presetModel.getString("model")).isEqualTo("@preset/email-copywriter");
        assertThat(presetModel.has("preset")).isFalse();

        // Only an explicit model(null) leaves the key out (as documented on model(String)).
        JSONObject nullModel = bodyOf(baseBuilder().preset("email-copywriter").model(null));
        assertThat(nullModel.has("model")).isFalse();
        assertThat(nullModel.getString("preset")).isEqualTo("@preset/email-copywriter");
    }

    @Test
    void blankPresetSlugIsRejectedLoudly() {
        assertThatThrownBy(() -> baseBuilder().preset(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> baseBuilder().preset("  ")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void presetSlugSurvivesTheToolCallLoop() {
        OpenRouterChatCompletionRequest initial = baseBuilder().preset("email-copywriter").build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(initial, initial.messages());

        // The whole loop must stay on the preset.
        assertThat(next.presetSlug()).isEqualTo("email-copywriter");
        assertThat(new JSONObject(next.getBody()).getString("preset")).isEqualTo("@preset/email-copywriter");
    }

    @Test
    void presetSlugSurvivesTheStreamingLoop() {
        OpenRouterChatCompletionRequest initial = baseBuilder().preset("email-copywriter").build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        OpenRouterChatCompletionRequest next = handler.buildStreamingRequest(
                initial,
                List.of(new JSONObject().put("role", "user").put("content", "continue")),
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));

        // The streaming loop must stay on the preset as well.
        assertThat(next.presetSlug()).isEqualTo("email-copywriter");
        assertThat(new JSONObject(next.getBody()).getString("preset")).isEqualTo("@preset/email-copywriter");
    }

    @Test
    @SuppressWarnings("deprecation")
    void verbosityIncludeReasoningAndWebSearchOptionsAreSentOnlyWhenSet() {
        JSONObject unset = bodyOf(baseBuilder());
        assertThat(unset.has("verbosity")).isFalse();
        assertThat(unset.has("include_reasoning")).isFalse();
        assertThat(unset.has("web_search_options")).isFalse();

        JSONObject body = bodyOf(baseBuilder()
                .verbosity("max")
                .includeReasoning(false)
                .webSearchOptions(options -> options.searchContextSize("high")));

        assertThat(body.getString("verbosity")).isEqualTo("max");
        assertThat(body.getBoolean("include_reasoning")).isFalse();
        assertThat(body.getJSONObject("web_search_options").toMap())
                .containsExactly(Map.entry("search_context_size", "high"));
        // The legacy flag is sent as is, not translated into the reasoning object.
        assertThat(body.has("reasoning")).isFalse();
    }

    @Test
    @SuppressWarnings("deprecation")
    void verbosityIncludeReasoningAndWebSearchOptionsSurviveTheToolCallLoops() {
        OpenRouterChatCompletionRequest initial = baseBuilder()
                .verbosity("low")
                .includeReasoning(true)
                .webSearchOptions(options -> options.searchContextSize("medium"))
                .build();

        var handler = new OpenRouterChatCompletionCallHandler(new OpenRouterClient());
        List<JSONObject> messages = List.of(new JSONObject().put("role", "user").put("content", "continue"));
        OpenRouterChatCompletionRequest next = handler.buildNextRequest(initial, messages);
        OpenRouterChatCompletionRequest streamed = handler.buildStreamingRequest(initial, messages,
                new StreamingToolCallAccumulator(new StreamingResponseHandler<String>() {
                    @Override public void onData(String chunk) { }
                    @Override public void onComplete() { }
                    @Override public void onError(Throwable error) { }
                }));

        for (OpenRouterChatCompletionRequest request : List.of(next, streamed)) {
            JSONObject body = new JSONObject(request.getBody());
            assertThat(body.getString("verbosity")).isEqualTo("low");
            assertThat(body.getBoolean("include_reasoning")).isTrue();
            assertThat(body.getJSONObject("web_search_options").getString("search_context_size"))
                    .isEqualTo("medium");
        }
    }
}
