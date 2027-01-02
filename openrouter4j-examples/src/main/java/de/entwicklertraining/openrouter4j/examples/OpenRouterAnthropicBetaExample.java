package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.messages.OpenRouterMessagesResponse;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Strict tool use on Claude. OpenRouter removes {@code strict: true} from the
 * tools, without an error, unless the request carries the
 * {@code x-anthropic-beta} value {@code structured-outputs-2025-11-13}.
 * {@code anthropicBeta(...)} exists on the Chat Completions, Messages and
 * Responses builders.
 *
 * Once the flag arrives, Claude requires {@code additionalProperties: false}
 * in every object of the schema and answers 400 without it. The tool is
 * therefore given as JSON.
 */
public class OpenRouterAnthropicBetaExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        JSONObject weather = new JSONObject()
                .put("name", "get_weather")
                .put("description", "Returns the weather of a city")
                .put("strict", true)
                .put("input_schema", new JSONObject()
                        .put("type", "object")
                        .put("properties", new JSONObject()
                                .put("city", new JSONObject().put("type", "string")))
                        .put("required", new JSONArray().put("city"))
                        .put("additionalProperties", false));

        OpenRouterMessagesResponse response = client.messages()
                .model("anthropic/claude-haiku-5.5")
                .maxTokens(500)
                .anthropicBeta("structured-outputs-2025-11-13")
                .addTool(weather)
                .addMessage("user", "What is the weather in Berlin?")
                .execute();

        // The model asks for the tool: a tool_use block with the checked arguments
        System.out.println(response.getJson().getJSONArray("content").toString(2));
    }
}
