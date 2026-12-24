package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.GetModelResponse;
import de.entwicklertraining.openrouter4j.api.GetModelsResponse;
import de.entwicklertraining.openrouter4j.api.ListModelsUserResponse;
import de.entwicklertraining.openrouter4j.api.model.Model;
import de.entwicklertraining.openrouter4j.api.model.ModelBenchmarks;
import de.entwicklertraining.openrouter4j.api.model.PricingOverride;
import de.entwicklertraining.openrouter4j.api.model.PublicEndpoint;
import de.entwicklertraining.openrouter4j.api.model.PublicPricing;
import de.entwicklertraining.openrouter4j.api.model.TextGeneration;

import java.util.List;

/**
 * Demonstrates the model-catalog endpoints:
 *
 * - GET /models (typed filters, e.g. by supported parameters - the data behind
 *   the {@code requireParameters(true)} pitfall)
 * - GET /models/count
 * - GET /models/user (the models the account may use)
 * - GET /model/{author}/{slug} (one entry)
 * - GET /models/{author}/{slug}/endpoints (the serving endpoints of a model)
 */
public class OpenRouterModelsCatalogExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Full catalog, filtered: models that support structured outputs,
        //    sorted by price. supported_parameters is the catalog question
        //    behind the requireParameters(true) trap of the chat builder.
        GetModelsResponse list = client.models()
                .supportedParameters("response_format")
                .maxOutputPrice("2.0")
                .sort("pricing-low-to-high")
                .limit(10)
                .execute();

        System.out.println("Models supporting response_format (first " + list.data().size() + "):");
        for (Model model : list.data()) {
            System.out.printf("  %s (%s) - completion %s USD/token, output modalities %s%n",
                    model.id(),
                    model.name(),
                    model.pricing().completion(),
                    model.architecture().outputModalities());
        }

        // 2. Filter by quality signals: recent models with a tool-calling
        //    success rate of at least 80% (fraction in [0,1]) and a minimum
        //    Artificial Analysis intelligence index (0-100).
        GetModelsResponse capable = client.models()
                .minToolSuccessRate("0.8")
                .minIntelligenceIndex("30")
                .maxAgeDays(365)
                .limit(10)
                .execute();
        System.out.println("Recent capable models (first " + capable.data().size() + "):");
        for (Model m : capable.data()) {
            System.out.println("  " + m.id() + " / " + m.name());
        }

        // 3. Count.
        Long count = client.modelsCount().execute().data().count();
        System.out.println("Catalog size: " + count);

        // 4. The models this account may use (filtered by user preferences,
        //    privacy settings, guardrails and optional harness client policy,
        //    sorted server-side).
        ListModelsUserResponse userModels = client.userModels()
                .sort("pricing-low-to-high")
                .client("claude_code")
                .limit(5)
                .execute();
        System.out.println("First user models (claude_code, cheapest first): "
                + userModels.data().stream().map(Model::id).toList());

        // 5. One entry with its typed pricing and architecture data.
        GetModelResponse one = client.model("deepseek/deepseek-v4-flash-0731").execute();
        Model model = one.data();
        if (model != null) {
            System.out.println("deepseek/deepseek-v4-flash-0731:");
            System.out.println("  context length: " + model.contextLength());
            System.out.println("  supported parameters: " + model.supportedParameters());
            System.out.println("  top provider moderated: " + model.topProvider().isModerated());
            System.out.println("  default parameters: " + model.defaultParameters());
            System.out.println("  per-request limits: " + model.perRequestLimits());
            if (model.reasoning() != null) {
                System.out.println("  reasoning: default effort " + model.reasoning().defaultEffort()
                        + ", mandatory " + model.reasoning().mandatory()
                        + ", supported efforts " + model.reasoning().supportedEfforts());
            }
            ModelBenchmarks benchmarks = model.benchmarks();
            if (benchmarks != null && benchmarks.artificialAnalysis() != null) {
                System.out.println("  benchmarks: intelligence index " + benchmarks.artificialAnalysis().intelligenceIndex()
                        + ", coding agent index " + benchmarks.artificialAnalysis().codingAgentIndex());
            }
            if (benchmarks != null && benchmarks.designArena() != null) {
                System.out.println("  design-arena rows: " + benchmarks.designArena().size());
            }
            PublicPricing pricing = model.pricing();
            // The newer price fields, and the date/size-scoped overrides - a
            // cost estimate must consult the overrides, not only the base
            // prices, whenever any are present.
            System.out.println("  image token/output, audio output, reasoning, web search: "
                    + pricing.imageToken() + " / " + pricing.imageOutput()
                    + " / " + pricing.audioOutput() + " / " + pricing.internalReasoning()
                    + " / " + pricing.webSearch());
            System.out.println("  cache write 1h / input audio cache / discount: "
                    + pricing.inputCacheWrite1h() + " / " + pricing.inputAudioCache()
                    + " / " + pricing.discount());
            if (pricing.overrides() != null && !pricing.overrides().isEmpty()) {
                PricingOverride first = pricing.overrides().get(0);
                System.out.println("  pricing override for prompt size > " + first.minPromptTokens()
                        + " on " + first.utcDays() + " " + first.utcStart() + "-" + first.utcEnd()
                        + " UTC: prompt " + first.prompt() + " / completion " + first.completion());
            }
        }

        // 6. The serving endpoints of that model (per-provider picture: the
        //    limits, prices and routing-relevant reliability numbers of each
        //    endpoint).
        List<PublicEndpoint> endpointList =
                client.modelEndpoints("deepseek/deepseek-v4-flash-0731").execute().data().endpoints();
        System.out.println("Endpoints: " + endpointList.size());
        for (PublicEndpoint endpoint : endpointList.stream().limit(5).toList()) {
            System.out.printf("  %s (tag %s, context %d, uptime 30m %s)%n",
                    endpoint.name(),
                    endpoint.tag(),
                    endpoint.contextLength(),
                    endpoint.uptimeLast30m());
            // Latency/throughput percentiles and the per-workload figures
            // behind them - only visible when authenticated.
            if (endpoint.latencyLast30m() != null) {
                System.out.printf("    latency p50 %s ms / throughput p50 %s tok/s%n",
                        endpoint.latencyLast30m().p50(),
                        endpoint.throughputLast30m() != null ? endpoint.throughputLast30m().p50() : null);
            }
            if (endpoint.perfLast30mByWorkload() != null && endpoint.perfLast30mByWorkload().textGeneration() != null) {
                TextGeneration text = endpoint.perfLast30mByWorkload().textGeneration();
                System.out.printf("    text_generation: %s requests, latency p50 %s ms%n",
                        text.requestCount(),
                        text.latency() != null ? text.latency().p50() : null);
            }
            // tool_choice in supported_parameters only says the parameter is
            // accepted; the per-variant flags say which values passed testing.
            if (endpoint.supportsToolChoice() != null) {
                System.out.printf("    tool_choice auto %s / function %s / none %s / required %s%n",
                        endpoint.supportsToolChoice().auto(),
                        endpoint.supportsToolChoice().function(),
                        endpoint.supportsToolChoice().none(),
                        endpoint.supportsToolChoice().required());
            }
            System.out.printf("    service tier %s, native tools %s%n",
                    endpoint.serviceTier(), endpoint.nativeTools().keySet());
        }
    }
}
