package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.OpenRouterFile;
import de.entwicklertraining.openrouter4j.api.model.OpenRouterFileDeleted;
import de.entwicklertraining.openrouter4j.api.model.OpenRouterFileList;
import de.entwicklertraining.openrouter4j.api.model.Upload;

import java.nio.charset.StandardCharsets;

/**
 * Demonstrates the Files API: upload a file (POST /files, multipart form,
 * max 100 MB), list the workspace files (GET /files), read the metadata of
 * one file (GET /files/{file_id}), download its content
 * (GET /files/{file_id}/content) and delete it again
 * (DELETE /files/{file_id} - irreversible). The document shape is
 * negotiated per request via the {@code _shape} field
 * (openrouter / openai / anthropic), so {@code body()} is a union:
 * {@code asOpenRouterFile()} reads the default shape and answers {@code null}
 * for the other two.
 */
public class OpenRouterFilesExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Upload a small text file from raw bytes (Upload.of(Path) reads
        //    a local file instead). workspace_id and provider travel as
        //    query parameters; provider is free-form (openai, anthropic, ...).
        OpenRouterFile uploaded = client.files().upload()
                .file(Upload.of("Hello from OpenRouter4J.".getBytes(StandardCharsets.UTF_8), "hello.txt"))
                .provider("openai")
                .execute()
                .body().asOpenRouterFile();
        System.out.println("Uploaded: " + uploaded.id()
                + " filename=" + uploaded.filename()
                + " size=" + uploaded.sizeBytes()
                + " shape=" + uploaded.shape());

        // 2. List the files of the workspace (limit 1-1000).
        OpenRouterFileList list = client.files().list()
                .limit(10)
                .execute()
                .body().asOpenRouterFileList();
        System.out.println("Files (" + list.data().size() + "), hasMore=" + list.hasMore() + ":");
        for (OpenRouterFile file : list.data()) {
            System.out.println("- " + file.id() + " filename=" + file.filename());
        }

        // 3. Read the metadata of the uploaded file. The single-file
        //    operations carry the same storage scope as upload/list: in a
        //    multi-workspace/multi-provider setup, address the file with
        //    workspaceId(...) / provider(...) - without them the request hits
        //    the default scope and a scoped file answers 404 there.
        OpenRouterFile metadata = client.files().get(uploaded.id())
                .provider("openai")
                .execute()
                .body().asOpenRouterFile();
        System.out.println("Metadata: downloadable=" + metadata.downloadable()
                + " createdAt=" + metadata.createdAt());

        // 4. Download the raw file bytes (same scope rules as the metadata read).
        //    saveTo(Path) writes them to disk instead.
        byte[] content = client.files().content(uploaded.id())
                .provider("openai")
                .execute()
                .bytes();
        System.out.println("Downloaded " + content.length + " bytes");

        // 5. Delete the file again (irreversible).
        OpenRouterFileDeleted deleted = client.files().delete(uploaded.id())
                .provider("openai")
                .execute()
                .body().asOpenRouterFileDeleted();
        System.out.println("Deleted: " + deleted.id() + " (" + deleted.type() + ")");
    }
}
