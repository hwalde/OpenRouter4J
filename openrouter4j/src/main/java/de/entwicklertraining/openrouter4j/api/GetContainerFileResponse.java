package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /containers/{container_id}/files/{file_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetContainerFileResponse extends OpenRouterResponse<GetContainerFileRequest> {

    GetContainerFileResponse(JSONObject json, GetContainerFileRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ContainerFile body() {
        return ContainerFile.of(json);
    }

    /**
     * File size in bytes.
     *
     * @return JSON field {@code bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long bytes() {
        return Json.get(json, "bytes", Json::integer);
    }

    /**
     * The container the file belongs to — echoes the `container_id` path parameter (OpenAI field name).
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return Json.get(json, "container_id", Json::string);
    }

    /**
     * Unix timestamp (seconds) when the file was last synced.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public Long createdAt() {
        return Json.get(json, "created_at", Json::integer);
    }

    /**
     * Container file id: `cfile_` + base64url of the file path.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return Json.get(json, "object", Json::string);
    }

    /**
     * Container-relative file path.
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public String path() {
        return Json.get(json, "path", Json::string);
    }

    /**
     * Container files are always produced by the assistant sandbox.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return Json.get(json, "source", Json::string);
    }
}
