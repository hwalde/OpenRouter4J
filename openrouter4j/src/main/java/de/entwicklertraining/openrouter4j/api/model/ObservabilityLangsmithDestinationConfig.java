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
public final class ObservabilityLangsmithDestinationConfig extends JsonValue {

    private ObservabilityLangsmithDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityLangsmithDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityLangsmithDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "apiKey") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code apiKey}, {@code null} (a list or map: empty) when absent
     */
    public String apiKey() {
        return get("apiKey", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code endpoint}, {@code null} (a list or map: empty) when absent
     */
    public String endpoint() {
        return get("endpoint", Json::string);
    }

    /**
     * Custom HTTP headers to include in requests to this destination.
     *
     * @return JSON field {@code headers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> headers() {
        return getMap("headers", Json.map(Json::string));
    }

    /**
     * The name for this project, such as pr-openrouter-demo. Defaults to "main" if not set.
     *
     * @return JSON field {@code project}, {@code null} (a list or map: empty) when absent
     */
    public String project() {
        return get("project", Json::string);
    }

    /**
     * Required for org-scoped API keys. Find this in your LangSmith workspace settings.
     *
     * @return JSON field {@code workspaceId}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspaceId", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code apiKey}.  */
        public Builder apiKey(String value) {
            Json.put(json, "apiKey", value);
            return this;
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(String value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code headers}. Custom HTTP headers to include in requests to this destination. */
        public Builder headers(Map<String, String> value) {
            Json.put(json, "headers", value);
            return this;
        }

        /** Adds one entry to {@code headers}. Custom HTTP headers to include in requests to this destination. */
        public Builder addHeader(String key, String value) {
            Json.entry(json, "headers", key, value);
            return this;
        }

        /** Sets {@code project}. The name for this project, such as pr-openrouter-demo. Defaults to "main" if not set. */
        public Builder project(String value) {
            Json.put(json, "project", value);
            return this;
        }

        /** Sets {@code workspaceId}. Required for org-scoped API keys. Find this in your LangSmith workspace settings. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspaceId", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityLangsmithDestinationConfig build() {

            Json.require(json, "apiKey");

            return of(Json.copy(json));
        }
    }
}
