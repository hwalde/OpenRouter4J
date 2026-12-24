package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Captured stdout and stderr for one command of a shell call, with its exit or timeout outcome.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellCallOutputContent extends JsonValue {

    private ShellCallOutputContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellCallOutputContent of(Object raw) {
        return raw == null ? null : new ShellCallOutputContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "outcome") && Json.has(raw, "stderr") && Json.has(raw, "stdout") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code outcome}, {@code null} (a list or map: empty) when absent
     */
    public ShellCallOutputContentOutcome outcome() {
        return get("outcome", ShellCallOutputContentOutcome::of);
    }

    /**
     *
     *
     * @return JSON field {@code stderr}, {@code null} (a list or map: empty) when absent
     */
    public String stderr() {
        return get("stderr", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code stdout}, {@code null} (a list or map: empty) when absent
     */
    public String stdout() {
        return get("stdout", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(ShellCallOutputContentOutcome value) {
            Json.put(json, "outcome", value);
            return this;
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(ShellCallOutputContentOutcomeExit value) {
            Json.put(json, "outcome", ShellCallOutputContentOutcome.of(value));
            return this;
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(ShellCallOutputContentOutcomeTimeout value) {
            Json.put(json, "outcome", ShellCallOutputContentOutcome.of(value));
            return this;
        }

        /** Sets {@code stderr}.  */
        public Builder stderr(String value) {
            Json.put(json, "stderr", value);
            return this;
        }

        /** Sets {@code stdout}.  */
        public Builder stdout(String value) {
            Json.put(json, "stdout", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ShellCallOutputContent build() {

            Json.require(json, "outcome");

            Json.require(json, "stderr");

            Json.require(json, "stdout");

            return of(Json.copy(json));
        }
    }
}
