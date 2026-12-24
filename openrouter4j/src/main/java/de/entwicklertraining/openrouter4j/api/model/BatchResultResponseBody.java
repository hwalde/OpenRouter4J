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
public final class BatchResultResponseBody extends JsonValue {

    private BatchResultResponseBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBody of(Object raw) {
        return raw == null ? null : new BatchResultResponseBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BatchResultResponseBodyChatCompletion} form. */
    public static BatchResultResponseBody of(BatchResultResponseBodyChatCompletion value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyChatCompletion}, or {@code null} when it has another form */
    public BatchResultResponseBodyChatCompletion asBatchResultResponseBodyChatCompletion() {
        return Json.<BatchResultResponseBodyChatCompletion>as(raw(), BatchResultResponseBodyChatCompletion::matches, BatchResultResponseBodyChatCompletion::of);
    }

    /** Creates this value from its {@code OpenResponsesResult} form. */
    public static BatchResultResponseBody of(OpenResponsesResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenResponsesResult}, or {@code null} when it has another form */
    public OpenResponsesResult asOpenResponsesResult() {
        return Json.<OpenResponsesResult>as(raw(), OpenResponsesResult::matches, OpenResponsesResult::of);
    }

    /** Creates this value from its {@code BatchResultResponseBodyMessage} form. */
    public static BatchResultResponseBody of(BatchResultResponseBodyMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyMessage}, or {@code null} when it has another form */
    public BatchResultResponseBodyMessage asBatchResultResponseBodyMessage() {
        return Json.<BatchResultResponseBodyMessage>as(raw(), BatchResultResponseBodyMessage::matches, BatchResultResponseBodyMessage::of);
    }

    /** Creates this value from its {@code BatchResultResponseBodyList} form. */
    public static BatchResultResponseBody of(BatchResultResponseBodyList value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyList}, or {@code null} when it has another form */
    public BatchResultResponseBodyList asBatchResultResponseBodyList() {
        return Json.<BatchResultResponseBodyList>as(raw(), BatchResultResponseBodyList::matches, BatchResultResponseBodyList::of);
    }

    /** Creates this value from its {@code BatchResultResponseBodyAudioSpeech} form. */
    public static BatchResultResponseBody of(BatchResultResponseBodyAudioSpeech value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchResultResponseBodyAudioSpeech}, or {@code null} when it has another form */
    public BatchResultResponseBodyAudioSpeech asBatchResultResponseBodyAudioSpeech() {
        return Json.<BatchResultResponseBodyAudioSpeech>as(raw(), BatchResultResponseBodyAudioSpeech::matches, BatchResultResponseBodyAudioSpeech::of);
    }

    /** Creates this value from its {@code STTResponse} form. */
    public static BatchResultResponseBody of(STTResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code STTResponse}, or {@code null} when it has another form */
    public STTResponse asSTTResponse() {
        return Json.<STTResponse>as(raw(), STTResponse::matches, STTResponse::of);
    }

    /** Creates this value from its {@code BatchImageGenerationResponse} form. */
    public static BatchResultResponseBody of(BatchImageGenerationResponse value) {
        return of((Object) value);
    }

    /** @return this value as {@code BatchImageGenerationResponse}, or {@code null} when it has another form */
    public BatchImageGenerationResponse asBatchImageGenerationResponse() {
        return Json.<BatchImageGenerationResponse>as(raw(), BatchImageGenerationResponse::matches, BatchImageGenerationResponse::of);
    }
}
