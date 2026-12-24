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
public final class AlignmentCallRecord extends JsonValue {

    private AlignmentCallRecord(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentCallRecord of(Object raw) {
        return raw == null ? null : new AlignmentCallRecord(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AlignmentAllowedCallRecord} form. */
    public static AlignmentCallRecord of(AlignmentAllowedCallRecord value) {
        return of((Object) value);
    }

    /** @return this value as {@code AlignmentAllowedCallRecord}, or {@code null} when it has another form */
    public AlignmentAllowedCallRecord asAlignmentAllowedCallRecord() {
        return Json.<AlignmentAllowedCallRecord>as(raw(), AlignmentAllowedCallRecord::matches, AlignmentAllowedCallRecord::of);
    }

    /** Creates this value from its {@code AlignmentBlockedCallRecord} form. */
    public static AlignmentCallRecord of(AlignmentBlockedCallRecord value) {
        return of((Object) value);
    }

    /** @return this value as {@code AlignmentBlockedCallRecord}, or {@code null} when it has another form */
    public AlignmentBlockedCallRecord asAlignmentBlockedCallRecord() {
        return Json.<AlignmentBlockedCallRecord>as(raw(), AlignmentBlockedCallRecord::matches, AlignmentBlockedCallRecord::of);
    }

    /** Creates this value from its {@code AlignmentUnavailableCallRecord} form. */
    public static AlignmentCallRecord of(AlignmentUnavailableCallRecord value) {
        return of((Object) value);
    }

    /** @return this value as {@code AlignmentUnavailableCallRecord}, or {@code null} when it has another form */
    public AlignmentUnavailableCallRecord asAlignmentUnavailableCallRecord() {
        return Json.<AlignmentUnavailableCallRecord>as(raw(), AlignmentUnavailableCallRecord::matches, AlignmentUnavailableCallRecord::of);
    }

    /** @return JSON field {@code call}, which every form has, or {@code null} when absent */
    public Long call() {
        return get("call", Json::integer);
    }

    /** @return JSON field {@code outcome}, which every form has, or {@code null} when absent */
    public String outcome() {
        return get("outcome", Json::string);
    }
}
