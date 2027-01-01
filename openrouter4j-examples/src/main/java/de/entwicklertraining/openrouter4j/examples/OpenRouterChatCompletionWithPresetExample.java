package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionResponse;

/**
 * Demonstrates preset-based chat completions: a stored, versioned OpenRouter
 * preset supplies request defaults (provider routing, system prompt,
 * generation parameters, tools, ...) and the request body overrides them per
 * call. Replace "email-copywriter" with a preset that exists in your account.
 *
 * Two ways to reference a preset, with different model semantics (the third part of main shows
 * {@code preset(...)} on {@code client.messages()} and {@code client.responses()}):
 *
 * 1. {@code .model("@preset/email-copywriter")} - the preset chooses the model
 *    as well. An unknown slug fails loudly (404, preset_not_found).
 *
 * 2. {@code .preset("email-copywriter")} emits {@code "preset": "@preset/email-copywriter"}.
 *    Per the API the two are shallow-merged: every field present in the
 *    request overrides the preset's stored value, and preset fields not sent
 *    are preserved. Trap: setting a preset does not remove the model from the
 *    request (it carries the explicit {@code .model(...)} or the builder
 *    default), so the preset's model does not apply in this form - set the
 *    model you want explicitly. An unknown slug fails here too (404).
 *
 * The combined form {@code .model("deepseek/deepseek-v4-flash-0731@preset/email-copywriter")}
 * pins a model and applies the preset in one reference.
 *
 * Trap: {@code POST /presets/{slug}/chat/completions} is NOT an inference
 * route - it creates/updates a preset from a request body (management key
 * required). Presets are created/managed in the OpenRouter web UI or via the
 * management API.
 */
public class OpenRouterChatCompletionWithPresetExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. The preset supplies everything, including the model.
        OpenRouterChatCompletionResponse byReference = client.chat().completion()
                .model("@preset/email-copywriter")
                .addMessage("user", "Write a two-sentence product announcement for a coffee subscription.")
                .execute();
        print("@preset/ model reference", byReference);

        // 2. The preset field: model and temperature come from this request and win
        //    over the preset's values; everything not sent here falls back to the preset.
        OpenRouterChatCompletionResponse byField = client.chat().completion()
                .preset("email-copywriter")
                .model("deepseek/deepseek-v4-flash-0731") // sent as well - overrides the preset's model
                .temperature(0.2)                         // per-call override
                .addMessage("user", "Write a two-sentence product announcement for a coffee subscription.")
                .execute();
        print("preset body field", byField);

        // 3. The Messages and Responses builders take the preset the same way.
        System.out.println(client.messages()
                .model("deepseek/deepseek-v4-flash-0731")
                .maxTokens(2000) // leaves room for reasoning tokens before the answer
                .preset("email-copywriter")
                .addMessage("user", "Write a subject line for a coffee subscription.")
                .execute()
                .text());
        System.out.println(client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .preset("email-copywriter")
                .input("Write a subject line for a coffee subscription.")
                .execute()
                .outputText());
    }

    private static void print(String label, OpenRouterChatCompletionResponse response) {
        if (response.hasError()) {
            throw new IllegalStateException(label + ": OpenRouter failed: code=" + response.errorCode()
                    + " message=" + response.errorMessage());
        }
        System.out.println("[" + label + "] Answer: " + response.assistantMessage());
        System.out.println("[" + label + "] Model served: " + response.model()
                + ", provider: " + response.provider());
    }
}
