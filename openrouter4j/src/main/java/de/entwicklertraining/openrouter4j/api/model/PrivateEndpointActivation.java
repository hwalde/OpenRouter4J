package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Validate and activate in the same call. On a failed validation the draft is kept and returned with a 422, so fix it and call `/validate` and `/activate` instead of creating it again.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointActivation extends JsonValue {

    private PrivateEndpointActivation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointActivation of(Object raw) {
        return raw == null ? null : new PrivateEndpointActivation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Workspace whose BYOK credential is used for the live validation call. The workspace must belong to your account.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code workspace_id}. Workspace whose BYOK credential is used for the live validation call. The workspace must belong to your account. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointActivation build() {

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
