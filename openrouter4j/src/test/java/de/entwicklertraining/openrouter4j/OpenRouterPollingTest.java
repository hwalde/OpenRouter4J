package de.entwicklertraining.openrouter4j;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OpenRouterPollingTest {

    @Test
    void returnsTheFirstFinishedState() {
        AtomicInteger calls = new AtomicInteger();
        assertThat(OpenRouterPolling.await(calls::incrementAndGet, n -> n == 3, Duration.ofMillis(1), Duration.ofSeconds(5)))
                .isEqualTo(3);
        assertThat(calls).hasValue(3);
    }

    @Test
    void givesUpAfterTheTimeout() {
        assertThatThrownBy(() -> OpenRouterPolling.await(() -> 1, n -> false, Duration.ofMillis(5), Duration.ofMillis(20)))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("did not end");
    }
}
