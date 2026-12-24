package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Batch submit request body.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchSubmitBody extends JsonValue {

    private BatchSubmitBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchSubmitBody of(Object raw) {
        return raw == null ? null : new BatchSubmitBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "endpoint") && Json.has(raw, "model") && raw != null;
    }

    /**
     * HTTPS URL that receives a `batch.completed`, `batch.failed`, `batch.cancelled` or `batch.expired` webhook event when the batch reaches a terminal status. Must appear before `requests` in the request body.
     *
     * @return JSON field {@code callback_url}, {@code null} (a list or map: empty) when absent
     */
    public String callbackUrl() {
        return get("callback_url", Json::string);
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
     * @return JSON field {@code endpoint}, {@code null} (a list or map: empty) when absent
     */
    public String endpoint() {
        return get("endpoint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input}, {@code null} (a list or map: empty) when absent
     */
    public BatchInputReference input() {
        return get("input", BatchInputReference::of);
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
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public BatchProviderPreferences provider() {
        return get("provider", BatchProviderPreferences::of);
    }

    /**
     * The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body.
     *
     * @return JSON field {@code requests}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchSubmitBodyRequestsItem> requests() {
        return getList("requests", Json.list(BatchSubmitBodyRequestsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code callback_url}. HTTPS URL that receives a `batch.completed`, `batch.failed`, `batch.cancelled` or `batch.expired` webhook event when the batch reaches a terminal status. Must appear before `requests` in the request body. */
        public Builder callbackUrl(String value) {
            Json.put(json, "callback_url", value);
            return this;
        }

        /** Sets {@code completion_window}.  */
        public Builder completionWindow(String value) {
            Json.put(json, "completion_window", value);
            return this;
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(String value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(BatchInputReference value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(UnaryOperator<BatchInputReference.Builder> spec) {
            Json.put(json, "input", spec.apply(BatchInputReference.builder()).build());
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(BatchProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<BatchProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(BatchProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder requests(List<BatchSubmitBodyRequestsItem> value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder requests(BatchSubmitBodyRequestsItem... values) {
            Json.put(json, "requests", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder addRequest(BatchSubmitBodyRequestsItem value) {
            Json.add(json, "requests", value);
            return this;
        }

        /** Adds one entry to {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder addRequest(UnaryOperator<BatchSubmitBodyRequestsItem.Builder> spec) {
            Json.add(json, "requests", spec.apply(BatchSubmitBodyRequestsItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchSubmitBody build() {

            Json.require(json, "endpoint");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
