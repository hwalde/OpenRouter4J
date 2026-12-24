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
public final class AppRankingsItem extends JsonValue {

    private AppRankingsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AppRankingsItem of(Object raw) {
        return raw == null ? null : new AppRankingsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "app_id") && Json.has(raw, "app_name") && Json.has(raw, "rank") && Json.has(raw, "total_requests") && Json.has(raw, "total_tokens") && raw != null;
    }

    /**
     * Stable numeric identifier of the app on OpenRouter.
     *
     * @return JSON field {@code app_id}, {@code null} (a list or map: empty) when absent
     */
    public Long appId() {
        return get("app_id", Json::integer);
    }

    /**
     * Public display name of the app.
     *
     * @return JSON field {@code app_name}, {@code null} (a list or map: empty) when absent
     */
    public String appName() {
        return get("app_name", Json::string);
    }

    /**
     * 1-based position of the app within this response, per the requested `sort`.
     *
     * @return JSON field {@code rank}, {@code null} (a list or map: empty) when absent
     */
    public Long rank() {
        return get("rank", Json::integer);
    }

    /**
     * Number of requests attributed to the app inside the date window.
     *
     * @return JSON field {@code total_requests}, {@code null} (a list or map: empty) when absent
     */
    public Long totalRequests() {
        return get("total_requests", Json::integer);
    }

    /**
     * Sum of `prompt_tokens + completion_tokens` attributed to the app inside the date window, returned as a decimal string so 64-bit values are not truncated.
     *
     * @return JSON field {@code total_tokens}, {@code null} (a list or map: empty) when absent
     */
    public String totalTokens() {
        return get("total_tokens", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code app_id}. Stable numeric identifier of the app on OpenRouter. */
        public Builder appId(Long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sets {@code app_id}. Stable numeric identifier of the app on OpenRouter. */
        public Builder appId(long value) {
            Json.put(json, "app_id", value);
            return this;
        }

        /** Sets {@code app_name}. Public display name of the app. */
        public Builder appName(String value) {
            Json.put(json, "app_name", value);
            return this;
        }

        /** Sets {@code rank}. 1-based position of the app within this response, per the requested `sort`. */
        public Builder rank(Long value) {
            Json.put(json, "rank", value);
            return this;
        }

        /** Sets {@code rank}. 1-based position of the app within this response, per the requested `sort`. */
        public Builder rank(long value) {
            Json.put(json, "rank", value);
            return this;
        }

        /** Sets {@code total_requests}. Number of requests attributed to the app inside the date window. */
        public Builder totalRequests(Long value) {
            Json.put(json, "total_requests", value);
            return this;
        }

        /** Sets {@code total_requests}. Number of requests attributed to the app inside the date window. */
        public Builder totalRequests(long value) {
            Json.put(json, "total_requests", value);
            return this;
        }

        /** Sets {@code total_tokens}. Sum of `prompt_tokens + completion_tokens` attributed to the app inside the date window, returned as a decimal string so 64-bit values are not truncated. */
        public Builder totalTokens(String value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AppRankingsItem build() {

            Json.require(json, "app_id");

            Json.require(json, "app_name");

            Json.require(json, "rank");

            Json.require(json, "total_requests");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}
