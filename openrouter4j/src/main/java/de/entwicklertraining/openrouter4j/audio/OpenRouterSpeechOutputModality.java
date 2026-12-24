package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

import java.util.List;

/**
 * View of one TTS output modality member (schema {@code SpeechOutputModality}).
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterSpeechOutputModality {

    private final JSONObject json;

    OpenRouterSpeechOutputModality(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code type} - modality discriminator (typically {@code "speech"}).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String type() {
        return OpenRouterAudioCatalogJson.optString(json, "type");
    }

    /**
     * JSON path: {@code languages} - BCP 47 language tags documented by the
     * provider (e.g. {@code "en"}, {@code "hi"}, {@code "pt-BR"}). Empty when
     * absent (not described).
     *
     * @return the language tags, never {@code null}
     */
    public List<String> languages() {
        return OpenRouterAudioCatalogJson.optStringList(json, "languages");
    }

    /**
     * JSON path: {@code supported_parameters} - typed view of the speech
     * parameters supported by this output modality.
     *
     * @return the view, or {@code null} when absent or not an object
     */
    public OpenRouterSpeechSupportedParameters supportedParameters() {
        JSONObject params = OpenRouterAudioCatalogJson.optObject(json, "supported_parameters");
        return params != null ? new OpenRouterSpeechSupportedParameters(params) : null;
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }
}
