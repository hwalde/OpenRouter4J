package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.GetAnalyticsMetaResultData;
import de.entwicklertraining.openrouter4j.api.model.ListProvidersResultDataItem;
import de.entwicklertraining.openrouter4j.api.model.PublicZdrEndpoint;

import java.util.List;

/**
 * Demonstrates the routing-discovery and analytics-meta read endpoints:
 *
 * - GET /providers (the slugs the provider-routing options accept)
 * - GET /endpoints/zdr (the ZDR endpoint picture before enabling {@code zdr(true)})
 * - GET /analytics/meta (the metric/dimension names the analytics query
 *   builder needs; management key required)
 */
public class OpenRouterRoutingDiscoveryExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. All providers: the discovery counterpart of the order/only/ignore
        //    options of .provider(p -> ...) - these slugs are what those
        //    options accept.
        List<ListProvidersResultDataItem> providerList = client.providers().execute().data();
        System.out.println("Providers: " + providerList.size());
        for (ListProvidersResultDataItem provider : providerList.stream().limit(5).toList()) {
            System.out.printf("  %s (%s), datacenters %s%n",
                    provider.slug(),
                    provider.name(),
                    provider.datacenters());
        }

        // 2. ZDR endpoints: check before enabling zdr(true) that enough
        //    zero-data-retention endpoints remain for the models in play.
        List<PublicZdrEndpoint> endpoints = client.zdrEndpoints().execute().data();
        System.out.println("ZDR endpoints: " + endpoints.size());
        for (PublicZdrEndpoint endpoint : endpoints.stream().limit(5).toList()) {
            System.out.printf("  %s (%s, context %d, uptime 30m %.1f%%)%n",
                    endpoint.name(),
                    endpoint.providerName(),
                    endpoint.contextLength(),
                    endpoint.uptimeLast30m());
            // safety_retention: prompts are not retained by default, but the
            // provider may retain flagged prompts - a ZDR-enforced request
            // reaches these endpoints only when the account allows it.
            System.out.printf("    safety retention %s, service tier %s, per-workload perf %s%n",
                    endpoint.safetyRetention(),
                    endpoint.serviceTier(),
                    endpoint.perfLast30mByWorkload());
        }

        // 3. Analytics meta: the metric/dimension names the analyticsQuery()
        //    builder accepts (management key required). Remember the id
        //    trap: filters on enriched dimensions use the underlying id
        //    (permaslug for model, workspace UUID for workspace).
        GetAnalyticsMetaResultData meta = client.analyticsMeta().execute().data();
        System.out.println("Analytics metrics: " + meta.metrics().size()
                + ", dimensions: " + meta.dimensions().size()
                + ", operators: " + meta.operators().size()
                + ", granularities: " + meta.granularities().size());
        meta.metrics().forEach(metric ->
                System.out.println("  metric: " + metric.name() + " (" + metric.displayLabel() + ")"));
        meta.dimensions().forEach(dimension ->
                System.out.println("  dimension: " + dimension.name() + " (" + dimension.displayLabel() + ")"));
    }
}
