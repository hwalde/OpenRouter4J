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
public final class MessagesMessageParamContentObjectListItemCompaction extends JsonValue {

    private MessagesMessageParamContentObjectListItemCompaction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemCompaction of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemCompaction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "compaction") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code encrypted_content}, {@code null} (a list or map: empty) when absent
     */
    public String encryptedContent() {
        return get("encrypted_content", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code signature}, {@code null} (a list or map: empty) when absent
     */
    public String signature() {
        return get("signature", Json::string);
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
            json.put("type", "compaction");
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(AnthropicCacheControlDirective value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(AnthropicCacheControlDirective.builder()).build());
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code encrypted_content}.  */
        public Builder encryptedContent(String value) {
            Json.put(json, "encrypted_content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code encrypted_content}. */
        public Builder encryptedContentNull() {
            json.put("encrypted_content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code signature}.  */
        public Builder signature(String value) {
            Json.put(json, "signature", value);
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

        public MessagesMessageParamContentObjectListItemCompaction build() {

            Json.require(json, "content");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
