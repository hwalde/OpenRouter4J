package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * View of one text-to-speech (TTS) model (schema {@code SpeechModelResponse}).
 *
 * <p><strong>Widened-envelope trap:</strong> the top-level
 * {@link #inputModalities()} and {@link #outputModalities()} are the widened
 * union across all serving endpoints — enums are unioned, numeric ranges are
 * widened, and {@code max_characters} is the highest limit among endpoints — so
 * a value inside a top-level range or enum combination may be accepted by no
 * single endpoint. Always inspect {@link #endpoints()} to see the exact inputs
 * and speech parameters a specific provider endpoint accepts (for example which
 * voices, {@code response_format} values, {@code speed} bounds,
 * {@code instructions}, {@code separate_tracks}, or reference combinations).
 *
 * <p>Some endpoints route only after the caller accepts a provider requirement
 * such as a self-attestation; until then, a request to them is rejected with
 * HTTP 403 naming the requirement.
 *
 * <p>All accessors follow the swallow-and-return-{@code null}/empty convention
 * without coercing wrong-typed scalars. Use {@link #json()} for raw access.
 */
public final class OpenRouterSpeechModel {

    private final JSONObject json;

    OpenRouterSpeechModel(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code id} - the model slug (e.g. {@code openai/gpt-4o-mini-tts}).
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
     * JSON path: {@code created} - Unix timestamp (seconds) of when the model
     * was created.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long created() {
        return OpenRouterAudioCatalogJson.optLong(json, "created");
    }

    /**
     * JSON path: {@code input_modalities} - widened union of accepted input
     * modalities across all endpoints. Inspect {@link #endpoints()} for exact
     * per-endpoint support.
     *
     * @return the input modalities, empty when absent or not an array
     */
    public List<OpenRouterSpeechInputModality> inputModalities() {
        return parseInputModalities(json);
    }

    /**
     * JSON path: {@code output_modalities} - widened union of speech output
     * modalities across all endpoints. Inspect {@link #endpoints()} for exact
     * per-endpoint support.
     *
     * @return the output modalities, empty when absent or not an array
     */
    public List<OpenRouterSpeechOutputModality> outputModalities() {
        return parseOutputModalities(json);
    }

    /**
     * JSON path: {@code endpoints} - each endpoint serving this model, with the
     * exact inputs and speech output parameters that endpoint accepts.
     *
     * @return the endpoints, empty when absent or not an array
     */
    public List<OpenRouterSpeechModelEndpoint> endpoints() {
        List<OpenRouterSpeechModelEndpoint> result = new ArrayList<>();
        try {
            JSONArray arr = json.optJSONArray("endpoints");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterSpeechModelEndpoint(entry));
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

    static List<OpenRouterSpeechInputModality> parseInputModalities(JSONObject parent) {
        List<OpenRouterSpeechInputModality> result = new ArrayList<>();
        try {
            JSONArray arr = parent.optJSONArray("input_modalities");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterSpeechInputModality(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow
        }
        return result;
    }

    static List<OpenRouterSpeechOutputModality> parseOutputModalities(JSONObject parent) {
        List<OpenRouterSpeechOutputModality> result = new ArrayList<>();
        try {
            JSONArray arr = parent.optJSONArray("output_modalities");
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject entry = arr.optJSONObject(i);
                    if (entry != null) {
                        result.add(new OpenRouterSpeechOutputModality(entry));
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow
        }
        return result;
    }
}
