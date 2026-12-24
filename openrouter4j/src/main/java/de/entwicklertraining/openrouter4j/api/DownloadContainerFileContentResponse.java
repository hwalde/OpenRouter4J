package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /containers/{container_id}/files/{file_id}/content}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DownloadContainerFileContentResponse extends OpenRouterResponse<DownloadContainerFileContentRequest> {

    private final byte[] content;

    DownloadContainerFileContentResponse(byte[] content, DownloadContainerFileContentRequest request) {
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
