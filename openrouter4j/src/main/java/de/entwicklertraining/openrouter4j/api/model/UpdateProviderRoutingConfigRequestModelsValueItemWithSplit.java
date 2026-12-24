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
public final class UpdateProviderRoutingConfigRequestModelsValueItemWithSplit extends JsonValue {

    private UpdateProviderRoutingConfigRequestModelsValueItemWithSplit(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestModelsValueItemWithSplit of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestModelsValueItemWithSplit(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "split") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code split}, {@code null} (a list or map: empty) when absent
     */
    public List<UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem> split() {
        return getList("split", Json.list(UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem::of));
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
        public Builder split(List<UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem> value) {
            Json.put(json, "split", value);
            return this;
        }

        /** Sets {@code split}.  */
        public Builder split(UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem... values) {
            Json.put(json, "split", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code split}.  */
        public Builder addSplit(UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem value) {
            Json.add(json, "split", value);
            return this;
        }

        /** Adds one entry to {@code split}.  */
        public Builder addSplit(UnaryOperator<UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem.Builder> spec) {
            Json.add(json, "split", spec.apply(UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateProviderRoutingConfigRequestModelsValueItemWithSplit build() {

            Json.require(json, "split");

            return of(Json.copy(json));
        }
    }
}
