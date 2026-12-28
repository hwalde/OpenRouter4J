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
 * Submit an Extractions request: {@code POST /api/alpha/extractions}
 *
 * <p>Extracts, computes, estimates or forecasts typed fields from a state string and image assets using an extraction-style System One model. Alpha: the shape is not stable.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateApiAlphaExtractionsRequest extends OpenRouterRequest<CreateApiAlphaExtractionsResponse> {

    private final String url;
    private final String body;

    private CreateApiAlphaExtractionsRequest(Builder b) {
        super(b);
        this.url = "/extractions" + b.query;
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
    public CreateApiAlphaExtractionsResponse createResponse(String responseBody) {
        return new CreateApiAlphaExtractionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateApiAlphaExtractionsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder assets(Map<String, ExtractionAsset> value) {
            Json.put(json, "assets", value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder addAsset(String key, ExtractionAsset value) {
            Json.entry(json, "assets", key, value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder addAsset(String key, UnaryOperator<ExtractionAsset.Builder> spec) {
            Json.entry(json, "assets", key, spec.apply(ExtractionAsset.builder()).build());
            return this;
        }

        /** Sets {@code fields}. Map of field name to typed field spec. */
        public Builder fields(Map<String, ExtractionsRequestFieldsValue> value) {
            Json.put(json, "fields", value);
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionsRequestFieldsValue value) {
            Json.entry(json, "fields", key, value);
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionTextField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionNumberField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDateField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionTimeField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDatetimeField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDurationField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionListField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionEstimateField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionForecastField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reference_date}. ISO date that anchors dates written without a year. */
        public Builder referenceDate(String value) {
            Json.put(json, "reference_date", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code state}. The text to read from. May be empty or omitted only when the request carries assets, which are then read without being referenced by key. */
        public Builder state(String value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code user}.  */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional key that stops a retry from being billed twice. For 24 hours, repeating it without a cache hit returns a 409 if the first request is still running, was billed, or may have been billed, and a 422 if the request body is different (a 409 with zero data retention). If the first request clearly failed without being billed, the repeat runs. The key is scoped to the organization, workspace, data region, API key and creator. It has no effect in HIPAA workspaces. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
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
        public CreateApiAlphaExtractionsRequest build() {
            if (whole == null) {

                Json.require(json, "fields");

                Json.require(json, "model");

            }

            return new CreateApiAlphaExtractionsRequest(this);
        }

        @Override
        public CreateApiAlphaExtractionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateApiAlphaExtractionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateApiAlphaExtractionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
