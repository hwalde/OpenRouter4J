package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateCompletionResponse;

/**
 * The legacy Completions API (POST /completions): the model continues a plain text instead of
 * answering messages. For conversations use {@code client.chat().completion()}. The model catalog
 * lists per model whether {@code /api/v1/completions} is offered. This builder does not stream.
 */
public class OpenRouterTextCompletionExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        CreateCompletionResponse response = client.completions().create()
                .model("meta-llama/llama-3.1-8b-instruct")
                .prompt("The capital of France is")
                .maxTokens(8)
                .temperature(0)
                .stop("\n")
                .execute();

        System.out.println(response.choices().get(0).text());
    }
}
