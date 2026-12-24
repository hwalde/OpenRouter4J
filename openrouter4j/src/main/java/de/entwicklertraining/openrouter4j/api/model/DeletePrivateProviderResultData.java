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
public final class DeletePrivateProviderResultData extends JsonValue {

    private DeletePrivateProviderResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeletePrivateProviderResultData of(Object raw) {
        return raw == null ? null : new DeletePrivateProviderResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "slug") && raw != null;
    }

    /**
     * The slug you chose, unique within your account. Use it as `provider_slug` when creating private endpoints and BYOK keys, and in `provider.order`, `only` and `ignore`.
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code slug}. The slug you chose, unique within your account. Use it as `provider_slug` when creating private endpoints and BYOK keys, and in `provider.order`, `only` and `ignore`. */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeletePrivateProviderResultData build() {

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}
