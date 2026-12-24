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
public final class ProductFeedbackRequest extends JsonValue {

    private ProductFeedbackRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProductFeedbackRequest of(Object raw) {
        return raw == null ? null : new ProductFeedbackRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "bug", "friction", "feature", "docs", "praise", "other") && raw != null;
    }

    /**
     * What happened instead. Up to 500 characters after trimming.
     *
     * @return JSON field {@code actual}, {@code null} (a list or map: empty) when absent
     */
    public String actual() {
        return get("actual", Json::string);
    }

    /**
     * Explain what happened without including secrets or personal data. Placeholders such as "test" or "n/a" are rejected. Up to 2180 characters after trimming.
     *
     * @return JSON field {@code details}, {@code null} (a list or map: empty) when absent
     */
    public String details() {
        return get("details", Json::string);
    }

    /**
     * What you expected to happen. Up to 500 characters after trimming.
     *
     * @return JSON field {@code expected}, {@code null} (a list or map: empty) when absent
     */
    public String expected() {
        return get("expected", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code impact}, {@code null} (a list or map: empty) when absent
     */
    public String impact() {
        return get("impact", Json::string);
    }

    /**
     * A custom category of one to three whitespace-separated words after trimming. Up to 40 characters after trimming.
     *
     * @return JSON field {@code other_type}, {@code null} (a list or map: empty) when absent
     */
    public String otherType() {
        return get("other_type", Json::string);
    }

    /**
     * The surface the feedback came from; defaults to api.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * Idempotency UUID
     *
     * @return JSON field {@code submission_id}, {@code null} (a list or map: empty) when absent
     */
    public String submissionId() {
        return get("submission_id", Json::string);
    }

    /**
     * Summarize your feedback. Placeholders such as "test" or "n/a" are rejected. Up to 300 characters after trimming.
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public String summary() {
        return get("summary", Json::string);
    }

    /**
     * What you were trying to do. Up to 300 characters after trimming.
     *
     * @return JSON field {@code task}, {@code null} (a list or map: empty) when absent
     */
    public String task() {
        return get("task", Json::string);
    }

    /**
     * A tool name or API path, up to 120 characters after trimming.
     *
     * @return JSON field {@code tool}, {@code null} (a list or map: empty) when absent
     */
    public String tool() {
        return get("tool", Json::string);
    }

    /**
     * Use ori for Ori feedback. Other or omitted topics go to general product review.
     *
     * @return JSON field {@code topic}, {@code null} (a list or map: empty) when absent
     */
    public String topic() {
        return get("topic", Json::string);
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
     * Legacy explicit consent flag
     *
     * @return JSON field {@code user_consented}, {@code null} (a list or map: empty) when absent
     */
    public Boolean userConsented() {
        return get("user_consented", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code actual}. What happened instead. Up to 500 characters after trimming. */
        public Builder actual(String value) {
            Json.put(json, "actual", value);
            return this;
        }

        /** Sets {@code details}. Explain what happened without including secrets or personal data. Placeholders such as "test" or "n/a" are rejected. Up to 2180 characters after trimming. */
        public Builder details(String value) {
            Json.put(json, "details", value);
            return this;
        }

        /** Sets {@code expected}. What you expected to happen. Up to 500 characters after trimming. */
        public Builder expected(String value) {
            Json.put(json, "expected", value);
            return this;
        }

        /** Sets {@code impact}.  */
        public Builder impact(String value) {
            Json.put(json, "impact", value);
            return this;
        }

        /** Sets {@code other_type}. A custom category of one to three whitespace-separated words after trimming. Up to 40 characters after trimming. */
        public Builder otherType(String value) {
            Json.put(json, "other_type", value);
            return this;
        }

        /** Sets {@code source}. The surface the feedback came from; defaults to api. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code submission_id}. Idempotency UUID */
        public Builder submissionId(String value) {
            Json.put(json, "submission_id", value);
            return this;
        }

        /** Sets {@code summary}. Summarize your feedback. Placeholders such as "test" or "n/a" are rejected. Up to 300 characters after trimming. */
        public Builder summary(String value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code task}. What you were trying to do. Up to 300 characters after trimming. */
        public Builder task(String value) {
            Json.put(json, "task", value);
            return this;
        }

        /** Sets {@code tool}. A tool name or API path, up to 120 characters after trimming. */
        public Builder tool(String value) {
            Json.put(json, "tool", value);
            return this;
        }

        /** Sets {@code topic}. Use ori for Ori feedback. Other or omitted topics go to general product review. */
        public Builder topic(String value) {
            Json.put(json, "topic", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code user_consented}. Legacy explicit consent flag */
        public Builder userConsented(Boolean value) {
            Json.put(json, "user_consented", value);
            return this;
        }

        /** Sets {@code user_consented}. Legacy explicit consent flag */
        public Builder userConsented(boolean value) {
            Json.put(json, "user_consented", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProductFeedbackRequest build() {

            Json.require(json, "details");

            Json.require(json, "impact");

            Json.require(json, "summary");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
