package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.files.OpenRouterFile;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileContentResponse;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileDeleteResponse;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileGetResponse;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileListRequest;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileListResponse;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileUploadResponse;
import de.entwicklertraining.openrouter4j.files.OpenRouterFileUsageResponse;

import java.nio.charset.StandardCharsets;

/**
 * Demonstrates the Files API: upload a file (POST /files, multipart form,
 * max 100 MB), list the workspace files (GET /files), read the metadata of
 * one file (GET /files/{file_id}), download its content
 * (GET /files/{file_id}/content), read the storage usage
 * (GET /files/usage) and delete the file again
 * (DELETE /files/{file_id} - irreversible). The document shape is
 * negotiated per request via the {@code _shape} field
 * (openrouter / openai / anthropic).
 */
public class OpenRouterFilesExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Upload a small text file from raw bytes (fileByPath(Path) reads
        //    a local file instead). workspace_id and provider travel as
        //    query parameters; provider is free-form (openai, anthropic, ...).
        OpenRouterFileUploadResponse uploaded = client.files().upload()
                .fileByBytes("Hello from OpenRouter4J.".getBytes(StandardCharsets.UTF_8), "hello.txt")
                .provider("openai")
                .execute();

        OpenRouterFile uploadedFile = uploaded.file();
        System.out.println("Uploaded: " + uploadedFile.id()
                + " filename=" + uploadedFile.filename()
                + " size=" + uploadedFile.sizeBytes()
                + " shape=" + uploadedFile.shape());

        // 2. List the files of the workspace (limit 1-1000).
        OpenRouterFileListResponse<OpenRouterFileListRequest> list = client.files().list()
                .limit(10)
                .execute();
        System.out.println("Files (" + list.files().size() + "), hasMore=" + list.hasMore() + ":");
        for (OpenRouterFile file : list.files()) {
            System.out.println("- " + file.id() + " filename=" + file.filename());
        }

        // 3. Read the metadata of the uploaded file. The single-file
        //    operations carry the same storage scope as upload/list: in a
        //    multi-workspace/multi-provider setup, address the file with
        //    workspaceId(...) / provider(...) - without them the request hits
        //    the default scope and a scoped file answers 404 there.
        OpenRouterFileGetResponse metadata = client.files().get(uploadedFile.id())
                .provider("openai")
                .execute();
        System.out.println("Metadata: downloadable=" + metadata.file().downloadable()
                + " createdAt=" + metadata.file().createdAt());

        // 4. Download the raw file bytes (same scope rules as the metadata read).
        OpenRouterFileContentResponse content = client.files().content(uploadedFile.id())
                .provider("openai")
                .execute();
        System.out.println("Downloaded " + content.length() + " bytes");

        // 5. Read entity-wide storage usage and the authorized workspace's
        //    breakdown (limit_bytes is null when uncapped; in-flight uploads
        //    are not counted). The breakdown covers the caller's default
        //    workspace; .workspaceId("<workspace-uuid>") selects another one.
        OpenRouterFileUsageResponse usage = client.files().usage().execute();
        System.out.println("Storage usage: used=" + usage.usedBytes()
                + " limit=" + usage.limitBytes()
                + (usage.workspace() != null
                        ? " workspaceFiles=" + usage.workspace().fileBytes()
                                + " workspaceSessions=" + usage.workspace().sessionBytes()
                        : ""));

        // 6. Delete the file again (irreversible - guarded so a missing file
        //    does not fail the example).
        if (uploadedFile.id() != null) {
            OpenRouterFileDeleteResponse deleted = client.files().delete(uploadedFile.id())
                    .provider("openai")
                    .execute();
            System.out.println("Deleted: " + deleted.isDeleted() + " (" + deleted.type() + ")");
        }
    }
}
