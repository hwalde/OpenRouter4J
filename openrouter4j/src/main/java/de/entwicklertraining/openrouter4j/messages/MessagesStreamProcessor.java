package de.entwicklertraining.openrouter4j.messages;

import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * The event stream of {@code POST /messages}: like any server-sent event stream, but complete at Anthropic's
 * {@code message_stop} event as well - the stream does not necessarily end with {@code data: [DONE]}.
 */
final class MessagesStreamProcessor implements StreamProcessor<String> {

    private final SSEStreamProcessor<String> events =
            new SSEStreamProcessor<>(String.class, SSEStreamProcessor.CommonExtractors.RAW_JSON);

    @Override
    public void processLine(String line, StreamingResponseHandler<String> handler) throws StreamProcessingException {
        events.processLine(line, handler);
    }

    @Override
    public boolean isCompletionLine(String line) {
        if (events.isCompletionLine(line)) {
            return true;
        }
        if (!line.startsWith("data:")) {
            return false;
        }
        try {
            return "message_stop".equals(new JSONObject(line.substring(5).trim()).optString("type"));
        } catch (JSONException notJson) {
            return false;
        }
    }

    @Override
    public boolean isMetadataLine(String line) {
        return events.isMetadataLine(line);
    }

    @Override
    public StreamingFormat getFormat() {
        return events.getFormat();
    }

    @Override
    public void reset() {
        events.reset();
    }
}
