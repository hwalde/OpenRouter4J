package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /images/jobs}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateImagesJobsResponse extends OpenRouterResponse<CreateImagesJobsRequest> {

    CreateImagesJobsResponse(JSONObject json, CreateImagesJobsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ImageGenerationJobResponse body() {
        return ImageGenerationJobResponse.of(json);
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
     * Unix timestamp in seconds of the earliest expiry among `urls`. Present once `status` is `completed`.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return Json.get(json, "expires_at", Json::integer);
    }

    /**
     * The generation ID associated with this image generation job.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return Json.get(json, "generation_id", Json::string);
    }

    /**
     * The image job ID, in the `gen-img-&lt;timestamp&gt;-&lt;20 alphanumerics&gt;` generation ID format.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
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
     * Signed download URLs for OpenRouter's stored copy of each output, in output order, usable without an API key until `expires_at`. Anyone holding a URL can download that output until it expires, so treat it like a secret. Present once `status` is `completed`.
     *
     * @return JSON field {@code urls}, {@code null} (a list or map: empty) when absent
     */
    public List<String> urls() {
        return Json.getList(json, "urls", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationUsage usage() {
        return Json.get(json, "usage", ImageGenerationUsage::of);
    }
}
