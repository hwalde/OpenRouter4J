package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Chat completion response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatResult extends JsonValue {

    private ChatResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatResult of(Object raw) {
        return raw == null ? null : new ChatResult(Json.wire(raw));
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
     * List of completion choices
     *
     * @return JSON field {@code choices}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatChoice> choices() {
        return getList("choices", Json.list(ChatChoice::of));
    }

    /**
     * Unix timestamp of creation
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     * Unique completion identifier
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Model used for completion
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
     * The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in.
     *
     * @return JSON field {@code safeguard_results}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatResultSafeguardResultsItem> safeguardResults() {
        return getList("safeguard_results", Json.list(ChatResultSafeguardResultsItem::of));
    }

    /**
     * The service tier used by the upstream provider for this request
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    /**
     * System fingerprint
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
    public ChatUsage usage() {
        return get("usage", ChatUsage::of);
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

        /** Sets {@code choices}. List of completion choices */
        public Builder choices(List<ChatChoice> value) {
            Json.put(json, "choices", value);
            return this;
        }

        /** Sets {@code choices}. List of completion choices */
        public Builder choices(ChatChoice... values) {
            Json.put(json, "choices", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code choices}. List of completion choices */
        public Builder addChoice(ChatChoice value) {
            Json.add(json, "choices", value);
            return this;
        }

        /** Adds one entry to {@code choices}. List of completion choices */
        public Builder addChoice(UnaryOperator<ChatChoice.Builder> spec) {
            Json.add(json, "choices", spec.apply(ChatChoice.builder()).build());
            return this;
        }

        /** Sets {@code created}. Unix timestamp of creation */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of creation */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code id}. Unique completion identifier */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}. Model used for completion */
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

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(List<ChatResultSafeguardResultsItem> value) {
            Json.put(json, "safeguard_results", value);
            return this;
        }

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(ChatResultSafeguardResultsItem... values) {
            Json.put(json, "safeguard_results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(ChatResultSafeguardResultsItem value) {
            Json.add(json, "safeguard_results", value);
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(AnthropicSafeguardResult value) {
            Json.add(json, "safeguard_results", ChatResultSafeguardResultsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(ArmorSafeguardResult value) {
            Json.add(json, "safeguard_results", ChatResultSafeguardResultsItem.of(value));
            return this;
        }

        /** Sets {@code service_tier}. The service tier used by the upstream provider for this request */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code system_fingerprint}. System fingerprint */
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
        public Builder usage(ChatUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ChatUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ChatUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatResult build() {

            Json.require(json, "choices");

            Json.require(json, "created");

            Json.require(json, "id");

            Json.require(json, "model");

            Json.require(json, "object");

            Json.require(json, "system_fingerprint");

            return of(Json.copy(json));
        }
    }
}
