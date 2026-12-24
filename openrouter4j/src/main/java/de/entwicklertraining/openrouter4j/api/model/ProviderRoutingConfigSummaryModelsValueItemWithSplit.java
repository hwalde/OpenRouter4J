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
public final class ProviderRoutingConfigSummaryModelsValueItemWithSplit extends JsonValue {

    private ProviderRoutingConfigSummaryModelsValueItemWithSplit(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingConfigSummaryModelsValueItemWithSplit of(Object raw) {
        return raw == null ? null : new ProviderRoutingConfigSummaryModelsValueItemWithSplit(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "split") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code split}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem> split() {
        return getList("split", Json.list(ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code split}.  */
        public Builder split(List<ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem> value) {
            Json.put(json, "split", value);
            return this;
        }

        /** Sets {@code split}.  */
        public Builder split(ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem... values) {
            Json.put(json, "split", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code split}.  */
        public Builder addSplit(ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem value) {
            Json.add(json, "split", value);
            return this;
        }

        /** Adds one entry to {@code split}.  */
        public Builder addSplit(UnaryOperator<ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem.Builder> spec) {
            Json.add(json, "split", spec.apply(ProviderRoutingConfigSummaryModelsValueItemWithSplitSplitItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingConfigSummaryModelsValueItemWithSplit build() {

            Json.require(json, "split");

            return of(Json.copy(json));
        }
    }
}
