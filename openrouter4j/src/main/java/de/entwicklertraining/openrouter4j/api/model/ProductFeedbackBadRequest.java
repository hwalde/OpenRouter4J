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
public final class ProductFeedbackBadRequest extends JsonValue {

    private ProductFeedbackBadRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProductFeedbackBadRequest of(Object raw) {
        return raw == null ? null : new ProductFeedbackBadRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && raw != null;
    }

    /**
     * For field validation errors, this is validation_failed.
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code detail}, {@code null} (a list or map: empty) when absent
     */
    public String detail() {
        return get("detail", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code doc_url}, {@code null} (a list or map: empty) when absent
     */
    public String docUrl() {
        return get("doc_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public BadRequestResponseErrorData error() {
        return get("error", BadRequestResponseErrorData::of);
    }

    /**
     *
     *
     * @return JSON field {@code errors}, {@code null} (a list or map: empty) when absent
     */
    public List<ProductFeedbackBadRequestErrorsItem> errors() {
        return getList("errors", Json.list(ProductFeedbackBadRequestErrorsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code example}, {@code null} (a list or map: empty) when absent
     */
    public ProductFeedbackRequest example() {
        return get("example", ProductFeedbackRequest::of);
    }

    /**
     *
     *
     * @return JSON field {@code retryable}, {@code null} (a list or map: empty) when absent
     */
    public Boolean retryable() {
        return get("retryable", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public Long status() {
        return get("status", Json::integer);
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
        }

        /** Sets {@code code}. For field validation errors, this is validation_failed. */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code detail}.  */
        public Builder detail(String value) {
            Json.put(json, "detail", value);
            return this;
        }

        /** Sets {@code doc_url}.  */
        public Builder docUrl(String value) {
            Json.put(json, "doc_url", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(BadRequestResponseErrorData value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<BadRequestResponseErrorData.Builder> spec) {
            Json.put(json, "error", spec.apply(BadRequestResponseErrorData.builder()).build());
            return this;
        }

        /** Sets {@code errors}.  */
        public Builder errors(List<ProductFeedbackBadRequestErrorsItem> value) {
            Json.put(json, "errors", value);
            return this;
        }

        /** Sets {@code errors}.  */
        public Builder errors(ProductFeedbackBadRequestErrorsItem... values) {
            Json.put(json, "errors", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code errors}.  */
        public Builder addError(ProductFeedbackBadRequestErrorsItem value) {
            Json.add(json, "errors", value);
            return this;
        }

        /** Adds one entry to {@code errors}.  */
        public Builder addError(UnaryOperator<ProductFeedbackBadRequestErrorsItem.Builder> spec) {
            Json.add(json, "errors", spec.apply(ProductFeedbackBadRequestErrorsItem.builder()).build());
            return this;
        }

        /** Sets {@code example}.  */
        public Builder example(ProductFeedbackRequest value) {
            Json.put(json, "example", value);
            return this;
        }

        /** Sets {@code example}.  */
        public Builder example(UnaryOperator<ProductFeedbackRequest.Builder> spec) {
            Json.put(json, "example", spec.apply(ProductFeedbackRequest.builder()).build());
            return this;
        }

        /** Sets {@code retryable}.  */
        public Builder retryable(Boolean value) {
            Json.put(json, "retryable", value);
            return this;
        }

        /** Sets {@code retryable}.  */
        public Builder retryable(boolean value) {
            Json.put(json, "retryable", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(Long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code title}.  */
        public Builder title(String value) {
            Json.put(json, "title", value);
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

        public ProductFeedbackBadRequest build() {

            Json.require(json, "error");

            return of(Json.copy(json));
        }
    }
}
