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
public final class AnthropicToolSearchResult extends JsonValue {

    private AnthropicToolSearchResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicToolSearchResult of(Object raw) {
        return raw == null ? null : new AnthropicToolSearchResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tool_search_tool_search_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code tool_references}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicToolReference> toolReferences() {
        return getList("tool_references", Json.list(AnthropicToolReference::of));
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
            json.put("type", "tool_search_tool_search_result");
        }

        /** Sets {@code tool_references}.  */
        public Builder toolReferences(List<AnthropicToolReference> value) {
            Json.put(json, "tool_references", value);
            return this;
        }

        /** Sets {@code tool_references}.  */
        public Builder toolReferences(AnthropicToolReference... values) {
            Json.put(json, "tool_references", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tool_references}.  */
        public Builder addToolReference(AnthropicToolReference value) {
            Json.add(json, "tool_references", value);
            return this;
        }

        /** Adds one entry to {@code tool_references}.  */
        public Builder addToolReference(UnaryOperator<AnthropicToolReference.Builder> spec) {
            Json.add(json, "tool_references", spec.apply(AnthropicToolReference.builder()).build());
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

        public AnthropicToolSearchResult build() {

            Json.require(json, "tool_references");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
