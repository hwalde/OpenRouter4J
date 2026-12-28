package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Pricing information for the model. A prompt and completion of "-1" mean the model has no fixed price of its own: routers such as openrouter/auto bill each request at the prices of the models they call.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PublicPricing extends JsonValue {

    private PublicPricing(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PublicPricing of(Object raw) {
        return raw == null ? null : new PublicPricing(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion") && Json.has(raw, "prompt") && raw != null;
    }

    /**
     * Price in USD per audio input token
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public String audio() {
        return get("audio", Json::string);
    }

    /**
     * Price in USD per audio output token
     *
     * @return JSON field {@code audio_output}, {@code null} (a list or map: empty) when absent
     */
    public String audioOutput() {
        return get("audio_output", Json::string);
    }

    /**
     * Price in USD per token for completion (output) generation
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * Fractional discount applied to this endpoint's pricing; the price is multiplied by (1 - discount) (0 = no discount, 1 = free)
     *
     * @return JSON field {@code discount}, {@code null} (a list or map: empty) when absent
     */
    public Double discount() {
        return get("discount", Json::number);
    }

    /**
     * Price in USD per input image
     *
     * @return JSON field {@code image}, {@code null} (a list or map: empty) when absent
     */
    public String image() {
        return get("image", Json::string);
    }

    /**
     * Price in USD per output image
     *
     * @return JSON field {@code image_output}, {@code null} (a list or map: empty) when absent
     */
    public String imageOutput() {
        return get("image_output", Json::string);
    }

    /**
     * Price in USD per image token
     *
     * @return JSON field {@code image_token}, {@code null} (a list or map: empty) when absent
     */
    public String imageToken() {
        return get("image_token", Json::string);
    }

    /**
     * Price in USD per cached audio input token
     *
     * @return JSON field {@code input_audio_cache}, {@code null} (a list or map: empty) when absent
     */
    public String inputAudioCache() {
        return get("input_audio_cache", Json::string);
    }

    /**
     * Price in USD per cached input token (read)
     *
     * @return JSON field {@code input_cache_read}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheRead() {
        return get("input_cache_read", Json::string);
    }

    /**
     * Price per cache-write token, in USD per token. For providers with multiple cache TTLs (e.g. Anthropic), this is the default (5-minute) cache-write rate.
     *
     * @return JSON field {@code input_cache_write}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheWrite() {
        return get("input_cache_write", Json::string);
    }

    /**
     * Price per 1-hour cache-write token, in USD per token. Only present for providers that price an extended (1-hour) cache TTL separately, such as Anthropic.
     *
     * @return JSON field {@code input_cache_write_1h}, {@code null} (a list or map: empty) when absent
     */
    public String inputCacheWrite1h() {
        return get("input_cache_write_1h", Json::string);
    }

    /**
     * Price in USD per internal reasoning token
     *
     * @return JSON field {@code internal_reasoning}, {@code null} (a list or map: empty) when absent
     */
    public String internalReasoning() {
        return get("internal_reasoning", Json::string);
    }

    /**
     * Conditional overrides of the base pricing (e.g. long-context or time-based pricing). An entry applies when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price. The top-level pricing keys always reflect the price that applies under default conditions.
     *
     * @return JSON field {@code overrides}, {@code null} (a list or map: empty) when absent
     */
    public List<PricingOverride> overrides() {
        return getList("overrides", Json.list(PricingOverride::of));
    }

    /**
     * Price in USD per token for prompt (input) processing
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * Price in USD per request. For rerank endpoints priced by search unit, this is the price in USD per search unit. How search units are counted depends on the provider. For Amazon Bedrock rerank, OpenRouter counts 500-token chunks (512-token chunks for Amazon Rerank) based on the estimated token count of each query-document pair, with up to 100 chunks per search unit.
     *
     * @return JSON field {@code request}, {@code null} (a list or map: empty) when absent
     */
    public String request() {
        return get("request", Json::string);
    }

    /**
     * Price in USD per web search
     *
     * @return JSON field {@code web_search}, {@code null} (a list or map: empty) when absent
     */
    public String webSearch() {
        return get("web_search", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Price in USD per audio input token */
        public Builder audio(String value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio_output}. Price in USD per audio output token */
        public Builder audioOutput(String value) {
            Json.put(json, "audio_output", value);
            return this;
        }

        /** Sets {@code completion}. Price in USD per token for completion (output) generation */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sets {@code discount}. Fractional discount applied to this endpoint's pricing; the price is multiplied by (1 - discount) (0 = no discount, 1 = free) */
        public Builder discount(Double value) {
            Json.put(json, "discount", value);
            return this;
        }

        /** Sets {@code discount}. Fractional discount applied to this endpoint's pricing; the price is multiplied by (1 - discount) (0 = no discount, 1 = free) */
        public Builder discount(double value) {
            Json.put(json, "discount", value);
            return this;
        }

        /** Sets {@code image}. Price in USD per input image */
        public Builder image(String value) {
            Json.put(json, "image", value);
            return this;
        }

        /** Sets {@code image_output}. Price in USD per output image */
        public Builder imageOutput(String value) {
            Json.put(json, "image_output", value);
            return this;
        }

        /** Sets {@code image_token}. Price in USD per image token */
        public Builder imageToken(String value) {
            Json.put(json, "image_token", value);
            return this;
        }

        /** Sets {@code input_audio_cache}. Price in USD per cached audio input token */
        public Builder inputAudioCache(String value) {
            Json.put(json, "input_audio_cache", value);
            return this;
        }

        /** Sets {@code input_cache_read}. Price in USD per cached input token (read) */
        public Builder inputCacheRead(String value) {
            Json.put(json, "input_cache_read", value);
            return this;
        }

        /** Sets {@code input_cache_write}. Price per cache-write token, in USD per token. For providers with multiple cache TTLs (e.g. Anthropic), this is the default (5-minute) cache-write rate. */
        public Builder inputCacheWrite(String value) {
            Json.put(json, "input_cache_write", value);
            return this;
        }

        /** Sets {@code input_cache_write_1h}. Price per 1-hour cache-write token, in USD per token. Only present for providers that price an extended (1-hour) cache TTL separately, such as Anthropic. */
        public Builder inputCacheWrite1h(String value) {
            Json.put(json, "input_cache_write_1h", value);
            return this;
        }

        /** Sets {@code internal_reasoning}. Price in USD per internal reasoning token */
        public Builder internalReasoning(String value) {
            Json.put(json, "internal_reasoning", value);
            return this;
        }

        /** Sets {@code overrides}. Conditional overrides of the base pricing (e.g. long-context or time-based pricing). An entry applies when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price. The top-level pricing keys always reflect the price that applies under default conditions. */
        public Builder overrides(List<PricingOverride> value) {
            Json.put(json, "overrides", value);
            return this;
        }

        /** Sets {@code overrides}. Conditional overrides of the base pricing (e.g. long-context or time-based pricing). An entry applies when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price. The top-level pricing keys always reflect the price that applies under default conditions. */
        public Builder overrides(PricingOverride... values) {
            Json.put(json, "overrides", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code overrides}. Conditional overrides of the base pricing (e.g. long-context or time-based pricing). An entry applies when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price. The top-level pricing keys always reflect the price that applies under default conditions. */
        public Builder addOverride(PricingOverride value) {
            Json.add(json, "overrides", value);
            return this;
        }

        /** Adds one entry to {@code overrides}. Conditional overrides of the base pricing (e.g. long-context or time-based pricing). An entry applies when all of its condition fields (e.g. min_prompt_tokens, or the utc_start/utc_end time window) match the request; applicable entries without min_prompt_tokens apply in order, then only the applicable entry with the highest min_prompt_tokens; an entry with min_unit_index reprices only the units from that position on, beside the base price; price keys absent from an entry inherit the base price. The top-level pricing keys always reflect the price that applies under default conditions. */
        public Builder addOverride(UnaryOperator<PricingOverride.Builder> spec) {
            Json.add(json, "overrides", spec.apply(PricingOverride.builder()).build());
            return this;
        }

        /** Sets {@code prompt}. Price in USD per token for prompt (input) processing */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code request}. Price in USD per request. For rerank endpoints priced by search unit, this is the price in USD per search unit. How search units are counted depends on the provider. For Amazon Bedrock rerank, OpenRouter counts 500-token chunks (512-token chunks for Amazon Rerank) based on the estimated token count of each query-document pair, with up to 100 chunks per search unit. */
        public Builder request(String value) {
            Json.put(json, "request", value);
            return this;
        }

        /** Sets {@code web_search}. Price in USD per web search */
        public Builder webSearch(String value) {
            Json.put(json, "web_search", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PublicPricing build() {

            Json.require(json, "completion");

            Json.require(json, "prompt");

            return of(Json.copy(json));
        }
    }
}
