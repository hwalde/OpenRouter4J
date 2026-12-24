package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Structured feedback about a specific generation
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubmitGenerationFeedbackRequest extends JsonValue {

    private SubmitGenerationFeedbackRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SubmitGenerationFeedbackRequest of(Object raw) {
        return raw == null ? null : new SubmitGenerationFeedbackRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "category") && Json.has(raw, "generation_id") && raw != null;
    }

    /**
     * The category of feedback being reported
     *
     * @return JSON field {@code category}, {@code null} (a list or map: empty) when absent
     */
    public String category() {
        return get("category", Json::string);
    }

    /**
     * An optional free-text comment describing the feedback
     *
     * @return JSON field {@code comment}, {@code null} (a list or map: empty) when absent
     */
    public String comment() {
        return get("comment", Json::string);
    }

    /**
     * The generation to submit feedback on
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return get("generation_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code category}. The category of feedback being reported */
        public Builder category(String value) {
            Json.put(json, "category", value);
            return this;
        }

        /** Sets {@code comment}. An optional free-text comment describing the feedback */
        public Builder comment(String value) {
            Json.put(json, "comment", value);
            return this;
        }

        /** Sets {@code generation_id}. The generation to submit feedback on */
        public Builder generationId(String value) {
            Json.put(json, "generation_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SubmitGenerationFeedbackRequest build() {

            Json.require(json, "category");

            Json.require(json, "generation_id");

            return of(Json.copy(json));
        }
    }
}
