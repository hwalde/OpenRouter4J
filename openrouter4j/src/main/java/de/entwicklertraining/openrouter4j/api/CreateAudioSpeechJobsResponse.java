package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /audio/speech/jobs}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAudioSpeechJobsResponse extends OpenRouterResponse<CreateAudioSpeechJobsRequest> {

    CreateAudioSpeechJobsResponse(JSONObject json, CreateAudioSpeechJobsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public SpeechGenerationJobResponse body() {
        return SpeechGenerationJobResponse.of(json);
    }

    /**
     * Why the job failed. Present once `status` is `failed`.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return Json.get(json, "error", Json::string);
    }

    /**
     * Unix timestamp in seconds when `url` expires. Present alongside `url` once `status` is `completed` for callers authorized to read the job’s audio content.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return Json.get(json, "expires_at", Json::integer);
    }

    /**
     * The generation ID of the speech request the job runs; the same value as `id`. Look up its cost with `GET /generation`.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return Json.get(json, "generation_id", Json::string);
    }

    /**
     * The speech job ID, in the `gen-tts-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     * MIME type of the generated audio (for example `audio/mpeg`). Present once `status` is `completed`.
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return Json.get(json, "media_type", Json::string);
    }

    /**
     * Absolute URL on the job’s OpenRouter regional host. Use it as returned to poll the job with your API key.
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return Json.get(json, "polling_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return Json.get(json, "status", Json::string);
    }

    /**
     * Signed download URL for OpenRouter's stored copy of the audio, usable without an API key until `expires_at`. Anyone holding it can download the audio until it expires, so treat it like a secret. Present once `status` is `completed` for callers authorized to read the job's audio content; omitted for status-only callers such as management keys.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return Json.get(json, "url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public SpeechGenerationUsage usage() {
        return Json.get(json, "usage", SpeechGenerationUsage::of);
    }
}
