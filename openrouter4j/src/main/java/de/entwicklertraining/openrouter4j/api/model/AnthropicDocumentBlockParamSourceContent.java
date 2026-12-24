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
public final class AnthropicDocumentBlockParamSourceContent extends JsonValue {

    private AnthropicDocumentBlockParamSourceContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlockParamSourceContent of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlockParamSourceContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "content") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public AnthropicDocumentBlockParamSourceContentContent content() {
        return get("content", AnthropicDocumentBlockParamSourceContentContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
            json.put("type", "content");
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicDocumentBlockParamSourceContentContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", AnthropicDocumentBlockParamSourceContentContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicDocumentBlockParamSourceContentContentListItem> value) {
            Json.put(json, "content", AnthropicDocumentBlockParamSourceContentContent.ofListAnthropicDocumentBlockParamSourceContentContentListItem(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicDocumentBlockParamSourceContentContentListItem... values) {
            Json.put(json, "content", AnthropicDocumentBlockParamSourceContentContent.ofListAnthropicDocumentBlockParamSourceContentContentListItem(java.util.Arrays.asList(values)));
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

        public AnthropicDocumentBlockParamSourceContent build() {

            Json.require(json, "content");

            Json.require(json, "type");

            return of(json);
        }
    }
}
