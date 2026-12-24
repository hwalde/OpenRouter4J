package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter built-in server tool: validates V4A diff patches for file operations (create, update, delete). Restricted to the Responses API.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchServerToolOpenRouter extends JsonValue {

    private ApplyPatchServerToolOpenRouter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchServerToolOpenRouter of(Object raw) {
        return raw == null ? null : new ApplyPatchServerToolOpenRouter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:apply_patch") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public ApplyPatchServerToolConfig parameters() {
        return get("parameters", ApplyPatchServerToolConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "openrouter:apply_patch");
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(ApplyPatchServerToolConfig value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(UnaryOperator<ApplyPatchServerToolConfig.Builder> spec) {
            Json.put(json, "parameters", spec.apply(ApplyPatchServerToolConfig.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ApplyPatchServerToolOpenRouter build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
