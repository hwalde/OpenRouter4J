package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A text range located by a path (optionally relative to a message) or by a message and block pair.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsEvidenceSource extends JsonValue {

    private DecisionsEvidenceSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsEvidenceSource of(Object raw) {
        return raw == null ? null : new DecisionsEvidenceSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "start") && raw != null;
    }

    /**
     * Zero-based content block index within the specified message.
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
     * Zero-based message index in the input.
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public Long message() {
        return get("message", Json::integer);
    }

    /**
     * Field names and array indices from state, or from the specified message, to the source text.
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsEvidenceSourcePathItem> path() {
        return getList("path", Json.list(DecisionsEvidenceSourcePathItem::of));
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

        /** Sets {@code block}. Zero-based content block index within the specified message. */
        public Builder block(Long value) {
            Json.put(json, "block", value);
            return this;
        }

        /** Sets {@code block}. Zero-based content block index within the specified message. */
        public Builder block(long value) {
            Json.put(json, "block", value);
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

        /** Sets {@code message}. Zero-based message index in the input. */
        public Builder message(Long value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code message}. Zero-based message index in the input. */
        public Builder message(long value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder path(List<DecisionsEvidenceSourcePathItem> value) {
            Json.put(json, "path", value);
            return this;
        }

        /** Sets {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder path(DecisionsEvidenceSourcePathItem... values) {
            Json.put(json, "path", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder path(String... values) {
            Json.put(json, "path", java.util.Arrays.stream(values).map(DecisionsEvidenceSourcePathItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder addPath(DecisionsEvidenceSourcePathItem value) {
            Json.add(json, "path", value);
            return this;
        }

        /** Adds one entry to {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder addPath(String value) {
            Json.add(json, "path", DecisionsEvidenceSourcePathItem.of(value));
            return this;
        }

        /** Adds one entry to {@code path}. Field names and array indices from state, or from the specified message, to the source text. */
        public Builder addPath(Long value) {
            Json.add(json, "path", DecisionsEvidenceSourcePathItem.of(value));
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

        public DecisionsEvidenceSource build() {

            Json.require(json, "end");

            Json.require(json, "start");

            return of(Json.copy(json));
        }
    }
}
