package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A web source the provider used for this request. Applies to the whole request, not to a specific answer.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsUrlCitationAnnotation extends JsonValue {

    private DecisionsUrlCitationAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsUrlCitationAnnotation of(Object raw) {
        return raw == null ? null : new DecisionsUrlCitationAnnotation(Json.wire(raw));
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
    public DecisionsUrlCitationAnnotationUrlCitation urlCitation() {
        return get("url_citation", DecisionsUrlCitationAnnotationUrlCitation::of);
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
        public Builder urlCitation(DecisionsUrlCitationAnnotationUrlCitation value) {
            Json.put(json, "url_citation", value);
            return this;
        }

        /** Sets {@code url_citation}.  */
        public Builder urlCitation(UnaryOperator<DecisionsUrlCitationAnnotationUrlCitation.Builder> spec) {
            Json.put(json, "url_citation", spec.apply(DecisionsUrlCitationAnnotationUrlCitation.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsUrlCitationAnnotation build() {

            Json.require(json, "type");

            Json.require(json, "url_citation");

            return of(Json.copy(json));
        }
    }
}
