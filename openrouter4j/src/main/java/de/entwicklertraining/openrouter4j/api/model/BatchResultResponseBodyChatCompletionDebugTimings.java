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
public final class BatchResultResponseBodyChatCompletionDebugTimings extends JsonValue {

    private BatchResultResponseBodyChatCompletionDebugTimings(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionDebugTimings of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionDebugTimings(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "epoch_ms") && Json.has(raw, "event") && Json.has(raw, "start_ms") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code epoch_ms}, {@code null} (a list or map: empty) when absent
     */
    public Long epochMs() {
        return get("epoch_ms", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code event}, {@code null} (a list or map: empty) when absent
     */
    public String event() {
        return get("event", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code start_ms}, {@code null} (a list or map: empty) when absent
     */
    public Long startMs() {
        return get("start_ms", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code epoch_ms}.  */
        public Builder epochMs(Long value) {
            Json.put(json, "epoch_ms", value);
            return this;
        }

        /** Sets {@code epoch_ms}.  */
        public Builder epochMs(long value) {
            Json.put(json, "epoch_ms", value);
            return this;
        }

        /** Sets {@code event}.  */
        public Builder event(String value) {
            Json.put(json, "event", value);
            return this;
        }

        /** Sets {@code start_ms}.  */
        public Builder startMs(Long value) {
            Json.put(json, "start_ms", value);
            return this;
        }

        /** Sets {@code start_ms}.  */
        public Builder startMs(long value) {
            Json.put(json, "start_ms", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionDebugTimings build() {

            Json.require(json, "epoch_ms");

            Json.require(json, "event");

            Json.require(json, "start_ms");

            return of(Json.copy(json));
        }
    }
}
