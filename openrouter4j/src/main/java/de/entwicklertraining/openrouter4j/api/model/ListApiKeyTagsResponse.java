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
public final class ListApiKeyTagsResponse extends JsonValue {

    private ListApiKeyTagsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListApiKeyTagsResponse of(Object raw) {
        return raw == null ? null : new ListApiKeyTagsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Defined tag keys, sorted by key
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<ApiKeyTag> data() {
        return get("data", Json.list(ApiKeyTag::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. Defined tag keys, sorted by key */
        public Builder data(List<ApiKeyTag> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. Defined tag keys, sorted by key */
        public Builder data(ApiKeyTag... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListApiKeyTagsResponse build() {

            Json.require(json, "data");

            return of(json);
        }
    }
}
