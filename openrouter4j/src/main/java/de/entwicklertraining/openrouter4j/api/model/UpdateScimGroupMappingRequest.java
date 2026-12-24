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
public final class UpdateScimGroupMappingRequest extends JsonValue {

    private UpdateScimGroupMappingRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateScimGroupMappingRequest of(Object raw) {
        return raw == null ? null : new UpdateScimGroupMappingRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "role") && raw != null;
    }

    /**
     * Workspace role granted to members of the SCIM group. `viewer` is read-only for the whole workspace and `restricted_viewer` is read-only for the member’s own activity; both are available only to organizations with viewer roles enabled, and other organizations receive a 403 error.
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code role}. Workspace role granted to members of the SCIM group. `viewer` is read-only for the whole workspace and `restricted_viewer` is read-only for the member’s own activity; both are available only to organizations with viewer roles enabled, and other organizations receive a 403 error. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateScimGroupMappingRequest build() {

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}
