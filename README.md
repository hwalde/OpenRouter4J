# OpenRouter4J

**Call 480+ AI models from Java through [OpenRouter](https://openrouter.ai). One client, one API key.**

```java
OpenRouterClient client = new OpenRouterClient();

String answer = client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .addMessage("user", "Explain Java records in two sentences.")
        .execute()
        .assistantMessage();
```

Want to try Claude, GPT or Gemini instead? Change the model name. No second SDK, no second account. Models differ in what
they support, such as tools or images, but the Java API you write against stays the same.

> **A word from the author**
>
> I created this library because I was looking for a Java library that interacts with the OpenRouter API while staying as close to the raw API as possible. I maintain similar libraries for Gemini, DeepSeek and OpenAI, each in its own repository so usage remains explicit.

## Features

* **The whole API, not a subset.** All 216 operations are covered, from chat and embeddings to image generation and key management. The code is generated from OpenRouter's official specification and checked against it
* **Let the model call your Java code.** You write the method, the library handles the back and forth until the answer is there
* **Get JSON instead of prose.** Define the structure you want the answer in
* **Show answers while they are written.** Streaming works for chat, messages and responses, in chat also while the model calls your tools
* **Send more than text.** Images, PDFs, audio and video
* **Keep costs under control.** Set price limits, cache prompts and responses, see what each call cost
* **Survive a provider outage.** Name fallback models or let OpenRouter switch to another provider
* **Decide where your data goes.** Choose providers by name or by data policy
* **Don't wait for a release.** If OpenRouter adds a field, send it right away with `set("field", value)`

Pick one and run it: most [examples](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples) only need your API key.

## Installation

Requires Java 21. Add the dependency from Maven Central:

```xml
<dependency>
    <groupId>de.entwicklertraining</groupId>
    <artifactId>openrouter4j</artifactId>
    <version>2.0.0</version>
</dependency>
```

Coming from 1.x? See the [migration guide](MIGRATION.md).

## Basic Usage

Here the model needs the weather, so it calls your code. You only write the part in `callback`
([full example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithFunctionCallingExample.java)):

```java
OpenRouterToolDefinition weatherFunction = OpenRouterToolDefinition.builder("get_local_weather")
        .description("Get weather information for a location.")
        .parameter("location", OpenRouterJsonSchema.stringSchema("Name of the city"), true)
        .callback(ctx -> {
            String loc = ctx.arguments().getString("location");
            return OpenRouterToolResult.of(new JSONObject().put("weather", "Sunny in " + loc + " with a high of 25°C."));
        })
        .build();

OpenRouterClient client = new OpenRouterClient(); // reads the API key from OPENROUTER_API_KEY

OpenRouterChatCompletionResponse resp = client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .systemInstruction("You are a helpful assistant.")
        .addMessage("user", "What's the weather in Berlin?")
        .addTool(weatherFunction)
        .execute();
System.out.println(resp.assistantMessage());
```

### Any Other Endpoint

Everything else follows the same pattern. If you know the OpenRouter docs, you know the method names:

```java
CreateRerankResponse ranking = client.rerank()
        .model("cohere/rerank-v3.5")
        .query("What is the capital of France?")
        .documents("Paris is the capital of France.", "Berlin is the capital of Germany.")
        .topN(1)
        .provider(p -> p.order("Cohere").allowFallbacks(false))
        .execute();

client.files().upload().file(Upload.of(Path.of("report.pdf"))).execute();
```

### Vision Example

```java
OpenRouterClient client = new OpenRouterClient();
OpenRouterChatCompletionResponse response = client.chat().completion()
        .model("z-ai/glm-5.3-flash")
        .addMessage("user", "What's in this image?")
        .addImageByUrl("https://example.com/image.jpg")
        .execute();
System.out.println(response.assistantMessage());
```

More inputs: [local images](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithVisionBase64Example.java), [PDFs, audio and video](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithFileAudioVideoExample.java).

### Provider Selection

OpenRouter picks a provider for you. You can also choose one yourself:

```java
client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .provider("deepinfra")
        .allowFallbacks(false)   // only this provider, no silent switch to another one
        .requireParameters(true) // only providers that support everything in this request
        .addMessage("user", "Hello!")
        .execute();
```

Price limits, data policy and sorting by speed or price are shown in the
[provider preferences example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithProviderPreferencesExample.java).

### Streaming Example

```java
client.chat().completion()
        .model("deepseek/deepseek-v4-flash-0731")
        .addMessage("user", "Explain streaming APIs in 3-4 sentences.")
        .stream(new StreamingResponseHandler<String>() {
            @Override public void onData(String chunk) { System.out.print(chunk); }
            @Override public void onComplete() { System.out.println(); }
            @Override public void onError(Throwable error) { error.printStackTrace(); }
        })
        .execute();
```

Streaming works together with tools, see the
[streaming with function calling example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionStreamingWithFunctionCallingExample.java).

### Configuring the Client

The API key is read from the environment variable `OPENROUTER_API_KEY`. You can also pass it in code. The settings apply to
calls you send with `executeWithExponentialBackoff()`, which retries after rate limits and server errors:

```java
OpenRouterClient client = new OpenRouterClient(
        ApiClientSettings.builder().maxRetries(5).build(),
        ApiHttpConfiguration.builder().header("Authorization", "Bearer " + apiKey).build());
```

To show your app's name in the OpenRouter rankings, see the [app attribution example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithAppAttributionExample.java).

## Project Structure

* **`openrouter4j`**: the library. The packages `api` and `api.model` are generated, please change the [generator](generator/README.md) instead
* **`openrouter4j-examples`**: runnable examples

## Building

```bash
mvn verify
```

## License

MIT, see [LICENSE](LICENSE).
