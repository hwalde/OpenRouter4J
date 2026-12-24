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
public final class ModelInputModalityV2TextSupportedInputs extends JsonValue {

    private ModelInputModalityV2TextSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2TextSupportedInputs of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2TextSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_context_length}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2TextSupportedInputsMaxContextLength maxContextLength() {
        return get("max_context_length", ModelInputModalityV2TextSupportedInputsMaxContextLength::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_prompt_length}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2TextSupportedInputsMaxPromptLength maxPromptLength() {
        return get("max_prompt_length", ModelInputModalityV2TextSupportedInputsMaxPromptLength::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max_context_length}.  */
        public Builder maxContextLength(ModelInputModalityV2TextSupportedInputsMaxContextLength value) {
            Json.put(json, "max_context_length", value);
            return this;
        }

        /** Sets {@code max_context_length}.  */
        public Builder maxContextLength(UnaryOperator<ModelInputModalityV2TextSupportedInputsMaxContextLength.Builder> spec) {
            Json.put(json, "max_context_length", spec.apply(ModelInputModalityV2TextSupportedInputsMaxContextLength.builder()).build());
            return this;
        }

        /** Sets {@code max_prompt_length}.  */
        public Builder maxPromptLength(ModelInputModalityV2TextSupportedInputsMaxPromptLength value) {
            Json.put(json, "max_prompt_length", value);
            return this;
        }

        /** Sets {@code max_prompt_length}.  */
        public Builder maxPromptLength(UnaryOperator<ModelInputModalityV2TextSupportedInputsMaxPromptLength.Builder> spec) {
            Json.put(json, "max_prompt_length", spec.apply(ModelInputModalityV2TextSupportedInputsMaxPromptLength.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2TextSupportedInputs build() {

            return of(Json.copy(json));
        }
    }
}
