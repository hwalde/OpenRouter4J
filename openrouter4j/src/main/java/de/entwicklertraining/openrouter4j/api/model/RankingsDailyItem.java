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
public final class RankingsDailyItem extends JsonValue {

    private RankingsDailyItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RankingsDailyItem of(Object raw) {
        return raw == null ? null : new RankingsDailyItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "date") && Json.has(raw, "model_permaslug") && Json.has(raw, "total_tokens") && raw != null;
    }

    /**
     * UTC calendar date the row is aggregated over (YYYY-MM-DD).
     *
     * @return JSON field {@code date}, {@code null} (a list or map: empty) when absent
     */
    public String date() {
        return get("date", Json::string);
    }

    /**
     * Model variant permaslug (e.g. `openai/gpt-4o-2024-05-13`, `openai/gpt-4o-2024-05-13:free`). Non-default variants include a `:variant` suffix and are ranked as their own entry. The reserved value `other` denotes the aggregated row covering every model outside the daily top 50 for that date — always sorted last within its date.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Sum of `prompt_tokens + completion_tokens` for the day, returned as a decimal string so 64-bit values are not truncated.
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

        /** Sets {@code date}. UTC calendar date the row is aggregated over (YYYY-MM-DD). */
        public Builder date(String value) {
            Json.put(json, "date", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Model variant permaslug (e.g. `openai/gpt-4o-2024-05-13`, `openai/gpt-4o-2024-05-13:free`). Non-default variants include a `:variant` suffix and are ranked as their own entry. The reserved value `other` denotes the aggregated row covering every model outside the daily top 50 for that date — always sorted last within its date. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code total_tokens}. Sum of `prompt_tokens + completion_tokens` for the day, returned as a decimal string so 64-bit values are not truncated. */
        public Builder totalTokens(String value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RankingsDailyItem build() {

            Json.require(json, "date");

            Json.require(json, "model_permaslug");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}
