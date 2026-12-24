package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /files}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UploadFileResponse extends OpenRouterResponse<UploadFileRequest> {

    UploadFileResponse(JSONObject json, UploadFileRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public FileResponse body() {
        return FileResponse.of(json);
    }
}
