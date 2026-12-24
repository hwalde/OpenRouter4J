package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /audio/transcriptions}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAudioTranscriptionsResponse extends OpenRouterResponse<CreateAudioTranscriptionsRequest> {

    CreateAudioTranscriptionsResponse(JSONObject json, CreateAudioTranscriptionsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public STTResponse body() {
        return STTResponse.of(json);
    }

    /**
     * Provider confidence for the whole transcript from 0 to 1, present when response_format is verbose_json and the provider scores the full transcript
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return Json.get(json, "confidence", Json::number);
    }

    /**
     * Duration of the input audio in seconds, present when response_format is verbose_json
     *
     * @return JSON field {@code duration}, {@code null} (a list or map: empty) when absent
     */
    public Double duration() {
        return Json.get(json, "duration", Json::number);
    }

    /**
     * Detected entities with character offsets into text, present when the provider runs entity detection
     *
     * @return JSON field {@code entities}, {@code null} (a list or map: empty) when absent
     */
    public List<STTEntity> entities() {
        return Json.getList(json, "entities", Json.list(STTEntity::of));
    }

    /**
     * Detected or forced language, present when response_format is verbose_json
     *
     * @return JSON field {@code language}, {@code null} (a list or map: empty) when absent
     */
    public String language() {
        return Json.get(json, "language", Json::string);
    }

    /**
     * Provider confidence in the detected language from 0 to 1, present when response_format is verbose_json and the provider scores language detection
     *
     * @return JSON field {@code language_confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double languageConfidence() {
        return Json.get(json, "language_confidence", Json::number);
    }

    /**
     * Timestamped transcript segments, present when response_format is verbose_json
     *
     * @return JSON field {@code segments}, {@code null} (a list or map: empty) when absent
     */
    public List<STTSegment> segments() {
        return Json.getList(json, "segments", Json.list(STTSegment::of));
    }

    /**
     * The task performed, present when response_format is verbose_json
     *
     * @return JSON field {@code task}, {@code null} (a list or map: empty) when absent
     */
    public String task() {
        return Json.get(json, "task", Json::string);
    }

    /**
     * The transcribed text
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return Json.get(json, "text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public STTUsage usage() {
        return Json.get(json, "usage", STTUsage::of);
    }

    /**
     * Timestamped words, present when the provider returns word-level timestamps
     *
     * @return JSON field {@code words}, {@code null} (a list or map: empty) when absent
     */
    public List<STTWord> words() {
        return Json.getList(json, "words", Json.list(STTWord::of));
    }
}
