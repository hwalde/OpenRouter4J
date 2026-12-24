package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /files/{file_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteFileResponse extends OpenRouterResponse<DeleteFileRequest> {

    DeleteFileResponse(JSONObject json, DeleteFileRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public FileDeleteResponse body() {
        return FileDeleteResponse.of(json);
    }
}
