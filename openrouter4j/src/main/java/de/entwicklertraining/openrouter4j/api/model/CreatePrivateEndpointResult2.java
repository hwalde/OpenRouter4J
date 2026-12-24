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
public final class CreatePrivateEndpointResult2 extends JsonValue {

    private CreatePrivateEndpointResult2(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointResult2 of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointResult2(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CreatePrivateEndpointValidationFailedResponse} form. */
    public static CreatePrivateEndpointResult2 of(CreatePrivateEndpointValidationFailedResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreatePrivateEndpointValidationFailedResponse}, or {@code null} when it has another form */
    public CreatePrivateEndpointValidationFailedResponse asCreatePrivateEndpointValidationFailedResponse() {
        return Json.<CreatePrivateEndpointValidationFailedResponse>as(raw(), CreatePrivateEndpointValidationFailedResponse::matches, CreatePrivateEndpointValidationFailedResponse::of);
    }

    /** Creates this value from its {@code UnprocessableEntityResponse} form. */
    public static CreatePrivateEndpointResult2 of(UnprocessableEntityResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code UnprocessableEntityResponse}, or {@code null} when it has another form */
    public UnprocessableEntityResponse asUnprocessableEntityResponse() {
        return Json.<UnprocessableEntityResponse>as(raw(), UnprocessableEntityResponse::matches, UnprocessableEntityResponse::of);
    }
}
