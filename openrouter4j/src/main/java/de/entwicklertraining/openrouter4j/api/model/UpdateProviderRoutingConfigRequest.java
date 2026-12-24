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
public final class UpdateProviderRoutingConfigRequest extends JsonValue {

    private UpdateProviderRoutingConfigRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequest of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear.
     *
     * @return JSON field {@code default}, {@code null} (a list or map: empty) when absent
     */
    public List<UpdateProviderRoutingConfigRequestDefaultItem> default_() {
        return getList("default", Json.list(UpdateProviderRoutingConfigRequestDefaultItem::of));
    }

    /**
     * Per-model provider lists keyed by model permaslug. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Replaces the entire models map when sent. Omit to keep the current value. Send null to clear all per-model lists.
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, List<UpdateProviderRoutingConfigRequestModelsValueItem>> models() {
        return getMap("models", Json.map(Json.list(UpdateProviderRoutingConfigRequestModelsValueItem::of)));
    }

    /**
     *
     *
     * @return JSON field {@code request_overrides}, {@code null} (a list or map: empty) when absent
     */
    public UpdateProviderRoutingConfigRequestRequestOverrides requestOverrides() {
        return get("request_overrides", UpdateProviderRoutingConfigRequestRequestOverrides::of);
    }

    /**
     * Optional concurrency timestamp from a prior read. When sent, the update returns 409 Conflict if the stored configuration changed.
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder default_(List<UpdateProviderRoutingConfigRequestDefaultItem> value) {
            Json.put(json, "default", value);
            return this;
        }

        /** Sets {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder default_(UpdateProviderRoutingConfigRequestDefaultItem... values) {
            Json.put(json, "default", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItem value) {
            Json.add(json, "default", value);
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItemWithProvider value) {
            Json.add(json, "default", UpdateProviderRoutingConfigRequestDefaultItem.of(value));
            return this;
        }

        /** Adds one entry to {@code default}. Ordered default provider list and optional traffic splits. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Omit to keep the current value. Send null to clear. */
        public Builder addDefault_(UpdateProviderRoutingConfigRequestDefaultItemWithSplit value) {
            Json.add(json, "default", UpdateProviderRoutingConfigRequestDefaultItem.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default}. */
        public Builder default_Null() {
            json.put("default", JSONObject.NULL);
            return this;
        }

        /** Sets {@code models}. Per-model provider lists keyed by model permaslug. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Replaces the entire models map when sent. Omit to keep the current value. Send null to clear all per-model lists. */
        public Builder models(Map<String, List<UpdateProviderRoutingConfigRequestModelsValueItem>> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Adds one entry to {@code models}. Per-model provider lists keyed by model permaslug. Each list holds at most 8 routes (counting every split member), and split shares must total 100. Replaces the entire models map when sent. Omit to keep the current value. Send null to clear all per-model lists. */
        public Builder addModel(String key, List<UpdateProviderRoutingConfigRequestModelsValueItem> value) {
            Json.entry(json, "models", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code models}. */
        public Builder modelsNull() {
            json.put("models", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(UpdateProviderRoutingConfigRequestRequestOverrides value) {
            Json.put(json, "request_overrides", value);
            return this;
        }

        /** Sets {@code request_overrides}.  */
        public Builder requestOverrides(UnaryOperator<UpdateProviderRoutingConfigRequestRequestOverrides.Builder> spec) {
            Json.put(json, "request_overrides", spec.apply(UpdateProviderRoutingConfigRequestRequestOverrides.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_overrides}. */
        public Builder requestOverridesNull() {
            json.put("request_overrides", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}. Optional concurrency timestamp from a prior read. When sent, the update returns 409 Conflict if the stored configuration changed. */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateProviderRoutingConfigRequest build() {

            return of(Json.copy(json));
        }
    }
}
