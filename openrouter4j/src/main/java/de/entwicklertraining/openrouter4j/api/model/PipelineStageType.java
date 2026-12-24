package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Categorical kind of a pipeline stage. Multiple plugins can share a type (e.g. all guardrail-level plugins emit `guardrail`); the `name` field disambiguates which plugin emitted it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PipelineStageType extends JsonValue {
    public static final PipelineStageType GUARDRAIL = of("guardrail");
    public static final PipelineStageType PLUGIN = of("plugin");
    public static final PipelineStageType SERVER_TOOLS = of("server_tools");
    public static final PipelineStageType RESPONSE_HEALING = of("response_healing");
    public static final PipelineStageType CONTEXT_COMPRESSION = of("context_compression");

    private PipelineStageType(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PipelineStageType of(Object raw) {
        return raw == null ? null : new PipelineStageType(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
