package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.Model;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Reads the public model catalogue (no key, no cost). Runs before an automatic release. */
@EnabledIfEnvironmentVariable(named = "OPENROUTER_LIVE", matches = "true")
class LiveSmokeTest {

    @Test
    void readsTheModelCatalogue() {
        List<Model> models = new OpenRouterClient().models().execute().data();
        assertThat(models).hasSizeGreaterThan(100).allSatisfy(model -> {
            assertThat(model.id()).contains("/");
            assertThat(model.pricing()).isNotNull();
        });
    }
}
