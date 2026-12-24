package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

import java.util.List;

/**
 * View of the supported speech output parameters (schema
 * {@code SpeechSupportedParameters}).
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterSpeechSupportedParameters {

    private final JSONObject json;

    OpenRouterSpeechSupportedParameters(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * @return {@code true} when {@code instructions} is present as a JSON object
     */
    public boolean supportsInstructions() {
        return instructions() != null;
    }

    /**
     * JSON path: {@code instructions} - raw parameter descriptor when delivery
     * instructions are supported.
     *
     * @return the descriptor object, or {@code null} when absent or not an object
     */
    public JSONObject instructions() {
        return OpenRouterAudioCatalogJson.optObject(json, "instructions");
    }

    /**
     * @return {@code true} when {@code separate_tracks} is present as a JSON object
     */
    public boolean supportsSeparateTracks() {
        return separateTracks() != null;
    }

    /**
     * JSON path: {@code separate_tracks} - raw parameter descriptor when track
     * separation is supported.
     *
     * @return the descriptor object, or {@code null} when absent or not an object
     */
    public JSONObject separateTracks() {
        return OpenRouterAudioCatalogJson.optObject(json, "separate_tracks");
    }

    /**
     * JSON path: {@code response_format.values} - supported audio output
     * formats (e.g. {@code "mp3"}, {@code "pcm"}), empty when absent.
     *
     * @return the format values, never {@code null}
     */
    public List<String> responseFormats() {
        return OpenRouterAudioCatalogJson.optStringList(
                OpenRouterAudioCatalogJson.optObject(json, "response_format"), "values");
    }

    /**
     * JSON path: {@code stream_format.values} - supported stream formats (e.g.
     * {@code "audio"}, {@code "sse"}), empty when absent.
     *
     * @return the stream format values, never {@code null}
     */
    public List<String> streamFormats() {
        return OpenRouterAudioCatalogJson.optStringList(
                OpenRouterAudioCatalogJson.optObject(json, "stream_format"), "values");
    }

    /**
     * JSON path: {@code timestamp_granularities.values} - supported timing
     * granularities (e.g. {@code "word"}, {@code "character"}), empty when
     * timings are not supported.
     *
     * @return the granularity values, never {@code null}
     */
    public List<String> timestampGranularities() {
        return OpenRouterAudioCatalogJson.optStringList(
                OpenRouterAudioCatalogJson.optObject(json, "timestamp_granularities"), "values");
    }

    /**
     * JSON path: {@code speed.min} - minimum accepted speech speed multiplier.
     * Absent ({@code null}) means the provider documents no range (some
     * providers still forward {@code speed}).
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Double speedMin() {
        return OpenRouterAudioCatalogJson.optDouble(
                OpenRouterAudioCatalogJson.optObject(json, "speed"), "min");
    }

    /**
     * JSON path: {@code speed.max} - maximum accepted speech speed multiplier.
     * Absent ({@code null}) means the provider documents no range (some
     * providers still forward {@code speed}).
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Double speedMax() {
        return OpenRouterAudioCatalogJson.optDouble(
                OpenRouterAudioCatalogJson.optObject(json, "speed"), "max");
    }

    /**
     * JSON path: {@code voice.type} - {@code "enum"} when documented voices are
     * listed in {@link #voices()} (some providers also accept custom/cloned
     * voice IDs), {@code "unknown"} when {@code voice} is accepted without an
     * enumerated list, or {@code null} when absent.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String voiceType() {
        return OpenRouterAudioCatalogJson.optString(
                OpenRouterAudioCatalogJson.optObject(json, "voice"), "type");
    }

    /**
     * JSON path: {@code voice.values} - documented voice names, empty when
     * absent or when {@link #voiceType()} is {@code "unknown"}.
     *
     * @return the voice names, never {@code null}
     */
    public List<String> voices() {
        return OpenRouterAudioCatalogJson.optStringList(
                OpenRouterAudioCatalogJson.optObject(json, "voice"), "values");
    }

    /**
     * JSON path: {@code voice.references} - {@code "excluded"} when
     * {@code voice} is rejected alongside a non-empty {@code input_references},
     * or {@code null} when they may be combined or not specified.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String voiceReferences() {
        return OpenRouterAudioCatalogJson.optString(
                OpenRouterAudioCatalogJson.optObject(json, "voice"), "references");
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }
}
