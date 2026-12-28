package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An endpoint that serves a given image model.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageEndpoint extends JsonValue {

    private ImageEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageEndpoint of(Object raw) {
        return raw == null ? null : new ImageEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "allowed_passthrough_parameters") && Json.has(raw, "pricing") && Json.has(raw, "provider_name") && Json.has(raw, "provider_slug") && Json.has(raw, "provider_tag") && Json.has(raw, "supported_parameters") && Json.has(raw, "supports_streaming") && raw != null;
    }

    /**
     * Provider-specific options accepted under provider.options[provider_slug].
     *
     * @return JSON field {@code allowed_passthrough_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedPassthroughParameters() {
        return getList("allowed_passthrough_parameters", Json.list(Json::string));
    }

    /**
     * How this endpoint uses input_references: edit transforms the input image; reference guides a new generation.
     *
     * @return JSON field {@code input_image_role}, {@code null} (a list or map: empty) when absent
     */
    public String inputImageRole() {
        return get("input_image_role", Json::string);
    }

    /**
     * Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only.
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return getList("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Typed outputs with the request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return getList("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    /**
     * Billable pricing lines for this endpoint.
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public List<ImagePricingEntry> pricing() {
        return getList("pricing", Json.list(ImagePricingEntry::of));
    }

    /**
     * Provider display name
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Provider slug
     *
     * @return JSON field {@code provider_slug}, {@code null} (a list or map: empty) when absent
     */
    public String providerSlug() {
        return get("provider_slug", Json::string);
    }

    /**
     * Provider tag for request-side selection
     *
     * @return JSON field {@code provider_tag}, {@code null} (a list or map: empty) when absent
     */
    public String providerTag() {
        return get("provider_tag", Json::string);
    }

    /**
     * The definitive set of parameters this endpoint accepts for this model.
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, CapabilityDescriptor> supportedParameters() {
        return getMap("supported_parameters", Json.map(CapabilityDescriptor::of));
    }

    /**
     * Whether this endpoint supports native SSE streaming (`stream: true` in the request).
     *
     * @return JSON field {@code supports_streaming}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsStreaming() {
        return get("supports_streaming", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider-specific options accepted under provider.options[provider_slug]. */
        public Builder allowedPassthroughParameters(List<String> value) {
            Json.put(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider-specific options accepted under provider.options[provider_slug]. */
        public Builder allowedPassthroughParameters(String... values) {
            Json.put(json, "allowed_passthrough_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_passthrough_parameters}. Provider-specific options accepted under provider.options[provider_slug]. */
        public Builder addAllowedPassthroughParameter(String value) {
            Json.add(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code input_image_role}. How this endpoint uses input_references: edit transforms the input image; reference guides a new generation. */
        public Builder inputImageRole(String value) {
            Json.put(json, "input_image_role", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2 value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2Text value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2Image value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2Video value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2Audio value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2File value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs this endpoint accepts, following the Models API V2 document. Input limits apply to this endpoint only. */
        public Builder addInputModality(ModelInputModalityV2Decisions value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder outputModalities(List<ModelOutputModalityV2> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder outputModalities(ModelOutputModalityV2... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2 value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Text value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Image value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Video value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Speech value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Transcription value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Embeddings value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Rerank value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Decisions value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. */
        public Builder addOutputModality(ModelOutputModalityV2Audio value) {
            Json.add(json, "output_modalities", ModelOutputModalityV2.of(value));
            return this;
        }

        /** Sets {@code pricing}. Billable pricing lines for this endpoint. */
        public Builder pricing(List<ImagePricingEntry> value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}. Billable pricing lines for this endpoint. */
        public Builder pricing(ImagePricingEntry... values) {
            Json.put(json, "pricing", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code pricing}. Billable pricing lines for this endpoint. */
        public Builder addPricing(ImagePricingEntry value) {
            Json.add(json, "pricing", value);
            return this;
        }

        /** Adds one entry to {@code pricing}. Billable pricing lines for this endpoint. */
        public Builder addPricing(UnaryOperator<ImagePricingEntry.Builder> spec) {
            Json.add(json, "pricing", spec.apply(ImagePricingEntry.builder()).build());
            return this;
        }

        /** Sets {@code provider_name}. Provider display name */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_slug}. Provider slug */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sets {@code provider_tag}. Provider tag for request-side selection */
        public Builder providerTag(String value) {
            Json.put(json, "provider_tag", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_tag}. */
        public Builder providerTagNull() {
            json.put("provider_tag", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_parameters}. The definitive set of parameters this endpoint accepts for this model. */
        public Builder supportedParameters(Map<String, CapabilityDescriptor> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. The definitive set of parameters this endpoint accepts for this model. */
        public Builder addSupportedParameter(String key, CapabilityDescriptor value) {
            Json.entry(json, "supported_parameters", key, value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. The definitive set of parameters this endpoint accepts for this model. */
        public Builder addSupportedParameter(String key, EnumCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. The definitive set of parameters this endpoint accepts for this model. */
        public Builder addSupportedParameter(String key, RangeCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. The definitive set of parameters this endpoint accepts for this model. */
        public Builder addSupportedParameter(String key, BooleanCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Sets {@code supports_streaming}. Whether this endpoint supports native SSE streaming (`stream: true` in the request). */
        public Builder supportsStreaming(Boolean value) {
            Json.put(json, "supports_streaming", value);
            return this;
        }

        /** Sets {@code supports_streaming}. Whether this endpoint supports native SSE streaming (`stream: true` in the request). */
        public Builder supportsStreaming(boolean value) {
            Json.put(json, "supports_streaming", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageEndpoint build() {

            Json.require(json, "allowed_passthrough_parameters");

            Json.require(json, "pricing");

            Json.require(json, "provider_name");

            Json.require(json, "provider_slug");

            Json.require(json, "provider_tag");

            Json.require(json, "supported_parameters");

            Json.require(json, "supports_streaming");

            return of(Json.copy(json));
        }
    }
}
