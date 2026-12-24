package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONObject;

import java.util.List;

/**
 * View of one provider endpoint serving a speech-to-text model (schema
 * {@code TranscriptionModelEndpoint}), carrying its own exact Models API V2
 * input and output modalities.
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterTranscriptionModelEndpoint {

    private final JSONObject json;

    OpenRouterTranscriptionModelEndpoint(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code provider_name} - the provider display name (e.g. {@code OpenAI}).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String providerName() {
        return OpenRouterAudioCatalogJson.optString(json, "provider_name");
    }

    /**
     * JSON path: {@code provider_slug} - the provider slug (e.g. {@code openai}).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String providerSlug() {
        return OpenRouterAudioCatalogJson.optString(json, "provider_slug");
    }

    /**
     * JSON path: {@code input_modalities} - exact Models API V2 input
     * modalities accepted by this endpoint.
     *
     * @return the input modalities, empty when absent or not an array
     */
    public List<OpenRouterTranscriptionInputModality> inputModalities() {
        return OpenRouterTranscriptionModel.parseInputModalities(json);
    }

    /**
     * JSON path: {@code output_modalities} - exact Models API V2 output
     * modalities and parameter descriptors accepted by this endpoint.
     *
     * @return the output modalities, empty when absent or not an array
     */
    public List<OpenRouterTranscriptionOutputModality> outputModalities() {
        return OpenRouterTranscriptionModel.parseOutputModalities(json);
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }
}
