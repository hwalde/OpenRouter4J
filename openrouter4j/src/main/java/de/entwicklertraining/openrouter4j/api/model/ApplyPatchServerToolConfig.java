package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for the openrouter:apply_patch server tool
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchServerToolConfig extends JsonValue {

    private ApplyPatchServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchServerToolConfig of(Object raw) {
        return raw == null ? null : new ApplyPatchServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public ApplyPatchEngineEnum engine() {
        return get("engine", ApplyPatchEngineEnum::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code engine}.  */
        public Builder engine(ApplyPatchEngineEnum value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", ApplyPatchEngineEnum.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ApplyPatchServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}
