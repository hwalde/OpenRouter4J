package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Outcome for one deletion target: `deleted` (removed), `unsupported` (the provider has no batch-delete API; supported file cleanup still runs), or `not_applicable` (the batch never reached that target).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchDeletionOutcome extends JsonValue {
    public static final BatchDeletionOutcome DELETED = of("deleted");
    public static final BatchDeletionOutcome UNSUPPORTED = of("unsupported");
    public static final BatchDeletionOutcome NOT_APPLICABLE = of("not_applicable");

    private BatchDeletionOutcome(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchDeletionOutcome of(Object raw) {
        return raw == null ? null : new BatchDeletionOutcome(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
