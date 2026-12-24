package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /audio/speech/models/{author}/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetSpeechModelResponse extends OpenRouterResponse<GetSpeechModelRequest> {

    GetSpeechModelResponse(JSONObject json, GetSpeechModelRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public SpeechModelResponse body() {
        return SpeechModelResponse.of(json);
    }

    /**
     * Unix timestamp (seconds) of when the model was created
     *
     * @return JSON field {@code created}, or {@code null} when absent
     */
    public Long created() {
        return Json.get(json, "created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code description}, or {@code null} when absent
     */
    public String description() {
        return Json.get(json, "description", Json::string);
    }

    /**
     * Each endpoint serving the model, with exactly the inputs and parameters it accepts. Some endpoints route only after the caller accepts a provider requirement such as a self-attestation; until then, a request to them is rejected with a 403 that names the requirement.
     *
     * @return JSON field {@code endpoints}, or {@code null} when absent
     */
    public List<SpeechModelEndpoint> endpoints() {
        return Json.get(json, "endpoints", Json.list(SpeechModelEndpoint::of));
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<SpeechInputModality> inputModalities() {
        return Json.get(json, "input_modalities", Json.list(SpeechInputModality::of));
    }

    /**
     *
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return Json.get(json, "name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<SpeechOutputModality> outputModalities() {
        return Json.get(json, "output_modalities", Json.list(SpeechOutputModality::of));
    }
}
