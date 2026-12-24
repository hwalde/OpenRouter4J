package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Enable SpaceXSI X (Twitter) search alongside native web search, with optional filters. Only applies to SpaceXSI endpoints with native search; omit to search the web only. X search is billed separately by SpaceXSI, per post and per user profile fetched.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class XSearchOptions extends JsonValue {

    private XSearchOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static XSearchOptions of(Object raw) {
        return raw == null ? null : new XSearchOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Only include posts from these X handles (max 20). Cannot be used with excluded_x_handles.
     *
     * @return JSON field {@code allowed_x_handles}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedXHandles() {
        return getList("allowed_x_handles", Json.list(Json::string));
    }

    /**
     * Analyze images attached to matching posts.
     *
     * @return JSON field {@code enable_image_understanding}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableImageUnderstanding() {
        return get("enable_image_understanding", Json::bool);
    }

    /**
     * Analyze videos attached to matching posts.
     *
     * @return JSON field {@code enable_video_understanding}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enableVideoUnderstanding() {
        return get("enable_video_understanding", Json::bool);
    }

    /**
     * Exclude posts from these X handles (max 20). Cannot be used with allowed_x_handles.
     *
     * @return JSON field {@code excluded_x_handles}, {@code null} (a list or map: empty) when absent
     */
    public List<String> excludedXHandles() {
        return getList("excluded_x_handles", Json.list(Json::string));
    }

    /**
     * Start of the post date range (ISO 8601 date, e.g. "2025-01-01").
     *
     * @return JSON field {@code from_date}, {@code null} (a list or map: empty) when absent
     */
    public String fromDate() {
        return get("from_date", Json::string);
    }

    /**
     * End of the post date range (ISO 8601 date, e.g. "2025-12-31").
     *
     * @return JSON field {@code to_date}, {@code null} (a list or map: empty) when absent
     */
    public String toDate() {
        return get("to_date", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_x_handles}. Only include posts from these X handles (max 20). Cannot be used with excluded_x_handles. */
        public Builder allowedXHandles(List<String> value) {
            Json.put(json, "allowed_x_handles", value);
            return this;
        }

        /** Sets {@code allowed_x_handles}. Only include posts from these X handles (max 20). Cannot be used with excluded_x_handles. */
        public Builder allowedXHandles(String... values) {
            Json.put(json, "allowed_x_handles", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_x_handles}. Only include posts from these X handles (max 20). Cannot be used with excluded_x_handles. */
        public Builder addAllowedXHandle(String value) {
            Json.add(json, "allowed_x_handles", value);
            return this;
        }

        /** Sets {@code enable_image_understanding}. Analyze images attached to matching posts. */
        public Builder enableImageUnderstanding(Boolean value) {
            Json.put(json, "enable_image_understanding", value);
            return this;
        }

        /** Sets {@code enable_image_understanding}. Analyze images attached to matching posts. */
        public Builder enableImageUnderstanding(boolean value) {
            Json.put(json, "enable_image_understanding", value);
            return this;
        }

        /** Sets {@code enable_video_understanding}. Analyze videos attached to matching posts. */
        public Builder enableVideoUnderstanding(Boolean value) {
            Json.put(json, "enable_video_understanding", value);
            return this;
        }

        /** Sets {@code enable_video_understanding}. Analyze videos attached to matching posts. */
        public Builder enableVideoUnderstanding(boolean value) {
            Json.put(json, "enable_video_understanding", value);
            return this;
        }

        /** Sets {@code excluded_x_handles}. Exclude posts from these X handles (max 20). Cannot be used with allowed_x_handles. */
        public Builder excludedXHandles(List<String> value) {
            Json.put(json, "excluded_x_handles", value);
            return this;
        }

        /** Sets {@code excluded_x_handles}. Exclude posts from these X handles (max 20). Cannot be used with allowed_x_handles. */
        public Builder excludedXHandles(String... values) {
            Json.put(json, "excluded_x_handles", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code excluded_x_handles}. Exclude posts from these X handles (max 20). Cannot be used with allowed_x_handles. */
        public Builder addExcludedXHandle(String value) {
            Json.add(json, "excluded_x_handles", value);
            return this;
        }

        /** Sets {@code from_date}. Start of the post date range (ISO 8601 date, e.g. "2025-01-01"). */
        public Builder fromDate(String value) {
            Json.put(json, "from_date", value);
            return this;
        }

        /** Sets {@code to_date}. End of the post date range (ISO 8601 date, e.g. "2025-12-31"). */
        public Builder toDate(String value) {
            Json.put(json, "to_date", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public XSearchOptions build() {

            return of(Json.copy(json));
        }
    }
}
