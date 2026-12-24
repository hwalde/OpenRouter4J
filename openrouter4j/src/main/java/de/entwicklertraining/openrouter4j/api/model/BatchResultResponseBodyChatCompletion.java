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
public final class BatchResultResponseBodyChatCompletion extends JsonValue {

    private BatchResultResponseBodyChatCompletion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletion of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "chat.completion") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code alignment}, {@code null} (a list or map: empty) when absent
     */
    public Alignment alignment() {
        return get("alignment", Alignment::of);
    }

    /**
     *
     *
     * @return JSON field {@code choices}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItem> choices() {
        return getList("choices", Json.list(BatchResultResponseBodyChatCompletionChoicesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code debug}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionDebug debug() {
        return get("debug", BatchResultResponseBodyChatCompletionDebug::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code openrouter_metadata}, {@code null} (a list or map: empty) when absent
     */
    public OpenRouterMetadata openrouterMetadata() {
        return get("openrouter_metadata", OpenRouterMetadata::of);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     * The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in.
     *
     * @return JSON field {@code safeguard_results}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResultResponseBodyChatCompletionSafeguardResultsItem> safeguardResults() {
        return getList("safeguard_results", Json.list(BatchResultResponseBodyChatCompletionSafeguardResultsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code system_fingerprint}, {@code null} (a list or map: empty) when absent
     */
    public String systemFingerprint() {
        return get("system_fingerprint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionUsage usage() {
        return get("usage", BatchResultResponseBodyChatCompletionUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "chat.completion");
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(Alignment value) {
            Json.put(json, "alignment", value);
            return this;
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(UnaryOperator<Alignment.Builder> spec) {
            Json.put(json, "alignment", spec.apply(Alignment.builder()).build());
            return this;
        }

        /** Sets {@code choices}.  */
        public Builder choices(List<BatchResultResponseBodyChatCompletionChoicesItem> value) {
            Json.put(json, "choices", value);
            return this;
        }

        /** Sets {@code choices}.  */
        public Builder choices(BatchResultResponseBodyChatCompletionChoicesItem... values) {
            Json.put(json, "choices", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code choices}.  */
        public Builder addChoice(BatchResultResponseBodyChatCompletionChoicesItem value) {
            Json.add(json, "choices", value);
            return this;
        }

        /** Adds one entry to {@code choices}.  */
        public Builder addChoice(UnaryOperator<BatchResultResponseBodyChatCompletionChoicesItem.Builder> spec) {
            Json.add(json, "choices", spec.apply(BatchResultResponseBodyChatCompletionChoicesItem.builder()).build());
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code debug}.  */
        public Builder debug(BatchResultResponseBodyChatCompletionDebug value) {
            Json.put(json, "debug", value);
            return this;
        }

        /** Sets {@code debug}.  */
        public Builder debug(UnaryOperator<BatchResultResponseBodyChatCompletionDebug.Builder> spec) {
            Json.put(json, "debug", spec.apply(BatchResultResponseBodyChatCompletionDebug.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(OpenRouterMetadata value) {
            Json.put(json, "openrouter_metadata", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(UnaryOperator<OpenRouterMetadata.Builder> spec) {
            Json.put(json, "openrouter_metadata", spec.apply(OpenRouterMetadata.builder()).build());
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(List<BatchResultResponseBodyChatCompletionSafeguardResultsItem> value) {
            Json.put(json, "safeguard_results", value);
            return this;
        }

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(BatchResultResponseBodyChatCompletionSafeguardResultsItem... values) {
            Json.put(json, "safeguard_results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(BatchResultResponseBodyChatCompletionSafeguardResultsItem value) {
            Json.add(json, "safeguard_results", value);
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(AnthropicSafeguardResult value) {
            Json.add(json, "safeguard_results", BatchResultResponseBodyChatCompletionSafeguardResultsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(ArmorSafeguardResult value) {
            Json.add(json, "safeguard_results", BatchResultResponseBodyChatCompletionSafeguardResultsItem.of(value));
            return this;
        }

        /** Sets {@code service_tier}.  */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code system_fingerprint}.  */
        public Builder systemFingerprint(String value) {
            Json.put(json, "system_fingerprint", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code system_fingerprint}. */
        public Builder systemFingerprintNull() {
            json.put("system_fingerprint", JSONObject.NULL);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(BatchResultResponseBodyChatCompletionUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<BatchResultResponseBodyChatCompletionUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(BatchResultResponseBodyChatCompletionUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletion build() {

            Json.require(json, "choices");

            Json.require(json, "created");

            Json.require(json, "id");

            Json.require(json, "model");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}
