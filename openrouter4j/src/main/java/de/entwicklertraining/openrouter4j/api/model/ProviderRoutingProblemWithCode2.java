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
public final class ProviderRoutingProblemWithCode2 extends JsonValue {

    private ProviderRoutingProblemWithCode2(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingProblemWithCode2 of(Object raw) {
        return raw == null ? null : new ProviderRoutingProblemWithCode2(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "code", "endpoint_not_found") && raw != null;
    }

    /**
     * The provider has no live endpoint for this entry type.
     *
     * @return JSON field {@code code}, {@code null} (a list or map: empty) when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code entry}, {@code null} (a list or map: empty) when absent
     */
    public ProviderRoutingProblemWithCode2Entry entry() {
        return get("entry", ProviderRoutingProblemWithCode2Entry::of);
    }

    /**
     *
     *
     * @return JSON field {@code list}, {@code null} (a list or map: empty) when absent
     */
    public ProviderRoutingListRef list() {
        return get("list", ProviderRoutingListRef::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("code", "endpoint_not_found");
        }

        /** Sets {@code code}. The provider has no live endpoint for this entry type. */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code entry}.  */
        public Builder entry(ProviderRoutingProblemWithCode2Entry value) {
            Json.put(json, "entry", value);
            return this;
        }

        /** Sets {@code entry}.  */
        public Builder entry(UnaryOperator<ProviderRoutingProblemWithCode2Entry.Builder> spec) {
            Json.put(json, "entry", spec.apply(ProviderRoutingProblemWithCode2Entry.builder()).build());
            return this;
        }

        /** Sets {@code list}.  */
        public Builder list(ProviderRoutingListRef value) {
            Json.put(json, "list", value);
            return this;
        }

        /** Sets {@code list}.  */
        public Builder list(ProviderRoutingListRefWithLevel value) {
            Json.put(json, "list", ProviderRoutingListRef.of(value));
            return this;
        }

        /** Sets {@code list}.  */
        public Builder list(ProviderRoutingListRefWithKey value) {
            Json.put(json, "list", ProviderRoutingListRef.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderRoutingProblemWithCode2 build() {

            Json.require(json, "code");

            Json.require(json, "entry");

            Json.require(json, "list");

            return of(Json.copy(json));
        }
    }
}
