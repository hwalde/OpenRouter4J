package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/transcriptions/models/{author}/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetTranscriptionModelResponse extends OpenRouterResponse<GetTranscriptionModelRequest> {

    GetTranscriptionModelResponse(JSONObject json, GetTranscriptionModelRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public TranscriptionModel body() {
        return TranscriptionModel.of(json);
    }

    /**
     * Unix seconds when the model was added
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return Json.get(json, "created", Json::integer);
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
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<TranscriptionModelEndpoint> endpoints() {
        return Json.getList(json, "endpoints", Json.list(TranscriptionModelEndpoint::of));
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
     * Typed inputs the model accepts, following the Models API V2 document.
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return Json.getList(json, "input_modalities", Json.list(ModelInputModalityV2::of));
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
     * Typed outputs with the /api/v1/audio/transcriptions request fields each accepts, following the Models API V2 document.
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return Json.getList(json, "output_modalities", Json.list(ModelOutputModalityV2::of));
    }
}
