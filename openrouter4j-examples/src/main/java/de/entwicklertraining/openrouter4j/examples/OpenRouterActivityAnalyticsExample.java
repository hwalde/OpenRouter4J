package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.GetUserActivityResponse;
import de.entwicklertraining.openrouter4j.api.model.ActivityItem;
import de.entwicklertraining.openrouter4j.api.model.ClassifierFiltersFilter;
import de.entwicklertraining.openrouter4j.api.model.ClassifierScalarFilter;
import de.entwicklertraining.openrouter4j.api.model.ClassifierSetFilter;
import de.entwicklertraining.openrouter4j.api.model.QueryAnalyticsResultData;

/**
 * Demonstrates the usage endpoints:
 *
 * - GET /activity - per-day, per-model, per-endpoint usage rows (typed)
 * - POST /analytics/query - the metric/dimension query engine (rows are
 *   free-form objects keyed by the requested metrics and dimensions)
 *
 * <p>OpenRouter requires a management key for both endpoints.
 */
public class OpenRouterActivityAnalyticsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Activity rows for one day.
        GetUserActivityResponse activity = client.activity()
                .date("2026-09-14")
                .execute();

        System.out.println("Activity rows: " + activity.data().size());
        for (ActivityItem item : activity.data()) {
            System.out.printf("  %s %s via %s - %d request(s), %d/%d tokens, %.4f USD%n",
                    item.date(),
                    item.model(),
                    item.providerName(),
                    item.requests(),
                    item.promptTokens(),
                    item.completionTokens(),
                    item.usage());
        }

        // 2. Analytics query: daily request counts per model over a window.
        QueryAnalyticsResultData analytics = client.analyticsQuery()
                .metrics("request_count", "cost")
                .dimensions("model")
                .granularity("day")
                .timeRange(t -> t.start("2026-09-01T00:00:00Z").end("2026-09-14T23:59:59Z"))
                .orderBy(o -> o.field_("request_count").direction("desc"))
                .limit(100)
                .execute()
                .data();

        System.out.println("Analytics rows: " + analytics.metadata().rowCount()
                + " (query time " + analytics.metadata().queryTimeMs()
                + " ms, truncated: " + analytics.metadata().truncated() + ")");
        for (Object row : analytics.data()) {
            System.out.println("  " + row);
        }
        // Filter-resolution warnings do not fail the query:
        if (analytics.warnings() != null && !analytics.warnings().isEmpty()) {
            System.out.println("Warnings: " + analytics.warnings());
        }

        // 3. Classifier dimensions and filters (custom tags; requires an active
        //    classifier on the workspace). Both objects must share one classifier_id.
        String classifierId = "550e8400-e29b-41d4-a716-446655440000";
        QueryAnalyticsResultData byClassifierTag = client.analyticsQuery()
                .metrics("request_count")
                .classifierDimensions(d -> d
                        .classifierId(classifierId)
                        .dimensionNames("department")
                        .includeNulls(true))
                .classifierFilters(f -> f
                        .classifierId(classifierId)
                        .filters(
                                ClassifierFiltersFilter.of(ClassifierScalarFilter.builder()
                                        .field_("department").operator("eq").value("Engineering").build()),
                                ClassifierFiltersFilter.of(ClassifierScalarFilter.builder()
                                        .field_("seats").operator("eq").value(25).build()),
                                ClassifierFiltersFilter.of(ClassifierSetFilter.builder()
                                        .field_("work_type").operator("in").value("consulting", "support").build())))
                .execute()
                .data();

        System.out.println("Rows by department tag: " + byClassifierTag.metadata().rowCount());
    }
}
