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
public final class UpdateProviderRoutingConfigRequestDefaultItemWithSplit extends JsonValue {

    private UpdateProviderRoutingConfigRequestDefaultItemWithSplit(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestDefaultItemWithSplit of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestDefaultItemWithSplit(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code split}, or {@code null} when absent
     */
    public List<UpdateProviderRoutingConfigRequestDefaultItemWithSplitSplitItem> split() {
        return get("split", Json.list(UpdateProviderRoutingConfigRequestDefaultItemWithSplitSplitItem::of));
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
        public Builder split(List<UpdateProviderRoutingConfigRequestDefaultItemWithSplitSplitItem> value) {
            Json.put(json, "split", value);
            return this;
        }

        /** Sets {@code split}.  */
        public Builder split(UpdateProviderRoutingConfigRequestDefaultItemWithSplitSplitItem... values) {
            Json.put(json, "split", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateProviderRoutingConfigRequestDefaultItemWithSplit build() {

            Json.require(json, "split");

            return of(json);
        }
    }
}
