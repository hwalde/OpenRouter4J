package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A chat request parameter the endpoint accepts.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointDeclaredParameter extends JsonValue {
    public static final PrivateEndpointDeclaredParameter TEMPERATURE = of("temperature");
    public static final PrivateEndpointDeclaredParameter TOP_P = of("top_p");
    public static final PrivateEndpointDeclaredParameter TOP_K = of("top_k");
    public static final PrivateEndpointDeclaredParameter MIN_P = of("min_p");
    public static final PrivateEndpointDeclaredParameter TOP_A = of("top_a");
    public static final PrivateEndpointDeclaredParameter FREQUENCY_PENALTY = of("frequency_penalty");
    public static final PrivateEndpointDeclaredParameter PRESENCE_PENALTY = of("presence_penalty");
    public static final PrivateEndpointDeclaredParameter REPETITION_PENALTY = of("repetition_penalty");
    public static final PrivateEndpointDeclaredParameter MAX_TOKENS = of("max_tokens");
    public static final PrivateEndpointDeclaredParameter MAX_COMPLETION_TOKENS = of("max_completion_tokens");
    public static final PrivateEndpointDeclaredParameter LOGIT_BIAS = of("logit_bias");
    public static final PrivateEndpointDeclaredParameter LOGPROBS = of("logprobs");
    public static final PrivateEndpointDeclaredParameter TOP_LOGPROBS = of("top_logprobs");
    public static final PrivateEndpointDeclaredParameter PREDICTION = of("prediction");
    public static final PrivateEndpointDeclaredParameter SEED = of("seed");
    public static final PrivateEndpointDeclaredParameter RESPONSE_FORMAT = of("response_format");
    public static final PrivateEndpointDeclaredParameter STRUCTURED_OUTPUTS = of("structured_outputs");
    public static final PrivateEndpointDeclaredParameter STRICT_TOOL_SCHEMAS = of("strict_tool_schemas");
    public static final PrivateEndpointDeclaredParameter STOP = of("stop");
    public static final PrivateEndpointDeclaredParameter TOOLS = of("tools");
    public static final PrivateEndpointDeclaredParameter TOOL_CHOICE = of("tool_choice");
    public static final PrivateEndpointDeclaredParameter PARALLEL_TOOL_CALLS = of("parallel_tool_calls");
    public static final PrivateEndpointDeclaredParameter REASONING = of("reasoning");
    public static final PrivateEndpointDeclaredParameter REASONING_EFFORT = of("reasoning_effort");
    public static final PrivateEndpointDeclaredParameter WEB_SEARCH_OPTIONS = of("web_search_options");
    public static final PrivateEndpointDeclaredParameter VERBOSITY = of("verbosity");

    private PrivateEndpointDeclaredParameter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointDeclaredParameter of(Object raw) {
        return raw == null ? null : new PrivateEndpointDeclaredParameter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
