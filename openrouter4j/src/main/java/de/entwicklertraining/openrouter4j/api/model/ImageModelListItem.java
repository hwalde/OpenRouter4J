package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single image model in the discovery listing.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageModelListItem extends JsonValue {

    private ImageModelListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageModelListItem of(Object raw) {
        return raw == null ? null : new ImageModelListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "architecture") && Json.has(raw, "created") && Json.has(raw, "description") && Json.has(raw, "endpoints") && Json.has(raw, "id") && Json.has(raw, "name") && Json.has(raw, "supported_parameters") && Json.has(raw, "supports_streaming") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code architecture}, {@code null} (a list or map: empty) when absent
     */
    public ImageModelArchitecture architecture() {
        return get("architecture", ImageModelArchitecture::of);
    }

    /**
     * Unix timestamp (seconds) of when the model was created
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Relative URL to the full per-endpoint records for this model
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public String endpoints() {
        return get("endpoints", Json::string);
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL.
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return getList("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Display name
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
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
     * Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL.
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, CapabilityDescriptor> supportedParameters() {
        return getMap("supported_parameters", Json.map(CapabilityDescriptor::of));
    }

    /**
     * Whether any endpoint of this model supports native SSE streaming on the dedicated Image API (i.e. `stream: true` in the request). OR across endpoints.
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

        /** Sets {@code architecture}.  */
        public Builder architecture(ImageModelArchitecture value) {
            Json.put(json, "architecture", value);
            return this;
        }

        /** Sets {@code architecture}.  */
        public Builder architecture(UnaryOperator<ImageModelArchitecture.Builder> spec) {
            Json.put(json, "architecture", spec.apply(ImageModelArchitecture.builder()).build());
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) of when the model was created */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) of when the model was created */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code endpoints}. Relative URL to the full per-endpoint records for this model */
        public Builder endpoints(String value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code id}. Model slug */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2 value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2Text value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2Image value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2Video value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2Audio value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2File value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. Input limits cover every endpoint of the model: each is the widest any endpoint accepts, and is absent when an endpoint declares none. One endpoint may accept less; its own limits are behind the endpoints URL. */
        public Builder addInputModality(ModelInputModalityV2Decisions value) {
            Json.add(json, "input_modalities", ModelInputModalityV2.of(value));
            return this;
        }

        /** Sets {@code name}. Display name */
        public Builder name(String value) {
            Json.put(json, "name", value);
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

        /** Sets {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder supportedParameters(Map<String, CapabilityDescriptor> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder addSupportedParameter(String key, CapabilityDescriptor value) {
            Json.entry(json, "supported_parameters", key, value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder addSupportedParameter(String key, EnumCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder addSupportedParameter(String key, RangeCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder addSupportedParameter(String key, BooleanCapability value) {
            Json.entry(json, "supported_parameters", key, CapabilityDescriptor.of(value));
            return this;
        }

        /** Sets {@code supports_streaming}. Whether any endpoint of this model supports native SSE streaming on the dedicated Image API (i.e. `stream: true` in the request). OR across endpoints. */
        public Builder supportsStreaming(Boolean value) {
            Json.put(json, "supports_streaming", value);
            return this;
        }

        /** Sets {@code supports_streaming}. Whether any endpoint of this model supports native SSE streaming on the dedicated Image API (i.e. `stream: true` in the request). OR across endpoints. */
        public Builder supportsStreaming(boolean value) {
            Json.put(json, "supports_streaming", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageModelListItem build() {

            Json.require(json, "architecture");

            Json.require(json, "created");

            Json.require(json, "description");

            Json.require(json, "endpoints");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "supported_parameters");

            Json.require(json, "supports_streaming");

            return of(Json.copy(json));
        }
    }
}
