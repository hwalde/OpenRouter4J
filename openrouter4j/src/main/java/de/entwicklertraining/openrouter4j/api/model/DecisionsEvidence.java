package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A supporting excerpt with offsets in the provider’s formatted input, a relevance score and references to the original input.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsEvidence extends JsonValue {

    private DecisionsEvidence(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsEvidence of(Object raw) {
        return raw == null ? null : new DecisionsEvidence(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "score") && Json.has(raw, "sources") && Json.has(raw, "start") && Json.has(raw, "text") && raw != null;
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
     * Original LangSmith references that needed conversion to a path or lacked a complete range. Only references with both offsets also appear in sources.
     *
     * @return JSON field {@code native_sources}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsNativeEvidenceSource> nativeSources() {
        return getList("native_sources", Json.list(DecisionsNativeEvidenceSource::of));
    }

    /**
     *
     *
     * @return JSON field {@code score}, {@code null} (a list or map: empty) when absent
     */
    public Double score() {
        return get("score", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsEvidenceSource> sources() {
        return getList("sources", Json.list(DecisionsEvidenceSource::of));
    }

    /**
     *
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public Long start() {
        return get("start", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code native_sources}. Original LangSmith references that needed conversion to a path or lacked a complete range. Only references with both offsets also appear in sources. */
        public Builder nativeSources(List<DecisionsNativeEvidenceSource> value) {
            Json.put(json, "native_sources", value);
            return this;
        }

        /** Sets {@code native_sources}. Original LangSmith references that needed conversion to a path or lacked a complete range. Only references with both offsets also appear in sources. */
        public Builder nativeSources(DecisionsNativeEvidenceSource... values) {
            Json.put(json, "native_sources", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code native_sources}. Original LangSmith references that needed conversion to a path or lacked a complete range. Only references with both offsets also appear in sources. */
        public Builder addNativeSource(DecisionsNativeEvidenceSource value) {
            Json.add(json, "native_sources", value);
            return this;
        }

        /** Adds one entry to {@code native_sources}. Original LangSmith references that needed conversion to a path or lacked a complete range. Only references with both offsets also appear in sources. */
        public Builder addNativeSource(UnaryOperator<DecisionsNativeEvidenceSource.Builder> spec) {
            Json.add(json, "native_sources", spec.apply(DecisionsNativeEvidenceSource.builder()).build());
            return this;
        }

        /** Sets {@code score}.  */
        public Builder score(Double value) {
            Json.put(json, "score", value);
            return this;
        }

        /** Sets {@code score}.  */
        public Builder score(double value) {
            Json.put(json, "score", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(List<DecisionsEvidenceSource> value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Sets {@code sources}.  */
        public Builder sources(DecisionsEvidenceSource... values) {
            Json.put(json, "sources", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(DecisionsEvidenceSource value) {
            Json.add(json, "sources", value);
            return this;
        }

        /** Adds one entry to {@code sources}.  */
        public Builder addSource(UnaryOperator<DecisionsEvidenceSource.Builder> spec) {
            Json.add(json, "sources", spec.apply(DecisionsEvidenceSource.builder()).build());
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

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsEvidence build() {

            Json.require(json, "end");

            Json.require(json, "score");

            Json.require(json, "sources");

            Json.require(json, "start");

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
