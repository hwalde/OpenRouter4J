package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An embeddings model available on OpenRouter
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class EmbeddingsModel extends JsonValue {

    private EmbeddingsModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EmbeddingsModel of(Object raw) {
        return raw == null ? null : new EmbeddingsModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code alias_target}, or {@code null} when absent
     */
    public ModelAliasTarget aliasTarget() {
        return get("alias_target", ModelAliasTarget::of);
    }

    /**
     *
     *
     * @return JSON field {@code architecture}, or {@code null} when absent
     */
    public ModelArchitecture architecture() {
        return get("architecture", ModelArchitecture::of);
    }

    /**
     *
     *
     * @return JSON field {@code benchmarks}, or {@code null} when absent
     */
    public ModelBenchmarks benchmarks() {
        return get("benchmarks", ModelBenchmarks::of);
    }

    /**
     * Canonical slug for the model
     *
     * @return JSON field {@code canonical_slug}, or {@code null} when absent
     */
    public String canonicalSlug() {
        return get("canonical_slug", Json::string);
    }

    /**
     * Maximum context length in tokens
     *
     * @return JSON field {@code context_length}, or {@code null} when absent
     */
    public Long contextLength() {
        return get("context_length", Json::integer);
    }

    /**
     * Unix timestamp of when the model was created
     *
     * @return JSON field {@code created}, or {@code null} when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code default_parameters}, or {@code null} when absent
     */
    public DefaultParameters defaultParameters() {
        return get("default_parameters", DefaultParameters::of);
    }

    /**
     * Description of the model
     *
     * @return JSON field {@code description}, or {@code null} when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Request API paths that serve this model, derived from the same modality and adapter rules the routers use. A model served only through an alpha surface lists only that path.
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public List<String> endpoints() {
        return get("endpoints", Json.list(Json::string));
    }

    /**
     * The date after which the model may be removed. ISO 8601 date string (YYYY-MM-DD) or null if no expiration.
     *
     * @return JSON field {@code expiration_date}, or {@code null} when absent
     */
    public String expirationDate() {
        return get("expiration_date", Json::string);
    }

    /**
     * Hugging Face model identifier, if applicable
     *
     * @return JSON field {@code hugging_face_id}, or {@code null} when absent
     */
    public String huggingFaceId() {
        return get("hugging_face_id", Json::string);
    }

    /**
     * Unique identifier for the model
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Whether the model has publicly released weights. A preset reports true only when every listed model is known to be open-weight; routing presets report false.
     *
     * @return JSON field {@code is_open_weight}, or {@code null} when absent
     */
    public Boolean isOpenWeight() {
        return get("is_open_weight", Json::bool);
    }

    /**
     * The date up to which the model was trained on data. ISO 8601 date string (YYYY-MM-DD) or null if unknown.
     *
     * @return JSON field {@code knowledge_cutoff}, or {@code null} when absent
     */
    public String knowledgeCutoff() {
        return get("knowledge_cutoff", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code links}, or {@code null} when absent
     */
    public ModelLinks links() {
        return get("links", ModelLinks::of);
    }

    /**
     * Display name of the model
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code per_request_limits}, or {@code null} when absent
     */
    public PerRequestLimits perRequestLimits() {
        return get("per_request_limits", PerRequestLimits::of);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, or {@code null} when absent
     */
    public PublicPricing pricing() {
        return get("pricing", PublicPricing::of);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, or {@code null} when absent
     */
    public ModelReasoning reasoning() {
        return get("reasoning", ModelReasoning::of);
    }

    /**
     * List of supported parameters for this model
     *
     * @return JSON field {@code supported_parameters}, or {@code null} when absent
     */
    public List<Parameter> supportedParameters() {
        return get("supported_parameters", Json.list(Parameter::of));
    }

    /**
     * List of supported voice identifiers for TTS models. Null for non-TTS models.
     *
     * @return JSON field {@code supported_voices}, or {@code null} when absent
     */
    public List<String> supportedVoices() {
        return get("supported_voices", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code top_provider}, or {@code null} when absent
     */
    public TopProviderInfo topProvider() {
        return get("top_provider", TopProviderInfo::of);
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document. The text input carries the context length.
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return get("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing`.
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return get("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code alias_target}.  */
        public Builder aliasTarget(ModelAliasTarget value) {
            Json.put(json, "alias_target", value);
            return this;
        }

        /** Sets {@code alias_target}.  */
        public Builder aliasTarget(UnaryOperator<ModelAliasTarget.Builder> spec) {
            Json.put(json, "alias_target", spec.apply(ModelAliasTarget.builder()).build());
            return this;
        }

        /** Sets {@code architecture}.  */
        public Builder architecture(ModelArchitecture value) {
            Json.put(json, "architecture", value);
            return this;
        }

        /** Sets {@code architecture}.  */
        public Builder architecture(UnaryOperator<ModelArchitecture.Builder> spec) {
            Json.put(json, "architecture", spec.apply(ModelArchitecture.builder()).build());
            return this;
        }

        /** Sets {@code benchmarks}.  */
        public Builder benchmarks(ModelBenchmarks value) {
            Json.put(json, "benchmarks", value);
            return this;
        }

        /** Sets {@code benchmarks}.  */
        public Builder benchmarks(UnaryOperator<ModelBenchmarks.Builder> spec) {
            Json.put(json, "benchmarks", spec.apply(ModelBenchmarks.builder()).build());
            return this;
        }

        /** Sets {@code canonical_slug}. Canonical slug for the model */
        public Builder canonicalSlug(String value) {
            Json.put(json, "canonical_slug", value);
            return this;
        }

        /** Sets {@code context_length}. Maximum context length in tokens */
        public Builder contextLength(Long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sets {@code context_length}. Maximum context length in tokens */
        public Builder contextLength(long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_length}. */
        public Builder contextLengthNull() {
            json.put("context_length", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code default_parameters}.  */
        public Builder defaultParameters(DefaultParameters value) {
            Json.put(json, "default_parameters", value);
            return this;
        }

        /** Sets {@code default_parameters}.  */
        public Builder defaultParameters(UnaryOperator<DefaultParameters.Builder> spec) {
            Json.put(json, "default_parameters", spec.apply(DefaultParameters.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_parameters}. */
        public Builder defaultParametersNull() {
            json.put("default_parameters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code description}. Description of the model */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code endpoints}. Request API paths that serve this model, derived from the same modality and adapter rules the routers use. A model served only through an alpha surface lists only that path. */
        public Builder endpoints(List<String> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}. Request API paths that serve this model, derived from the same modality and adapter rules the routers use. A model served only through an alpha surface lists only that path. */
        public Builder endpoints(String... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code expiration_date}. The date after which the model may be removed. ISO 8601 date string (YYYY-MM-DD) or null if no expiration. */
        public Builder expirationDate(String value) {
            Json.put(json, "expiration_date", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code expiration_date}. */
        public Builder expirationDateNull() {
            json.put("expiration_date", JSONObject.NULL);
            return this;
        }

        /** Sets {@code hugging_face_id}. Hugging Face model identifier, if applicable */
        public Builder huggingFaceId(String value) {
            Json.put(json, "hugging_face_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code hugging_face_id}. */
        public Builder huggingFaceIdNull() {
            json.put("hugging_face_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the model */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_open_weight}. Whether the model has publicly released weights. A preset reports true only when every listed model is known to be open-weight; routing presets report false. */
        public Builder isOpenWeight(Boolean value) {
            Json.put(json, "is_open_weight", value);
            return this;
        }

        /** Sets {@code is_open_weight}. Whether the model has publicly released weights. A preset reports true only when every listed model is known to be open-weight; routing presets report false. */
        public Builder isOpenWeight(boolean value) {
            Json.put(json, "is_open_weight", value);
            return this;
        }

        /** Sets {@code knowledge_cutoff}. The date up to which the model was trained on data. ISO 8601 date string (YYYY-MM-DD) or null if unknown. */
        public Builder knowledgeCutoff(String value) {
            Json.put(json, "knowledge_cutoff", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code knowledge_cutoff}. */
        public Builder knowledgeCutoffNull() {
            json.put("knowledge_cutoff", JSONObject.NULL);
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(ModelLinks value) {
            Json.put(json, "links", value);
            return this;
        }

        /** Sets {@code links}.  */
        public Builder links(UnaryOperator<ModelLinks.Builder> spec) {
            Json.put(json, "links", spec.apply(ModelLinks.builder()).build());
            return this;
        }

        /** Sets {@code name}. Display name of the model */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code per_request_limits}.  */
        public Builder perRequestLimits(PerRequestLimits value) {
            Json.put(json, "per_request_limits", value);
            return this;
        }

        /** Sets {@code per_request_limits}.  */
        public Builder perRequestLimits(UnaryOperator<PerRequestLimits.Builder> spec) {
            Json.put(json, "per_request_limits", spec.apply(PerRequestLimits.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code per_request_limits}. */
        public Builder perRequestLimitsNull() {
            json.put("per_request_limits", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(PublicPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<PublicPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(PublicPricing.builder()).build());
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(ModelReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<ModelReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(ModelReasoning.builder()).build());
            return this;
        }

        /** Sets {@code supported_parameters}. List of supported parameters for this model */
        public Builder supportedParameters(List<Parameter> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Sets {@code supported_parameters}. List of supported parameters for this model */
        public Builder supportedParameters(Parameter... values) {
            Json.put(json, "supported_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code supported_parameters}. List of supported parameters for this model */
        public Builder supportedParameters(String... values) {
            Json.put(json, "supported_parameters", java.util.Arrays.stream(values).map(Parameter::of).toList());
            return this;
        }

        /** Sets {@code supported_voices}. List of supported voice identifiers for TTS models. Null for non-TTS models. */
        public Builder supportedVoices(List<String> value) {
            Json.put(json, "supported_voices", value);
            return this;
        }

        /** Sets {@code supported_voices}. List of supported voice identifiers for TTS models. Null for non-TTS models. */
        public Builder supportedVoices(String... values) {
            Json.put(json, "supported_voices", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_voices}. */
        public Builder supportedVoicesNull() {
            json.put("supported_voices", JSONObject.NULL);
            return this;
        }

        /** Sets {@code top_provider}.  */
        public Builder topProvider(TopProviderInfo value) {
            Json.put(json, "top_provider", value);
            return this;
        }

        /** Sets {@code top_provider}.  */
        public Builder topProvider(UnaryOperator<TopProviderInfo.Builder> spec) {
            Json.put(json, "top_provider", spec.apply(TopProviderInfo.builder()).build());
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. The text input carries the context length. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. The text input carries the context length. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing`. */
        public Builder outputModalities(List<ModelOutputModalityV2> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing`. */
        public Builder outputModalities(ModelOutputModalityV2... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public EmbeddingsModel build() {

            Json.require(json, "architecture");

            Json.require(json, "canonical_slug");

            Json.require(json, "context_length");

            Json.require(json, "created");

            Json.require(json, "default_parameters");

            Json.require(json, "endpoints");

            Json.require(json, "id");

            Json.require(json, "links");

            Json.require(json, "name");

            Json.require(json, "per_request_limits");

            Json.require(json, "pricing");

            Json.require(json, "supported_parameters");

            Json.require(json, "supported_voices");

            Json.require(json, "top_provider");

            return of(json);
        }
    }
}
