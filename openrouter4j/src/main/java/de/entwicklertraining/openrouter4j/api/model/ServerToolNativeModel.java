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
public final class ServerToolNativeModel extends JsonValue {

    private ServerToolNativeModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolNativeModel of(Object raw) {
        return raw == null ? null : new ServerToolNativeModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "providers") && Json.has(raw, "slug") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code providers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> providers() {
        return getList("providers", Json.list(Json::string));
    }

    /**
     *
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

        /** Sets {@code providers}.  */
        public Builder providers(List<String> value) {
            Json.put(json, "providers", value);
            return this;
        }

        /** Sets {@code providers}.  */
        public Builder providers(String... values) {
            Json.put(json, "providers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code providers}.  */
        public Builder addProvider(String value) {
            Json.add(json, "providers", value);
            return this;
        }

        /** Sets {@code slug}.  */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolNativeModel build() {

            Json.require(json, "providers");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}
