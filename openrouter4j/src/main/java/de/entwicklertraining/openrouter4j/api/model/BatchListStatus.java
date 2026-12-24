package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A batch status that is durably represented by the list data source. `finalizing` and `cancelling` are not accepted because stored jobs collapse those phases into `in_progress`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchListStatus extends JsonValue {
    public static final BatchListStatus VALIDATING = of("validating");
    public static final BatchListStatus IN_PROGRESS = of("in_progress");
    public static final BatchListStatus COMPLETED = of("completed");
    public static final BatchListStatus FAILED = of("failed");
    public static final BatchListStatus EXPIRED = of("expired");
    public static final BatchListStatus CANCELLED = of("cancelled");

    private BatchListStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchListStatus of(Object raw) {
        return raw == null ? null : new BatchListStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
