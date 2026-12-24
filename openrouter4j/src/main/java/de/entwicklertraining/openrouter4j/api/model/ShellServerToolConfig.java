package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for the openrouter:shell server tool
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellServerToolConfig extends JsonValue {

    private ShellServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellServerToolConfig of(Object raw) {
        return raw == null ? null : new ShellServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code engine}, {@code null} (a list or map: empty) when absent
     */
    public ShellServerToolEngine engine() {
        return get("engine", ShellServerToolEngine::of);
    }

    /**
     *
     *
     * @return JSON field {@code environment}, {@code null} (a list or map: empty) when absent
     */
    public ShellServerToolEnvironment environment() {
        return get("environment", ShellServerToolEnvironment::of);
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
        public Builder engine(ShellServerToolEngine value) {
            Json.put(json, "engine", value);
            return this;
        }

        /** Sets {@code engine}.  */
        public Builder engine(String value) {
            Json.put(json, "engine", ShellServerToolEngine.of(value));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ShellServerToolEnvironment value) {
            Json.put(json, "environment", value);
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ContainerAutoEnvironment value) {
            Json.put(json, "environment", ShellServerToolEnvironment.of(value));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ContainerReferenceEnvironment value) {
            Json.put(json, "environment", ShellServerToolEnvironment.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ShellServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}
