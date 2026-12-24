package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Who runs the tool call: the model provider during inference (`provider`), OpenRouter (`openrouter`), or the caller's application after the call is returned (`client`).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ServerToolExecutedBy extends JsonValue {
    public static final ServerToolExecutedBy PROVIDER = of("provider");
    public static final ServerToolExecutedBy OPENROUTER = of("openrouter");
    public static final ServerToolExecutedBy CLIENT = of("client");

    private ServerToolExecutedBy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolExecutedBy of(Object raw) {
        return raw == null ? null : new ServerToolExecutedBy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
