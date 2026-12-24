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
public final class OpenAIResponsesResponseStatus extends JsonValue {
    public static final OpenAIResponsesResponseStatus COMPLETED = of("completed");
    public static final OpenAIResponsesResponseStatus INCOMPLETE = of("incomplete");
    public static final OpenAIResponsesResponseStatus IN_PROGRESS = of("in_progress");
    public static final OpenAIResponsesResponseStatus FAILED = of("failed");
    public static final OpenAIResponsesResponseStatus CANCELLED = of("cancelled");
    public static final OpenAIResponsesResponseStatus QUEUED = of("queued");

    private OpenAIResponsesResponseStatus(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesResponseStatus of(Object raw) {
        return raw == null ? null : new OpenAIResponsesResponseStatus(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
