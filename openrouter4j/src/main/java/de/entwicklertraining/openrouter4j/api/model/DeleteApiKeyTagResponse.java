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
public final class DeleteApiKeyTagResponse extends JsonValue {

    private DeleteApiKeyTagResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeleteApiKeyTagResponse of(Object raw) {
        return raw == null ? null : new DeleteApiKeyTagResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "deleted") && Json.has(raw, "removed_from_key_count") && raw != null;
    }

    /**
     * Confirmation that the tag key was deleted
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return get("deleted", Json::bool);
    }

    /**
     * How many API keys carried the tag key and had it removed
     *
     * @return JSON field {@code removed_from_key_count}, {@code null} (a list or map: empty) when absent
     */
    public Long removedFromKeyCount() {
        return get("removed_from_key_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code deleted}. Confirmation that the tag key was deleted */
        public Builder deleted(Boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code deleted}. Confirmation that the tag key was deleted */
        public Builder deleted(boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code removed_from_key_count}. How many API keys carried the tag key and had it removed */
        public Builder removedFromKeyCount(Long value) {
            Json.put(json, "removed_from_key_count", value);
            return this;
        }

        /** Sets {@code removed_from_key_count}. How many API keys carried the tag key and had it removed */
        public Builder removedFromKeyCount(long value) {
            Json.put(json, "removed_from_key_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeleteApiKeyTagResponse build() {

            Json.require(json, "deleted");

            Json.require(json, "removed_from_key_count");

            return of(Json.copy(json));
        }
    }
}
