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
 * Submit a Decisions request: {@code POST /api/alpha/decisions}
 *
 * <p>Asks a Decisions model typed questions (`noul`, `choice`, `score`, `box`) about the content in `state` and returns one typed answer per question with its probabilities. Images, audio and video go in `state` as `image_url`, `input_audio` and `video_url` parts; PNG and JPEG images can instead go once in `assets` and be referenced by key. Which question types, media parts and asset references an endpoint accepts depends on the provider; a request an endpoint cannot serve fails with `400` before anything is sent upstream. See the [Multimodal Decisions guide](/docs/guides/community/multimodal-decisions) for the per-provider table. Typed fields (text, numbers, dates, lists, estimates, forecasts) come from [`POST /api/alpha/extractions`](/docs/guides/community/extractions), which takes the same envelope with `fields` in place of `questions` (text `state` only; images and PDFs go in `assets`). Alpha: the shape may change.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateApiAlphaDecisionsRequest extends OpenRouterRequest<CreateApiAlphaDecisionsResponse> {

    private final String url;
    private final String body;

    private CreateApiAlphaDecisionsRequest(Builder b) {
        super(b);
        this.url = "/decisions" + b.query;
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
    public CreateApiAlphaDecisionsResponse createResponse(String responseBody) {
        return new CreateApiAlphaDecisionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateApiAlphaDecisionsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code assets}. Images keyed by reference string, as in TypeSafe's API. Write a reference wherever the image belongs in `state`, `instructions`, or `criteria`; every asset must be referenced at least once, or the request fails with `400` naming the unused key. TypeSafe Jev endpoints receive `assets` as written and read a reference as a whole string value or inside longer text. Every other provider has each whole-string reference resolved to an `image_url` part before the request is sent, so it is accepted only where that provider reads `image_url` parts (top-level `state` items), and a reference inside longer text fails with `400`. `image_url` parts and `assets` can be mixed in one request. */
        public Builder assets(Map<String, DecisionsImageAsset> value) {
            Json.put(json, "assets", value);
            return this;
        }

        /** Adds one entry to {@code assets}. Images keyed by reference string, as in TypeSafe's API. Write a reference wherever the image belongs in `state`, `instructions`, or `criteria`; every asset must be referenced at least once, or the request fails with `400` naming the unused key. TypeSafe Jev endpoints receive `assets` as written and read a reference as a whole string value or inside longer text. Every other provider has each whole-string reference resolved to an `image_url` part before the request is sent, so it is accepted only where that provider reads `image_url` parts (top-level `state` items), and a reference inside longer text fails with `400`. `image_url` parts and `assets` can be mixed in one request. */
        public Builder addAsset(String key, DecisionsImageAsset value) {
            Json.entry(json, "assets", key, value);
            return this;
        }

        /** Adds one entry to {@code assets}. Images keyed by reference string, as in TypeSafe's API. Write a reference wherever the image belongs in `state`, `instructions`, or `criteria`; every asset must be referenced at least once, or the request fails with `400` naming the unused key. TypeSafe Jev endpoints receive `assets` as written and read a reference as a whole string value or inside longer text. Every other provider has each whole-string reference resolved to an `image_url` part before the request is sent, so it is accepted only where that provider reads `image_url` parts (top-level `state` items), and a reference inside longer text fails with `400`. `image_url` parts and `assets` can be mixed in one request. */
        public Builder addAsset(String key, UnaryOperator<DecisionsImageAsset.Builder> spec) {
            Json.entry(json, "assets", key, spec.apply(DecisionsImageAsset.builder()).build());
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code questions}.  */
        public Builder questions(Map<String, DecisionsRequestQuestionsValue> value) {
            Json.put(json, "questions", value);
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsRequestQuestionsValue value) {
            Json.entry(json, "questions", key, value);
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsNoulQuestion value) {
            Json.entry(json, "questions", key, DecisionsRequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsChoiceQuestion value) {
            Json.entry(json, "questions", key, DecisionsRequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsScoreQuestion value) {
            Json.entry(json, "questions", key, DecisionsRequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsBoxQuestion value) {
            Json.entry(json, "questions", key, DecisionsRequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}.  */
        public Builder addQuestion(String key, DecisionsMultiChoiceQuestion value) {
            Json.entry(json, "questions", key, DecisionsRequestQuestionsValue.of(value));
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(DecisionsRequestState value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(String value) {
            Json.put(json, "state", DecisionsRequestState.of(value));
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(Map<String, Object> value) {
            Json.put(json, "state", DecisionsRequestState.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(List<Object> value) {
            Json.put(json, "state", DecisionsRequestState.ofListObject(value));
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code user}.  */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional key that stops a retry from being billed twice. For 24 hours, repeating it without a cache hit returns a 409 if the first request is still running, was billed, or may have been billed, and a 422 if the request body is different (a 409 with zero data retention). If the first request clearly failed without being billed, the repeat runs. The key is scoped to the organization, workspace, data region, API key and creator. It has no effect in HIPAA workspaces. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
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
        public CreateApiAlphaDecisionsRequest build() {
            if (whole == null) {

                Json.require(json, "model");

                Json.require(json, "questions");

                Json.require(json, "state");

            }

            return new CreateApiAlphaDecisionsRequest(this);
        }

        @Override
        public CreateApiAlphaDecisionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateApiAlphaDecisionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateApiAlphaDecisionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
