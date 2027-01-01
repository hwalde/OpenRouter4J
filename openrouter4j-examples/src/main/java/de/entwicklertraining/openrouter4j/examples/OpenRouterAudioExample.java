package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateAudioSpeechRequest;
import de.entwicklertraining.openrouter4j.api.CreateAudioSpeechResponse;
import de.entwicklertraining.openrouter4j.api.CreateAudioTranscriptionsResponse;
import de.entwicklertraining.openrouter4j.api.GetSpeechModelResponse;
import de.entwicklertraining.openrouter4j.api.GetTranscriptionModelResponse;
import de.entwicklertraining.openrouter4j.api.model.ModelOutputModalityV2Transcription;
import de.entwicklertraining.openrouter4j.api.model.STTInlineInputAudio;
import de.entwicklertraining.openrouter4j.api.model.SpeechInputReference;
import de.entwicklertraining.openrouter4j.api.model.SpeechInputReferenceAudio;
import de.entwicklertraining.openrouter4j.api.model.SpeechInputReferenceImage;
import de.entwicklertraining.openrouter4j.api.model.SpeechInputReferenceText;
import de.entwicklertraining.openrouter4j.api.model.SpeechModelResponse;
import de.entwicklertraining.openrouter4j.api.model.TranscriptionModel;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/**
 * Demonstrates the dedicated Audio API: transcribing audio to text
 * (POST /audio/transcriptions) and synthesizing speech from text
 * (POST /audio/speech). The TTS response is a raw audio bytestream (mp3 or
 * pcm) held by the typed response.
 */
