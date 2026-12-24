package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateRerankResponse;
import de.entwicklertraining.openrouter4j.api.model.CreateRerankBodyDocumentsItem;
import de.entwicklertraining.openrouter4j.api.model.CreateRerankBodyDocumentsItemObject;
import de.entwicklertraining.openrouter4j.api.model.CreateRerankResultResultsItem;

/**
 * Demonstrates POST /rerank - reranking documents against a query by
 * relevance. Results arrive sorted by relevance score descending and
 * reference the input documents by their index.
 */
public class OpenRouterRerankExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        CreateRerankResponse response = client.rerank()
                .model("cohere/rerank-v3.5")
                .query("What is the capital of France?")
                // Plain strings alone are just .documents("A", "B"); a
                // document that carries an image uses the typed form.
                .documents(
                        CreateRerankBodyDocumentsItem.of("Paris is the capital of France."),
                        CreateRerankBodyDocumentsItem.of("Berlin is the capital of Germany."),
                        CreateRerankBodyDocumentsItem.of(CreateRerankBodyDocumentsItemObject.builder()
                                .text("The Eiffel Tower is in Paris.")
                                .image("https://example.com/eiffel-tower.png")
                                .build()))
                .topN(2)
                // Observability: end-user id and broadcast trace metadata.
                .user("end-user-42")
                .trace(t -> t.traceId("rerank-jobs"))
                .execute();

        System.out.println("Model:        " + response.model());
        System.out.println("Provider:     " + response.provider());
        if (response.usage() != null) {
            System.out.println("Search units: " + response.usage().searchUnits());
        }
        for (CreateRerankResultResultsItem result : response.results()) {
            System.out.println("index=" + result.index()
                    + " score=" + result.relevanceScore()
                    + " text=" + result.document().text());
        }
    }
}
