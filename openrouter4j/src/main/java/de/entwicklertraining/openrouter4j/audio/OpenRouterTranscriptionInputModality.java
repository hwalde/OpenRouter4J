package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

import java.util.List;

/**
 * View of one Models API V2 input modality member (schema
 * {@code ModelInputModalityV2}) returned on STT model catalog endpoints.
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterTranscriptionInputModality {

    private final JSONObject json;

    OpenRouterTranscriptionInputModality(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code type} - modality discriminator (typically {@code "audio"},
     * or any other Models API V2 input modality type verbatim).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String type() {
        return OpenRouterAudioCatalogJson.optString(json, "type");
    }

    /**
     * JSON path: {@code supported_inputs} - raw supported-inputs descriptor
     * object.
     *
     * @return the object, or {@code null} when absent or not an object
     */
    public JSONObject supportedInputs() {
        return OpenRouterAudioCatalogJson.optObject(json, "supported_inputs");
    }

    /**
     * JSON path: {@code supported_inputs.formats.values} - supported input
     * media MIME formats (e.g. {@code "audio/wav"}, {@code "audio/mpeg"}),
     * empty when absent.
     *
     * @return the format values, never {@code null}
     */
    public List<String> formats() {
        JSONObject formats = OpenRouterAudioCatalogJson.optObject(supportedInputs(), "formats");
        return OpenRouterAudioCatalogJson.optStringList(formats, "values");
    }

    /**
     * JSON path: {@code supported_inputs.sources.values} - supported input
     * transport sources (e.g. {@code "url"}, {@code "base64"}), empty when
     * absent.
     *
     * @return the source values, never {@code null}
     */
    public List<String> sources() {
        JSONObject sources = OpenRouterAudioCatalogJson.optObject(supportedInputs(), "sources");
        return OpenRouterAudioCatalogJson.optStringList(sources, "values");
    }

    /**
     * JSON path: {@code supported_inputs.max_content_size_bytes.value} -
     * maximum accepted content size in bytes.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long maxContentSizeBytes() {
        JSONObject maxSize = OpenRouterAudioCatalogJson.optObject(
                supportedInputs(), "max_content_size_bytes");
        return OpenRouterAudioCatalogJson.optLong(maxSize, "value");
    }

    /**
     * JSON path: {@code supported_inputs.max_duration_seconds.value} - maximum
     * accepted audio/media duration in seconds.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Double maxDurationSeconds() {
        JSONObject maxDuration = OpenRouterAudioCatalogJson.optObject(
                supportedInputs(), "max_duration_seconds");
        return OpenRouterAudioCatalogJson.optDouble(maxDuration, "value");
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
