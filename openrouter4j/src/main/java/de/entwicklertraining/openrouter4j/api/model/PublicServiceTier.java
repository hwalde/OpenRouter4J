package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The service tier this endpoint sells, or null for a standard endpoint. The same value whether the provider selects the tier with a request parameter or with a dedicated model id. Always the canonical tier: priority covers the fast request alias and the turbo, highspeed, and prime provider model-id spellings, none of which this field reports.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PublicServiceTier extends JsonValue {
    public static final PublicServiceTier FLEX = of("flex");
    public static final PublicServiceTier PRIORITY = of("priority");
    public static final PublicServiceTier ULTRAFAST = of("ultrafast");

    private PublicServiceTier(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PublicServiceTier of(Object raw) {
        return raw == null ? null : new PublicServiceTier(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
