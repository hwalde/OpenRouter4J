package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Concrete model targeted by this tilde-latest alias, when applicable
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelAliasTarget extends JsonValue {

    private ModelAliasTarget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAliasTarget of(Object raw) {
        return raw == null ? null : new ModelAliasTarget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "slug") && raw != null;
    }

    /**
     * Human-readable name of the concrete model targeted by this alias
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Routable model ID of the concrete target, matching that model row's id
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

        /** Sets {@code name}. Human-readable name of the concrete model targeted by this alias */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code slug}. Routable model ID of the concrete target, matching that model row's id */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAliasTarget build() {

            Json.require(json, "name");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}
