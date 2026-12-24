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
 * Submit feedback for a generation: {@code POST /generation/feedback}
 *
 * <p>Submit structured feedback on a generation the authenticated user made. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubmitGenerationFeedbackRequest extends OpenRouterRequest<SubmitGenerationFeedbackResponse> {

    private final String url;
    private final String body;

    private SubmitGenerationFeedbackRequest(Builder b) {
        super(b);
        this.url = "/generation/feedback" + b.query;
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
    public SubmitGenerationFeedbackResponse createResponse(String responseBody) {
        return new SubmitGenerationFeedbackResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, SubmitGenerationFeedbackRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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
        public SubmitGenerationFeedbackRequest build() {
            if (whole == null) {

                Json.require(json, "category");

                Json.require(json, "generation_id");

            }

            return new SubmitGenerationFeedbackRequest(this);
        }

        @Override
        public SubmitGenerationFeedbackResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public SubmitGenerationFeedbackResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public SubmitGenerationFeedbackResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
