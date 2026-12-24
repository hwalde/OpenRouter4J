package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A custom regex content filter, with whether inference enforces it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterReadEntry extends JsonValue {

    private ContentFilterReadEntry(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterReadEntry of(Object raw) {
        return raw == null ? null : new ContentFilterReadEntry(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "pattern") && Json.has(raw, "is_enforced") && raw != null;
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

    /**
     * Whether inference applies this pattern. False for a pattern saved before pattern validation that is too complex to run safely; it is kept but skipped until replaced.
     *
     * @return JSON field {@code is_enforced}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isEnforced() {
        return get("is_enforced", Json::bool);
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

        /** Sets {@code is_enforced}. Whether inference applies this pattern. False for a pattern saved before pattern validation that is too complex to run safely; it is kept but skipped until replaced. */
        public Builder isEnforced(Boolean value) {
            Json.put(json, "is_enforced", value);
            return this;
        }

        /** Sets {@code is_enforced}. Whether inference applies this pattern. False for a pattern saved before pattern validation that is too complex to run safely; it is kept but skipped until replaced. */
        public Builder isEnforced(boolean value) {
            Json.put(json, "is_enforced", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContentFilterReadEntry build() {

            Json.require(json, "action");

            Json.require(json, "pattern");

            Json.require(json, "is_enforced");

            return of(Json.copy(json));
        }
    }
}
