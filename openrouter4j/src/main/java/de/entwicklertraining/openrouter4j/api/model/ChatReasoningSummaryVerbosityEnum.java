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
public final class ChatReasoningSummaryVerbosityEnum extends JsonValue {
    public static final ChatReasoningSummaryVerbosityEnum AUTO = of("auto");
    public static final ChatReasoningSummaryVerbosityEnum CONCISE = of("concise");
    public static final ChatReasoningSummaryVerbosityEnum DETAILED = of("detailed");

    private ChatReasoningSummaryVerbosityEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatReasoningSummaryVerbosityEnum of(Object raw) {
        return raw == null ? null : new ChatReasoningSummaryVerbosityEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
