package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for the openrouter:bash server tool
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BashServerToolConfig extends JsonValue {

    private BashServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BashServerToolConfig of(Object raw) {
        return raw == null ? null : new BashServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public BashServerToolEngine engine() {
        return get("engine", BashServerToolEngine::of);
    }

    /**
     *
     *
     * @return JSON field {@code environment}, {@code null} (a list or map: empty) when absent
     */
    public BashServerToolEnvironment environment() {
        return get("environment", BashServerToolEnvironment::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code engine}.  */
        public Builder engine(BashServerToolEngine value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", BashServerToolEngine.of(value));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(BashServerToolEnvironment value) {
            Json.put(json, "environment", value);
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ContainerAutoEnvironment value) {
            Json.put(json, "environment", BashServerToolEnvironment.of(value));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ContainerReferenceEnvironment value) {
            Json.put(json, "environment", BashServerToolEnvironment.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BashServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}
