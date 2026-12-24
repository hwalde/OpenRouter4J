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
public final class ResponseIncludesEnum extends JsonValue {
    public static final ResponseIncludesEnum FILE_SEARCH_CALL_RESULTS = of("file_search_call.results");
    public static final ResponseIncludesEnum MESSAGE_INPUT_IMAGE_IMAGE_URL = of("message.input_image.image_url");
    public static final ResponseIncludesEnum COMPUTER_CALL_OUTPUT_OUTPUT_IMAGE_URL = of("computer_call_output.output.image_url");
    public static final ResponseIncludesEnum REASONING_ENCRYPTED_CONTENT = of("reasoning.encrypted_content");
    public static final ResponseIncludesEnum OUTPUT_ENCRYPTED_CONTENT = of("output.encrypted_content");
    public static final ResponseIncludesEnum CODE_INTERPRETER_CALL_OUTPUTS = of("code_interpreter_call.outputs");
    public static final ResponseIncludesEnum WEB_SEARCH_CALL_RESULTS = of("web_search_call.results");
    public static final ResponseIncludesEnum WEB_SEARCH_CALL_ACTION_SOURCES = of("web_search_call.action.sources");
    public static final ResponseIncludesEnum MESSAGE_OUTPUT_TEXT_LOGPROBS = of("message.output_text.logprobs");

    private ResponseIncludesEnum(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponseIncludesEnum of(Object raw) {
        return raw == null ? null : new ResponseIncludesEnum(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
