package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A conditional override of the base pricing. An entry applies only when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PricingOverride extends JsonValue {

    private PricingOverride(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PricingOverride of(Object raw) {
        return raw == null ? null : new PricingOverride(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Overridden price in USD per audio input token
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public String audio() {
        return get("audio", Json::string);
    }

    /**
     * Overridden price in USD per token for completion (output) generation
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * Overridden price in USD per cached audio input token
     *
     * @return JSON field {@code input_audio_cache}, {@code null} (a list or map: empty) when absent
     */
    public String inputAudioCache() {
        return get("input_audio_cache", Json::string);
    }

    /**
     * Overridden price in USD per cached input token (read)
     *
     * @return JSON field {@code input_cache_read}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheRead() {
        return get("input_cache_read", Json::string);
    }

    /**
     * Overridden price in USD per cache-write token
     *
     * @return JSON field {@code input_cache_write}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheWrite() {
        return get("input_cache_write", Json::string);
    }

    /**
     * Overridden price in USD per 1-hour cache-write token
     *
     * @return JSON field {@code input_cache_write_1h}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheWrite1h() {
        return get("input_cache_write_1h", Json::string);
    }

    /**
     * Condition: the entry applies when the total prompt tokens of a request are strictly greater than this threshold
     *
     * @return JSON field {@code min_prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Double minPromptTokens() {
        return get("min_prompt_tokens", Json::number);
    }

    /**
     * Condition: the prices in this entry apply only to the units from this position on, counted from 0 within the request. Earlier units keep the base price. For example, `min_unit_index: 200000` with a `prompt` price charges the first 200,000 prompt tokens at the base price and the rest at this price.
     *
     * @return JSON field {@code min_unit_index}, {@code null} (a list or map: empty) when absent
     */
    public Double minUnitIndex() {
        return get("min_unit_index", Json::number);
    }

    /**
     * Overridden price in USD per token for prompt (input) processing
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * Condition: UTC weekdays the entry applies on, evaluated at the request instant. Scopes the utc_start/utc_end window (or, without a window, the whole UTC day) to the listed days. Absent means every day.
     *
     * @return JSON field {@code utc_days}, {@code null} (a list or map: empty) when absent
     */
    public List<String> utcDays() {
        return getList("utc_days", Json.list(Json::string));
    }

    /**
     * Condition: exclusive end of a daily UTC time window as an HHMM clock number (e.g. 400 = 04:00)
     *
     * @return JSON field {@code utc_end}, {@code null} (a list or map: empty) when absent
     */
    public Double utcEnd() {
        return get("utc_end", Json::number);
    }

    /**
     * Condition: inclusive start of a daily UTC time window as an HHMM clock number (e.g. 100 = 01:00, 1030 = 10:30). The entry applies while the current UTC time is inside the half-open window [utc_start, utc_end), which may wrap past midnight (utc_start &gt; utc_end).
     *
     * @return JSON field {@code utc_start}, {@code null} (a list or map: empty) when absent
     */
    public Double utcStart() {
        return get("utc_start", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Overridden price in USD per audio input token */
        public Builder audio(String value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code completion}. Overridden price in USD per token for completion (output) generation */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sets {@code input_audio_cache}. Overridden price in USD per cached audio input token */
        public Builder inputAudioCache(String value) {
            Json.put(json, "input_audio_cache", value);
            return this;
        }

        /** Sets {@code input_cache_read}. Overridden price in USD per cached input token (read) */
        public Builder inputCacheRead(String value) {
            Json.put(json, "input_cache_read", value);
            return this;
        }

        /** Sets {@code input_cache_write}. Overridden price in USD per cache-write token */
        public Builder inputCacheWrite(String value) {
            Json.put(json, "input_cache_write", value);
            return this;
        }

        /** Sets {@code input_cache_write_1h}. Overridden price in USD per 1-hour cache-write token */
        public Builder inputCacheWrite1h(String value) {
            Json.put(json, "input_cache_write_1h", value);
            return this;
        }

        /** Sets {@code min_prompt_tokens}. Condition: the entry applies when the total prompt tokens of a request are strictly greater than this threshold */
        public Builder minPromptTokens(Double value) {
            Json.put(json, "min_prompt_tokens", value);
            return this;
        }

        /** Sets {@code min_prompt_tokens}. Condition: the entry applies when the total prompt tokens of a request are strictly greater than this threshold */
        public Builder minPromptTokens(double value) {
            Json.put(json, "min_prompt_tokens", value);
            return this;
        }

        /** Sets {@code min_unit_index}. Condition: the prices in this entry apply only to the units from this position on, counted from 0 within the request. Earlier units keep the base price. For example, `min_unit_index: 200000` with a `prompt` price charges the first 200,000 prompt tokens at the base price and the rest at this price. */
        public Builder minUnitIndex(Double value) {
            Json.put(json, "min_unit_index", value);
            return this;
        }

        /** Sets {@code min_unit_index}. Condition: the prices in this entry apply only to the units from this position on, counted from 0 within the request. Earlier units keep the base price. For example, `min_unit_index: 200000` with a `prompt` price charges the first 200,000 prompt tokens at the base price and the rest at this price. */
        public Builder minUnitIndex(double value) {
            Json.put(json, "min_unit_index", value);
            return this;
        }

        /** Sets {@code prompt}. Overridden price in USD per token for prompt (input) processing */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code utc_days}. Condition: UTC weekdays the entry applies on, evaluated at the request instant. Scopes the utc_start/utc_end window (or, without a window, the whole UTC day) to the listed days. Absent means every day. */
        public Builder utcDays(List<String> value) {
            Json.put(json, "utc_days", value);
            return this;
        }

        /** Sets {@code utc_days}. Condition: UTC weekdays the entry applies on, evaluated at the request instant. Scopes the utc_start/utc_end window (or, without a window, the whole UTC day) to the listed days. Absent means every day. */
        public Builder utcDays(String... values) {
            Json.put(json, "utc_days", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code utc_days}. Condition: UTC weekdays the entry applies on, evaluated at the request instant. Scopes the utc_start/utc_end window (or, without a window, the whole UTC day) to the listed days. Absent means every day. */
        public Builder addUtcDay(String value) {
            Json.add(json, "utc_days", value);
            return this;
        }

        /** Sets {@code utc_end}. Condition: exclusive end of a daily UTC time window as an HHMM clock number (e.g. 400 = 04:00) */
        public Builder utcEnd(Double value) {
            Json.put(json, "utc_end", value);
            return this;
        }

        /** Sets {@code utc_end}. Condition: exclusive end of a daily UTC time window as an HHMM clock number (e.g. 400 = 04:00) */
        public Builder utcEnd(double value) {
            Json.put(json, "utc_end", value);
            return this;
        }

        /** Sets {@code utc_start}. Condition: inclusive start of a daily UTC time window as an HHMM clock number (e.g. 100 = 01:00, 1030 = 10:30). The entry applies while the current UTC time is inside the half-open window [utc_start, utc_end), which may wrap past midnight (utc_start &gt; utc_end). */
        public Builder utcStart(Double value) {
            Json.put(json, "utc_start", value);
            return this;
        }

        /** Sets {@code utc_start}. Condition: inclusive start of a daily UTC time window as an HHMM clock number (e.g. 100 = 01:00, 1030 = 10:30). The entry applies while the current UTC time is inside the half-open window [utc_start, utc_end), which may wrap past midnight (utc_start &gt; utc_end). */
        public Builder utcStart(double value) {
            Json.put(json, "utc_start", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PricingOverride build() {

            return of(Json.copy(json));
        }
    }
}
