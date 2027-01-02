package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterJsonSchema;
import de.entwicklertraining.openrouter4j.OpenRouterToolDefinition;
import de.entwicklertraining.openrouter4j.OpenRouterToolResult;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionResponse;
import org.json.JSONObject;

/**
 * Strict tool use on Claude. OpenRouter removes {@code strict: true} from the
 * tools, without an error, unless the request carries the
 * {@code x-anthropic-beta} value {@code structured-outputs-2025-11-13}.
 * {@code anthropicBeta(...)} exists on the Chat Completions, Messages and
 * Responses builders.
 */
public class OpenRouterAnthropicBetaExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        OpenRouterToolDefinition weather = OpenRouterToolDefinition.builder("get_weather")
                .description("Returns the weather of a city")
                .parameter("city", OpenRouterJsonSchema
                        .stringSchema("Name of the city"), true)
                .strict(true)
                .callback(context -> OpenRouterToolResult.of(new JSONObject()
                        .put("city", context.arguments().getString("city"))
                        .put("weather", "sunny, 21 degrees")))
                .build();

        OpenRouterChatCompletionResponse response = client.chat().completion()
                .model("anthropic/claude-haiku-5.5")
                .anthropicBeta("structured-outputs-2025-11-13")
                .addTool(weather)
                .addMessage("user", "What is the weather in Berlin?")
                .execute();

        System.out.println(response.assistantMessage());
    }
}
