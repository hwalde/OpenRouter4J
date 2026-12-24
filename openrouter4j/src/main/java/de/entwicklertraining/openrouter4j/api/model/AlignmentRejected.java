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
public final class AlignmentRejected extends JsonValue {

    private AlignmentRejected(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentRejected of(Object raw) {
        return raw == null ? null : new AlignmentRejected(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AlignmentChatRejected} form. */
    public static AlignmentRejected of(AlignmentChatRejected value) {
        return of((Object) value);
    }

    /** @return this value as {@code AlignmentChatRejected}, or {@code null} when it has another form */
    public AlignmentChatRejected asAlignmentChatRejected() {
        return Json.<AlignmentChatRejected>as(raw(), AlignmentChatRejected::matches, AlignmentChatRejected::of);
    }

    /** Creates this value from its {@code List<AlignmentResponsesRejectedItem>} form. */
    public static AlignmentRejected ofListAlignmentResponsesRejectedItem(List<AlignmentResponsesRejectedItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AlignmentResponsesRejectedItem>}, or {@code null} when it has another form */
    public List<AlignmentResponsesRejectedItem> asListAlignmentResponsesRejectedItem() {
        return Json.<List<AlignmentResponsesRejectedItem>>as(raw(), Json.isList(AlignmentResponsesRejectedItem::matches), Json.list(AlignmentResponsesRejectedItem::of));
    }
}
