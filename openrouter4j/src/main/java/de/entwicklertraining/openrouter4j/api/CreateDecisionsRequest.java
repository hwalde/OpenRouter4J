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
 * Submit a Decisions request: {@code POST /decisions}
 *
 * <p>Asks a Decisions model typed questions about the content in `state` and returns one typed answer per question. Every `/api/alpha/decisions` body works here unchanged; the [Decisions guide](/docs/guides/features/decisions) walks through each question type.
     *
     * ### Question types
     *
     * | `type` | Answer |
     * | --- | --- |
     * | `noul` | Probability the statement is true |
     * | `predicate` | Same as `noul` |
     * | `choice` | Winning key and probabilities |
     * | `score` | Expected score and probabilities |
     * | `box` | Bounding box in an image |
     * | `extract_text` | String |
     * | `extract_number` | Number |
     * | `extract_date` | ISO date |
     * | `extract_time` | Time of day |
     * | `extract_datetime` | ISO date and time |
     * | `extract_duration` | Length of time |
     * | `extract_estimate` | Number or date distribution |
     * | `extract_forecast` | One estimate per step |
     * | `multi_extract_text` | List of strings |
     * | `multi_extract_number` | List of numbers |
     * | `multi_extract_date` | List of ISO dates |
     *
     * `extract_*` and `multi_extract_*` questions take their settings in `criteria`. A value answer's `value` is `null` when the probability of no answer passes `criteria.null_threshold`, and `choice` and `score` answers can omit `probabilities`.
     *
     * ### Mixed requests
     *
     * A request that mixes value questions with `noul`, `predicate`, `choice`, `score` or `box` runs as one generation on an endpoint that serves both. The answers are merged, usage is summed, and the request succeeds or fails as a whole. See [Mixed requests](/docs/guides/features/decisions#mixed-requests).
     *
     * ### Errors
     *
     * A question type, setting or asset the endpoint cannot serve fails with `400` before anything is sent upstream. A failed request is not billed. See [Capability errors](/docs/guides/features/decisions#capability-errors).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateDecisionsRequest extends OpenRouterRequest<CreateDecisionsResponse> {

    private final String url;
    private final String body;

    private CreateDecisionsRequest(Builder b) {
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
    public CreateDecisionsResponse createResponse(String responseBody) {
        return new CreateDecisionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateDecisionsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code assets}. Assets keyed by reference string. Value questions read images and PDFs from here. Write a reference wherever the asset belongs in `state` or a question `instructions`; every asset must be referenced at least once. A value-only request with an empty or omitted `state` is the exception: its assets are read without a reference. `noul`, `choice`, `score` and `box` questions also receive the assets referenced in `state` or in their own `instructions` or `criteria`, and those assets must be PNG or JPEG; an asset referenced only by value questions can be a PDF. When value questions carry two or more assets, an object or array `state` cannot name an asset as a whole value (for example `{"receipt": "receipt_a"}`), because the extractor reads images by position and cannot map the key; that returns 400. Name it inside a string `state` or a question `instructions` instead. */
        public Builder assets(Map<String, ExtractionAsset> value) {
            Json.put(json, "assets", value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Value questions read images and PDFs from here. Write a reference wherever the asset belongs in `state` or a question `instructions`; every asset must be referenced at least once. A value-only request with an empty or omitted `state` is the exception: its assets are read without a reference. `noul`, `choice`, `score` and `box` questions also receive the assets referenced in `state` or in their own `instructions` or `criteria`, and those assets must be PNG or JPEG; an asset referenced only by value questions can be a PDF. When value questions carry two or more assets, an object or array `state` cannot name an asset as a whole value (for example `{"receipt": "receipt_a"}`), because the extractor reads images by position and cannot map the key; that returns 400. Name it inside a string `state` or a question `instructions` instead. */
        public Builder addAsset(String key, ExtractionAsset value) {
            Json.entry(json, "assets", key, value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Value questions read images and PDFs from here. Write a reference wherever the asset belongs in `state` or a question `instructions`; every asset must be referenced at least once. A value-only request with an empty or omitted `state` is the exception: its assets are read without a reference. `noul`, `choice`, `score` and `box` questions also receive the assets referenced in `state` or in their own `instructions` or `criteria`, and those assets must be PNG or JPEG; an asset referenced only by value questions can be a PDF. When value questions carry two or more assets, an object or array `state` cannot name an asset as a whole value (for example `{"receipt": "receipt_a"}`), because the extractor reads images by position and cannot map the key; that returns 400. Name it inside a string `state` or a question `instructions` instead. */
        public Builder addAsset(String key, UnaryOperator<ExtractionAsset.Builder> spec) {
            Json.entry(json, "assets", key, spec.apply(ExtractionAsset.builder()).build());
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

        /** Sets {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder questions(Map<String, DecisionsV1RequestQuestionsValue> value) {
            Json.put(json, "questions", value);
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1RequestQuestionsValue value) {
            Json.entry(json, "questions", key, value);
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsNoulQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1PredicateQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsChoiceQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsScoreQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsBoxQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsMultiChoiceQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractTextQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractNumberQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractDateQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractTimeQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractDatetimeQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractDurationQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractEstimateQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1MultiExtractTextQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1MultiExtractNumberQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1MultiExtractDateQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code questions}. Questions keyed by name; each answer is returned under the same key. */
        public Builder addQuestion(String key, DecisionsV1ExtractForecastQuestion value) {
            Json.entry(json, "questions", key, DecisionsV1RequestQuestionsValue.of(value));
            return this;
        }

        /** Sets {@code reference_date}. ISO date that anchors dates written without a year in `extract_date`, `extract_datetime` and `multi_extract_date` answers. Other question types do not read it. */
        public Builder referenceDate(String value) {
            Json.put(json, "reference_date", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(DecisionsV1RequestState value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(String value) {
            Json.put(json, "state", DecisionsV1RequestState.of(value));
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(Map<String, Object> value) {
            Json.put(json, "state", DecisionsV1RequestState.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(List<Object> value) {
            Json.put(json, "state", DecisionsV1RequestState.ofListObject(value));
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
        public CreateDecisionsRequest build() {
            if (whole == null) {

                Json.require(json, "model");

                Json.require(json, "questions");

            }

            return new CreateDecisionsRequest(this);
        }

        @Override
        public CreateDecisionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateDecisionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateDecisionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