public class OpenRouterAudioExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Speech-to-text: the audio travels as raw base64 in the JSON
        //    body (input_audio.data). A publicly reachable file needs no upload:
        //    pass STTUrlInputAudio.builder().url("https://...").build() instead
        //    and the provider downloads it directly.
        String audioBase64 = Base64.getEncoder().encodeToString(Files.readAllBytes(Path.of("sample.wav")));
        CreateAudioTranscriptionsResponse transcription = client.audio().transcriptions()
                .model("openai/whisper-large-v3")
                .inputAudio(STTInlineInputAudio.builder().data(audioBase64).format("wav").build())
                .language("en")
                // Observability: end-user id and broadcast trace metadata
                // (never sent to the provider).
                .user("end-user-42")
                .trace(t -> t.traceId("support-call-4711").generationName("transcription"))
                // Provider passthrough: options reach only the provider that
                // serves the request.
                .provider(p -> p.options(o -> o.openai(Map.of("prompt", "Meeting transcript"))))
                // verbose_json additionally returns segments (and words with
                // timestampGranularities("word")) on OpenAI-compatible
                // providers. Speaker labelling and recognition-bias terms
                // round out the optional STT controls - both are supported
                // only by some providers (HTTP 400 otherwise) and may cost
                // extra; diarize requires verbose_json and then labels each
                // word in words[] with its speaker (speaker_label):
                // .responseFormat("verbose_json")
                // .diarize(true)
                // .keyterms("OpenRouter", "Scribe")
                .execute();

        System.out.println("Transcript: " + transcription.text());
        if (transcription.usage() != null) {
            System.out.println("Usage: input=" + transcription.usage().inputTokens()
                    + " output=" + transcription.usage().outputTokens()
                    + " seconds=" + transcription.usage().seconds()
                    + " cost=" + transcription.usage().cost());
        }

        // 2. Text-to-speech: the response body is the raw audio bytes
        //    (audio/mpeg for mp3, audio/pcm for pcm - 16-bit little-endian).
        //    instructions(...) are delivery hints (tone, pacing, emotion) -
        //    honored by the gpt-4o-mini-tts, Gemini TTS and Fish Audio
        //    models, silently ignored elsewhere.
        CreateAudioSpeechResponse speech = client.audio().speech()
                .model("mistralai/voxtral-mini-tts-2603")
                .input("Hello from OpenRouter4J.")
                .voice("en_paul_neutral")
                .responseFormat("mp3")
                .speed(1.0)
                .instructions("Speak in a warm and friendly tone.")
                .user("end-user-42")
                .trace(t -> t.traceId("support-call-4711").generationName("greeting-speech"))
                // Same provider passthrough as above, here with no options set.
                .provider(p -> p.options(o -> o.openai(Map.of())))
                .execute();

        // 3. Voice cloning/design reference parts - built here without
        //    executing to show the wire shape (no live call, no real asset):
        //    1-3 audio clips (SpeechInputReferenceAudio, inline data or a url),
        //    each transcript directly after its clip (SpeechInputReferenceText),
        //    plus at most one image_url scene image (SpeechInputReferenceImage) -
        //    or exactly one image part on its own for voice design. The parts
        //    are sent in the given order; the API rejects a second image part
        //    with HTTP 400. SpeechInputReference.of(Map) is the verbatim hatch
        //    for part shapes newer than this library.
        CreateAudioSpeechRequest referenceBody = client.audio().speech()
                .model("mistralai/voxtral-mini-tts-2603")
                .input("Hello from OpenRouter4J.")
                .inputReferences(
                        SpeechInputReference.of(SpeechInputReferenceAudio.builder()
                                .inputAudio(a -> a.data("data:audio/wav;base64,UklGRuQXDABXQVZF").format("wav"))
                                .build()),
                        SpeechInputReference.of(SpeechInputReferenceText.builder()
                                .text("I used to rule the world.")
                                .build()),
                        SpeechInputReference.of(SpeechInputReferenceImage.builder()
                                .imageUrl(i -> i.url("data:image/png;base64,iVBORw0KGgo"))
                                .build()),
                        SpeechInputReference.of(SpeechInputReferenceAudio.builder()
                                .inputAudio(a -> a.url("https://example.com/reference.wav"))
                                .build()))
                .build();
        System.out.println("reference body: " + referenceBody.getBody());

        Path out = speech.saveTo(Path.of("generated-speech.mp3"));
        System.out.println("Wrote " + out.toAbsolutePath() + " (" + speech.bytes().length + " bytes)");

        // 4. Model discovery for TTS and STT: inspect endpoints() rather than
        //    only the widened top-level envelope to see exact per-provider
        //    voices, response_format, speed bounds, instructions or diarize.
        List<SpeechModelResponse> ttsModels = client.audio().speechModels().execute().data();
        System.out.println("TTS models: " + ttsModels.size());
        GetSpeechModelResponse ttsModel = client.audio().speechModel("mistralai/voxtral-mini-tts-2603").execute();
        System.out.println("TTS model: " + ttsModel.id()
                + " endpoints=" + ttsModel.endpoints().size());
        ttsModel.endpoints().forEach(ep -> ep.outputModalities().forEach(output -> {
            if (output.supportedParameters() != null && output.supportedParameters().voice() != null) {
                System.out.println("  provider=" + ep.providerSlug()
                        + " voices=" + output.supportedParameters().voice().values());
            }
        }));

        List<TranscriptionModel> sttModels = client.audio().transcriptionModels().execute().data();
        System.out.println("STT models: " + sttModels.size());
        GetTranscriptionModelResponse sttModel = client.audio().transcriptionModel("openai/whisper-1").execute();
        System.out.println("STT model: " + sttModel.id()
                + " endpoints=" + sttModel.endpoints().size());
        sttModel.endpoints().forEach(ep -> ep.outputModalities().forEach(output -> {
            // An output modality is a union - only its transcription form
            // describes the STT parameters.
            ModelOutputModalityV2Transcription stt = output.asModelOutputModalityV2Transcription();
            if (stt != null && stt.supportedParameters() != null) {
                System.out.println("  provider=" + ep.providerSlug()
                        + " diarize=" + stt.supportedParameters().containsKey("diarize"));
            }
        }));
    }
}
