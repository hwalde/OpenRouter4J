package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /videos/{jobId}/content}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListVideosContentResponse extends OpenRouterResponse<ListVideosContentRequest> {

    private final byte[] content;

    ListVideosContentResponse(byte[] content, ListVideosContentRequest request) {
        super(new JSONObject(), request);
        this.content = content == null ? new byte[0] : content;
    }

    /** @return the raw content */
    public byte[] bytes() {
        return content.clone();
    }

    /** Writes the content to a file. */
    public java.nio.file.Path saveTo(java.nio.file.Path file) throws java.io.IOException {
        return java.nio.file.Files.write(file, content);
    }
}
