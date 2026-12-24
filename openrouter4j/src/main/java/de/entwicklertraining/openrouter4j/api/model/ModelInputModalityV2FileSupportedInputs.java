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
public final class ModelInputModalityV2FileSupportedInputs extends JsonValue {

    private ModelInputModalityV2FileSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2FileSupportedInputs of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2FileSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code formats}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2FileSupportedInputsFormats formats() {
        return get("formats", ModelInputModalityV2FileSupportedInputsFormats::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_content_size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2FileSupportedInputsMaxContentSizeBytes maxContentSizeBytes() {
        return get("max_content_size_bytes", ModelInputModalityV2FileSupportedInputsMaxContentSizeBytes::of);
    }

    /**
     *
     *
     * @return JSON field {@code references}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2FileSupportedInputsReferences references() {
        return get("references", ModelInputModalityV2FileSupportedInputsReferences::of);
    }

    /**
     *
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2FileSupportedInputsSources sources() {
        return get("sources", ModelInputModalityV2FileSupportedInputsSources::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code formats}.  */
        public Builder formats(ModelInputModalityV2FileSupportedInputsFormats value) {
            Json.put(json, "formats", value);
            return this;
        }

        /** Sets {@code formats}.  */
        public Builder formats(UnaryOperator<ModelInputModalityV2FileSupportedInputsFormats.Builder> spec) {
            Json.put(json, "formats", spec.apply(ModelInputModalityV2FileSupportedInputsFormats.builder()).build());
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(ModelInputModalityV2FileSupportedInputsMaxContentSizeBytes value) {
            Json.put(json, "max_content_size_bytes", value);
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(UnaryOperator<ModelInputModalityV2FileSupportedInputsMaxContentSizeBytes.Builder> spec) {
            Json.put(json, "max_content_size_bytes", spec.apply(ModelInputModalityV2FileSupportedInputsMaxContentSizeBytes.builder()).build());
            return this;
        }

        /** Sets {@code references}.  */
        public Builder references(ModelInputModalityV2FileSupportedInputsReferences value) {
            Json.put(json, "references", value);
            return this;
        }

        /** Sets {@code references}.  */
        public Builder references(UnaryOperator<ModelInputModalityV2FileSupportedInputsReferences.Builder> spec) {
            Json.put(json, "references", spec.apply(ModelInputModalityV2FileSupportedInputsReferences.builder()).build());
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(ModelInputModalityV2FileSupportedInputsSources value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(UnaryOperator<ModelInputModalityV2FileSupportedInputsSources.Builder> spec) {
            Json.put(json, "sources", spec.apply(ModelInputModalityV2FileSupportedInputsSources.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2FileSupportedInputs build() {

            return of(Json.copy(json));
        }
    }
}
