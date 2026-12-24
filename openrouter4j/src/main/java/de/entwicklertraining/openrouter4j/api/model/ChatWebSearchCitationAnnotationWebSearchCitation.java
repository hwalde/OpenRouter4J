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
public final class ChatWebSearchCitationAnnotationWebSearchCitation extends JsonValue {

    private ChatWebSearchCitationAnnotationWebSearchCitation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatWebSearchCitationAnnotationWebSearchCitation of(Object raw) {
        return raw == null ? null : new ChatWebSearchCitationAnnotationWebSearchCitation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "title") && Json.has(raw, "url") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cited_text}, {@code null} (a list or map: empty) when absent
     */
    public String citedText() {
        return get("cited_text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code encrypted_index}, {@code null} (a list or map: empty) when absent
     */
    public String encryptedIndex() {
        return get("encrypted_index", Json::string);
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
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cited_text}.  */
        public Builder citedText(String value) {
            Json.put(json, "cited_text", value);
            return this;
        }

        /** Sets {@code encrypted_index}.  */
        public Builder encryptedIndex(String value) {
            Json.put(json, "encrypted_index", value);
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

        /** Sets {@code url}.  */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatWebSearchCitationAnnotationWebSearchCitation build() {

            Json.require(json, "title");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
