package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1Request extends JsonValue {

    private DecisionsV1Request(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1Request of(Object raw) {
        return raw == null ? null : new DecisionsV1Request(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model") && Json.has(raw, "questions") && raw != null;
    }

    /**
     * Assets keyed by reference string. Value questions read images and PDFs from here. Write a reference wherever the asset belongs in `state` or a question `instructions`; every asset must be referenced at least once. A value-only request with an empty or omitted `state` is the exception: its assets are read without a reference. `noul`, `choice`, `score` and `box` questions also receive the assets referenced in `state` or in their own `instructions` or `criteria`, and those assets must be PNG or JPEG; an asset referenced only by value questions can be a PDF. When value questions carry two or more assets, an object or array `state` cannot name an asset as a whole value (for example `{"receipt": "receipt_a"}`), because the extractor reads images by position and cannot map the key; that returns 400. Name it inside a string `state` or a question `instructions` instead.
     *
     * @return JSON field {@code assets}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ExtractionAsset> assets() {
        return getMap("assets", Json.map(ExtractionAsset::of));
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Provider routing preferences for the request.
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferences provider() {
        return get("provider", ProviderPreferences::of);
    }

    /**
     * Questions keyed by name; each answer is returned under the same key.
     *
     * @return JSON field {@code questions}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsV1RequestQuestionsValue> questions() {
        return getMap("questions", Json.map(DecisionsV1RequestQuestionsValue::of));
    }

    /**
     * ISO date that anchors dates written without a year in `extract_date`, `extract_datetime` and `multi_extract_date` answers. Other question types do not read it.
     *
     * @return JSON field {@code reference_date}, {@code null} (a list or map: empty) when absent
     */
    public String referenceDate() {
        return get("reference_date", Json::string);
    }

    /**
     * A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters.
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code state}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1RequestState state() {
        return get("state", DecisionsV1RequestState::of);
    }

    /**
     *
     *
     * @return JSON field {@code trace}, {@code null} (a list or map: empty) when absent
     */
    public TraceConfig trace() {
        return get("trace", TraceConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsV1Request build() {

            Json.require(json, "model");

            Json.require(json, "questions");

            return of(Json.copy(json));
        }
    }
}
