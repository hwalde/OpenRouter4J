package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.RealtimeEndpoint;
import de.entwicklertraining.openrouter4j.api.model.RealtimeModel;

import java.util.List;

/**
 * Demonstrates the realtime model listing (alpha): GET /api/alpha/realtime/models
 * and GET /api/alpha/realtime/models/{author}/{slug}.
 *
 * <p>The listing shows what the API key may use. The realtime session itself is a
 * WebSocket, which this library does not cover.
 */
public class OpenRouterRealtimeModelsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        List<RealtimeModel> models = client.realtime().models().execute().data();
        models.forEach(model -> System.out.println("Realtime model: " + model.id()));

        // Filter by feature, here the models that accept video input.
        models.stream()
                .filter(model -> model.inputModalities().stream().anyMatch(m -> "video".equals(m.type())))
                .forEach(model -> System.out.println("Accepts video: " + model.id()));

        if (models.isEmpty()) {
            return;
        }

        // One model by its id; the answer is the model itself, without a data wrapper.
        String id = models.get(0).id();
        for (RealtimeEndpoint endpoint : client.realtime().model(id).execute().endpoints()) {
            System.out.println(id + " on " + endpoint.providerSlug()
                    + ": protocol " + endpoint.protocol()
                    + ", events " + endpoint.eventSchema()
                    + ", delegation " + endpoint.delegationModes());
        }
    }
}
