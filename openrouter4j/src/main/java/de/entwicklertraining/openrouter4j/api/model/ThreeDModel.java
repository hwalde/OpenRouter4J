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
public final class ThreeDModel extends JsonValue {

    private ThreeDModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDModel of(Object raw) {
        return raw == null ? null : new ThreeDModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Versioned slug of the model.
     *
     * @return JSON field {@code canonical_slug}, {@code null} (a list or map: empty) when absent
     */
    public String canonicalSlug() {
        return get("canonical_slug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code hugging_face_id}, {@code null} (a list or map: empty) when absent
     */
    public String huggingFaceId() {
        return get("hugging_face_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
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
     *
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ThreeDModelInputModalitiesItem> inputModalities() {
        return getList("input_modalities", Json.list(ThreeDModelInputModalitiesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ThreeDModelOutputModalitiesItem> outputModalities() {
        return getList("output_modalities", Json.list(ThreeDModelOutputModalitiesItem::of));
    }

    /**
     * Text prompt limit of the default route, or null for models that take no text.
     *
     * @return JSON field {@code max_prompt_characters}, {@code null} (a list or map: empty) when absent
     */
    public Long maxPromptCharacters() {
        return get("max_prompt_characters", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDModelPricing pricing() {
        return get("pricing", ThreeDModelPricing::of);
    }

    /**
     * Typed request parameters across the eligible routes.
     *
     * @return JSON field {@code supported_parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> supportedParameters() {
        return getMap("supported_parameters", Json.map(Json::any));
    }

    /**
     * Provider specific keys that may be sent in provider.options of a generation request.
     *
     * @return JSON field {@code allowed_passthrough_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedPassthroughParameters() {
        return getList("allowed_passthrough_parameters", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code canonical_slug}. Versioned slug of the model. */
        public Builder canonicalSlug(String value) {
            Json.put(json, "canonical_slug", value);
            return this;
        }

        /** Sets {@code hugging_face_id}.  */
        public Builder huggingFaceId(String value) {
            Json.put(json, "hugging_face_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code hugging_face_id}. */
        public Builder huggingFaceIdNull() {
            json.put("hugging_face_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(List<ThreeDModelInputModalitiesItem> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}.  */
        public Builder inputModalities(ThreeDModelInputModalitiesItem... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(ThreeDModelInputModalitiesItem value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}.  */
        public Builder addInputModality(UnaryOperator<ThreeDModelInputModalitiesItem.Builder> spec) {
            Json.add(json, "input_modalities", spec.apply(ThreeDModelInputModalitiesItem.builder()).build());
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(List<ThreeDModelOutputModalitiesItem> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}.  */
        public Builder outputModalities(ThreeDModelOutputModalitiesItem... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(ThreeDModelOutputModalitiesItem value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}.  */
        public Builder addOutputModality(UnaryOperator<ThreeDModelOutputModalitiesItem.Builder> spec) {
            Json.add(json, "output_modalities", spec.apply(ThreeDModelOutputModalitiesItem.builder()).build());
            return this;
        }

        /** Sets {@code max_prompt_characters}. Text prompt limit of the default route, or null for models that take no text. */
        public Builder maxPromptCharacters(Long value) {
            Json.put(json, "max_prompt_characters", value);
            return this;
        }

        /** Sets {@code max_prompt_characters}. Text prompt limit of the default route, or null for models that take no text. */
        public Builder maxPromptCharacters(long value) {
            Json.put(json, "max_prompt_characters", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_prompt_characters}. */
        public Builder maxPromptCharactersNull() {
            json.put("max_prompt_characters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(ThreeDModelPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<ThreeDModelPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(ThreeDModelPricing.builder()).build());
            return this;
        }

        /** Sets {@code supported_parameters}. Typed request parameters across the eligible routes. */
        public Builder supportedParameters(Map<String, Object> value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Sets {@code supported_parameters}. Typed request parameters across the eligible routes. */
        public Builder supportedParameters(org.json.JSONObject value) {
            Json.put(json, "supported_parameters", value);
            return this;
        }

        /** Adds one entry to {@code supported_parameters}. Typed request parameters across the eligible routes. */
        public Builder addSupportedParameter(String key, Object value) {
            Json.entry(json, "supported_parameters", key, value);
            return this;
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider specific keys that may be sent in provider.options of a generation request. */
        public Builder allowedPassthroughParameters(List<String> value) {
            Json.put(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code allowed_passthrough_parameters}. Provider specific keys that may be sent in provider.options of a generation request. */
        public Builder allowedPassthroughParameters(String... values) {
            Json.put(json, "allowed_passthrough_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_passthrough_parameters}. Provider specific keys that may be sent in provider.options of a generation request. */
        public Builder addAllowedPassthroughParameter(String value) {
            Json.add(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDModel build() {

            Json.require(json, "id");

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}
