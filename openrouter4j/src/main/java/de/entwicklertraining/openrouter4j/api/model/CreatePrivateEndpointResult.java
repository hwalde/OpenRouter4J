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
public final class CreatePrivateEndpointResult extends JsonValue {

    private CreatePrivateEndpointResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointResult of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CreatePrivateEndpointValidationFailedResponse} form. */
    public static CreatePrivateEndpointResult of(CreatePrivateEndpointValidationFailedResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreatePrivateEndpointValidationFailedResponse}, or {@code null} when it has another form */
    public CreatePrivateEndpointValidationFailedResponse asCreatePrivateEndpointValidationFailedResponse() {
        return Json.<CreatePrivateEndpointValidationFailedResponse>as(raw(), CreatePrivateEndpointValidationFailedResponse::matches, CreatePrivateEndpointValidationFailedResponse::of);
    }

    /** Creates this value from its {@code NotFoundResponse} form. */
    public static CreatePrivateEndpointResult of(NotFoundResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code NotFoundResponse}, or {@code null} when it has another form */
    public NotFoundResponse asNotFoundResponse() {
        return Json.<NotFoundResponse>as(raw(), NotFoundResponse::matches, NotFoundResponse::of);
    }
}
