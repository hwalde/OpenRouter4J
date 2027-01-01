package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateEmbeddingsResponse;
import de.entwicklertraining.openrouter4j.api.model.ContentPartInputVideo;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsInput;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsInputWithContentListItem;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsInputWithContentListItemContentItem;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsInputWithContentListItemContentItemImageUrl;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsInputWithContentListItemContentItemText;
import de.entwicklertraining.openrouter4j.api.model.CreateEmbeddingsResultDataItem;
import de.entwicklertraining.openrouter4j.api.model.EmbeddingsModel;
import de.entwicklertraining.openrouter4j.api.model.ProviderSortConfig;

import java.util.List;
import java.util.Map;

/**
 * Demonstrates POST /embeddings - creating embedding vectors for one or more
 * inputs - and GET /embeddings/models, the embedding-model listing.
 *
 * <p>Batch requests return one embedding per input, matched by the
 * {@code index} of each entry. With {@code encodingFormat("base64")} the
 * vector travels as base64 text and is read with {@code embedding().asString()}
 * instead of {@code embedding().asListDouble()}.
 *
 * <p>The {@code input} union carries five wire forms (string, string array,
 * token-id array, token-id array batch, multimodal item objects) - texts go
 * straight into {@code input(...)}, all other forms through
 * {@link EmbeddingsInput}. The last form set wins, exactly one
 * {@code input} value is emitted.
 */
public class OpenRouterEmbeddingsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // Which embedding models exist? (GET /embeddings/models)
        List<EmbeddingsModel> catalog = client.embeddingsModels().limit(5).execute().data();
        catalog.forEach(model -> System.out.println("Embedding model: " + model.id()));

        // One embedding per input, matched by index (POST /embeddings)
        CreateEmbeddingsResponse response = client.embeddings()
                .model("openai/text-embedding-3-small")
                .input("Paris is the capital of France.",
                        "Berlin is the capital of Germany.")
                .inputType("search_document")
                // Broadcast trace metadata (the embeddings request also has user(...)).
                .trace(t -> t.traceId("embedding-jobs"))
                // Observability grouping key, sent as the header x-session-id -
                // never sent to the provider.
                .xSessionId("embedding-session-42")
                // Response caching (header X-OpenRouter-Cache), for one hour.
                .xOpenRouterCache("true")
                .xOpenRouterCacheTTL(3600L)
                .execute();

        System.out.println("Model:            " + response.model());
        System.out.println("Prompt tokens:    " + response.usage().promptTokens());
        for (CreateEmbeddingsResultDataItem item : response.data()) {
            List<Double> vector = item.embedding().asListDouble();
            System.out.println("index=" + item.index()
                    + " dimensions=" + vector.size()
                    + " first=" + vector.get(0));
        }

        // Full provider preferences (the same ProviderPreferences object the
        // rerank and Decisions requests take): data collection, ZDR,
        // quantizations, price caps, latency/throughput preferences and sort.
        CreateEmbeddingsResponse routed = client.embeddings()
                .model("openai/text-embedding-3-small")
                .input("hello")
                .provider(p -> p
                        .dataCollection("deny")
                        .zdr(true)
                        .quantizations("int4", "fp8")
                        .maxPrice(m -> m.prompt("0.5").completion("1.0"))
                        .preferredMaxLatency(2.0)
                        .preferredMinThroughput(100.0)
                        .sort(ProviderSortConfig.builder().by("price").partition("none").build())
                        .enforceDistillableText(true))
                .execute();
        System.out.println("Routed embedding dimensions: " + dimensions(routed));

        // Multimodal input - the item-object form of `input`: one item per
        // input to embed, each carrying content parts (text, image_url, input_audio,
        // input_video, input_file).
        // Trap: only embedding models that declare the matching input
        // modality accept media parts - check client.embeddingsModels() /
        // EmbeddingsModel.inputModalities(); a text-only embedding model
        // answers HTTP 400.
        CreateEmbeddingsResponse multimodal = client.embeddings()
                .model("google/embeddinggemma-300m")
                .input(items(
                        item(imageUrl("https://example.com/photo.png"), text("what is shown in this image?")),
                        item(text("a plain text item alongside"))))
                .execute();
        System.out.println("Multimodal embeddings: " + multimodal.data().size());

        // Models that embed pre-tokenized input take token ids instead of
        // text: one token array ...
        CreateEmbeddingsResponse tokens = client.embeddings()
                .model("openai/text-embedding-3-small")
                .input(EmbeddingsInput.of(List.of(15496, 11, 262, 5764)))
                .execute();
        System.out.println("Token-array embedding dimensions: " + dimensions(tokens));

        // ... or a batch of token arrays (one embedding per row, matched by
        // index, exactly like the string batch).
        CreateEmbeddingsResponse tokenBatch = client.embeddings()
                .model("openai/text-embedding-3-small")
                .input(EmbeddingsInput.of(List.of(List.of(15496, 11), List.of(262, 5764))))
                .execute();
        System.out.println("Token-batch embeddings: " + tokenBatch.data().size());

        // Media parts (input_audio / input_video / input_file) carry a data URI
        // plus the format and mix freely with text in one item.
        CreateEmbeddingsResponse videoItem = client.embeddings()
                .model("google/embeddinggemma-300m")
                .input(items(item(
                        text("summarize this clip"),
                        EmbeddingsInputWithContentListItemContentItem.of(ContentPartInputVideo.builder()
                                .inputVideo(v -> v.data("data:video/mp4;base64,AAAAGGZ0eXBtcDQy").format("mp4"))
                                .build()))))
                .execute();
        System.out.println("Video-item embedding dimensions: " + dimensions(videoItem));

        // The verbatim hatch: of(...) also takes plain lists and maps, for part
        // shapes newer than this library - shown here with an input_audio part.
        CreateEmbeddingsResponse audioItem = client.embeddings()
                .model("google/embeddinggemma-300m")
                .input(EmbeddingsInput.of(List.of(Map.of("content", List.of(Map.of(
                        "type", "input_audio",
                        "input_audio", Map.of(
                                "data", "data:audio/wav;base64,UklGRiQAAABXQVZF",
                                "format", "wav")))))))
                .execute();
        System.out.println("Audio-item embedding dimensions: " + dimensions(audioItem));
    }

    private static int dimensions(CreateEmbeddingsResponse response) {
        return response.data().get(0).embedding().asListDouble().size();
    }

    // Short names for the item-object form of `input`.

    private static EmbeddingsInput items(EmbeddingsInputWithContentListItem... items) {
        return EmbeddingsInput.ofListEmbeddingsInputWithContentListItem(List.of(items));
    }

    private static EmbeddingsInputWithContentListItem item(EmbeddingsInputWithContentListItemContentItem... parts) {
        return EmbeddingsInputWithContentListItem.builder().content(parts).build();
    }

    private static EmbeddingsInputWithContentListItemContentItem text(String text) {
        return EmbeddingsInputWithContentListItemContentItem.of(
                EmbeddingsInputWithContentListItemContentItemText.builder().text(text).build());
    }

    private static EmbeddingsInputWithContentListItemContentItem imageUrl(String url) {
        return EmbeddingsInputWithContentListItemContentItem.of(
                EmbeddingsInputWithContentListItemContentItemImageUrl.builder().imageUrl(i -> i.url(url)).build());
    }
}
