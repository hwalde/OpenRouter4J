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
public final class ModelInputModalityV2VideoSupportedInputs extends JsonValue {

    private ModelInputModalityV2VideoSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2VideoSupportedInputs of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2VideoSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code formats}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2VideoSupportedInputsFormats formats() {
        return get("formats", ModelInputModalityV2VideoSupportedInputsFormats::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_content_size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2VideoSupportedInputsMaxContentSizeBytes maxContentSizeBytes() {
        return get("max_content_size_bytes", ModelInputModalityV2VideoSupportedInputsMaxContentSizeBytes::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_duration_seconds}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2VideoSupportedInputsMaxDurationSeconds maxDurationSeconds() {
        return get("max_duration_seconds", ModelInputModalityV2VideoSupportedInputsMaxDurationSeconds::of);
    }

    /**
     *
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2VideoSupportedInputsSources sources() {
        return get("sources", ModelInputModalityV2VideoSupportedInputsSources::of);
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
        public Builder formats(ModelInputModalityV2VideoSupportedInputsFormats value) {
            Json.put(json, "formats", value);
            return this;
        }

        /** Sets {@code formats}.  */
        public Builder formats(UnaryOperator<ModelInputModalityV2VideoSupportedInputsFormats.Builder> spec) {
            Json.put(json, "formats", spec.apply(ModelInputModalityV2VideoSupportedInputsFormats.builder()).build());
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(ModelInputModalityV2VideoSupportedInputsMaxContentSizeBytes value) {
            Json.put(json, "max_content_size_bytes", value);
            return this;
        }

        /** Sets {@code max_content_size_bytes}.  */
        public Builder maxContentSizeBytes(UnaryOperator<ModelInputModalityV2VideoSupportedInputsMaxContentSizeBytes.Builder> spec) {
            Json.put(json, "max_content_size_bytes", spec.apply(ModelInputModalityV2VideoSupportedInputsMaxContentSizeBytes.builder()).build());
            return this;
        }

        /** Sets {@code max_duration_seconds}.  */
        public Builder maxDurationSeconds(ModelInputModalityV2VideoSupportedInputsMaxDurationSeconds value) {
            Json.put(json, "max_duration_seconds", value);
            return this;
        }

        /** Sets {@code max_duration_seconds}.  */
        public Builder maxDurationSeconds(UnaryOperator<ModelInputModalityV2VideoSupportedInputsMaxDurationSeconds.Builder> spec) {
            Json.put(json, "max_duration_seconds", spec.apply(ModelInputModalityV2VideoSupportedInputsMaxDurationSeconds.builder()).build());
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(ModelInputModalityV2VideoSupportedInputsSources value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(UnaryOperator<ModelInputModalityV2VideoSupportedInputsSources.Builder> spec) {
            Json.put(json, "sources", spec.apply(ModelInputModalityV2VideoSupportedInputsSources.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2VideoSupportedInputs build() {

            return of(Json.copy(json));
        }
    }
}
