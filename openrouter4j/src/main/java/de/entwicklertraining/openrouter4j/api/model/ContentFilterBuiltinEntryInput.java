package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A builtin content filter entry for create/update requests. Labels are system-assigned and cannot be set by the caller.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterBuiltinEntryInput extends JsonValue {

    private ContentFilterBuiltinEntryInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterBuiltinEntryInput of(Object raw) {
        return raw == null ? null : new ContentFilterBuiltinEntryInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "slug") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public ContentFilterBuiltinAction action() {
        return get("action", ContentFilterBuiltinAction::of);
    }

    /**
     * Deprecated: labels are system-assigned and cannot be set by the caller. Accepted for backward compatibility but silently ignored.
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String label() {
        return get("label", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scan_scope}, {@code null} (a list or map: empty) when absent
     */
    public PromptInjectionScanScope scanScope() {
        return get("scan_scope", PromptInjectionScanScope::of);
    }

    /**
     *
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public ContentFilterBuiltinSlug slug() {
        return get("slug", ContentFilterBuiltinSlug::of);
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
        public Builder action(ContentFilterBuiltinAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", ContentFilterBuiltinAction.of(value));
            return this;
        }

        /** Sets {@code label}. Deprecated: labels are system-assigned and cannot be set by the caller. Accepted for backward compatibility but silently ignored. */
        @Deprecated
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sets {@code scan_scope}.  */
        public Builder scanScope(PromptInjectionScanScope value) {
            Json.put(json, "scan_scope", value);
            return this;
        }

        /** Sets {@code scan_scope}.  */
        public Builder scanScope(String value) {
            Json.put(json, "scan_scope", PromptInjectionScanScope.of(value));
            return this;
        }

        /** Sets {@code slug}.  */
        public Builder slug(ContentFilterBuiltinSlug value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets {@code slug}.  */
        public Builder slug(String value) {
            Json.put(json, "slug", ContentFilterBuiltinSlug.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContentFilterBuiltinEntryInput build() {

            Json.require(json, "action");

            Json.require(json, "slug");

            return of(Json.copy(json));
        }
    }
}
