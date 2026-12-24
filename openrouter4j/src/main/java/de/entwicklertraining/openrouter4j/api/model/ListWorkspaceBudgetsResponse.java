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
public final class ListWorkspaceBudgetsResponse extends JsonValue {

    private ListWorkspaceBudgetsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListWorkspaceBudgetsResponse of(Object raw) {
        return raw == null ? null : new ListWorkspaceBudgetsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * List of budgets configured for the workspace
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<WorkspaceBudget> data() {
        return get("data", Json.list(WorkspaceBudget::of));
    }

    /**
     * Whether BYOK (bring-your-own-key) spend is included when enforcing the workspace's budgets. This is a workspace-wide setting that applies to all budget intervals (daily, weekly, monthly, and lifetime).
     *
     * @return JSON field {@code include_byok_in_budgets}, or {@code null} when absent
     */
    public Boolean includeByokInBudgets() {
        return get("include_byok_in_budgets", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. List of budgets configured for the workspace */
        public Builder data(List<WorkspaceBudget> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of budgets configured for the workspace */
        public Builder data(WorkspaceBudget... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) spend is included when enforcing the workspace's budgets. This is a workspace-wide setting that applies to all budget intervals (daily, weekly, monthly, and lifetime). */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) spend is included when enforcing the workspace's budgets. This is a workspace-wide setting that applies to all budget intervals (daily, weekly, monthly, and lifetime). */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListWorkspaceBudgetsResponse build() {

            Json.require(json, "data");

            return of(json);
        }
    }
}
