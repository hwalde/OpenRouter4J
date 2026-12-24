package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyAudioSpeechAudio extends JsonValue {

    private BatchResultResponseBodyAudioSpeechAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyAudioSpeechAudio of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyAudioSpeechAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample} form. */
    public static BatchResultResponseBodyAudioSpeechAudio of(BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample}, or {@code null} when it has another form */
    public BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample asBatchResultResponseBodyAudioSpeechAudioWithBitsPerSample() {
        return Json.<BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample>as(raw(), BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample::matches, BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample::of);
    }

    /** Creates this value from its {@code BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2} form. */
    public static BatchResultResponseBodyAudioSpeechAudio of(BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2}, or {@code null} when it has another form */
    public BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 asBatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2() {
        return Json.<BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2>as(raw(), BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2::matches, BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2::of);
    }

    /** @return JSON field {@code bits_per_sample}, which every form has, or {@code null} when absent */
    public Double bitsPerSample() {
        return get("bits_per_sample", Json::number);
    }

    /** @return JSON field {@code channels}, which every form has, or {@code null} when absent */
    public Long channels() {
        return get("channels", Json::integer);
    }

    /** @return JSON field {@code format}, which every form has, or {@code null} when absent */
    public String format() {
        return get("format", Json::string);
    }

    /** @return JSON field {@code sample_rate}, which every form has, or {@code null} when absent */
    public Long sampleRate() {
        return get("sample_rate", Json::integer);
    }
}
