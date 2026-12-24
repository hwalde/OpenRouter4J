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
public final class AnthropicTextBlock extends JsonValue {

    private AnthropicTextBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextBlock of(Object raw) {
        return raw == null ? null : new AnthropicTextBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code citations}, or {@code null} when absent
     */
    public List<AnthropicTextCitation> citations() {
        return get("citations", Json.list(AnthropicTextCitation::of));
    }

    /**
     *
     *
     * @return JSON field {@code text}, or {@code null} when absent
     */
    public String text() {
        return get("text", Json::string);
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
            json.put("type", "text");
        }

        /** Sets {@code citations}.  */
        public Builder citations(List<AnthropicTextCitation> value) {
            Json.put(json, "citations", value);
            return this;
        }

        /** Sets {@code citations}.  */
        public Builder citations(AnthropicTextCitation... values) {
            Json.put(json, "citations", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code citations}. */
        public Builder citationsNull() {
            json.put("citations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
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

        public AnthropicTextBlock build() {

            Json.require(json, "citations");

            Json.require(json, "text");

            Json.require(json, "type");

            return of(json);
        }
    }
}
