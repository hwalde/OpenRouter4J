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
public final class BatchObject extends JsonValue {

    private BatchObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchObject of(Object raw) {
        return raw == null ? null : new BatchObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "completion_window", "24h") && Json.is(raw, "object", "batch") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code completion_window}, {@code null} (a list or map: empty) when absent
     */
    public String completionWindow() {
        return get("completion_window", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public Long createdAt() {
        return get("created_at", Json::integer);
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
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public BatchObjectError error() {
        return get("error", BatchObjectError::of);
    }

    /**
     * Unix timestamp after which the assigned provider no longer completes unfinished requests. Derived from the provider's documented batch window, so it can exceed `created_at` plus `completion_window` (Google Vertex can take up to 96 hours). `null` when the provider documents no hard expiry.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code finalized_at}, {@code null} (a list or map: empty) when absent
     */
    public Long finalizedAt() {
        return get("finalized_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public BatchOutputReference output() {
        return get("output", BatchOutputReference::of);
    }

    /**
     * Provider OpenRouter assigned to run the batch, using the same name as the `provider` field of sync responses.
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code request_counts}, {@code null} (a list or map: empty) when absent
     */
    public BatchObjectRequestCounts requestCounts() {
        return get("request_counts", BatchObjectRequestCounts::of);
    }

    /**
     *
     *
     * @return JSON field {@code results}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResult> results() {
        return getList("results", Json.list(BatchResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public BatchObjectUsage usage() {
        return get("usage", BatchObjectUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("completion_window", "24h");
            json.put("object", "batch");
        }

        /** Sets {@code completion_window}.  */
        public Builder completionWindow(String value) {
            Json.put(json, "completion_window", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(Long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(String value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(BatchObjectError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<BatchObjectError.Builder> spec) {
            Json.put(json, "error", spec.apply(BatchObjectError.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp after which the assigned provider no longer completes unfinished requests. Derived from the provider's documented batch window, so it can exceed `created_at` plus `completion_window` (Google Vertex can take up to 96 hours). `null` when the provider documents no hard expiry. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp after which the assigned provider no longer completes unfinished requests. Derived from the provider's documented batch window, so it can exceed `created_at` plus `completion_window` (Google Vertex can take up to 96 hours). `null` when the provider documents no hard expiry. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code expires_at}. */
        public Builder expiresAtNull() {
            json.put("expires_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code finalized_at}.  */
        public Builder finalizedAt(Long value) {
            Json.put(json, "finalized_at", value);
            return this;
        }

        /** Sets {@code finalized_at}.  */
        public Builder finalizedAt(long value) {
            Json.put(json, "finalized_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finalized_at}. */
        public Builder finalizedAtNull() {
            json.put("finalized_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(BatchOutputReference value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(UnaryOperator<BatchOutputReference.Builder> spec) {
            Json.put(json, "output", spec.apply(BatchOutputReference.builder()).build());
            return this;
        }

        /** Sets {@code provider}. Provider OpenRouter assigned to run the batch, using the same name as the `provider` field of sync responses. */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_counts}.  */
        public Builder requestCounts(BatchObjectRequestCounts value) {
            Json.put(json, "request_counts", value);
            return this;
        }

        /** Sets {@code request_counts}.  */
        public Builder requestCounts(UnaryOperator<BatchObjectRequestCounts.Builder> spec) {
            Json.put(json, "request_counts", spec.apply(BatchObjectRequestCounts.builder()).build());
            return this;
        }

        /** Sets {@code results}.  */
        public Builder results(List<BatchResult> value) {
            Json.put(json, "results", value);
            return this;
        }

        /** Sets {@code results}.  */
        public Builder results(BatchResult... values) {
            Json.put(json, "results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code results}.  */
        public Builder addResult(BatchResult value) {
            Json.add(json, "results", value);
            return this;
        }

        /** Adds one entry to {@code results}.  */
        public Builder addResult(UnaryOperator<BatchResult.Builder> spec) {
            Json.add(json, "results", spec.apply(BatchResult.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code results}. */
        public Builder resultsNull() {
            json.put("results", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(BatchObjectUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<BatchObjectUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(BatchObjectUsage.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code usage}. */
        public Builder usageNull() {
            json.put("usage", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchObject build() {

            Json.require(json, "completion_window");

            Json.require(json, "created_at");

            Json.require(json, "endpoint");

            Json.require(json, "error");

            Json.require(json, "expires_at");

            Json.require(json, "finalized_at");

            Json.require(json, "id");

            Json.require(json, "model");

            Json.require(json, "object");

            Json.require(json, "provider");

            Json.require(json, "request_counts");

            Json.require(json, "results");

            Json.require(json, "status");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}
