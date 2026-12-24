package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * URL citation annotation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatUrlCitationAnnotation extends JsonValue {

    private ChatUrlCitationAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUrlCitationAnnotation of(Object raw) {
        return raw == null ? null : new ChatUrlCitationAnnotation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "url_citation") && raw != null;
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
     * @return JSON field {@code url_citation}, {@code null} (a list or map: empty) when absent
     */
    public ChatUrlCitationAnnotationUrlCitation urlCitation() {
        return get("url_citation", ChatUrlCitationAnnotationUrlCitation::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "url_citation");
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code url_citation}.  */
        public Builder urlCitation(ChatUrlCitationAnnotationUrlCitation value) {
            Json.put(json, "url_citation", value);
            return this;
        }

        /** Sets {@code url_citation}.  */
        public Builder urlCitation(UnaryOperator<ChatUrlCitationAnnotationUrlCitation.Builder> spec) {
            Json.put(json, "url_citation", spec.apply(ChatUrlCitationAnnotationUrlCitation.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatUrlCitationAnnotation build() {

            Json.require(json, "type");

            Json.require(json, "url_citation");

            return of(Json.copy(json));
        }
    }
}
