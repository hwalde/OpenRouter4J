package de.entwicklertraining.openrouter4j;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Waits for asynchronous jobs (videos, image and speech jobs, batches):
 *
 * <pre>{@code
 * GetVideosResponse video = OpenRouterPolling.await(
 *         () -> client.videos().job(id).execute(),
 *         job -> !Set.of("pending", "in_progress").contains(job.status()),
 *         Duration.ofSeconds(5), Duration.ofMinutes(15));
 * }</pre>
 */
public final class OpenRouterPolling {

    private OpenRouterPolling() {
    }

    /**
     * Polls until {@code done} accepts the answer.
     *
     * @param poll     fetches the current state of the job
     * @param done     tells whether the job has ended, successfully or not
     * @param interval pause between two polls
     * @param timeout  time after which an {@link IllegalStateException} is thrown
     * @return the first answer {@code done} accepted
     */
    public static <T> T await(Supplier<T> poll, Predicate<? super T> done, Duration interval, Duration timeout) {
        Objects.requireNonNull(poll, "poll");
        Objects.requireNonNull(done, "done");
        long end = System.nanoTime() + timeout.toNanos();
        while (true) {
            T state = poll.get();
            if (done.test(state)) {
                return state;
            }
            if (System.nanoTime() + interval.toNanos() > end) {
                throw new IllegalStateException("job did not end within " + timeout);
            }
            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("interrupted while waiting for a job", e);
            }
        }
    }
}
