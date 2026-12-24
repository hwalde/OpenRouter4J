package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The builtin filter identifier
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContentFilterBuiltinSlug extends JsonValue {
    public static final ContentFilterBuiltinSlug EMAIL = of("email");
    public static final ContentFilterBuiltinSlug PHONE = of("phone");
    public static final ContentFilterBuiltinSlug SSN = of("ssn");
    public static final ContentFilterBuiltinSlug CREDIT_CARD = of("credit-card");
    public static final ContentFilterBuiltinSlug IP_ADDRESS = of("ip-address");
    public static final ContentFilterBuiltinSlug SECRETS = of("secrets");
    public static final ContentFilterBuiltinSlug PERSON_NAME = of("person-name");
    public static final ContentFilterBuiltinSlug ADDRESS = of("address");
    public static final ContentFilterBuiltinSlug REGEX_PROMPT_INJECTION = of("regex-prompt-injection");

    private ContentFilterBuiltinSlug(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentFilterBuiltinSlug of(Object raw) {
        return raw == null ? null : new ContentFilterBuiltinSlug(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
