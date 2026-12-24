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
public final class OutputItemApplyPatchCall extends JsonValue {

    private OutputItemApplyPatchCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemApplyPatchCall of(Object raw) {
        return raw == null ? null : new OutputItemApplyPatchCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "apply_patch_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created_by}, {@code null} (a list or map: empty) when absent
     */
    public String createdBy() {
        return get("created_by", Json::string);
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
     * @return JSON field {@code operation}, {@code null} (a list or map: empty) when absent
     */
    public OutputItemApplyPatchCallOperation operation() {
        return get("operation", OutputItemApplyPatchCallOperation::of);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("type", "apply_patch_call");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code created_by}.  */
        public Builder createdBy(String value) {
            Json.put(json, "created_by", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code operation}.  */
        public Builder operation(OutputItemApplyPatchCallOperation value) {
            Json.put(json, "operation", value);
            return this;
        }

        /** Sets {@code operation}.  */
        public Builder operation(ApplyPatchCreateFileOperation value) {
            Json.put(json, "operation", OutputItemApplyPatchCallOperation.of(value));
            return this;
        }

        /** Sets {@code operation}.  */
        public Builder operation(ApplyPatchUpdateFileOperation value) {
            Json.put(json, "operation", OutputItemApplyPatchCallOperation.of(value));
            return this;
        }

        /** Sets {@code operation}.  */
        public Builder operation(ApplyPatchDeleteFileOperation value) {
            Json.put(json, "operation", OutputItemApplyPatchCallOperation.of(value));
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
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

        public OutputItemApplyPatchCall build() {

            Json.require(json, "call_id");

            Json.require(json, "id");

            Json.require(json, "operation");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
