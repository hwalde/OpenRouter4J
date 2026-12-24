package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

/**
 * View of one Models API V2 output modality member (schema
 * {@code ModelOutputModalityV2}) returned on STT model catalog endpoints.
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterTranscriptionOutputModality {

    private final JSONObject json;

    OpenRouterTranscriptionOutputModality(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code type} - modality discriminator (typically
     * {@code "transcription"}, or any other Models API V2 output modality type
     * verbatim).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String type() {
        return OpenRouterAudioCatalogJson.optString(json, "type");
    }

    /**
     * JSON path: {@code streaming} - whether streaming output is supported for
     * this modality.
     *
     * @return the value, or {@code null} when absent or not a boolean
     */
    public Boolean streaming() {
        return OpenRouterAudioCatalogJson.optBoolean(json, "streaming");
    }

    /**
     * JSON path: {@code supported_parameters} - raw map of request parameter
     * names (such as {@code "response_format"}, {@code "timestamp_granularities"},
     * {@code "diarize"}, {@code "keyterms"}) to {@code ParameterDescriptor}
     * objects.
     *
     * @return the object, or {@code null} when absent or not an object
     */
    public JSONObject supportedParameters() {
        return OpenRouterAudioCatalogJson.optObject(json, "supported_parameters");
    }

    /**
     * Convenience lookup for one entry inside {@link #supportedParameters()}.
     *
     * @param parameterName the parameter key (e.g. {@code "response_format"})
     * @return the raw {@code ParameterDescriptor} object, or {@code null} when
     *         absent, {@code parameterName} is {@code null}, or not an object
     */
    public JSONObject supportedParameter(String parameterName) {
        if (parameterName == null) {
            return null;
        }
        return OpenRouterAudioCatalogJson.optObject(supportedParameters(), parameterName);
    }

    /**
     * JSON path: {@code passthrough_parameters} - raw map of parameter names to
     * {@code ParameterDescriptor} objects accepted as provider passthroughs.
     *
     * @return the object, or {@code null} when absent or not an object
     */
    public JSONObject passthroughParameters() {
        return OpenRouterAudioCatalogJson.optObject(json, "passthrough_parameters");
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }
}
