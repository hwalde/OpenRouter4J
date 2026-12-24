package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FusionPlugin extends JsonValue {

    private FusionPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionPlugin of(Object raw) {
        return raw == null ? null : new FusionPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "fusion") && raw != null;
    }

    /**
     * For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, slugs of models to run in parallel as the "expert panel" the analyst analyzes. Each model receives the same user prompt with web_search + web_fetch enabled. Capped at 8 models to bound cost amplification. When omitted, defaults to the Quality preset from the /labs/fusion UI (~anthropic/claude-opus-latest, ~openai/gpt-sol-latest, ~google/gemini-pro-latest).
     *
     * @return JSON field {@code analysis_models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> analysisModels() {
        return getList("analysis_models", Json.list(Json::string));
    }

    /**
     * Set to false to disable Fusion configuration for a run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool. Defaults to true.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, the maximum number of tool-calling steps each panelist (analysis model) and the analyst model may take during their agentic web-research loop. Models with web_search/web_fetch enabled iterate until they produce a text response or hit this ceiling. Defaults to 4. Capped at 16.
     *
     * @return JSON field {@code max_tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public Long maxToolCalls() {
        return get("max_tool_calls", Json::integer);
    }

    /**
     * For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, the slug of the model that performs both the analyst step (with web_search + web_fetch) and the final synthesis. When omitted, defaults to the first model in the Quality preset.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Configuration for a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool. A curated OpenRouter preset (slugs follow `&lt;task&gt;-&lt;tier&gt;`, e.g. `general-high`). Expands server-side into the preset's analysis_models panel and analyst model, so callers never name individual models. Explicitly provided `analysis_models` / `model` take precedence.
     *
     * @return JSON field {@code preset}, {@code null} (a list or map: empty) when absent
     */
    public String preset() {
        return get("preset", Json::string);
    }

    /**
     * For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, server tools available to panelist and analyst inner calls. Each entry uses the same `{ type, parameters? }` shorthand as the outer Chat Completions request. When omitted, defaults to `[{ type: "openrouter:web_search" }, { type: "openrouter:web_fetch" }]`. Pass an empty array to disable tools entirely (panelists answer from parametric knowledge only).
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<FusionPluginToolsItem> tools() {
        return getList("tools", Json.list(FusionPluginToolsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("id", "fusion");
        }

        /** Sets {@code analysis_models}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, slugs of models to run in parallel as the "expert panel" the analyst analyzes. Each model receives the same user prompt with web_search + web_fetch enabled. Capped at 8 models to bound cost amplification. When omitted, defaults to the Quality preset from the /labs/fusion UI (~anthropic/claude-opus-latest, ~openai/gpt-sol-latest, ~google/gemini-pro-latest). */
        public Builder analysisModels(List<String> value) {
            Json.put(json, "analysis_models", value);
            return this;
        }

        /** Sets {@code analysis_models}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, slugs of models to run in parallel as the "expert panel" the analyst analyzes. Each model receives the same user prompt with web_search + web_fetch enabled. Capped at 8 models to bound cost amplification. When omitted, defaults to the Quality preset from the /labs/fusion UI (~anthropic/claude-opus-latest, ~openai/gpt-sol-latest, ~google/gemini-pro-latest). */
        public Builder analysisModels(String... values) {
            Json.put(json, "analysis_models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code analysis_models}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, slugs of models to run in parallel as the "expert panel" the analyst analyzes. Each model receives the same user prompt with web_search + web_fetch enabled. Capped at 8 models to bound cost amplification. When omitted, defaults to the Quality preset from the /labs/fusion UI (~anthropic/claude-opus-latest, ~openai/gpt-sol-latest, ~google/gemini-pro-latest). */
        public Builder addAnalysisModel(String value) {
            Json.add(json, "analysis_models", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable Fusion configuration for a run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool. Defaults to true. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Set to false to disable Fusion configuration for a run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool. Defaults to true. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code max_tool_calls}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, the maximum number of tool-calling steps each panelist (analysis model) and the analyst model may take during their agentic web-research loop. Models with web_search/web_fetch enabled iterate until they produce a text response or hit this ceiling. Defaults to 4. Capped at 16. */
        public Builder maxToolCalls(Long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code max_tool_calls}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, the maximum number of tool-calling steps each panelist (analysis model) and the analyst model may take during their agentic web-research loop. Models with web_search/web_fetch enabled iterate until they produce a text response or hit this ceiling. Defaults to 4. Capped at 16. */
        public Builder maxToolCalls(long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code model}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, the slug of the model that performs both the analyst step (with web_search + web_fetch) and the final synthesis. When omitted, defaults to the first model in the Quality preset. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code preset}. Configuration for a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool. A curated OpenRouter preset (slugs follow `&lt;task&gt;-&lt;tier&gt;`, e.g. `general-high`). Expands server-side into the preset's analysis_models panel and analyst model, so callers never name individual models. Explicitly provided `analysis_models` / `model` take precedence. */
        public Builder preset(String value) {
            Json.put(json, "preset", value);
            return this;
        }

        /** Sets {@code tools}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, server tools available to panelist and analyst inner calls. Each entry uses the same `{ type, parameters? }` shorthand as the outer Chat Completions request. When omitted, defaults to `[{ type: "openrouter:web_search" }, { type: "openrouter:web_fetch" }]`. Pass an empty array to disable tools entirely (panelists answer from parametric knowledge only). */
        public Builder tools(List<FusionPluginToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, server tools available to panelist and analyst inner calls. Each entry uses the same `{ type, parameters? }` shorthand as the outer Chat Completions request. When omitted, defaults to `[{ type: "openrouter:web_search" }, { type: "openrouter:web_fetch" }]`. Pass an empty array to disable tools entirely (panelists answer from parametric knowledge only). */
        public Builder tools(FusionPluginToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, server tools available to panelist and analyst inner calls. Each entry uses the same `{ type, parameters? }` shorthand as the outer Chat Completions request. When omitted, defaults to `[{ type: "openrouter:web_search" }, { type: "openrouter:web_fetch" }]`. Pass an empty array to disable tools entirely (panelists answer from parametric knowledge only). */
        public Builder addTool(FusionPluginToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}. For a Fusion run started by the `openrouter/fusion` model slug or `openrouter:fusion` server tool, server tools available to panelist and analyst inner calls. Each entry uses the same `{ type, parameters? }` shorthand as the outer Chat Completions request. When omitted, defaults to `[{ type: "openrouter:web_search" }, { type: "openrouter:web_fetch" }]`. Pass an empty array to disable tools entirely (panelists answer from parametric knowledge only). */
        public Builder addTool(UnaryOperator<FusionPluginToolsItem.Builder> spec) {
            Json.add(json, "tools", spec.apply(FusionPluginToolsItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionPlugin build() {

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
