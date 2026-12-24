package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * View of one speech-to-text (STT) model (schema {@code TranscriptionModel}).
 *
 * <p><strong>Widened-envelope trap:</strong> the top-level
 * {@link #inputModalities()} and {@link #outputModalities()} are the widened
 * Models API V2 union across all serving endpoints (enums unioned, numeric
 * ranges widened), so a value inside a top-level range or enum combination may
 * be accepted by no single endpoint. Always inspect {@link #endpoints()} to see
 * what a specific provider endpoint actually accepts (for example
 * {@code diarize}, {@code keyterms}, {@code response_format}, or
 * {@code timestamp_granularities}).
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterTranscriptionModel {

    private final JSONObject json;

    OpenRouterTranscriptionModel(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code id} - the model slug (e.g. {@code openai/whisper-1}).
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String id() {
        return OpenRouterAudioCatalogJson.optString(json, "id");
    }

    /**
     * JSON path: {@code name} - the display name.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String name() {
        return OpenRouterAudioCatalogJson.optString(json, "name");
    }

    /**
     * JSON path: {@code description} - the model description.
     *
     * @return the value, or {@code null} when absent or not a string
     */
    public String description() {
        return OpenRouterAudioCatalogJson.optString(json, "description");
    }

    /**
     * JSON path: {@code created} - Unix timestamp (seconds) when the model was
     * added.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long created() {
        return OpenRouterAudioCatalogJson.optLong(json, "created");
    }

    /**
     * JSON path: {@code input_modalities} - widened Models API V2 input
     * modalities across all endpoints. Inspect {@link #endpoints()} for exact
     * per-endpoint support.
     *
     * @return the input modalities, empty when absent or not an array
     */
    public List<OpenRouterTranscriptionInputModality> inputModalities() {
        return parseInputModalities(json);
    }

    /**
     * JSON path: {@code output_modalities} - widened Models API V2 output
     * modalities across all endpoints. Inspect {@link #endpoints()} for exact
     * per-endpoint support.
     *
     * @return the output modalities, empty when absent or not an array
     */
    public List<OpenRouterTranscriptionOutputModality> outputModalities() {
        return parseOutputModalities(json);
    }

    /**
     * JSON path: {@code endpoints} - each endpoint serving this STT model, with
     * its own exact Models API V2 members.
     *
     * @return the endpoints, empty when absent or not an array
     */
    public List<OpenRouterTranscriptionModelEndpoint> endpoints() {
        List<OpenRouterTranscriptionModelEndpoint> result = new ArrayList<>();
        try {
            JSONArray arr = json.optJSONArray("endpoints");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterTranscriptionModelEndpoint(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow
        }
        return result;
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
    }

    static List<OpenRouterTranscriptionInputModality> parseInputModalities(JSONObject parent) {
        List<OpenRouterTranscriptionInputModality> result = new ArrayList<>();
        try {
            JSONArray arr = parent.optJSONArray("input_modalities");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterTranscriptionInputModality(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow
        }
        return result;
    }

    static List<OpenRouterTranscriptionOutputModality> parseOutputModalities(JSONObject parent) {
        List<OpenRouterTranscriptionOutputModality> result = new ArrayList<>();
        try {
            JSONArray arr = parent.optJSONArray("output_modalities");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterTranscriptionOutputModality(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow
        }
        return result;
    }
}
