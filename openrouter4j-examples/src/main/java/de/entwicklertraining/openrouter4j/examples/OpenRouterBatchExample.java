package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.ListBatchesResponse;
import de.entwicklertraining.openrouter4j.api.model.BatchListItem;
import de.entwicklertraining.openrouter4j.api.model.BatchObject;
import de.entwicklertraining.openrouter4j.api.model.BatchResult;
import de.entwicklertraining.openrouter4j.api.model.BatchSubmitBodyRequestsItem;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionRequest;
import org.json.JSONObject;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Demonstrates the Batch API: submit asynchronous inference requests in one
 * call, poll until the batch is terminal, read the per-request results and
 * delete the batch. Batch inference is typically billed at ~50% of the
 * standard per-token pricing and must finish within the {@code 24h}
 * completion window.
 *
 * <p>Traps shown here: the model must have a {@code :batch} endpoint
 * variant, submission success ({@code 202 validating}) is not request
 * success, and per-request bodies are restricted (URL-only multimodal input,
 * no {@code stream: true}, no OpenRouter-orchestrated web search).
 */
public class OpenRouterBatchExample {

    /** The statuses that end the polling - no further change follows. */
    private static final Set<String> TERMINAL = Set.of("completed", "failed", "expired", "cancelled");

    public static void main(String[] args) throws InterruptedException {
        OpenRouterClient client = new OpenRouterClient();

        // Item bodies may come from an existing inference request (its
        // getBody() is reused verbatim) or from a plain Map in the shape
        // of the batch's endpoint. A body may omit "model" to inherit
        // the batch-level model; a body that sets its own model must match.
        OpenRouterChatCompletionRequest secondQuestion = client.chat().completion()
                .model("deepseek/deepseek-v4-flash-0731")
                .addMessage("user", "What is a batch API?")
                .build();

        BatchObject batch = client.batches().submit()
                .endpoint("/v1/chat/completions")
                .model("deepseek/deepseek-v4-flash-0731")
                .provider(p -> p.only("deepinfra"))
                // Optional webhook on the terminal batch status
                // (batch.completed/failed/cancelled/expired) - best-effort
                // delivery, so the polling below stays the fallback.
                .callbackUrl("https://example.com/openrouter-batch-webhook")
                .requests(
                        BatchSubmitBodyRequestsItem.builder()
                                .customId("req-0001")
                                .body(Map.of("messages", List.of(Map.of(
                                        "role", "user",
                                        "content", "Summarize OpenRouter in one sentence."))))
                                .build(),
                        BatchSubmitBodyRequestsItem.builder()
                                .customId("req-0002")
                                .body(new JSONObject(secondQuestion.getBody()))
                                .build())
                .execute()
                .body();
        System.out.println("Submitted batch " + batch.id() + ", status " + batch.status());

        // Poll until the batch reaches a terminal status.
        while (!TERMINAL.contains(batch.status())) {
            Thread.sleep(5000);
            batch = client.batches().get(batch.id()).execute().body();
            System.out.println("  status " + batch.status()
                    + (batch.requestCounts() == null ? ""
                            : " (" + batch.requestCounts().completed() + "/"
                                    + batch.requestCounts().total() + " completed)"));
        }

        // Read the per-request results - one entry per custom_id, each
        // carrying the standard chat completions response in its body.
        // A batch that failed as a whole has no results.
        List<BatchResult> results = batch.results() == null ? List.of() : batch.results();
        for (BatchResult result : results) {
            if (result.response() != null) {
                System.out.println(result.customId() + ": " + result.response().body()
                        .asBatchResultResponseBodyChatCompletion().choices().get(0).message().content());
            } else {
                System.out.println(result.customId() + " failed: " + result.error());
            }
        }
        if (batch.usage() != null) {
            System.out.println("Usage: " + batch.usage().totalTokens() + " tokens, cost "
                    + batch.usage().cost());
        }

        // List the batches of the workspace (metadata only, newest first).
        ListBatchesResponse list = client.batches().list()
                .limit(5)
                .status("completed", "failed")
                .execute();
        for (BatchListItem row : list.data()) {
            System.out.println("  " + row.id() + " " + row.status() + " " + row.model());
        }

        // Delete the terminal batch - purges its artifacts instead of
        // waiting out the 30-day retention window.
        System.out.println("Deleted: "
                + client.batches().delete(batch.id()).execute().deletion().openrouter());
    }
}
