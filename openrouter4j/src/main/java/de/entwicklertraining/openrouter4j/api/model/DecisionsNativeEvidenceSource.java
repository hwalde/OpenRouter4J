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
public final class DecisionsNativeEvidenceSource extends JsonValue {

    private DecisionsNativeEvidenceSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsNativeEvidenceSource of(Object raw) {
        return raw == null ? null : new DecisionsNativeEvidenceSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "block") && Json.has(raw, "message") && raw != null;
    }

    /**
     * Zero-based content block index, or null for plain text.
     *
     * @return JSON field {@code block}, {@code null} (a list or map: empty) when absent
     */
    public Long block() {
        return get("block", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code end}, {@code null} (a list or map: empty) when absent
     */
    public Long end() {
        return get("end", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public Long message() {
        return get("message", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsNativePathSegment> path() {
        return getList("path", Json.list(DecisionsNativePathSegment::of));
    }

    /**
     *
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public Long start() {
        return get("start", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code block}. Zero-based content block index, or null for plain text. */
        public Builder block(Long value) {
            Json.put(json, "block", value);
            return this;
        }

        /** Sets {@code block}. Zero-based content block index, or null for plain text. */
        public Builder block(long value) {
            Json.put(json, "block", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code block}. */
        public Builder blockNull() {
            json.put("block", JSONObject.NULL);
            return this;
        }

        /** Sets {@code end}.  */
        public Builder end(Long value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code end}.  */
        public Builder end(long value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(Long value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(long value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code path}.  */
        public Builder path(List<DecisionsNativePathSegment> value) {
            Json.put(json, "path", value);
            return this;
        }

        /** Sets {@code path}.  */
        public Builder path(DecisionsNativePathSegment... values) {
            Json.put(json, "path", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code path}.  */
        public Builder path(String... values) {
            Json.put(json, "path", java.util.Arrays.stream(values).map(DecisionsNativePathSegment::of).toList());
            return this;
        }

        /** Adds one entry to {@code path}.  */
        public Builder addPath(DecisionsNativePathSegment value) {
            Json.add(json, "path", value);
            return this;
        }

        /** Adds one entry to {@code path}.  */
        public Builder addPath(String value) {
            Json.add(json, "path", DecisionsNativePathSegment.of(value));
            return this;
        }

        /** Adds one entry to {@code path}.  */
        public Builder addPath(Long value) {
            Json.add(json, "path", DecisionsNativePathSegment.of(value));
            return this;
        }

        /** Sets {@code start}.  */
        public Builder start(Long value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code start}.  */
        public Builder start(long value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsNativeEvidenceSource build() {

            Json.require(json, "block");

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}
