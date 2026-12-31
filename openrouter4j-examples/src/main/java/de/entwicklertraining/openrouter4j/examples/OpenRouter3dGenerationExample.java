package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterPolling;
import de.entwicklertraining.openrouter4j.api.Create3dGenerationResponse;
import de.entwicklertraining.openrouter4j.api.Get3dGenerationResponse;
import de.entwicklertraining.openrouter4j.api.model.ThreeDModel;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Locale;

/**
 * Generates a 3D model (alpha API): list the models, submit a job (POST /api/alpha/3d), poll it
 * until it is finished and download the mesh. Running this costs money for every generation.
 */
public class OpenRouter3dGenerationExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        for (ThreeDModel model : client.threeD().models().execute().data()) {
            System.out.println(model.id() + " price per generation: " + model.pricing().request() + " USD");
        }

        Create3dGenerationResponse submitted = client.threeD().generate()
                .model("tencent/hy-3d-3.6")
                .prompt("A low-poly cactus")
                .outputFormat("glb")
                .faceCount(20_000)
                .execute();
        System.out.println("job " + submitted.id());

        // A failed or expired job does not throw, check status().
        Get3dGenerationResponse job = OpenRouterPolling.await(
                () -> client.threeD().job(submitted.id()).execute(),
                j -> !"queued".equals(j.status()) && !"in_progress".equals(j.status()),
                Duration.ofSeconds(10), Duration.ofMinutes(15));
        System.out.println("status " + job.status() + ", error " + job.error());

        if (!"completed".equals(job.status()) || job.unsignedUrls() == null || job.unsignedUrls().isEmpty()) {
            return;
        }
        download(job.unsignedUrls().get(0), System.getenv("OPENROUTER_API_KEY"), Path.of("cactus.glb"));
    }

    /**
     * The download URL answers 302 to a short-lived signed URL. The library does not follow
     * redirects, so this uses the JDK client: the key goes to OpenRouter only, never to the
     * signed URL. The download URL comes from a response, so it is checked before the key is sent.
     */
    private static void download(String url, String apiKey, Path target) throws IOException, InterruptedException {
        HttpClient http = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).build();
        URI source = URI.create(url);
        String host = source.getHost() == null ? "" : source.getHost().toLowerCase(Locale.ROOT);
        if (!"https".equalsIgnoreCase(source.getScheme())
                || !(host.equals("openrouter.ai") || host.endsWith(".openrouter.ai"))) {
            throw new IOException("refusing to send the API key to " + host);
        }
        HttpResponse<Void> redirect = http.send(
                HttpRequest.newBuilder(source).header("Authorization", "Bearer " + apiKey).build(),
                HttpResponse.BodyHandlers.discarding());
        URI signed = redirect.headers().firstValue("Location")
                .filter(location -> redirect.statusCode() == 302 && location.startsWith("https://"))
                .map(URI::create)
                .orElseThrow(() -> new IOException("no download URL, HTTP " + redirect.statusCode()));
        HttpResponse<Path> file = http.send(HttpRequest.newBuilder(signed).build(),
                HttpResponse.BodyHandlers.ofFile(target));
        if (file.statusCode() != 200) {
            throw new IOException("download failed, HTTP " + file.statusCode());
        }
        System.out.println("wrote " + target.toAbsolutePath());
    }
}
