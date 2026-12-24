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
public final class AnthropicDocumentBlock extends JsonValue {

    private AnthropicDocumentBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlock of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "document") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code citations}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCitationsConfig citations() {
        return get("citations", AnthropicCitationsConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicDocumentBlockSource source() {
        return get("source", AnthropicDocumentBlockSource::of);
    }

    /**
     *
     *
     * @return JSON field {@code title}, {@code null} (a list or map: empty) when absent
     */
    public String title() {
        return get("title", Json::string);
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
            json.put("type", "document");
        }

        /** Sets {@code citations}.  */
        public Builder citations(AnthropicCitationsConfig value) {
            Json.put(json, "citations", value);
            return this;
        }

        /** Sets {@code citations}.  */
        public Builder citations(UnaryOperator<AnthropicCitationsConfig.Builder> spec) {
            Json.put(json, "citations", spec.apply(AnthropicCitationsConfig.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code citations}. */
        public Builder citationsNull() {
            json.put("citations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source}.  */
        public Builder source(AnthropicDocumentBlockSource value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code source}.  */
        public Builder source(AnthropicBase64PdfSource value) {
            Json.put(json, "source", AnthropicDocumentBlockSource.of(value));
            return this;
        }

        /** Sets {@code source}.  */
        public Builder source(AnthropicPlainTextSource value) {
            Json.put(json, "source", AnthropicDocumentBlockSource.of(value));
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code title}. */
        public Builder titleNull() {
            json.put("title", JSONObject.NULL);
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

        public AnthropicDocumentBlock build() {

            Json.require(json, "source");

            Json.require(json, "title");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
