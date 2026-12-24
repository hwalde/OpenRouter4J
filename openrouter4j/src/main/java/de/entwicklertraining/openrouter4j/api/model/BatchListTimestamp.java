package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Only include batches created strictly after this timestamp.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchListTimestamp extends JsonValue {

    private BatchListTimestamp(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchListTimestamp of(Object raw) {
        return raw == null ? null : new BatchListTimestamp(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static BatchListTimestamp of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code BatchListTimestampObject} form. */
    public static BatchListTimestamp of(BatchListTimestampObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchListTimestampObject}, or {@code null} when it has another form */
    public BatchListTimestampObject asBatchListTimestampObject() {
        return Json.<BatchListTimestampObject>as(raw(), BatchListTimestampObject::matches, BatchListTimestampObject::of);
    }
}
