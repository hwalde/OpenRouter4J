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
 * Poll a speech generation job: {@code GET /audio/speech/jobs/{jobId}}
 *
 * <p>Returns the status of an asynchronous speech generation job started via `POST /audio/speech/jobs`, and its signed download URL once completed when the caller is authorized to read the job’s generated audio content. Management keys and workspace members without content access receive status only (without `url` or `expires_at`); downloading audio requires an authorized inference key or session.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListAudioSpeechJobsRequest extends OpenRouterRequest<ListAudioSpeechJobsResponse> {

    private final String url;

    private ListAudioSpeechJobsRequest(Builder b) {
        super(b);
        this.url = "/audio/speech/jobs/" + Json.segment(b.jobId) + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public ListAudioSpeechJobsResponse createResponse(String responseBody) {
        return new ListAudioSpeechJobsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String jobId) {
        return new Builder(client, jobId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListAudioSpeechJobsRequest> {

        private final OpenRouterClient client;
        private final String jobId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String jobId) {
            super(client);
            this.client = client;
            this.jobId = jobId;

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

        @Override
        public ListAudioSpeechJobsRequest build() {

            return new ListAudioSpeechJobsRequest(this);
        }

        @Override
        public ListAudioSpeechJobsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListAudioSpeechJobsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListAudioSpeechJobsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
