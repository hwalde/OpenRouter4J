package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The `update_file` variant of an `apply_patch_call.operation`. Carries a V4A diff describing edits to an existing file.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchUpdateFileOperation extends JsonValue {

    private ApplyPatchUpdateFileOperation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchUpdateFileOperation of(Object raw) {
        return raw == null ? null : new ApplyPatchUpdateFileOperation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "update_file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code diff}, {@code null} (a list or map: empty) when absent
     */
    public String diff() {
        return get("diff", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public String path() {
        return get("path", Json::string);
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
            json.put("type", "update_file");
        }

        /** Sets {@code diff}.  */
        public Builder diff(String value) {
            Json.put(json, "diff", value);
            return this;
        }

        /** Sets {@code path}.  */
        public Builder path(String value) {
            Json.put(json, "path", value);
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

        public ApplyPatchUpdateFileOperation build() {

            Json.require(json, "diff");

            Json.require(json, "path");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
