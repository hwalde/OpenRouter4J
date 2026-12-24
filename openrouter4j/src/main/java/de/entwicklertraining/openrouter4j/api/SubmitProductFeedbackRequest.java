package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Submit product feedback: {@code POST /feedback}
 *
 * <p>Send feedback about OpenRouter. No API key is required. You can include a personal API key to associate the report with your account. HIPAA workspaces are not supported. Do not include personal data, patient information, or secrets. If you retry the same report, reuse its `submission_id`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubmitProductFeedbackRequest extends OpenRouterRequest<SubmitProductFeedbackResponse> {

    private final String url;
    private final String body;

    private SubmitProductFeedbackRequest(Builder b) {
        super(b);
        this.url = "/feedback" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public SubmitProductFeedbackResponse createResponse(String responseBody) {
        return new SubmitProductFeedbackResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, SubmitProductFeedbackRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public SubmitProductFeedbackRequest build() {
            if (whole == null) {

                Json.require(json, "details");

                Json.require(json, "impact");

                Json.require(json, "summary");

                Json.require(json, "type");

            }

            return new SubmitProductFeedbackRequest(this);
        }

        @Override
        public SubmitProductFeedbackResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public SubmitProductFeedbackResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public SubmitProductFeedbackResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
