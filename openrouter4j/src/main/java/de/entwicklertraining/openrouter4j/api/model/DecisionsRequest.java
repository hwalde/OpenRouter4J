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
public final class DecisionsRequest extends JsonValue {

    private DecisionsRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsRequest of(Object raw) {
        return raw == null ? null : new DecisionsRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model") && Json.has(raw, "questions") && Json.has(raw, "state") && raw != null;
    }

    /**
     * Images keyed by reference string, as in TypeSafe's API. Write a reference wherever the image belongs in `state`, `instructions`, or `criteria`; every asset must be referenced at least once, or the request fails with `400` naming the unused key. TypeSafe Jev endpoints receive `assets` as written and read a reference as a whole string value or inside longer text. Every other provider has each whole-string reference resolved to an `image_url` part before the request is sent, so it is accepted only where that provider reads `image_url` parts (top-level `state` items), and a reference inside longer text fails with `400`. `image_url` parts and `assets` can be mixed in one request.
     *
     * @return JSON field {@code assets}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsImageAsset> assets() {
        return getMap("assets", Json.map(DecisionsImageAsset::of));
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
     *
     *
     * @return JSON field {@code questions}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsRequestQuestionsValue> questions() {
        return getMap("questions", Json.map(DecisionsRequestQuestionsValue::of));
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
    public DecisionsRequestState state() {
        return get("state", DecisionsRequestState::of);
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsRequest build() {

            Json.require(json, "model");

            Json.require(json, "questions");

            Json.require(json, "state");

            return of(Json.copy(json));
        }
    }
}
