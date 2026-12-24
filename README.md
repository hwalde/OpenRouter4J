# OpenRouter4J

OpenRouter4J is a fluent Java client for the [OpenRouter API](https://openrouter.ai/docs). It gives you access to hundreds
of AI models from Java, type safe and as close to the raw API as possible.

> **A word from the author**
>
> I created this library because I was looking for a Java library that interacts with the OpenRouter API while staying as close to the raw API as possible. OpenRouter provides a unified API that gives you access to hundreds of AI models (OpenAI, Anthropic, Google, Meta, Mistral, and many more) through a single endpoint. I maintain similar libraries for Gemini, DeepSeek and OpenAI, each in its own repository so usage remains explicit.

Since version 2.0 the library is generated from the OpenRouter specification and covers every documented endpoint.

## Features

* **The whole API**: chat, embeddings, images, audio, video, files, batches, key management and everything else OpenRouter documents
* **Tool calling**: the model calls your Java code, the library runs the loop until the final answer is there
* **Structured outputs**: answers as JSON in the structure you define
* **Streaming**: read the answer while it is being written, also together with tool calling
* **Images, PDFs, audio and video** as input
* **Reasoning**: control how much a model thinks
* **Provider selection**: choose providers, price limits and data policy, with fallbacks to other models
* **Web search and other server tools** that run at OpenRouter
* **Caching** of prompts and responses to save money
* **Anthropic Messages and OpenAI Responses** format, if you prefer one of those
* **Retries and clear errors**, including rate limits
* **Never stuck on an old version**: `set("field", value)` sends fields newer than the library

There is a [runnable example for each feature](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples).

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

Create a client and use its fluent API. This [example](openrouter4j-examples/src/main/java/de/entwicklertraining/openrouter4j/examples/OpenRouterChatCompletionWithFunctionCallingExample.java) defines a tool the model can call:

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

The API key is read from the environment variable `OPENROUTER_API_KEY`. You can also pass it in code, together with
settings for retries and timeouts:

```java
OpenRouterClient client = new OpenRouterClient(
        ApiClientSettings.builder().build(),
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
