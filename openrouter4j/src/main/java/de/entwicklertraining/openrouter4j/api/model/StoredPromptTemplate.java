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
public final class StoredPromptTemplate extends JsonValue {

    private StoredPromptTemplate(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StoredPromptTemplate of(Object raw) {
        return raw == null ? null : new StoredPromptTemplate(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && raw != null;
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
     *
     *
     * @return JSON field {@code variables}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, StoredPromptTemplateVariablesValue> variables() {
        return getMap("variables", Json.map(StoredPromptTemplateVariablesValue::of));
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

        /** Sets {@code variables}.  */
        public Builder variables(Map<String, StoredPromptTemplateVariablesValue> value) {
            Json.put(json, "variables", value);
            return this;
        }

        /** Adds one entry to {@code variables}.  */
        public Builder addVariable(String key, StoredPromptTemplateVariablesValue value) {
            Json.entry(json, "variables", key, value);
            return this;
        }

        /** Adds one entry to {@code variables}.  */
        public Builder addVariable(String key, String value) {
            Json.entry(json, "variables", key, StoredPromptTemplateVariablesValue.of(value));
            return this;
        }

        /** Adds one entry to {@code variables}.  */
        public Builder addVariable(String key, InputText value) {
            Json.entry(json, "variables", key, StoredPromptTemplateVariablesValue.of(value));
            return this;
        }

        /** Adds one entry to {@code variables}.  */
        public Builder addVariable(String key, InputImage value) {
            Json.entry(json, "variables", key, StoredPromptTemplateVariablesValue.of(value));
            return this;
        }

        /** Adds one entry to {@code variables}.  */
        public Builder addVariable(String key, InputFile value) {
            Json.entry(json, "variables", key, StoredPromptTemplateVariablesValue.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code variables}. */
        public Builder variablesNull() {
            json.put("variables", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public StoredPromptTemplate build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
