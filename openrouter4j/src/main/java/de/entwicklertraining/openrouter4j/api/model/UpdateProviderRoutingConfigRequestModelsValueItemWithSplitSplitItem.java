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
public final class UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem extends JsonValue {

    private UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "public", "byok", "onprem") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code share}, {@code null} (a list or map: empty) when absent
     */
    public Long share() {
        return get("share", Json::integer);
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
        }

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code share}.  */
        public Builder share(Long value) {
            Json.put(json, "share", value);
            return this;
        }

        /** Sets {@code share}.  */
        public Builder share(long value) {
            Json.put(json, "share", value);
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

        public UpdateProviderRoutingConfigRequestModelsValueItemWithSplitSplitItem build() {

            Json.require(json, "provider");

            Json.require(json, "share");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
