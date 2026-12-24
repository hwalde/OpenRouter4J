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
public final class ChatFunctionToolFunction extends JsonValue {

    private ChatFunctionToolFunction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFunctionToolFunction of(Object raw) {
        return raw == null ? null : new ChatFunctionToolFunction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public ChatContentCacheControl cacheControl() {
        return get("cache_control", ChatContentCacheControl::of);
    }

    /**
     *
     *
     * @return JSON field {@code defer_loading}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deferLoading() {
        return get("defer_loading", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code function}, {@code null} (a list or map: empty) when absent
     */
    public ChatFunctionToolFunctionFunction function() {
        return get("function", ChatFunctionToolFunctionFunction::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "function");
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(ChatContentCacheControl value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<ChatContentCacheControl.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(ChatContentCacheControl.builder()).build());
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(Boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code function}.  */
        public Builder function(ChatFunctionToolFunctionFunction value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code function}.  */
        public Builder function(UnaryOperator<ChatFunctionToolFunctionFunction.Builder> spec) {
            Json.put(json, "function", spec.apply(ChatFunctionToolFunctionFunction.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatFunctionToolFunction build() {

            Json.require(json, "function");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
