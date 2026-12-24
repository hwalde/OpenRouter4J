package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Code interpreter tool configuration. An existing container id or `container.file_ids` requires BYOK (your own OpenAI key); requests on OpenRouter credits must use `auto` with no `file_ids`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CodeInterpreterServerTool extends JsonValue {

    private CodeInterpreterServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CodeInterpreterServerTool of(Object raw) {
        return raw == null ? null : new CodeInterpreterServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "code_interpreter") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code container}, {@code null} (a list or map: empty) when absent
     */
    public CodeInterpreterServerToolContainer container() {
        return get("container", CodeInterpreterServerToolContainer::of);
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
            json.put("type", "code_interpreter");
        }

        /** Sets {@code container}.  */
        public Builder container(CodeInterpreterServerToolContainer value) {
            Json.put(json, "container", value);
            return this;
        }

        /** Sets {@code container}.  */
        public Builder container(String value) {
            Json.put(json, "container", CodeInterpreterServerToolContainer.of(value));
            return this;
        }

        /** Sets {@code container}.  */
        public Builder container(CodeInterpreterServerToolContainerAuto value) {
            Json.put(json, "container", CodeInterpreterServerToolContainer.of(value));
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

        public CodeInterpreterServerTool build() {

            Json.require(json, "container");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
