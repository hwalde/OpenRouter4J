package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /images/generations}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateImagesGenerationsResponse extends OpenRouterResponse<CreateImagesGenerationsRequest> {

    CreateImagesGenerationsResponse(JSONObject json, CreateImagesGenerationsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ImageGenerationResponse body() {
        return ImageGenerationResponse.of(json);
    }

    /**
     * Unix timestamp (seconds) when the image was generated
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return Json.get(json, "created", Json::integer);
    }

    /**
     * Generated images
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageGenerationResponseDataItem> data() {
        return Json.getList(json, "data", Json.list(ImageGenerationResponseDataItem::of));
    }

    /**
     * Unix timestamp (seconds) of the earliest expiry among the `url`s in `data`; treat every URL as expired after it. Present only when URLs were issued.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return Json.get(json, "expires_at", Json::integer);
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
