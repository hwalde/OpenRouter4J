package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:text_editor server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputTextEditorServerToolItem extends JsonValue {

    private OutputTextEditorServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputTextEditorServerToolItem of(Object raw) {
        return raw == null ? null : new OutputTextEditorServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:text_editor") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code command}, {@code null} (a list or map: empty) when absent
     */
    public String command() {
        return get("command", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code filePath}, {@code null} (a list or map: empty) when absent
     */
    public String filePath() {
        return get("filePath", Json::string);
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
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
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
            json.put("type", "openrouter:text_editor");
        }

        /** Sets {@code command}.  */
        public Builder command(String value) {
            Json.put(json, "command", value);
            return this;
        }

        /** Sets {@code filePath}.  */
        public Builder filePath(String value) {
            Json.put(json, "filePath", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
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

        public OutputTextEditorServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
