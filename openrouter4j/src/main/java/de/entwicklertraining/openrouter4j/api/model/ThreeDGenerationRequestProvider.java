package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider routing preferences and provider specific passthrough.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ThreeDGenerationRequestProvider extends JsonValue {

    private ThreeDGenerationRequestProvider(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationRequestProvider of(Object raw) {
        return raw == null ? null : new ThreeDGenerationRequestProvider(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code order}, {@code null} (a list or map: empty) when absent
     */
    public List<String> order() {
        return getList("order", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code only}, {@code null} (a list or map: empty) when absent
     */
    public List<String> only() {
        return getList("only", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code ignore}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ignore() {
        return getList("ignore", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code allow_fallbacks}, {@code null} (a list or map: empty) when absent
     */
    public Boolean allowFallbacks() {
        return get("allow_fallbacks", Json::bool);
    }

    /**
     * Data collection setting.
     *
     * @return JSON field {@code data_collection}, {@code null} (a list or map: empty) when absent
     */
    public String dataCollection() {
        return get("data_collection", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean zdr() {
        return get("zdr", Json::bool);
    }

    /**
     * Provider specific values, keyed by endpoint slug.
     *
     * @return JSON field {@code options}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> options() {
        return getMap("options", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code order}.  */
        public Builder order(List<String> value) {
            Json.put(json, "order", value);
            return this;
        }

        /** Sets {@code order}.  */
        public Builder order(String... values) {
            Json.put(json, "order", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code order}.  */
        public Builder addOrder(String value) {
            Json.add(json, "order", value);
            return this;
        }

        /** Sets {@code only}.  */
        public Builder only(List<String> value) {
            Json.put(json, "only", value);
            return this;
        }

        /** Sets {@code only}.  */
        public Builder only(String... values) {
            Json.put(json, "only", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code only}.  */
        public Builder addOnly(String value) {
            Json.add(json, "only", value);
            return this;
        }

        /** Sets {@code ignore}.  */
        public Builder ignore(List<String> value) {
            Json.put(json, "ignore", value);
            return this;
        }

        /** Sets {@code ignore}.  */
        public Builder ignore(String... values) {
            Json.put(json, "ignore", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ignore}.  */
        public Builder addIgnore(String value) {
            Json.add(json, "ignore", value);
            return this;
        }

        /** Sets {@code allow_fallbacks}.  */
        public Builder allowFallbacks(Boolean value) {
            Json.put(json, "allow_fallbacks", value);
            return this;
        }

        /** Sets {@code allow_fallbacks}.  */
        public Builder allowFallbacks(boolean value) {
            Json.put(json, "allow_fallbacks", value);
            return this;
        }

        /** Sets {@code data_collection}. Data collection setting. */
        public Builder dataCollection(String value) {
            Json.put(json, "data_collection", value);
            return this;
        }

        /** Sets {@code zdr}.  */
        public Builder zdr(Boolean value) {
            Json.put(json, "zdr", value);
            return this;
        }

        /** Sets {@code zdr}.  */
        public Builder zdr(boolean value) {
            Json.put(json, "zdr", value);
            return this;
        }

        /** Sets {@code options}. Provider specific values, keyed by endpoint slug. */
        public Builder options(Map<String, Object> value) {
            Json.put(json, "options", value);
            return this;
        }

        /** Sets {@code options}. Provider specific values, keyed by endpoint slug. */
        public Builder options(org.json.JSONObject value) {
            Json.put(json, "options", value);
            return this;
        }

        /** Adds one entry to {@code options}. Provider specific values, keyed by endpoint slug. */
        public Builder addOption(String key, Object value) {
            Json.entry(json, "options", key, value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationRequestProvider build() {

            return of(Json.copy(json));
        }
    }
}
