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
public final class CodeInterpreterServerToolContainerAuto extends JsonValue {

    private CodeInterpreterServerToolContainerAuto(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CodeInterpreterServerToolContainerAuto of(Object raw) {
        return raw == null ? null : new CodeInterpreterServerToolContainerAuto(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "auto") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code file_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> fileIds() {
        return getList("file_ids", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code memory_limit}, {@code null} (a list or map: empty) when absent
     */
    public String memoryLimit() {
        return get("memory_limit", Json::string);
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
            json.put("type", "auto");
        }

        /** Sets {@code file_ids}.  */
        public Builder fileIds(List<String> value) {
            Json.put(json, "file_ids", value);
            return this;
        }

        /** Sets {@code file_ids}.  */
        public Builder fileIds(String... values) {
            Json.put(json, "file_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code file_ids}.  */
        public Builder addFileId(String value) {
            Json.add(json, "file_ids", value);
            return this;
        }

        /** Sets {@code memory_limit}.  */
        public Builder memoryLimit(String value) {
            Json.put(json, "memory_limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code memory_limit}. */
        public Builder memoryLimitNull() {
            json.put("memory_limit", JSONObject.NULL);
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

        public CodeInterpreterServerToolContainerAuto build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
