package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Per-modality token breakdown. Only present when the input contains 2+ modalities (e.g. text + image) and the upstream provider returns modality-level usage data. Only non-zero modality counts are included.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyListUsagePromptTokensDetails extends JsonValue {

    private BatchResultResponseBodyListUsagePromptTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyListUsagePromptTokensDetails of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyListUsagePromptTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Number of audio tokens in the input
     *
     * @return JSON field {@code audio_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long audioTokens() {
        return get("audio_tokens", Json::integer);
    }

    /**
     * Number of file/document tokens in the input
     *
     * @return JSON field {@code file_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long fileTokens() {
        return get("file_tokens", Json::integer);
    }

    /**
     * Number of image tokens in the input
     *
     * @return JSON field {@code image_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long imageTokens() {
        return get("image_tokens", Json::integer);
    }

    /**
     * Number of text tokens in the input
     *
     * @return JSON field {@code text_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long textTokens() {
        return get("text_tokens", Json::integer);
    }

    /**
     * Number of video tokens in the input
     *
     * @return JSON field {@code video_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long videoTokens() {
        return get("video_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio_tokens}. Number of audio tokens in the input */
        public Builder audioTokens(Long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code audio_tokens}. Number of audio tokens in the input */
        public Builder audioTokens(long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code file_tokens}. Number of file/document tokens in the input */
        public Builder fileTokens(Long value) {
            Json.put(json, "file_tokens", value);
            return this;
        }

        /** Sets {@code file_tokens}. Number of file/document tokens in the input */
        public Builder fileTokens(long value) {
            Json.put(json, "file_tokens", value);
            return this;
        }

        /** Sets {@code image_tokens}. Number of image tokens in the input */
        public Builder imageTokens(Long value) {
            Json.put(json, "image_tokens", value);
            return this;
        }

        /** Sets {@code image_tokens}. Number of image tokens in the input */
        public Builder imageTokens(long value) {
            Json.put(json, "image_tokens", value);
            return this;
        }

        /** Sets {@code text_tokens}. Number of text tokens in the input */
        public Builder textTokens(Long value) {
            Json.put(json, "text_tokens", value);
            return this;
        }

        /** Sets {@code text_tokens}. Number of text tokens in the input */
        public Builder textTokens(long value) {
            Json.put(json, "text_tokens", value);
            return this;
        }

        /** Sets {@code video_tokens}. Number of video tokens in the input */
        public Builder videoTokens(Long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sets {@code video_tokens}. Number of video tokens in the input */
        public Builder videoTokens(long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyListUsagePromptTokensDetails build() {

            return of(Json.copy(json));
        }
    }
}
