package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /api/alpha/realtime/models/{author}/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetRealtimeModelResponse extends OpenRouterResponse<GetRealtimeModelRequest> {

    GetRealtimeModelResponse(JSONObject json, GetRealtimeModelRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public RealtimeModel body() {
        return RealtimeModel.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return Json.get(json, "name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return Json.get(json, "description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return Json.get(json, "created", Json::integer);
    }

    /**
     * What the model accepts, by type, for example audio, image or video.
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeModality> inputModalities() {
        return Json.getList(json, "input_modalities", Json.list(RealtimeModality::of));
    }

    /**
     * What the model can produce, by type. No guarantee: a model can list text although it rejects text-only replies.
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeModality> outputModalities() {
        return Json.getList(json, "output_modalities", Json.list(RealtimeModality::of));
    }

    /**
     * The providers' endpoints for this model.
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeEndpoint> endpoints() {
        return Json.getList(json, "endpoints", Json.list(RealtimeEndpoint::of));
    }
}
