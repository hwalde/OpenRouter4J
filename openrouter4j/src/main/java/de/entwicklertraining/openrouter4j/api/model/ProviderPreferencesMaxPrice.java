package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The object specifying the maximum price you want to pay for this request. USD price per million tokens, for prompt and completion.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderPreferencesMaxPrice extends JsonValue {

    private ProviderPreferencesMaxPrice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderPreferencesMaxPrice of(Object raw) {
        return raw == null ? null : new ProviderPreferencesMaxPrice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Maximum price in USD per audio unit
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public String audio() {
        return get("audio", Json::string);
    }

    /**
     * Maximum price in USD per million completion tokens
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * Maximum price in USD per image
     *
     * @return JSON field {@code image}, {@code null} (a list or map: empty) when absent
     */
    public String image() {
        return get("image", Json::string);
    }

    /**
     * Maximum price in USD per million prompt tokens
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * Maximum price in USD per request
     *
     * @return JSON field {@code request}, {@code null} (a list or map: empty) when absent
     */
    public String request() {
        return get("request", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Maximum price in USD per audio unit */
        public Builder audio(String value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code completion}. Maximum price in USD per million completion tokens */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sets {@code image}. Maximum price in USD per image */
        public Builder image(String value) {
            Json.put(json, "image", value);
            return this;
        }

        /** Sets {@code prompt}. Maximum price in USD per million prompt tokens */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code request}. Maximum price in USD per request */
        public Builder request(String value) {
            Json.put(json, "request", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderPreferencesMaxPrice build() {

            return of(Json.copy(json));
        }
    }
}
