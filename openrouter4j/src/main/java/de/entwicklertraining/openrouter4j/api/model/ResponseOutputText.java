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
public final class ResponseOutputText extends JsonValue {

    private ResponseOutputText(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponseOutputText of(Object raw) {
        return raw == null ? null : new ResponseOutputText(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "output_text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code annotations}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenAIResponsesAnnotation> annotations() {
        return getList("annotations", Json.list(OpenAIResponsesAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code logprobs}, {@code null} (a list or map: empty) when absent
     */
    public List<ResponseOutputTextLogprobsItem> logprobs() {
        return getList("logprobs", Json.list(ResponseOutputTextLogprobsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     *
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
            json.put("type", "output_text");
        }

        /** Sets {@code annotations}.  */
        public Builder annotations(List<OpenAIResponsesAnnotation> value) {
            Json.put(json, "annotations", value);
            return this;
        }

        /** Sets {@code annotations}.  */
        public Builder annotations(OpenAIResponsesAnnotation... values) {
            Json.put(json, "annotations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code annotations}.  */
        public Builder addAnnotation(OpenAIResponsesAnnotation value) {
            Json.add(json, "annotations", value);
            return this;
        }

        /** Adds one entry to {@code annotations}.  */
        public Builder addAnnotation(FileCitation value) {
            Json.add(json, "annotations", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Adds one entry to {@code annotations}.  */
        public Builder addAnnotation(URLCitation value) {
            Json.add(json, "annotations", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Adds one entry to {@code annotations}.  */
        public Builder addAnnotation(FilePath value) {
            Json.add(json, "annotations", OpenAIResponsesAnnotation.of(value));
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(List<ResponseOutputTextLogprobsItem> value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(ResponseOutputTextLogprobsItem... values) {
            Json.put(json, "logprobs", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code logprobs}.  */
        public Builder addLogprob(ResponseOutputTextLogprobsItem value) {
            Json.add(json, "logprobs", value);
            return this;
        }

        /** Adds one entry to {@code logprobs}.  */
        public Builder addLogprob(UnaryOperator<ResponseOutputTextLogprobsItem.Builder> spec) {
            Json.add(json, "logprobs", spec.apply(ResponseOutputTextLogprobsItem.builder()).build());
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ResponseOutputText build() {

            Json.require(json, "text");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
