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
public final class OutputItemApplyPatchCallOperation extends JsonValue {

    private OutputItemApplyPatchCallOperation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemApplyPatchCallOperation of(Object raw) {
        return raw == null ? null : new OutputItemApplyPatchCallOperation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ApplyPatchCreateFileOperation} form. */
    public static OutputItemApplyPatchCallOperation of(ApplyPatchCreateFileOperation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCreateFileOperation}, or {@code null} when it has another form */
    public ApplyPatchCreateFileOperation asApplyPatchCreateFileOperation() {
        return Json.<ApplyPatchCreateFileOperation>as(raw(), ApplyPatchCreateFileOperation::matches, ApplyPatchCreateFileOperation::of);
    }

    /** Creates this value from its {@code ApplyPatchUpdateFileOperation} form. */
    public static OutputItemApplyPatchCallOperation of(ApplyPatchUpdateFileOperation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchUpdateFileOperation}, or {@code null} when it has another form */
    public ApplyPatchUpdateFileOperation asApplyPatchUpdateFileOperation() {
        return Json.<ApplyPatchUpdateFileOperation>as(raw(), ApplyPatchUpdateFileOperation::matches, ApplyPatchUpdateFileOperation::of);
    }

    /** Creates this value from its {@code ApplyPatchDeleteFileOperation} form. */
    public static OutputItemApplyPatchCallOperation of(ApplyPatchDeleteFileOperation value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchDeleteFileOperation}, or {@code null} when it has another form */
    public ApplyPatchDeleteFileOperation asApplyPatchDeleteFileOperation() {
        return Json.<ApplyPatchDeleteFileOperation>as(raw(), ApplyPatchDeleteFileOperation::matches, ApplyPatchDeleteFileOperation::of);
    }

    /** @return JSON field {@code path}, which every form has, or {@code null} when absent */
    public String path() {
        return get("path", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
