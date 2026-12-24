package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A cursor-paginated page of normalized batch result rows.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultsPageResponse extends JsonValue {

    private BatchResultsPageResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultsPageResponse of(Object raw) {
        return raw == null ? null : new BatchResultsPageResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "list") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResult> data() {
        return getList("data", Json.list(BatchResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return get("has_more", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code next_cursor}, {@code null} (a list or map: empty) when absent
     */
    public String nextCursor() {
        return get("next_cursor", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "list");
        }

        /** Sets {@code data}.  */
        public Builder data(List<BatchResult> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(BatchResult... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(BatchResult value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<BatchResult.Builder> spec) {
            Json.add(json, "data", spec.apply(BatchResult.builder()).build());
            return this;
        }

        /** Sets {@code has_more}.  */
        public Builder hasMore(Boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets {@code has_more}.  */
        public Builder hasMore(boolean value) {
            Json.put(json, "has_more", value);
            return this;
        }

        /** Sets {@code next_cursor}.  */
        public Builder nextCursor(String value) {
            Json.put(json, "next_cursor", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code next_cursor}. */
        public Builder nextCursorNull() {
            json.put("next_cursor", JSONObject.NULL);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultsPageResponse build() {

            Json.require(json, "data");

            Json.require(json, "has_more");

            Json.require(json, "next_cursor");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}
