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
public final class CreatePrivateEndpointResult3 extends JsonValue {

    private CreatePrivateEndpointResult3(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointResult3 of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointResult3(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CreatePrivateEndpointValidationFailedResponse} form. */
    public static CreatePrivateEndpointResult3 of(CreatePrivateEndpointValidationFailedResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreatePrivateEndpointValidationFailedResponse}, or {@code null} when it has another form */
    public CreatePrivateEndpointValidationFailedResponse asCreatePrivateEndpointValidationFailedResponse() {
        return Json.<CreatePrivateEndpointValidationFailedResponse>as(raw(), CreatePrivateEndpointValidationFailedResponse::matches, CreatePrivateEndpointValidationFailedResponse::of);
    }

    /** Creates this value from its {@code InternalServerResponse} form. */
    public static CreatePrivateEndpointResult3 of(InternalServerResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code InternalServerResponse}, or {@code null} when it has another form */
    public InternalServerResponse asInternalServerResponse() {
        return Json.<InternalServerResponse>as(raw(), InternalServerResponse::matches, InternalServerResponse::of);
    }
}
