package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterPolling;
import de.entwicklertraining.openrouter4j.api.CreateVideosResponse;
import de.entwicklertraining.openrouter4j.api.GetVideosResponse;
import de.entwicklertraining.openrouter4j.api.ListVideosModelsResponse;
import de.entwicklertraining.openrouter4j.api.model.VideoModel;

import java.nio.file.Path;
import java.time.Duration;

/**
 * Demonstrates the async video generation API: submit a job (POST /videos,
 * answers 202 with a polling URL), wait for it to reach a terminal state
 * (GET /videos/{jobId}, polled by OpenRouterPolling) and
 * download the finished video bytes (GET /videos/{jobId}/content).
 */
public class OpenRouterVideoGenerationExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Discover the video generation models (supported durations,
        //    resolutions, frame images, audio support, ...).
        ListVideosModelsResponse models = client.videos().models().execute();
        System.out.println("Video generation models:");
        for (VideoModel model : models.data()) {
            System.out.println("- " + model.id() + " durations=" + model.supportedDurations()
                    + " audio=" + model.generateAudio());
        }

        // 2. Submit the job. The submission response is 202 (pending).
        CreateVideosResponse submitted = client.videos().generate()
                .model("google/gemini-omni-1.2-flash")
                .prompt("A serene mountain landscape at sunset, time-lapse clouds")
                .aspectRatio("16:9")
                .resolution("720p")
                .duration(8)
                .execute();

        System.out.println("job " + submitted.id() + " status: " + submitted.status());

        // 3. Poll until the job is terminal (every 5 s, for at most 15 min).
        //    A failed job does not throw - check status().
        GetVideosResponse finished = OpenRouterPolling.await(
                () -> client.videos().job(submitted.id()).execute(),
                job -> !"pending".equals(job.status()) && !"in_progress".equals(job.status()),
                Duration.ofSeconds(5), Duration.ofMinutes(15));

        System.out.println("final status: " + finished.status()
                + ", cost: " + (finished.usage() != null ? finished.usage().cost() : null)
                + ", error: " + finished.error());
        System.out.println("urls: " + finished.unsignedUrls());

        if (!"completed".equals(finished.status())) {
            return;
        }

        // 3b. Continuation: chain a new job to the finished one via
        //     previous_job_id (here it extends the earlier video).
        CreateVideosResponse extended = client.videos().generate()
                .model("google/gemini-omni-1.2-flash")
                .prompt("The same mountain landscape as dawn breaks, storm clouds rolling in")
                .previousJobId(finished.id())
                .execute();
        System.out.println("continuation job " + extended.id() + " status: " + extended.status());

        // 4. Download the raw video bytes (typically mp4). A multi-output job
        // can address each generated video with index(0), index(1), ...
        Path out = client.videos().jobContent(finished.id()).index(0).execute()
                .saveTo(Path.of("generated-video.mp4"));
        System.out.println("Wrote " + out.toAbsolutePath());
    }
}
