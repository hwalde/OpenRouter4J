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
public final class ActivityItem extends JsonValue {

    private ActivityItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ActivityItem of(Object raw) {
        return raw == null ? null : new ActivityItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "byok_usage_inference") && Json.has(raw, "cached_tokens") && Json.has(raw, "completion_tokens") && Json.has(raw, "date") && Json.has(raw, "endpoint_id") && Json.has(raw, "model") && Json.has(raw, "model_permaslug") && Json.has(raw, "prompt_tokens") && Json.has(raw, "provider_name") && Json.has(raw, "reasoning_tokens") && Json.has(raw, "requests") && Json.has(raw, "usage") && raw != null;
    }

    /**
     * BYOK inference cost in USD (external credits spent)
     *
     * @return JSON field {@code byok_usage_inference}, {@code null} (a list or map: empty) when absent
     */
    public Double byokUsageInference() {
        return get("byok_usage_inference", Json::number);
    }

    /**
     * Total prompt tokens read from the provider prompt cache (cache hits). Generally a subset of `prompt_tokens`; for replayed response-cache hits the provider may report the two counters over disjoint token sets, so `cached_tokens` can exceed `prompt_tokens`.
     *
     * @return JSON field {@code cached_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cachedTokens() {
        return get("cached_tokens", Json::integer);
    }

    /**
     * Total completion tokens generated
     *
     * @return JSON field {@code completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long completionTokens() {
        return get("completion_tokens", Json::integer);
    }

    /**
     * Date of the activity (YYYY-MM-DD format)
     *
     * @return JSON field {@code date}, {@code null} (a list or map: empty) when absent
     */
    public String date() {
        return get("date", Json::string);
    }

    /**
     * Unique identifier for the endpoint
     *
     * @return JSON field {@code endpoint_id}, {@code null} (a list or map: empty) when absent
     */
    public String endpointId() {
        return get("endpoint_id", Json::string);
    }

    /**
     * Model slug (e.g., "openai/gpt-4.1")
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Model permaslug (e.g., "openai/gpt-4.1-2025-04-14")
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Total prompt tokens used
     *
     * @return JSON field {@code prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long promptTokens() {
        return get("prompt_tokens", Json::integer);
    }

    /**
     * Name of the provider serving this endpoint
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Total reasoning tokens used
     *
     * @return JSON field {@code reasoning_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long reasoningTokens() {
        return get("reasoning_tokens", Json::integer);
    }

    /**
     * Number of requests made
     *
     * @return JSON field {@code requests}, {@code null} (a list or map: empty) when absent
     */
    public Long requests() {
        return get("requests", Json::integer);
    }

    /**
     * Total cost in USD (OpenRouter credits spent)
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public Double usage() {
        return get("usage", Json::number);
    }

    /**
     * ID of the workspace this activity is attributed to. Only present when `group_by=workspace` is passed; the response is then split per workspace. Activity recorded before workspace resolution existed is attributed to the account default workspace.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code byok_usage_inference}. BYOK inference cost in USD (external credits spent) */
        public Builder byokUsageInference(Double value) {
            Json.put(json, "byok_usage_inference", value);
            return this;
        }

        /** Sets {@code byok_usage_inference}. BYOK inference cost in USD (external credits spent) */
        public Builder byokUsageInference(double value) {
            Json.put(json, "byok_usage_inference", value);
            return this;
        }

        /** Sets {@code cached_tokens}. Total prompt tokens read from the provider prompt cache (cache hits). Generally a subset of `prompt_tokens`; for replayed response-cache hits the provider may report the two counters over disjoint token sets, so `cached_tokens` can exceed `prompt_tokens`. */
        public Builder cachedTokens(Long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code cached_tokens}. Total prompt tokens read from the provider prompt cache (cache hits). Generally a subset of `prompt_tokens`; for replayed response-cache hits the provider may report the two counters over disjoint token sets, so `cached_tokens` can exceed `prompt_tokens`. */
        public Builder cachedTokens(long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}. Total completion tokens generated */
        public Builder completionTokens(Long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}. Total completion tokens generated */
        public Builder completionTokens(long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code date}. Date of the activity (YYYY-MM-DD format) */
        public Builder date(String value) {
            Json.put(json, "date", value);
            return this;
        }

        /** Sets {@code endpoint_id}. Unique identifier for the endpoint */
        public Builder endpointId(String value) {
            Json.put(json, "endpoint_id", value);
            return this;
        }

        /** Sets {@code model}. Model slug (e.g., "openai/gpt-4.1") */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Model permaslug (e.g., "openai/gpt-4.1-2025-04-14") */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Total prompt tokens used */
        public Builder promptTokens(Long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Total prompt tokens used */
        public Builder promptTokens(long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code provider_name}. Name of the provider serving this endpoint */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code reasoning_tokens}. Total reasoning tokens used */
        public Builder reasoningTokens(Long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sets {@code reasoning_tokens}. Total reasoning tokens used */
        public Builder reasoningTokens(long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sets {@code requests}. Number of requests made */
        public Builder requests(Long value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets {@code requests}. Number of requests made */
        public Builder requests(long value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets {@code usage}. Total cost in USD (OpenRouter credits spent) */
        public Builder usage(Double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}. Total cost in USD (OpenRouter credits spent) */
        public Builder usage(double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code workspace_id}. ID of the workspace this activity is attributed to. Only present when `group_by=workspace` is passed; the response is then split per workspace. Activity recorded before workspace resolution existed is attributed to the account default workspace. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ActivityItem build() {

            Json.require(json, "byok_usage_inference");

            Json.require(json, "cached_tokens");

            Json.require(json, "completion_tokens");

            Json.require(json, "date");

            Json.require(json, "endpoint_id");

            Json.require(json, "model");

            Json.require(json, "model_permaslug");

            Json.require(json, "prompt_tokens");

            Json.require(json, "provider_name");

            Json.require(json, "reasoning_tokens");

            Json.require(json, "requests");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}
