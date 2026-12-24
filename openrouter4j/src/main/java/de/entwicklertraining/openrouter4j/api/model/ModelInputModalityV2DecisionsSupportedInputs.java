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
public final class ModelInputModalityV2DecisionsSupportedInputs extends JsonValue {

    private ModelInputModalityV2DecisionsSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2DecisionsSupportedInputs of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2DecisionsSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code assets}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2DecisionsSupportedInputsAssets assets() {
        return get("assets", ModelInputModalityV2DecisionsSupportedInputsAssets::of);
    }

    /**
     *
     *
     * @return JSON field {@code media_parts}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2DecisionsSupportedInputsMediaParts mediaParts() {
        return get("media_parts", ModelInputModalityV2DecisionsSupportedInputsMediaParts::of);
    }

    /**
     *
     *
     * @return JSON field {@code state}, {@code null} (a list or map: empty) when absent
     */
    public ModelInputModalityV2DecisionsSupportedInputsState state() {
        return get("state", ModelInputModalityV2DecisionsSupportedInputsState::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code assets}.  */
        public Builder assets(ModelInputModalityV2DecisionsSupportedInputsAssets value) {
            Json.put(json, "assets", value);
            return this;
        }

        /** Sets {@code assets}.  */
        public Builder assets(UnaryOperator<ModelInputModalityV2DecisionsSupportedInputsAssets.Builder> spec) {
            Json.put(json, "assets", spec.apply(ModelInputModalityV2DecisionsSupportedInputsAssets.builder()).build());
            return this;
        }

        /** Sets {@code media_parts}.  */
        public Builder mediaParts(ModelInputModalityV2DecisionsSupportedInputsMediaParts value) {
            Json.put(json, "media_parts", value);
            return this;
        }

        /** Sets {@code media_parts}.  */
        public Builder mediaParts(UnaryOperator<ModelInputModalityV2DecisionsSupportedInputsMediaParts.Builder> spec) {
            Json.put(json, "media_parts", spec.apply(ModelInputModalityV2DecisionsSupportedInputsMediaParts.builder()).build());
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(ModelInputModalityV2DecisionsSupportedInputsState value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets {@code state}.  */
        public Builder state(UnaryOperator<ModelInputModalityV2DecisionsSupportedInputsState.Builder> spec) {
            Json.put(json, "state", spec.apply(ModelInputModalityV2DecisionsSupportedInputsState.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2DecisionsSupportedInputs build() {

            return of(Json.copy(json));
        }
    }
}
