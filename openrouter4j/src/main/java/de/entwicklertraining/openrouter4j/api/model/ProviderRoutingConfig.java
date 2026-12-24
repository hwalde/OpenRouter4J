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
public final class ProviderRoutingConfig extends JsonValue {

    private ProviderRoutingConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingConfig of(Object raw) {
        return raw == null ? null : new ProviderRoutingConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "default") && Json.has(raw, "id") && Json.has(raw, "models") && Json.has(raw, "request_overrides") && Json.has(raw, "updated_at") && Json.has(raw, "workspace_id") && Json.has(raw, "problems") && Json.has(raw, "problems_truncated") && raw != null;
    }

    /**
     * ISO 8601 timestamp when the API created the configuration.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit.
     *
     * @return JSON field {@code default}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderRoutingConfigSummaryDefaultItem> default_() {
        return getList("default", Json.list(ProviderRoutingConfigSummaryDefaultItem::of));
    }

    /**
     * Unique identifier of the routing configuration
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Per-model provider lists keyed by model permaslug. Empty object when unset. Each list holds at most 8 routes (counting every split member), and split shares must total 100.
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, List<ProviderRoutingConfigSummaryModelsValueItem>> models() {
        return getMap("models", Json.map(Json.list(ProviderRoutingConfigSummaryModelsValueItem::of)));
    }

    /**
     *
     *
     * @return JSON field {@code request_overrides}, {@code null} (a list or map: empty) when absent
     */
    public ProviderRoutingConfigSummaryRequestOverrides requestOverrides() {
        return get("request_overrides", ProviderRoutingConfigSummaryRequestOverrides::of);
    }

    /**
     * ISO 8601 timestamp of the last update. Send this value as updated_at on PATCH or DELETE to enforce optimistic concurrency.
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * Workspace ID for this routing configuration
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    /**
     * Catalog warnings for entries or models that OpenRouter cannot currently route.
     *
     * @return JSON field {@code problems}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderRoutingProblem> problems() {
        return getList("problems", Json.list(ProviderRoutingProblem::of));
    }

    /**
     * True when OpenRouter omitted additional model_not_served warnings beyond the cap.
     *
     * @return JSON field {@code problems_truncated}, {@code null} (a list or map: empty) when absent
     */
    public Boolean problemsTruncated() {
        return get("problems_truncated", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}. ISO 8601 timestamp when the API created the configuration. */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit. */
        public Builder default_(List<ProviderRoutingConfigSummaryDefaultItem> value) {
            Json.put(json, "default", value);
            return this;
        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit. */
        public Builder default_(ProviderRoutingConfigSummaryDefaultItem... values) {
            Json.put(json, "default", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit. */
        public Builder addDefault_(ProviderRoutingConfigSummaryDefaultItem value) {
            Json.add(json, "default", value);
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit. */
        public Builder addDefault_(ProviderRoutingConfigSummaryDefaultItemWithProvider value) {
            Json.add(json, "default", ProviderRoutingConfigSummaryDefaultItem.of(value));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits used when no per-model list matches. Null when unset. Split shares must total 100, and every split member counts toward the 8-route limit. */
        public Builder addDefault_(ProviderRoutingConfigSummaryDefaultItemWithSplit value) {
            Json.add(json, "default", ProviderRoutingConfigSummaryDefaultItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default}. */
        public Builder default_Null() {
            json.put("default", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier of the routing configuration */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code models}. Per-model provider lists keyed by model permaslug. Empty object when unset. Each list holds at most 8 routes (counting every split member), and split shares must total 100. */
        public Builder models(Map<String, List<ProviderRoutingConfigSummaryModelsValueItem>> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Adds one entry to {@code models}. Per-model provider lists keyed by model permaslug. Empty object when unset. Each list holds at most 8 routes (counting every split member), and split shares must total 100. */
        public Builder addModel(String key, List<ProviderRoutingConfigSummaryModelsValueItem> value) {
            Json.entry(json, "models", key, value);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(ProviderRoutingConfigSummaryRequestOverrides value) {
            Json.put(json, "request_overrides", value);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(UnaryOperator<ProviderRoutingConfigSummaryRequestOverrides.Builder> spec) {
            Json.put(json, "request_overrides", spec.apply(ProviderRoutingConfigSummaryRequestOverrides.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_overrides}. */
        public Builder requestOverridesNull() {
            json.put("request_overrides", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of the last update. Send this value as updated_at on PATCH or DELETE to enforce optimistic concurrency. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets {@code workspace_id}. Workspace ID for this routing configuration */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder problems(List<ProviderRoutingProblem> value) {
            Json.put(json, "problems", value);
            return this;
        }

        /** Sets {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder problems(ProviderRoutingProblem... values) {
            Json.put(json, "problems", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblem value) {
            Json.add(json, "problems", value);
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblemWithCode value) {
            Json.add(json, "problems", ProviderRoutingProblem.of(value));
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblemWithCode2 value) {
            Json.add(json, "problems", ProviderRoutingProblem.of(value));
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblemWithCode3 value) {
            Json.add(json, "problems", ProviderRoutingProblem.of(value));
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblemWithCode4 value) {
            Json.add(json, "problems", ProviderRoutingProblem.of(value));
            return this;
        }

        /** Adds one entry to {@code problems}. Catalog warnings for entries or models that OpenRouter cannot currently route. */
        public Builder addProblem(ProviderRoutingProblemWithCode5 value) {
            Json.add(json, "problems", ProviderRoutingProblem.of(value));
            return this;
        }

        /** Sets {@code problems_truncated}. True when OpenRouter omitted additional model_not_served warnings beyond the cap. */
        public Builder problemsTruncated(Boolean value) {
            Json.put(json, "problems_truncated", value);
            return this;
        }

        /** Sets {@code problems_truncated}. True when OpenRouter omitted additional model_not_served warnings beyond the cap. */
        public Builder problemsTruncated(boolean value) {
            Json.put(json, "problems_truncated", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingConfig build() {

            Json.require(json, "created_at");

            Json.require(json, "default");

            Json.require(json, "id");

            Json.require(json, "models");

            Json.require(json, "request_overrides");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_id");

            Json.require(json, "problems");

            Json.require(json, "problems_truncated");

            return of(Json.copy(json));
        }
    }
}
