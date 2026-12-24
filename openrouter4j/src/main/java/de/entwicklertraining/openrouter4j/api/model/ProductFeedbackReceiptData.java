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
public final class ProductFeedbackReceiptData extends JsonValue {

    private ProductFeedbackReceiptData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProductFeedbackReceiptData of(Object raw) {
        return raw == null ? null : new ProductFeedbackReceiptData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "feedback_item_id") && Json.has(raw, "review_required") && Json.has(raw, "success") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code feedback_item_id}, {@code null} (a list or map: empty) when absent
     */
    public String feedbackItemId() {
        return get("feedback_item_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code review_required}, {@code null} (a list or map: empty) when absent
     */
    public Boolean reviewRequired() {
        return get("review_required", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code success}, {@code null} (a list or map: empty) when absent
     */
    public Boolean success() {
        return get("success", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code feedback_item_id}.  */
        public Builder feedbackItemId(String value) {
            Json.put(json, "feedback_item_id", value);
            return this;
        }

        /** Sets {@code review_required}.  */
        public Builder reviewRequired(Boolean value) {
            Json.put(json, "review_required", value);
            return this;
        }

        /** Sets {@code review_required}.  */
        public Builder reviewRequired(boolean value) {
            Json.put(json, "review_required", value);
            return this;
        }

        /** Sets {@code success}.  */
        public Builder success(Boolean value) {
            Json.put(json, "success", value);
            return this;
        }

        /** Sets {@code success}.  */
        public Builder success(boolean value) {
            Json.put(json, "success", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProductFeedbackReceiptData build() {

            Json.require(json, "feedback_item_id");

            Json.require(json, "review_required");

            Json.require(json, "success");

            return of(Json.copy(json));
        }
    }
}
