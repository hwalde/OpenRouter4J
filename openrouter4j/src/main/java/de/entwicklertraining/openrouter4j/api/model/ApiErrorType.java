package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Canonical OpenRouter error type, stable across all API formats
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ApiErrorType extends JsonValue {
    public static final ApiErrorType CONTEXT_LENGTH_EXCEEDED = of("context_length_exceeded");
    public static final ApiErrorType MAX_TOKENS_EXCEEDED = of("max_tokens_exceeded");
    public static final ApiErrorType TOKEN_LIMIT_EXCEEDED = of("token_limit_exceeded");
    public static final ApiErrorType STRING_TOO_LONG = of("string_too_long");
    public static final ApiErrorType AUTHENTICATION = of("authentication");
    public static final ApiErrorType PERMISSION_DENIED = of("permission_denied");
    public static final ApiErrorType PAYMENT_REQUIRED = of("payment_required");
    public static final ApiErrorType RATE_LIMIT_EXCEEDED = of("rate_limit_exceeded");
    public static final ApiErrorType PROVIDER_OVERLOADED = of("provider_overloaded");
    public static final ApiErrorType PROVIDER_UNAVAILABLE = of("provider_unavailable");
    public static final ApiErrorType INVALID_REQUEST = of("invalid_request");
    public static final ApiErrorType INVALID_PROMPT = of("invalid_prompt");
    public static final ApiErrorType NOT_FOUND = of("not_found");
    public static final ApiErrorType PRECONDITION_FAILED = of("precondition_failed");
    public static final ApiErrorType PAYLOAD_TOO_LARGE = of("payload_too_large");
    public static final ApiErrorType UNPROCESSABLE = of("unprocessable");
    public static final ApiErrorType CONTENT_POLICY_VIOLATION = of("content_policy_violation");
    public static final ApiErrorType REFUSAL = of("refusal");
    public static final ApiErrorType INVALID_IMAGE = of("invalid_image");
    public static final ApiErrorType IMAGE_TOO_LARGE = of("image_too_large");
    public static final ApiErrorType IMAGE_TOO_SMALL = of("image_too_small");
    public static final ApiErrorType UNSUPPORTED_IMAGE_FORMAT = of("unsupported_image_format");
    public static final ApiErrorType IMAGE_NOT_FOUND = of("image_not_found");
    public static final ApiErrorType IMAGE_DOWNLOAD_FAILED = of("image_download_failed");
    public static final ApiErrorType SERVER = of("server");
    public static final ApiErrorType TIMEOUT = of("timeout");
    public static final ApiErrorType UNMAPPED = of("unmapped");

    private ApiErrorType(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ApiErrorType of(Object raw) {
        return raw == null ? null : new ApiErrorType(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
