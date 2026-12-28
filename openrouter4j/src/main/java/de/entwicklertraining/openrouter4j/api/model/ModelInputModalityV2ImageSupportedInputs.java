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
public final class ModelInputModalityV2ImageSupportedInputs extends JsonValue {

    private ModelInputModalityV2ImageSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2ImageSupportedInputs of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2ImageSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code detail_levels}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsDetailLevels detailLevels() {
        return get("detail_levels", ModelInputModalityV2ImageSupportedInputsDetailLevels::of);
    }

    /**
     *
     *
     * @return JSON field {@code formats}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsFormats formats() {
        return get("formats", ModelInputModalityV2ImageSupportedInputsFormats::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_content_size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsMaxContentSizeBytes maxContentSizeBytes() {
        return get("max_content_size_bytes", ModelInputModalityV2ImageSupportedInputsMaxContentSizeBytes::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_pixels}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsMaxPixels maxPixels() {
        return get("max_pixels", ModelInputModalityV2ImageSupportedInputsMaxPixels::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_total_content_size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes maxTotalContentSizeBytes() {
        return get("max_total_content_size_bytes", ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes::of);
    }

    /**
     *
     *
     * @return JSON field {@code references}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsReferences references() {
        return get("references", ModelInputModalityV2ImageSupportedInputsReferences::of);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsRole role() {
        return get("role", ModelInputModalityV2ImageSupportedInputsRole::of);
    }

    /**
     *
     *
     * @return JSON field {@code side_length}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsSideLength sideLength() {
        return get("side_length", ModelInputModalityV2ImageSupportedInputsSideLength::of);
    }

    /**
     *
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2ImageSupportedInputsSources sources() {
        return get("sources", ModelInputModalityV2ImageSupportedInputsSources::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code detail_levels}.  */
        public Builder detailLevels(ModelInputModalityV2ImageSupportedInputsDetailLevels value) {
            Json.put(json, "detail_levels", value);
            return this;
        }

        /** Sets {@code detail_levels}.  */
        public Builder detailLevels(UnaryOperator<ModelInputModalityV2ImageSupportedInputsDetailLevels.Builder> spec) {
            Json.put(json, "detail_levels", spec.apply(ModelInputModalityV2ImageSupportedInputsDetailLevels.builder()).build());
            return this;
        }

        /** Sets {@code formats}.  */
        public Builder formats(ModelInputModalityV2ImageSupportedInputsFormats value) {
            Json.put(json, "formats", value);
            return this;
        }

        /** Sets {@code formats}.  */
        public Builder formats(UnaryOperator<ModelInputModalityV2ImageSupportedInputsFormats.Builder> spec) {
            Json.put(json, "formats", spec.apply(ModelInputModalityV2ImageSupportedInputsFormats.builder()).build());
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(ModelInputModalityV2ImageSupportedInputsMaxContentSizeBytes value) {
            Json.put(json, "max_content_size_bytes", value);
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(UnaryOperator<ModelInputModalityV2ImageSupportedInputsMaxContentSizeBytes.Builder> spec) {
            Json.put(json, "max_content_size_bytes", spec.apply(ModelInputModalityV2ImageSupportedInputsMaxContentSizeBytes.builder()).build());
            return this;
        }

        /** Sets {@code max_pixels}.  */
        public Builder maxPixels(ModelInputModalityV2ImageSupportedInputsMaxPixels value) {
            Json.put(json, "max_pixels", value);
            return this;
        }

        /** Sets {@code max_pixels}.  */
        public Builder maxPixels(UnaryOperator<ModelInputModalityV2ImageSupportedInputsMaxPixels.Builder> spec) {
            Json.put(json, "max_pixels", spec.apply(ModelInputModalityV2ImageSupportedInputsMaxPixels.builder()).build());
            return this;
        }

        /** Sets {@code max_total_content_size_bytes}.  */
        public Builder maxTotalContentSizeBytes(ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes value) {
            Json.put(json, "max_total_content_size_bytes", value);
            return this;
        }

        /** Sets {@code max_total_content_size_bytes}.  */
        public Builder maxTotalContentSizeBytes(UnaryOperator<ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes.Builder> spec) {
            Json.put(json, "max_total_content_size_bytes", spec.apply(ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes.builder()).build());
            return this;
        }

        /** Sets {@code references}.  */
        public Builder references(ModelInputModalityV2ImageSupportedInputsReferences value) {
            Json.put(json, "references", value);
            return this;
        }

        /** Sets {@code references}.  */
        public Builder references(UnaryOperator<ModelInputModalityV2ImageSupportedInputsReferences.Builder> spec) {
            Json.put(json, "references", spec.apply(ModelInputModalityV2ImageSupportedInputsReferences.builder()).build());
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(ModelInputModalityV2ImageSupportedInputsRole value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(UnaryOperator<ModelInputModalityV2ImageSupportedInputsRole.Builder> spec) {
            Json.put(json, "role", spec.apply(ModelInputModalityV2ImageSupportedInputsRole.builder()).build());
            return this;
        }

        /** Sets {@code side_length}.  */
        public Builder sideLength(ModelInputModalityV2ImageSupportedInputsSideLength value) {
            Json.put(json, "side_length", value);
            return this;
        }

        /** Sets {@code side_length}.  */
        public Builder sideLength(UnaryOperator<ModelInputModalityV2ImageSupportedInputsSideLength.Builder> spec) {
            Json.put(json, "side_length", spec.apply(ModelInputModalityV2ImageSupportedInputsSideLength.builder()).build());
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(ModelInputModalityV2ImageSupportedInputsSources value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(UnaryOperator<ModelInputModalityV2ImageSupportedInputsSources.Builder> spec) {
            Json.put(json, "sources", spec.apply(ModelInputModalityV2ImageSupportedInputsSources.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2ImageSupportedInputs build() {

            return of(Json.copy(json));
        }
    }
}
