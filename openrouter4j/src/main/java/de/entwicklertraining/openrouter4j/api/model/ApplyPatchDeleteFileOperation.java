package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The `delete_file` variant of an `apply_patch_call.operation`. Identifies the file to remove; no diff is required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApplyPatchDeleteFileOperation extends JsonValue {

    private ApplyPatchDeleteFileOperation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApplyPatchDeleteFileOperation of(Object raw) {
        return raw == null ? null : new ApplyPatchDeleteFileOperation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "delete_file") && raw != null;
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
            json.put("type", "delete_file");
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

        public ApplyPatchDeleteFileOperation build() {

            Json.require(json, "path");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
