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
public final class Parameter extends JsonValue {
    public static final Parameter TEMPERATURE = of("temperature");
    public static final Parameter TOP_P = of("top_p");
    public static final Parameter TOP_K = of("top_k");
    public static final Parameter MIN_P = of("min_p");
    public static final Parameter TOP_A = of("top_a");
    public static final Parameter FREQUENCY_PENALTY = of("frequency_penalty");
    public static final Parameter PRESENCE_PENALTY = of("presence_penalty");
    public static final Parameter REPETITION_PENALTY = of("repetition_penalty");
    public static final Parameter MAX_TOKENS = of("max_tokens");
    public static final Parameter MAX_COMPLETION_TOKENS = of("max_completion_tokens");
    public static final Parameter LOGIT_BIAS = of("logit_bias");
    public static final Parameter LOGPROBS = of("logprobs");
    public static final Parameter TOP_LOGPROBS = of("top_logprobs");
    public static final Parameter PREDICTION = of("prediction");
    public static final Parameter SEED = of("seed");
    public static final Parameter RESPONSE_FORMAT = of("response_format");
    public static final Parameter STRUCTURED_OUTPUTS = of("structured_outputs");
    public static final Parameter STRICT_TOOL_SCHEMAS = of("strict_tool_schemas");
    public static final Parameter STOP = of("stop");
    public static final Parameter TOOLS = of("tools");
    public static final Parameter TOOL_CHOICE = of("tool_choice");
    public static final Parameter PARALLEL_TOOL_CALLS = of("parallel_tool_calls");
    public static final Parameter INCLUDE_REASONING = of("include_reasoning");
    public static final Parameter REASONING = of("reasoning");
    public static final Parameter REASONING_EFFORT = of("reasoning_effort");
    public static final Parameter WEB_SEARCH_OPTIONS = of("web_search_options");
    public static final Parameter VERBOSITY = of("verbosity");

    private Parameter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Parameter of(Object raw) {
        return raw == null ? null : new Parameter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
