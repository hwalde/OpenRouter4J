package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.GetAppRankingsResponse;
import de.entwicklertraining.openrouter4j.api.GetBenchmarksResponse;
import de.entwicklertraining.openrouter4j.api.model.AppRankingsItem;
import de.entwicklertraining.openrouter4j.api.model.RankingsDailyItem;
import de.entwicklertraining.openrouter4j.api.model.SessionCostItem;
import de.entwicklertraining.openrouter4j.api.model.TaskClassificationItem;
import de.entwicklertraining.openrouter4j.api.model.TaskClassificationMacroCategory;
import de.entwicklertraining.openrouter4j.api.model.TaskClassificationResponseData;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksAAItem;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksDAItem;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksDAItemTournamentStats;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksORItem;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksResponseDataItem;
import de.entwicklertraining.openrouter4j.api.model.UnifiedBenchmarksSearchItem;

/**
 * Demonstrates the public data endpoints (read-only, any valid API key):
 *
 * - GET /benchmarks (unified benchmark rows from several sources)
 * - GET /datasets/app-rankings (top apps by token usage)
 * - GET /datasets/rankings-daily (daily token totals for the top 50 models)
 * - GET /datasets/session-cost (cost per session by harness and model)
 * - GET /classifications/task (task-classification market share)
 */
public class OpenRouterPublicDataExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. Benchmarks: rows differ per source. When the filters allow only
        //    one kind of row, its as...() view is the only one needed.
        GetBenchmarksResponse benchmarks = client.benchmarks()
                .source("openrouter")
                .benchmarkType("gpqa_diamond")
                .maxResults(5)
                .execute();
        System.out.println("Benchmarks (gpqa_diamond): " + benchmarks.data().size()
                + " rows as of " + benchmarks.meta().asOf());
        for (UnifiedBenchmarksResponseDataItem row : benchmarks.data()) {
            UnifiedBenchmarksORItem eval = row.asUnifiedBenchmarksORItem();
            System.out.println("  " + eval.displayName() + " accuracy " + eval.accuracy());
        }

        // 1b. All four row variants (artificial-analysis, design-arena,
        //     openrouter evals and the openrouter search benchmarks): the
        //     as...() views answer null for a row of another source. The
        //     search rows share the source "openrouter" with the evals and are
        //     separated by their search_* benchmark_type, so check that first.
        //     Fetch without source/benchmark_type filters so every variant can
        //     appear; includeRunConfig(true) fills the search rows' run_config
        //     view.
        GetBenchmarksResponse allVariants = client.benchmarks()
                .includeRunConfig(true)
                .maxResults(50)
                .execute();
        for (UnifiedBenchmarksResponseDataItem item : allVariants.data()) {
            UnifiedBenchmarksSearchItem search = item.asUnifiedBenchmarksSearchItem();
            UnifiedBenchmarksORItem eval = item.asUnifiedBenchmarksORItem();
            UnifiedBenchmarksAAItem analysis = item.asUnifiedBenchmarksAAItem();
            UnifiedBenchmarksDAItem arena = item.asUnifiedBenchmarksDAItem();
            if (search != null && search.benchmarkType().startsWith("search_")) {
                System.out.printf("  %s: %s score %s (%s), %s tasks, run config %s%n",
                        search.modelPermaslug(), search.primaryMetric(), search.primaryScore(),
                        search.benchmarkType(), search.totalTasks(),
                        search.runConfig() != null ? search.runConfig().reasoningEffort() : null);
            } else if (eval != null) {
                System.out.printf("  %s: accuracy %s over %s tasks%n",
                        eval.modelPermaslug(), eval.accuracy(), eval.totalTasks());
            } else if (analysis != null) {
                System.out.printf("  %s: intelligence index %s%n",
                        analysis.modelPermaslug(), analysis.intelligenceIndex());
            } else if (arena != null) {
                UnifiedBenchmarksDAItemTournamentStats stats = arena.tournamentStats();
                System.out.printf("  %s: ELO %s, win rate %s%%, first places %s%n",
                        arena.modelPermaslug(), arena.elo(), arena.winRate(),
                        stats != null ? stats.firstPlace() : null);
            }
        }

        // 2. Top apps by token usage in a date window.
        GetAppRankingsResponse apps = client.datasets().appRankings()
                .category("coding")
                .sort("popular")
                .limit(5)
                .execute();
        System.out.println("Top apps (window " + apps.meta().startDate() + " .. " + apps.meta().endDate() + "):");
        for (AppRankingsItem app : apps.data()) {
            System.out.printf("  #%d %s - %s tokens in %s requests%n",
                    app.rank(), app.appName(), app.totalTokens(), app.totalRequests());
        }

        // 3. Daily token totals for the top 50 models; the reserved
        //    permaslug "other" aggregates everything outside the top 50.
        for (RankingsDailyItem row : client.datasets().rankingsDaily()
                .period("day")
                .execute().data()) {
            System.out.printf("  %s %s%s: %s tokens%n",
                    row.date(),
                    row.modelPermaslug(),
                    "other".equals(row.modelPermaslug()) ? " (aggregated)" : "",
                    row.totalTokens());
        }

        // 4. Cost per session by harness and model.
        for (SessionCostItem row : client.datasets().sessionCost()
                .turnRange("10-49-turns")
                .limit(5)
                .execute().data()) {
            System.out.printf("  %s on %s: median %.2f USD/session%n",
                    row.appSlug(), row.modelPermaslug(), row.medianSessionCostUsd());
        }

        // 5. Task-classification market share (fractions 0..1, "other" excluded).
        TaskClassificationResponseData shares = client.taskClassifications()
                .window("7d")
                .execute()
                .data();
        for (TaskClassificationItem classification : shares.classifications()) {
            System.out.printf("  %s: usage %.2f, token %.2f (%d top models)%n",
                    classification.displayName(),
                    classification.usageShare(),
                    classification.tokenShare(),
                    classification.models().size());
        }
        for (TaskClassificationMacroCategory macro : shares.macroCategories()) {
            System.out.printf("  macro %s (%s): usage %.2f%n",
                    macro.key(), macro.label(), macro.usageShare());
        }
    }
}
