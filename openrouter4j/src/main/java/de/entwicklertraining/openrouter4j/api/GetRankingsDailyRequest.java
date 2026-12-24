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
 * Daily token totals for top 50 models: {@code GET /datasets/rankings-daily}
 *
 * <p>Returns the top 50 public models per day by total token usage on OpenRouter, plus a
     * single aggregated `other` row per day that sums every model outside that top 50.
     * Token totals are `prompt_tokens + completion_tokens`, matching the public rankings
     * chart on openrouter.ai/rankings.
     *
     * Each row is a distinct `(date, model_permaslug)` pair. The `other` row uses the
     * reserved permaslug `other` and is always returned last within its date, so callers
     * can compute `top-50 traffic / total daily traffic` without a second request.
     *
     * Optional filters slice the dataset. `period` (`day`/`week`/`month`) sets the time
     * grain. `modality` and `context_bucket` narrow the exact dataset by output/input
     * modality (or tool-calling activity) and request context length. `category` and
     * `language_type` instead read a sampled, upsampled dataset whose `total_tokens` are
     * weekly-grain estimates — they cannot be combined with each other or with the exact
     * filters, and reject `period=day` with a 400.
     *
     * Authenticate with any valid OpenRouter API key (same key used for inference).
     * Rate-limited to 30 requests/minute per key and 500 requests/day per account.
     *
     * When republishing or quoting this dataset, OpenRouter must be cited as:
     * "Source: OpenRouter (openrouter.ai/rankings), as of {as_of}."
     *
     * Token counts come from each upstream provider's own tokenizer (Anthropic counts
     * are as reported by Anthropic, OpenAI counts are as reported by OpenAI, etc.), so
     * a token in one row is not directly comparable to a token in another row from a
     * different provider.
     *
     * Licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/): reuse and republish with attribution to OpenRouter.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetRankingsDailyRequest extends OpenRouterRequest<GetRankingsDailyResponse> {

    private final String url;

    private GetRankingsDailyRequest(Builder b) {
        super(b);
        this.url = "/datasets/rankings-daily" + b.query;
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
    public GetRankingsDailyResponse createResponse(String responseBody) {
        return new GetRankingsDailyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetRankingsDailyRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code start_date}. Start of the date window in YYYY-MM-DD (UTC), inclusive. Defaults to 30 days before `end_date`. The dataset begins at 2025-01-01; earlier values are clamped forward to that floor and the resolved value is echoed in `meta.start_date`. */
        public Builder startDate(String value) {
            query.put("start_date", value);
            return this;
        }

        /** Query parameter {@code end_date}. End of the date window in YYYY-MM-DD (UTC), inclusive. Defaults to the most recent completed UTC day. Must be on or after 2025-01-01; earlier values are rejected with a 400. */
        public Builder endDate(String value) {
            query.put("end_date", value);
            return this;
        }

        /** Query parameter {@code period}. Time grain of each row. `day` (default) returns the per-UTC-day series; `week` buckets by ISO week start; `month` buckets by month start. With `category` or `language_type` only `week` (default) and `month` are available — `day` is rejected with a 400 because those datasets are aggregated weekly. For those sampled datasets `period=month` buckets each week by its week-start month, so totals are approximate at month boundaries. */
        public Builder period(String value) {
            query.put("period", value);
            return this;
        }

        /** Query parameter {@code modality}. Restrict to models for a modality surface: `text` / `image_output` match output modality, `image` / `audio` match input modality, and `tool_calling` keeps only rows that recorded at least one tool call. Exact dataset — cannot be combined with `category` or `language_type`. */
        public Builder modality(String value) {
            query.put("modality", value);
            return this;
        }

        /** Query parameter {@code context_bucket}. Restrict to requests whose context length falls in this bucket (`1K`, `10K`, `100K`, `1M`, or `10M`). Exact dataset — cannot be combined with `category` or `language_type`. */
        public Builder contextBucket(String value) {
            query.put("context_bucket", value);
            return this;
        }

        /** Query parameter {@code category}. Restrict to a use-case category (e.g. `programming`, `roleplay`). Sourced from a sampled, upsampled dataset, so `total_tokens` is an estimate and is aggregated weekly (the trailing weekly bucket may include traffic past `end_date`). Cannot be combined with `modality`, `context_bucket`, or `language_type`. */
        public Builder category(String value) {
            query.put("category", value);
            return this;
        }

        /** Query parameter {@code language_type}. Restrict to natural-language or programming-language tagged activity. Sourced from a sampled, upsampled dataset, so `total_tokens` is an estimate and is aggregated weekly (the trailing weekly bucket may include traffic past `end_date`). Cannot be combined with `modality`, `context_bucket`, or `category`. */
        public Builder languageType(String value) {
            query.put("language_type", value);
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

        @Override
        public GetRankingsDailyRequest build() {

            return new GetRankingsDailyRequest(this);
        }

        @Override
        public GetRankingsDailyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetRankingsDailyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetRankingsDailyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
