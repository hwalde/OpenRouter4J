package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.ObservabilityDestination;
import de.entwicklertraining.openrouter4j.api.model.ObservabilityLangfuseDestination;

import java.util.List;
import java.util.Map;

/**
 * Demonstrates the observability destination endpoints. All of them require a
 * <a href="https://openrouter.ai/docs/guides/overview/auth/management-api-keys">management key</a>
 * - a normal inference key is rejected with an authorization error.
 *
 * <p>Destinations are where traces are broadcast to; requests opt into
 * tracing via the {@code trace} request object ({@code trace(t -> t.traceId(...))}).
 * The {@code config} object is destination-type-specific and built here with
 * {@code config(Map)}. Secrets inside the config
 * (e.g. a Langfuse {@code secretKey}) are masked by the API in every response.
 *
 * <p>A returned destination has one typed form per type: the matching
 * {@code asObservability...Destination()} answers the typed view, the others
 * {@code null}. Fields that all types share are also readable without
 * knowing the type through {@code field(name)}.
 */
public class OpenRouterObservabilityExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. List the destinations of the account.
        List<ObservabilityDestination> destinations =
                client.observability().destinations().list().execute().data();
        System.out.println("Destinations: " + destinations.size());
        for (ObservabilityDestination destination : destinations) {
            System.out.printf("  %s (%s), enabled: %s, regions: %s%n",
                    destination.field("name"), destination.field("type"),
                    destination.field("enabled"), destination.field("regions"));
        }

        // 2. Create a Langfuse destination - type, name and config are
        //    required; the config keys depend on the type.
        ObservabilityLangfuseDestination created =
                client.observability().destinations().create()
                        .type("langfuse")
                        .name("Example Langfuse")
                        .config(Map.of(
                                "baseUrl", "https://us.cloud.langfuse.com",
                                "publicKey", "pk-lf-example",
                                "secretKey", "sk-lf-example-do-not-log"))
                        .privacyMode(true)
                        .samplingRate(1.0)
                        // Beta: per-token-kind usage and cost in the broadcast
                        // (only sent when it reconciles with the billed cost).
                        .broadcastGenerationCostAllocation(true)
                        .execute()
                        .data()
                        .asObservabilityLangfuseDestination();
        String id = created.id();
        System.out.println("Created destination " + id);

        // 3. Read one destination by id (config secrets arrive masked).
        ObservabilityLangfuseDestination fetched =
                client.observability().destinations().get(id).execute().data()
                        .asObservabilityLangfuseDestination();
        System.out.println("Fetched destination " + fetched.name()
                + ", sampling rate " + fetched.samplingRate());

        // 4. Disable it.
        client.observability().destinations().update(id)
                .enabled(false)
                .execute();
        System.out.println("Disabled destination " + id);

        // 5. Delete it (permanent).
        Boolean deleted = client.observability().destinations().delete(id).execute().deleted();
        System.out.println("Deleted: " + deleted);
    }
}
