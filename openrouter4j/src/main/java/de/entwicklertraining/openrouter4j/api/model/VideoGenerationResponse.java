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
public final class VideoGenerationResponse extends JsonValue {

    private VideoGenerationResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoGenerationResponse of(Object raw) {
        return raw == null ? null : new VideoGenerationResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "polling_url") && Json.has(raw, "status") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Unix timestamp in seconds when OpenRouter's stored copy of the outputs stops being available. Present only when that copy exists.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
    }

    /**
     * The generation ID associated with this video generation job. Available once the job has been processed.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return get("generation_id", Json::string);
    }

    /**
     * The video job ID, in the `gen-vid-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format. Pass it as `previous_job_id` to continue the generation.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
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
     * Percent complete, from 0 to 100 and possibly fractional, reported by the provider while `status_detail` is `generating`. Present only for providers that report it, and absent once the job moves to `finalizing`.
     *
     * @return JSON field {@code progress}, {@code null} (a list or map: empty) when absent
     */
    public Double progress() {
        return get("progress", Json::number);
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
     * The step within `status` for a job that is not finished: `submitting` and `queued_at_provider` under `pending`, `generating` and `finalizing` under `in_progress`. When present, it only moves forward, and steps may be skipped between polls. It is absent once the job is finished and can also be absent mid-job when the step is unknown, so use `status` to tell whether the job is finished.
     *
     * @return JSON field {@code status_detail}, {@code null} (a list or map: empty) when absent
     */
    public String statusDetail() {
        return get("status_detail", Json::string);
    }

    /**
     * Absolute URLs on the job’s OpenRouter regional host, one per output. Use the selected URL as returned with your API key in the `Authorization` header. It works while the output is available. Absent when your key or account may see the job’s status but not download its output.
     *
     * @return JSON field {@code unsigned_urls}, {@code null} (a list or map: empty) when absent
     */
    public List<String> unsignedUrls() {
        return getList("unsigned_urls", Json.list(Json::string));
    }

    /**
     * Signed download URLs for OpenRouter's stored copy of each output, usable without an API key until `expires_at`. Anyone holding a URL can download that output until it expires, so treat it like a secret. Present only when the stored copy exists.
     *
     * @return JSON field {@code urls}, {@code null} (a list or map: empty) when absent
     */
    public List<String> urls() {
        return getList("urls", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public VideoGenerationUsage usage() {
        return get("usage", VideoGenerationUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}.  */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp in seconds when OpenRouter's stored copy of the outputs stops being available. Present only when that copy exists. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp in seconds when OpenRouter's stored copy of the outputs stops being available. Present only when that copy exists. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code generation_id}. The generation ID associated with this video generation job. Available once the job has been processed. */
        public Builder generationId(String value) {
            Json.put(json, "generation_id", value);
            return this;
        }

        /** Sets {@code id}. The video job ID, in the `gen-vid-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format. Pass it as `previous_job_id` to continue the generation. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code polling_url}. Absolute URL on the job’s OpenRouter regional host. Use it as returned to poll the job with your API key. */
        public Builder pollingUrl(String value) {
            Json.put(json, "polling_url", value);
            return this;
        }

        /** Sets {@code progress}. Percent complete, from 0 to 100 and possibly fractional, reported by the provider while `status_detail` is `generating`. Present only for providers that report it, and absent once the job moves to `finalizing`. */
        public Builder progress(Double value) {
            Json.put(json, "progress", value);
            return this;
        }

        /** Sets {@code progress}. Percent complete, from 0 to 100 and possibly fractional, reported by the provider while `status_detail` is `generating`. Present only for providers that report it, and absent once the job moves to `finalizing`. */
        public Builder progress(double value) {
            Json.put(json, "progress", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status_detail}. The step within `status` for a job that is not finished: `submitting` and `queued_at_provider` under `pending`, `generating` and `finalizing` under `in_progress`. When present, it only moves forward, and steps may be skipped between polls. It is absent once the job is finished and can also be absent mid-job when the step is unknown, so use `status` to tell whether the job is finished. */
        public Builder statusDetail(String value) {
            Json.put(json, "status_detail", value);
            return this;
        }

        /** Sets {@code unsigned_urls}. Absolute URLs on the job’s OpenRouter regional host, one per output. Use the selected URL as returned with your API key in the `Authorization` header. It works while the output is available. Absent when your key or account may see the job’s status but not download its output. */
        public Builder unsignedUrls(List<String> value) {
            Json.put(json, "unsigned_urls", value);
            return this;
        }

        /** Sets {@code unsigned_urls}. Absolute URLs on the job’s OpenRouter regional host, one per output. Use the selected URL as returned with your API key in the `Authorization` header. It works while the output is available. Absent when your key or account may see the job’s status but not download its output. */
        public Builder unsignedUrls(String... values) {
            Json.put(json, "unsigned_urls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code unsigned_urls}. Absolute URLs on the job’s OpenRouter regional host, one per output. Use the selected URL as returned with your API key in the `Authorization` header. It works while the output is available. Absent when your key or account may see the job’s status but not download its output. */
        public Builder addUnsignedUrl(String value) {
            Json.add(json, "unsigned_urls", value);
            return this;
        }

        /** Sets {@code urls}. Signed download URLs for OpenRouter's stored copy of each output, usable without an API key until `expires_at`. Anyone holding a URL can download that output until it expires, so treat it like a secret. Present only when the stored copy exists. */
        public Builder urls(List<String> value) {
            Json.put(json, "urls", value);
            return this;
        }

        /** Sets {@code urls}. Signed download URLs for OpenRouter's stored copy of each output, usable without an API key until `expires_at`. Anyone holding a URL can download that output until it expires, so treat it like a secret. Present only when the stored copy exists. */
        public Builder urls(String... values) {
            Json.put(json, "urls", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code urls}. Signed download URLs for OpenRouter's stored copy of each output, usable without an API key until `expires_at`. Anyone holding a URL can download that output until it expires, so treat it like a secret. Present only when the stored copy exists. */
        public Builder addUrl(String value) {
            Json.add(json, "urls", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(VideoGenerationUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<VideoGenerationUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(VideoGenerationUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoGenerationResponse build() {

            Json.require(json, "id");

            Json.require(json, "polling_url");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}
