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
public final class ProviderRoutingProblemWithCode3 extends JsonValue {

    private ProviderRoutingProblemWithCode3(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingProblemWithCode3 of(Object raw) {
        return raw == null ? null : new ProviderRoutingProblemWithCode3(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "code", "type_not_supported") && raw != null;
    }

    /**
     * The provider does not support this entry type (for example, the provider disables or requires BYOK).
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
    public ProviderRoutingProblemWithCode3Entry entry() {
        return get("entry", ProviderRoutingProblemWithCode3Entry::of);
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
            json.put("code", "type_not_supported");
        }

        /** Sets {@code code}. The provider does not support this entry type (for example, the provider disables or requires BYOK). */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code entry}.  */
        public Builder entry(ProviderRoutingProblemWithCode3Entry value) {
            Json.put(json, "entry", value);
            return this;
        }

        /** Sets {@code entry}.  */
        public Builder entry(UnaryOperator<ProviderRoutingProblemWithCode3Entry.Builder> spec) {
            Json.put(json, "entry", spec.apply(ProviderRoutingProblemWithCode3Entry.builder()).build());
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

        public ProviderRoutingProblemWithCode3 build() {

            Json.require(json, "code");

            Json.require(json, "entry");

            Json.require(json, "list");

            return of(Json.copy(json));
        }
    }
}
