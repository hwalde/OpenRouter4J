package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An output item containing reasoning
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputsObjectListItemObject extends JsonValue {

    private InputsObjectListItemObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputsObjectListItemObject of(Object raw) {
        return raw == null ? null : new InputsObjectListItemObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "reasoning") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<ReasoningTextContent> content() {
        return getList("content", Json.list(ReasoningTextContent::of));
    }

    /**
     *
     *
     * @return JSON field {@code encrypted_content}, {@code null} (a list or map: empty) when absent
     */
    public String encryptedContent() {
        return get("encrypted_content", Json::string);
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
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public List<ReasoningSummaryText> summary() {
        return getList("summary", Json.list(ReasoningSummaryText::of));
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * A signature for the reasoning content, used for verification
     *
     * @return JSON field {@code signature}, {@code null} (a list or map: empty) when absent
     */
    public String signature() {
        return get("signature", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String format() {
        return get("format", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "reasoning");
        }

        /** Sets {@code content}.  */
        public Builder content(List<ReasoningTextContent> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ReasoningTextContent... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ReasoningTextContent value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(UnaryOperator<ReasoningTextContent.Builder> spec) {
            Json.add(json, "content", spec.apply(ReasoningTextContent.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code encrypted_content}.  */
        public Builder encryptedContent(String value) {
            Json.put(json, "encrypted_content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code encrypted_content}. */
        public Builder encryptedContentNull() {
            json.put("encrypted_content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(List<ReasoningSummaryText> value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(ReasoningSummaryText... values) {
            Json.put(json, "summary", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code summary}.  */
        public Builder addSummary(ReasoningSummaryText value) {
            Json.add(json, "summary", value);
            return this;
        }

        /** Adds one entry to {@code summary}.  */
        public Builder addSummary(UnaryOperator<ReasoningSummaryText.Builder> spec) {
            Json.add(json, "summary", spec.apply(ReasoningSummaryText.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code summary}. */
        public Builder summaryNull() {
            json.put("summary", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code signature}. A signature for the reasoning content, used for verification */
        public Builder signature(String value) {
            Json.put(json, "signature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code signature}. */
        public Builder signatureNull() {
            json.put("signature", JSONObject.NULL);
            return this;
        }

        /** Sets {@code format}.  */
        @Deprecated
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code format}. */
        public Builder formatNull() {
            json.put("format", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public InputsObjectListItemObject build() {

            Json.require(json, "id");

            Json.require(json, "summary");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
