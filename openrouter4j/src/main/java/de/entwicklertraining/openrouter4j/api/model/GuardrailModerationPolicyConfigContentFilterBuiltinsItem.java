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
public final class GuardrailModerationPolicyConfigContentFilterBuiltinsItem extends JsonValue {

    private GuardrailModerationPolicyConfigContentFilterBuiltinsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModerationPolicyConfigContentFilterBuiltinsItem of(Object raw) {
        return raw == null ? null : new GuardrailModerationPolicyConfigContentFilterBuiltinsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "slug") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public String action() {
        return get("action", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scan_scope}, {@code null} (a list or map: empty) when absent
     */
    public String scanScope() {
        return get("scan_scope", Json::string);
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

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code label}.  */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sets {@code scan_scope}.  */
        public Builder scanScope(String value) {
            Json.put(json, "scan_scope", value);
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

        public GuardrailModerationPolicyConfigContentFilterBuiltinsItem build() {

            Json.require(json, "action");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}
