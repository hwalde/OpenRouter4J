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
public final class ThreeDGenerationJob extends JsonValue {

    private ThreeDGenerationJob(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationJob of(Object raw) {
        return raw == null ? null : new ThreeDGenerationJob(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "generation_id") && Json.has(raw, "polling_url") && Json.has(raw, "model") && Json.has(raw, "status") && raw != null;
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
     * Generation ID for billing and analytics.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return get("generation_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return get("polling_url", Json::string);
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
     * queued, in_progress, completed, failed or expired. Poll while queued or in_progress. A failed or expired job does not throw; check this value and error().
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     * Current stage of a queued or running job.
     *
     * @return JSON field {@code status_detail}, {@code null} (a list or map: empty) when absent
     */
    public String statusDetail() {
        return get("status_detail", Json::string);
    }

    /**
     * Failure message of a failed job.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Download URLs of a completed job. They need the API key and answer 302 to a short-lived signed URL. The library does not follow that redirect, see OpenRouter3dGenerationExample.
     *
     * @return JSON field {@code unsigned_urls}, {@code null} (a list or map: empty) when absent
     */
    public List<String> unsignedUrls() {
        return getList("unsigned_urls", Json.list(Json::string));
    }

    /**
     * Artifact expiry, ISO 8601.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
    }

    /**
     * Artifact expiry, Unix seconds.
     *
     * @return JSON field {@code expires_at_unix}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAtUnix() {
        return get("expires_at_unix", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationJobUsage usage() {
        return get("usage", ThreeDGenerationJobUsage::of);
    }

    /**
     *
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationJobMetadata metadata() {
        return get("metadata", ThreeDGenerationJobMetadata::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code generation_id}. Generation ID for billing and analytics. */
        public Builder generationId(String value) {
            Json.put(json, "generation_id", value);
            return this;
        }

        /** Sets {@code polling_url}.  */
        public Builder pollingUrl(String value) {
            Json.put(json, "polling_url", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code status}. queued, in_progress, completed, failed or expired. Poll while queued or in_progress. A failed or expired job does not throw; check this value and error(). */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status_detail}. Current stage of a queued or running job. */
        public Builder statusDetail(String value) {
            Json.put(json, "status_detail", value);
            return this;
        }

        /** Sets {@code error}. Failure message of a failed job. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code unsigned_urls}. Download URLs of a completed job. They need the API key and answer 302 to a short-lived signed URL. The library does not follow that redirect, see OpenRouter3dGenerationExample. */
        public Builder unsignedUrls(List<String> value) {
            Json.put(json, "unsigned_urls", value);
            return this;
        }

        /** Sets {@code unsigned_urls}. Download URLs of a completed job. They need the API key and answer 302 to a short-lived signed URL. The library does not follow that redirect, see OpenRouter3dGenerationExample. */
        public Builder unsignedUrls(String... values) {
            Json.put(json, "unsigned_urls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code unsigned_urls}. Download URLs of a completed job. They need the API key and answer 302 to a short-lived signed URL. The library does not follow that redirect, see OpenRouter3dGenerationExample. */
        public Builder addUnsignedUrl(String value) {
            Json.add(json, "unsigned_urls", value);
            return this;
        }

        /** Sets {@code expires_at}. Artifact expiry, ISO 8601. */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at_unix}. Artifact expiry, Unix seconds. */
        public Builder expiresAtUnix(Long value) {
            Json.put(json, "expires_at_unix", value);
            return this;
        }

        /** Sets {@code expires_at_unix}. Artifact expiry, Unix seconds. */
        public Builder expiresAtUnix(long value) {
            Json.put(json, "expires_at_unix", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(ThreeDGenerationJobUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ThreeDGenerationJobUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ThreeDGenerationJobUsage.builder()).build());
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(ThreeDGenerationJobMetadata value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(UnaryOperator<ThreeDGenerationJobMetadata.Builder> spec) {
            Json.put(json, "metadata", spec.apply(ThreeDGenerationJobMetadata.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationJob build() {

            Json.require(json, "id");

            Json.require(json, "generation_id");

            Json.require(json, "polling_url");

            Json.require(json, "model");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}
