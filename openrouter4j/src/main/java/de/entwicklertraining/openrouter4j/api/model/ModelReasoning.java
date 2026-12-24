package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reasoning effort configuration. Omitted for non-reasoning models and dynamic router models.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelReasoning extends JsonValue {

    private ModelReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelReasoning of(Object raw) {
        return raw == null ? null : new ModelReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "mandatory") && raw != null;
    }

    /**
     * Default reasoning effort when the client enables reasoning without specifying effort. Maps to `reasoning.effort` in chat requests. When `"none"`, prefer omitting effort unless the user explicitly disables reasoning.
     *
     * @return JSON field {@code default_effort}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningEffort defaultEffort() {
        return get("default_effort", ReasoningEffort::of);
    }

    /**
     * Default reasoning enabled state when the client does not set `reasoning.enabled`.
     *
     * @return JSON field {@code default_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean defaultEnabled() {
        return get("default_enabled", Json::bool);
    }

    /**
     * When true, reasoning cannot be disabled and effort "none" is rejected.
     *
     * @return JSON field {@code mandatory}, {@code null} (a list or map: empty) when absent
     */
    public Boolean mandatory() {
        return get("mandatory", Json::bool);
    }

    /**
     * Present and `true` when the model supports Persistent reasoning in Codex. This is a separate mode, not a `reasoning.effort` value.
     *
     * @return JSON field {@code persistent}, {@code null} (a list or map: empty) when absent
     */
    public Boolean persistent() {
        return get("persistent", Json::bool);
    }

    /**
     * Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted.
     *
     * @return JSON field {@code supported_efforts}, {@code null} (a list or map: empty) when absent
     */
    public List<ReasoningEffort> supportedEfforts() {
        return getList("supported_efforts", Json.list(ReasoningEffort::of));
    }

    /**
     * Present and `true` when the model accepts `reasoning.max_tokens` in requests (Anthropic-style) instead of or in addition to `reasoning.effort`. Omitted otherwise.
     *
     * @return JSON field {@code supports_max_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Boolean supportsMaxTokens() {
        return get("supports_max_tokens", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code default_effort}. Default reasoning effort when the client enables reasoning without specifying effort. Maps to `reasoning.effort` in chat requests. When `"none"`, prefer omitting effort unless the user explicitly disables reasoning. */
        public Builder defaultEffort(ReasoningEffort value) {
            Json.put(json, "default_effort", value);
            return this;
        }

        /** Sets {@code default_effort}. Default reasoning effort when the client enables reasoning without specifying effort. Maps to `reasoning.effort` in chat requests. When `"none"`, prefer omitting effort unless the user explicitly disables reasoning. */
        public Builder defaultEffort(String value) {
            Json.put(json, "default_effort", ReasoningEffort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_effort}. */
        public Builder defaultEffortNull() {
            json.put("default_effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code default_enabled}. Default reasoning enabled state when the client does not set `reasoning.enabled`. */
        public Builder defaultEnabled(Boolean value) {
            Json.put(json, "default_enabled", value);
            return this;
        }

        /** Sets {@code default_enabled}. Default reasoning enabled state when the client does not set `reasoning.enabled`. */
        public Builder defaultEnabled(boolean value) {
            Json.put(json, "default_enabled", value);
            return this;
        }

        /** Sets {@code mandatory}. When true, reasoning cannot be disabled and effort "none" is rejected. */
        public Builder mandatory(Boolean value) {
            Json.put(json, "mandatory", value);
            return this;
        }

        /** Sets {@code mandatory}. When true, reasoning cannot be disabled and effort "none" is rejected. */
        public Builder mandatory(boolean value) {
            Json.put(json, "mandatory", value);
            return this;
        }

        /** Sets {@code persistent}. Present and `true` when the model supports Persistent reasoning in Codex. This is a separate mode, not a `reasoning.effort` value. */
        public Builder persistent(Boolean value) {
            Json.put(json, "persistent", value);
            return this;
        }

        /** Sets {@code persistent}. Present and `true` when the model supports Persistent reasoning in Codex. This is a separate mode, not a `reasoning.effort` value. */
        public Builder persistent(boolean value) {
            Json.put(json, "persistent", value);
            return this;
        }

        /** Sets {@code supported_efforts}. Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted. */
        public Builder supportedEfforts(List<ReasoningEffort> value) {
            Json.put(json, "supported_efforts", value);
            return this;
        }

        /** Sets {@code supported_efforts}. Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted. */
        public Builder supportedEfforts(ReasoningEffort... values) {
            Json.put(json, "supported_efforts", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code supported_efforts}. Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted. */
        public Builder supportedEfforts(String... values) {
            Json.put(json, "supported_efforts", java.util.Arrays.stream(values).map(ReasoningEffort::of).toList());
            return this;
        }

        /** Adds one entry to {@code supported_efforts}. Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted. */
        public Builder addSupportedEffort(ReasoningEffort value) {
            Json.add(json, "supported_efforts", value);
            return this;
        }

        /** Adds one entry to {@code supported_efforts}. Allowed reasoning effort values for this model, in descending effort order (highest first). Null means no allowlist — all gateway effort values are accepted. */
        public Builder addSupportedEffort(String value) {
            Json.add(json, "supported_efforts", ReasoningEffort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_efforts}. */
        public Builder supportedEffortsNull() {
            json.put("supported_efforts", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supports_max_tokens}. Present and `true` when the model accepts `reasoning.max_tokens` in requests (Anthropic-style) instead of or in addition to `reasoning.effort`. Omitted otherwise. */
        public Builder supportsMaxTokens(Boolean value) {
            Json.put(json, "supports_max_tokens", value);
            return this;
        }

        /** Sets {@code supports_max_tokens}. Present and `true` when the model accepts `reasoning.max_tokens` in requests (Anthropic-style) instead of or in addition to `reasoning.effort`. Omitted otherwise. */
        public Builder supportsMaxTokens(boolean value) {
            Json.put(json, "supports_max_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelReasoning build() {

            Json.require(json, "mandatory");

            return of(Json.copy(json));
        }
    }
}
