package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An asynchronous speech generation job
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechGenerationJobResponse extends JsonValue {

    private SpeechGenerationJobResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechGenerationJobResponse of(Object raw) {
        return raw == null ? null : new SpeechGenerationJobResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "generation_id") && Json.has(raw, "id") && Json.has(raw, "polling_url") && Json.has(raw, "status") && raw != null;
    }

    /**
     * Why the job failed. Present once `status` is `failed`.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Unix timestamp in seconds when `url` expires. Present alongside `url` once `status` is `completed` for callers authorized to read the job’s audio content.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
    }

    /**
     * The generation ID of the speech request the job runs; the same value as `id`. Look up its cost with `GET /generation`.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return get("generation_id", Json::string);
    }

    /**
     * The speech job ID, in the `gen-tts-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * MIME type of the generated audio (for example `audio/mpeg`). Present once `status` is `completed`.
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /**
     * Absolute URL on the job’s OpenRouter regional host. Use it as returned to poll the job with your API key.
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return get("polling_url", Json::string);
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
     * Signed download URL for OpenRouter's stored copy of the audio, usable without an API key until `expires_at`. Anyone holding it can download the audio until it expires, so treat it like a secret. Present once `status` is `completed` for callers authorized to read the job's audio content; omitted for status-only callers such as management keys.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public SpeechGenerationUsage usage() {
        return get("usage", SpeechGenerationUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}. Why the job failed. Present once `status` is `failed`. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp in seconds when `url` expires. Present alongside `url` once `status` is `completed` for callers authorized to read the job’s audio content. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp in seconds when `url` expires. Present alongside `url` once `status` is `completed` for callers authorized to read the job’s audio content. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code generation_id}. The generation ID of the speech request the job runs; the same value as `id`. Look up its cost with `GET /generation`. */
        public Builder generationId(String value) {
            Json.put(json, "generation_id", value);
            return this;
        }

        /** Sets {@code id}. The speech job ID, in the `gen-tts-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code media_type}. MIME type of the generated audio (for example `audio/mpeg`). Present once `status` is `completed`. */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code polling_url}. Absolute URL on the job’s OpenRouter regional host. Use it as returned to poll the job with your API key. */
        public Builder pollingUrl(String value) {
            Json.put(json, "polling_url", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code url}. Signed download URL for OpenRouter's stored copy of the audio, usable without an API key until `expires_at`. Anyone holding it can download the audio until it expires, so treat it like a secret. Present once `status` is `completed` for callers authorized to read the job's audio content; omitted for status-only callers such as management keys. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(SpeechGenerationUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<SpeechGenerationUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(SpeechGenerationUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechGenerationJobResponse build() {

            Json.require(json, "generation_id");

            Json.require(json, "id");

            Json.require(json, "polling_url");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}
