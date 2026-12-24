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
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicDocumentBlockParamSourceContentContent content() {
        return get("content", AnthropicDocumentBlockParamSourceContentContent::of);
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
        public Builder content(List<AnthropicDocumentBlockParamSourceContentContentObjectListItem> value) {
            Json.put(json, "content", AnthropicDocumentBlockParamSourceContentContent.ofListAnthropicDocumentBlockParamSourceContentContentObjectListItem(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicDocumentBlockParamSourceContentContentObjectListItem... values) {
            Json.put(json, "content", AnthropicDocumentBlockParamSourceContentContent.ofListAnthropicDocumentBlockParamSourceContentContentObjectListItem(java.util.Arrays.asList(values)));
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

            return of(Json.copy(json));
        }
    }
}
