package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

/**
 * View of one TTS input modality member (schema {@code SpeechInputModality} —
 * {@code text}, {@code audio}, {@code image}, or {@code video}).
 *
 * <p>{@code audio} and {@code image} describe {@code input_references} for
 * voice cloning, voice design, or {@code separate_tracks}; {@code video}
 * describes a reference video the generated audio is made for.
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterSpeechInputModality {

    private final JSONObject json;

    OpenRouterSpeechInputModality(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code type} - modality discriminator ({@code "text"},
     * {@code "audio"}, {@code "image"}, {@code "video"}, or an unknown future
     * value verbatim).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String type() {
        return OpenRouterAudioCatalogJson.optString(json, "type");
    }

    /**
     * JSON path: {@code max_characters} (on {@code text}) - maximum characters
     * accepted in {@code input}, summed over turns. On the model envelope this
     * is the highest limit among its endpoints; absence means no character
     * limit is published (not that input is unlimited).
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Integer maxCharacters() {
        return OpenRouterAudioCatalogJson.optInteger(json, "max_characters");
    }

    /**
     * JSON path: {@code turns} (on {@code text}) - {@code "optional"} when
     * {@code input} may also be a multi-speaker turn array (cannot be combined
     * with {@code input_references}), {@code "required"} when {@code input}
     * must be a turn array with at least two distinct voices, or {@code null}
     * when {@code input} is a plain string.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String turns() {
        return OpenRouterAudioCatalogJson.optString(json, "turns");
    }

    /**
     * JSON path: {@code supported_inputs} (on {@code audio}, {@code image},
     * {@code video}) - raw supported-inputs object.
     *
     * @return the object, or {@code null} when absent or not an object
     */
    public JSONObject supportedInputs() {
        return OpenRouterAudioCatalogJson.optObject(json, "supported_inputs");
    }

    /**
     * JSON path: {@code supported_inputs.references.min} - minimum number of
     * reference parts accepted for this modality.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Integer referenceMin() {
        JSONObject refs = OpenRouterAudioCatalogJson.optObject(supportedInputs(), "references");
        return OpenRouterAudioCatalogJson.optInteger(refs, "min");
    }

    /**
     * JSON path: {@code supported_inputs.references.max} - maximum number of
     * reference parts accepted for this modality.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Integer referenceMax() {
        JSONObject refs = OpenRouterAudioCatalogJson.optObject(supportedInputs(), "references");
        return OpenRouterAudioCatalogJson.optInteger(refs, "max");
    }

    /**
     * JSON path: {@code supported_inputs.audio} (on {@code image}) -
     * {@code "required"} when an image reference is accepted only together with
     * an audio reference, {@code "excluded"} when accepted only without one, or
     * {@code null} when either is allowed or not applicable.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String audioRequirement() {
        return OpenRouterAudioCatalogJson.optString(supportedInputs(), "audio");
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }
}
