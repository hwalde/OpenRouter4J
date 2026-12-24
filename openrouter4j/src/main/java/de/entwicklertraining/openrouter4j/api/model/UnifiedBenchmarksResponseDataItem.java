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
public final class UnifiedBenchmarksResponseDataItem extends JsonValue {

    private UnifiedBenchmarksResponseDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksResponseDataItem of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksResponseDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code UnifiedBenchmarksAAItem} form. */
    public static UnifiedBenchmarksResponseDataItem of(UnifiedBenchmarksAAItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code UnifiedBenchmarksAAItem}, or {@code null} when it has another form */
    public UnifiedBenchmarksAAItem asUnifiedBenchmarksAAItem() {
        return Json.<UnifiedBenchmarksAAItem>as(raw(), UnifiedBenchmarksAAItem::matches, UnifiedBenchmarksAAItem::of);
    }

    /** Creates this value from its {@code UnifiedBenchmarksDAItem} form. */
    public static UnifiedBenchmarksResponseDataItem of(UnifiedBenchmarksDAItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code UnifiedBenchmarksDAItem}, or {@code null} when it has another form */
    public UnifiedBenchmarksDAItem asUnifiedBenchmarksDAItem() {
        return Json.<UnifiedBenchmarksDAItem>as(raw(), UnifiedBenchmarksDAItem::matches, UnifiedBenchmarksDAItem::of);
    }

    /** Creates this value from its {@code UnifiedBenchmarksORItem} form. */
    public static UnifiedBenchmarksResponseDataItem of(UnifiedBenchmarksORItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code UnifiedBenchmarksORItem}, or {@code null} when it has another form */
    public UnifiedBenchmarksORItem asUnifiedBenchmarksORItem() {
        return Json.<UnifiedBenchmarksORItem>as(raw(), UnifiedBenchmarksORItem::matches, UnifiedBenchmarksORItem::of);
    }

    /** Creates this value from its {@code UnifiedBenchmarksSearchItem} form. */
    public static UnifiedBenchmarksResponseDataItem of(UnifiedBenchmarksSearchItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code UnifiedBenchmarksSearchItem}, or {@code null} when it has another form */
    public UnifiedBenchmarksSearchItem asUnifiedBenchmarksSearchItem() {
        return Json.<UnifiedBenchmarksSearchItem>as(raw(), UnifiedBenchmarksSearchItem::matches, UnifiedBenchmarksSearchItem::of);
    }

    /** @return JSON field {@code display_name}, which every form has, or {@code null} when absent */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /** @return JSON field {@code model_permaslug}, which every form has, or {@code null} when absent */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /** @return JSON field {@code source}, which every form has, or {@code null} when absent */
    public String source() {
        return get("source", Json::string);
    }
}
