package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateImagesRequest;
import de.entwicklertraining.openrouter4j.api.CreateImagesResponse;
import de.entwicklertraining.openrouter4j.api.ListImageModelsResponse;
import de.entwicklertraining.openrouter4j.api.model.ContentPartImage;
import de.entwicklertraining.openrouter4j.api.model.ImageGenerationResponseDataItem;
import de.entwicklertraining.openrouter4j.api.model.ImageModelListItem;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

/**
 * Demonstrates the dedicated Image API: discovering the image models
 * (GET /images/models) and generating an image (POST /images). The generated
 * bytes arrive base64-encoded in {@code b64_json} and are decoded here
 * with the JDK's {@link Base64}.
 */
public class OpenRouterImageGenerationExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Discover the image generation models.
        ListImageModelsResponse models = client.images().models().execute();
        System.out.println("Image generation models:");
        for (ImageModelListItem model : models.data()) {
            System.out.println("- " + model.id() + " (" + model.name() + ")"
                    + " streaming=" + model.supportsStreaming());
        }

        // 2. Generate an image. Per-endpoint capabilities and pricing of a
        //    model are available via client.images().modelEndpoints("author/slug").
        CreateImagesResponse response = client.images().generate()
                .model("bytedance-seed/seedream-5-0-flash")
                .prompt("a red panda astronaut floating in space, studio lighting")
                .aspectRatio("16:9")
                .outputFormat("png")
                .execute();

        System.out.println("created: " + response.created());
        if (response.usage() != null) {
            System.out.println("total tokens: " + response.usage().totalTokens()
                    + ", cost: " + response.usage().cost());
        }

        if (!response.data().isEmpty()) {
            ImageGenerationResponseDataItem image = response.data().get(0);
            byte[] bytes = Base64.getDecoder().decode(image.b64Json());
            Path out = Path.of("generated-image.png");
            Files.write(out, bytes);
            System.out.println("Wrote " + image.mediaType() + " image to " + out.toAbsolutePath()
                    + " (" + bytes.length + " bytes)");
        }
        // 3. Animation and markup options (model-dependent): frame_count /
        //    frame_duration_ms apply to output_format "gif" on animation
        //    models (each enforces its own sub-range server-side); the markup
        //    overlay (transparent PNG, same dimensions as the first reference
        //    image) guides edits on markup-guided-editing models and is
        //    ignored otherwise. A gpt-image-2.6-family model honors both.
        //    Use your own reachable image URLs for the reference and the
        //    overlay.
        CreateImagesResponse gif = client.images().generate()
                .model("openai/gpt-image-2.6-sunburst")
                .prompt("animate the panda waving, draw an arrow to the hand")
                .outputFormat("gif")
                .frameCount(8)
                .frameDurationMs(100)
                .inputReferences(imageUrl("https://example.com/panda.png"))
                .markup(m -> m.imageUrl(i -> i.url("https://example.com/markup.png")))
                .execute();
        System.out.println("animation cost: " + (gif.usage() != null ? gif.usage().cost() : null));

        // The overlay can also travel inline as a data URL, so a local image
        // needs no hosting. Built here without executing to show the wire
        // shape.
        CreateImagesRequest inline = client.images().generate()
                .model("openai/gpt-image-2.6-sunburst")
                .prompt("draw an arrow here")
                .inputReferences(imageUrl("https://example.com/diagram.png"))
                .markup(m -> m.imageUrl(i -> i.url("data:image/png;base64,iVBOR...")))
                .build();
        System.out.println("inline markup body: " + inline.getBody());
        System.out.println("alias path: " + openAiCompatiblePath(client));
    }

    /**
     * The same generation through the OpenAI-compatible path POST /images/generations, for gateways
     * and logs that expect it. Request and response are those of {@code images().generate()}.
     */
    static String openAiCompatiblePath(OpenRouterClient client) {
        return client.images().generateOpenAiCompatible()
                .model("bytedance-seed/seedream-5-0-flash")
                .prompt("a red panda astronaut floating in space")
                .build()
                .getRelativeUrl();
    }

    private static ContentPartImage imageUrl(String url) {
        return ContentPartImage.builder().imageUrl(i -> i.url(url)).build();
    }
}
