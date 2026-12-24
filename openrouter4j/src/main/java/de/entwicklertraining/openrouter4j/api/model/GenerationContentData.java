package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Stored prompt and completion content, plus the failure error when one was stored
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GenerationContentData extends JsonValue {

    private GenerationContentData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GenerationContentData of(Object raw) {
        return raw == null ? null : new GenerationContentData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && Json.has(raw, "input") && Json.has(raw, "output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public GenerationContentError error() {
        return get("error", GenerationContentError::of);
    }

    /**
     *
     *
     * @return JSON field {@code input}, {@code null} (a list or map: empty) when absent
     */
    public GenerationContentDataInput input() {
        return get("input", GenerationContentDataInput::of);
    }

    /**
     *
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public GenerationContentDataOutput output() {
        return get("output", GenerationContentDataOutput::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}.  */
        public Builder error(GenerationContentError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<GenerationContentError.Builder> spec) {
            Json.put(json, "error", spec.apply(GenerationContentError.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(GenerationContentDataInput value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(GenerationContentDataInputWithPrompt value) {
            Json.put(json, "input", GenerationContentDataInput.of(value));
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(GenerationContentDataInputWithMessages value) {
            Json.put(json, "input", GenerationContentDataInput.of(value));
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(GenerationContentDataOutput value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(UnaryOperator<GenerationContentDataOutput.Builder> spec) {
            Json.put(json, "output", spec.apply(GenerationContentDataOutput.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GenerationContentData build() {

            Json.require(json, "error");

            Json.require(json, "input");

            Json.require(json, "output");

            return of(Json.copy(json));
        }
    }
}
