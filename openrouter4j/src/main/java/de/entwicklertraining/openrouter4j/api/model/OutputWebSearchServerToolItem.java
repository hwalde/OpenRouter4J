package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:web_search server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputWebSearchServerToolItem extends JsonValue {

    private OutputWebSearchServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputWebSearchServerToolItem of(Object raw) {
        return raw == null ? null : new OutputWebSearchServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:web_search") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public OutputWebSearchServerToolItemAction action() {
        return get("action", OutputWebSearchServerToolItemAction::of);
    }

    /**
     * The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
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
    public FailableToolCallStatus status() {
        return get("status", FailableToolCallStatus::of);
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
            json.put("type", "openrouter:web_search");
        }

        /** Sets {@code action}.  */
        public Builder action(OutputWebSearchServerToolItemAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(UnaryOperator<OutputWebSearchServerToolItemAction.Builder> spec) {
            Json.put(json, "action", spec.apply(OutputWebSearchServerToolItemAction.builder()).build());
            return this;
        }

        /** Sets {@code error}. The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(FailableToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", FailableToolCallStatus.of(value));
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

        public OutputWebSearchServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
