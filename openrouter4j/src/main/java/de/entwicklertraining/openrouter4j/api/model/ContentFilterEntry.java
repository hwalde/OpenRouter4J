package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A custom regex content filter that scans request messages for matching patterns.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterEntry extends JsonValue {

    private ContentFilterEntry(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterEntry of(Object raw) {
        return raw == null ? null : new ContentFilterEntry(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "pattern") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public ContentFilterAction action() {
        return get("action", ContentFilterAction::of);
    }

    /**
     * Optional label used in redaction placeholders or error messages
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
    }

    /**
     * Optional name for this pattern, reported in guardrail events as `custom_patterns_detected` so you can tell which pattern matched. The entity type stays `CUSTOM`. Up to 50 letters, numbers, spaces, underscores, hyphens or periods.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * A regex pattern to match against request content
     *
     * @return JSON field {@code pattern}, {@code null} (a list or map: empty) when absent
     */
    public String pattern() {
        return get("pattern", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code action}.  */
        public Builder action(ContentFilterAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", ContentFilterAction.of(value));
            return this;
        }

        /** Sets {@code label}. Optional label used in redaction placeholders or error messages */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code label}. */
        public Builder labelNull() {
            json.put("label", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Optional name for this pattern, reported in guardrail events as `custom_patterns_detected` so you can tell which pattern matched. The entity type stays `CUSTOM`. Up to 50 letters, numbers, spaces, underscores, hyphens or periods. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code name}. */
        public Builder nameNull() {
            json.put("name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pattern}. A regex pattern to match against request content */
        public Builder pattern(String value) {
            Json.put(json, "pattern", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContentFilterEntry build() {

            Json.require(json, "action");

            Json.require(json, "pattern");

            return of(Json.copy(json));
        }
    }
}
