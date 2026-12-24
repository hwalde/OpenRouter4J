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
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code architecture}, or {@code null} when absent
     */
    public ImageModelArchitecture architecture() {
        return get("architecture", ImageModelArchitecture::of);
    }

    /**
     * Unix timestamp (seconds) of when the model was created
     *
     * @return JSON field {@code created}, or {@code null} when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code description}, or {@code null} when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Relative URL to the full per-endpoint records for this model
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public String endpoints() {
        return get("endpoints", Json::string);
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document.
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return get("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Display name
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Typed outputs with the request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return get("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    /**
     * Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL.
     *
     * @return JSON field {@code supported_parameters}, or {@code null} when absent
     */
    public Map<String, CapabilityDescriptor> supportedParameters() {
        return get("supported_parameters", Json.map(CapabilityDescriptor::of));
    }

    /**
     * Whether any endpoint of this model supports native SSE streaming on the dedicated Image API (i.e. `stream: true` in the request). OR across endpoints.
     *
     * @return JSON field {@code supports_streaming}, or {@code null} when absent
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

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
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

        /** Sets {@code supported_parameters}. Union of supported parameters across every endpoint of this model. Coarse discovery aid; the definitive per-endpoint set is behind the endpoints URL. */
        public Builder supportedParameters(Map<String, CapabilityDescriptor> value) {
            Json.put(json, "supported_parameters", value);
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

            return of(json);
        }
    }
}
