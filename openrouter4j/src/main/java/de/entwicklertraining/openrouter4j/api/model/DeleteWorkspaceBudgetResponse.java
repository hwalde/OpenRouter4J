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
public final class DeleteWorkspaceBudgetResponse extends JsonValue {

    private DeleteWorkspaceBudgetResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeleteWorkspaceBudgetResponse of(Object raw) {
        return raw == null ? null : new DeleteWorkspaceBudgetResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "deleted") && raw != null;
    }

    /**
     * Confirmation that the budget was deleted (or did not exist)
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return get("deleted", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code deleted}. Confirmation that the budget was deleted (or did not exist) */
        public Builder deleted(Boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets {@code deleted}. Confirmation that the budget was deleted (or did not exist) */
        public Builder deleted(boolean value) {
            Json.put(json, "deleted", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeleteWorkspaceBudgetResponse build() {

            Json.require(json, "deleted");

            return of(Json.copy(json));
        }
    }
}
