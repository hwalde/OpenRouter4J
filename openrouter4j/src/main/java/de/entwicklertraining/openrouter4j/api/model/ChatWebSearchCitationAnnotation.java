package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Web search citation annotation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatWebSearchCitationAnnotation extends JsonValue {

    private ChatWebSearchCitationAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatWebSearchCitationAnnotation of(Object raw) {
        return raw == null ? null : new ChatWebSearchCitationAnnotation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_citation") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code web_search_citation}, {@code null} (a list or map: empty) when absent
     */
    public ChatWebSearchCitationAnnotationWebSearchCitation webSearchCitation() {
        return get("web_search_citation", ChatWebSearchCitationAnnotationWebSearchCitation::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "web_search_citation");
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code web_search_citation}.  */
        public Builder webSearchCitation(ChatWebSearchCitationAnnotationWebSearchCitation value) {
            Json.put(json, "web_search_citation", value);
            return this;
        }

        /** Sets {@code web_search_citation}.  */
        public Builder webSearchCitation(UnaryOperator<ChatWebSearchCitationAnnotationWebSearchCitation.Builder> spec) {
            Json.put(json, "web_search_citation", spec.apply(ChatWebSearchCitationAnnotationWebSearchCitation.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatWebSearchCitationAnnotation build() {

            Json.require(json, "type");

            Json.require(json, "web_search_citation");

            return of(Json.copy(json));
        }
    }
}
