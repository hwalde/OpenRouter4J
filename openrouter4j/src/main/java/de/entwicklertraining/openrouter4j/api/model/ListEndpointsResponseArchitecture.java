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
public final class ListEndpointsResponseArchitecture extends JsonValue {

    private ListEndpointsResponseArchitecture(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListEndpointsResponseArchitecture of(Object raw) {
        return raw == null ? null : new ListEndpointsResponseArchitecture(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_modalities") && Json.has(raw, "instruct_type") && Json.has(raw, "modality") && Json.has(raw, "output_modalities") && Json.has(raw, "tokenizer") && raw != null;
    }

    /**
     * Supported input modalities
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<InputModality> inputModalities() {
        return getList("input_modalities", Json.list(InputModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code instruct_type}, {@code null} (a list or map: empty) when absent
     */
    public InstructType instructType() {
        return get("instruct_type", InstructType::of);
    }

    /**
     * Primary modality of the model
     *
     * @return JSON field {@code modality}, {@code null} (a list or map: empty) when absent
     */
    public String modality() {
        return get("modality", Json::string);
    }

    /**
     * Supported output modalities
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputModality> outputModalities() {
        return getList("output_modalities", Json.list(OutputModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code tokenizer}, {@code null} (a list or map: empty) when absent
     */
    public ModelGroup tokenizer() {
        return get("tokenizer", ModelGroup::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(List<InputModality> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(InputModality... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(String... values) {
            Json.put(json, "input_modalities", java.util.Arrays.stream(values).map(InputModality::of).toList());
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Supported input modalities */
        public Builder addInputModality(InputModality value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Supported input modalities */
        public Builder addInputModality(String value) {
            Json.add(json, "input_modalities", InputModality.of(value));
            return this;
        }

        /** Sets {@code instruct_type}.  */
        public Builder instructType(InstructType value) {
            Json.put(json, "instruct_type", value);
            return this;
        }

        /** Sets {@code instruct_type}.  */
        public Builder instructType(String value) {
            Json.put(json, "instruct_type", InstructType.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code instruct_type}. */
        public Builder instructTypeNull() {
            json.put("instruct_type", JSONObject.NULL);
            return this;
        }

        /** Sets {@code modality}. Primary modality of the model */
        public Builder modality(String value) {
            Json.put(json, "modality", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code modality}. */
        public Builder modalityNull() {
            json.put("modality", JSONObject.NULL);
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(List<OutputModality> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(OutputModality... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(String... values) {
            Json.put(json, "output_modalities", java.util.Arrays.stream(values).map(OutputModality::of).toList());
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Supported output modalities */
        public Builder addOutputModality(OutputModality value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Supported output modalities */
        public Builder addOutputModality(String value) {
            Json.add(json, "output_modalities", OutputModality.of(value));
            return this;
        }

        /** Sets {@code tokenizer}.  */
        public Builder tokenizer(ModelGroup value) {
            Json.put(json, "tokenizer", value);
            return this;
        }

        /** Sets {@code tokenizer}.  */
        public Builder tokenizer(String value) {
            Json.put(json, "tokenizer", ModelGroup.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tokenizer}. */
        public Builder tokenizerNull() {
            json.put("tokenizer", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListEndpointsResponseArchitecture build() {

            Json.require(json, "input_modalities");

            Json.require(json, "instruct_type");

            Json.require(json, "modality");

            Json.require(json, "output_modalities");

            Json.require(json, "tokenizer");

            return of(Json.copy(json));
        }
    }
}
