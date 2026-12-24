package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A server-side context management entry. With `compaction`, the provider compacts the conversation once input exceeds `compact_threshold` and returns a `compaction` output item; pass that item back in `input` on later turns.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ResponsesContextManagement extends JsonValue {

    private ResponsesContextManagement(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponsesContextManagement of(Object raw) {
        return raw == null ? null : new ResponsesContextManagement(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     * Input token count at which server-side compaction is triggered.
     *
     * @return JSON field {@code compact_threshold}, {@code null} (a list or map: empty) when absent
     */
    public Long compactThreshold() {
        return get("compact_threshold", Json::integer);
    }

    /**
     * The context management strategy. Currently only `compaction` is supported.
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code compact_threshold}. Input token count at which server-side compaction is triggered. */
        public Builder compactThreshold(Long value) {
            Json.put(json, "compact_threshold", value);
            return this;
        }

        /** Sets {@code compact_threshold}. Input token count at which server-side compaction is triggered. */
        public Builder compactThreshold(long value) {
            Json.put(json, "compact_threshold", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code compact_threshold}. */
        public Builder compactThresholdNull() {
            json.put("compact_threshold", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}. The context management strategy. Currently only `compaction` is supported. */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ResponsesContextManagement build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
