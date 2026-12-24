package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * List all models and their properties: {@code GET /models}
 *
 * <p>Lists the models available to the caller with their pricing, context length, modalities, and supported parameters, plus presets when the caller is authenticated. An unfiltered call returns every text-output model (often several hundred KB of JSON or more; set `output_modalities` to list models with other outputs); use `limit` and `offset` to cap the result and filters such as `q`, `output_modalities`, `input_modalities`, or `supported_parameters` to narrow it (`sort` only reorders), or call `GET /api/v1/model/{author}/{slug}` to inspect a single catalog model. `category` is a usage shortlist, not a catalog filter: it returns only the top 20 models in that category by past-week token usage, never presets, and cannot be combined with `limit`, `offset`, or `supported_parameters`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetModelsRequest extends OpenRouterRequest<GetModelsResponse> {

    private final String url;

    private GetModelsRequest(Builder b) {
        super(b);
        this.url = "/models" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public GetModelsResponse createResponse(String responseBody) {
        return new GetModelsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetModelsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code offset}. Number of records to skip for pagination. When both offset and limit are omitted, the full list is returned */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of records to skip for pagination. When both offset and limit are omitted, the full list is returned */
        public Builder offset(long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 1000). When both offset and limit are omitted, the full list is returned */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 1000). When both offset and limit are omitted, the full list is returned */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code category}. Filter models by use case category */
        public Builder category(String value) {
            query.put("category", value);
            return this;
        }

        /** Query parameter {@code supported_parameters}. Filter models by supported parameter (comma-separated) */
        public Builder supportedParameters(String value) {
            query.put("supported_parameters", value);
            return this;
        }

        /** Query parameter {@code output_modalities}. Filter models by output modality. Accepts a comma-separated list of modalities (text, image, embeddings, audio, video, rerank, decisions, speech, transcription) or "all" to include all models. Defaults to "text". */
        public Builder outputModalities(String value) {
            query.put("output_modalities", value);
            return this;
        }

        /** Query parameter {@code sort}. Sort the returned models server-side. Prefer this over fetching the full list and sorting client-side. Options: pricing-low-to-high, pricing-high-to-low (average prompt/completion price), context-high-to-low (context length), throughput-high-to-low, latency-low-to-high (recent median performance), most-popular, top-weekly (tokens processed in the last week), newest (creation date), &lt;index&gt;-high-to-low for each Artificial Analysis index (the coding and agentic sorts are deprecated: Artificial Analysis has retired those indexes, so they order by canonical slug and variant alone), design-arena-elo-high-to-low (best Design Arena ELO across arenas). Models without a score for the chosen benchmark are placed last. The decision sort ranks decision models, so pass output_modalities=decisions or all with it. When omitted, the existing default ordering is preserved. */
        public Builder sort(String value) {
            query.put("sort", value);
            return this;
        }

        /** Query parameter {@code q}. Free-text search by model name or slug. */
        public Builder q(String value) {
            query.put("q", value);
            return this;
        }

        /** Query parameter {@code input_modalities}. Filter models by input modality. Comma-separated list of: text, image, audio, file. */
        public Builder inputModalities(String value) {
            query.put("input_modalities", value);
            return this;
        }

        /** Query parameter {@code endpoints}. Filter models by the request API paths they serve, as listed in each model's `endpoints` field. Comma-separated; a model must serve every listed path. Valid values: /api/v1/chat/completions, /api/v1/completions, /api/v1/messages, /api/v1/responses, /api/v1/embeddings, /api/v1/rerank, /api/v1/decisions, /api/alpha/extractions, /api/v1/videos, /api/v1/audio/speech, /api/v1/audio/transcriptions, /api/v1/images, /api/v1/batches. Alias paths (/api/alpha/decisions, /api/v1/images/generations) are also accepted and match their documented path. When set without `output_modalities`, models of every output modality are considered (the companion `/api/alpha/extractions` route is served by text and decisions models alike). */
        public Builder endpoints(String value) {
            query.put("endpoints", value);
            return this;
        }

        /** Query parameter {@code context}. Minimum context length (tokens). Models with smaller context are excluded. */
        public Builder context(Long value) {
            query.put("context", value);
            return this;
        }

        /** Query parameter {@code context}. Minimum context length (tokens). Models with smaller context are excluded. */
        public Builder context(long value) {
            query.put("context", value);
            return this;
        }

        /** Query parameter {@code min_price}. Minimum prompt price in $/M tokens. */
        public Builder minPrice(String value) {
            query.put("min_price", value);
            return this;
        }

        /** Query parameter {@code min_price}. Minimum prompt price in $/M tokens. */
        public Builder minPrice(double value) {
            query.put("min_price", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_price}. Maximum prompt price in $/M tokens. */
        public Builder maxPrice(String value) {
            query.put("max_price", value);
            return this;
        }

        /** Query parameter {@code max_price}. Maximum prompt price in $/M tokens. */
        public Builder maxPrice(double value) {
            query.put("max_price", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code arch}. Filter models by architecture/model family (e.g. GPT, Claude, Gemini, Llama). */
        public Builder arch(String value) {
            query.put("arch", value);
            return this;
        }

        /** Query parameter {@code model_authors}. Filter models by the organization that created the model. Comma-separated list of author slugs. */
        public Builder modelAuthors(String value) {
            query.put("model_authors", value);
            return this;
        }

        /** Query parameter {@code providers}. Filter models by hosting provider. Comma-separated list of provider names. */
        public Builder providers(String value) {
            query.put("providers", value);
            return this;
        }

        /** Query parameter {@code distillable}. Filter by distillation capability. "true" returns only distillable models, "false" excludes them. */
        public Builder distillable(String value) {
            query.put("distillable", value);
            return this;
        }

        /** Query parameter {@code distillable}. Filter by distillation capability. "true" returns only distillable models, "false" excludes them. */
        public Builder distillable(boolean value) {
            query.put("distillable", value);
            return this;
        }

        /** Query parameter {@code zdr}. Filter to models with zero data retention endpoints. "true" includes Safety Retention endpoints, which may keep safety-flagged prompts for abuse monitoring; "strict" excludes them. Combined with `region`, a single endpoint must be both ZDR and in that region. */
        public Builder zdr(String value) {
            query.put("zdr", value);
            return this;
        }

        /** Query parameter {@code region}. Filter to models with endpoints in the given data region ("eu" or "us"). */
        public Builder region(String value) {
            query.put("region", value);
            return this;
        }

        /** Query parameter {@code min_output_price}. Minimum completion (output) price in $/M tokens. */
        public Builder minOutputPrice(String value) {
            query.put("min_output_price", value);
            return this;
        }

        /** Query parameter {@code min_output_price}. Minimum completion (output) price in $/M tokens. */
        public Builder minOutputPrice(double value) {
            query.put("min_output_price", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_output_price}. Maximum completion (output) price in $/M tokens. */
        public Builder maxOutputPrice(String value) {
            query.put("max_output_price", value);
            return this;
        }

        /** Query parameter {@code max_output_price}. Maximum completion (output) price in $/M tokens. */
        public Builder maxOutputPrice(double value) {
            query.put("max_output_price", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_age_days}. Minimum model age in days since its creation date. */
        public Builder minAgeDays(Long value) {
            query.put("min_age_days", value);
            return this;
        }

        /** Query parameter {@code min_age_days}. Minimum model age in days since its creation date. */
        public Builder minAgeDays(long value) {
            query.put("min_age_days", value);
            return this;
        }

        /** Query parameter {@code max_age_days}. Maximum model age in days since its creation date. */
        public Builder maxAgeDays(Long value) {
            query.put("max_age_days", value);
            return this;
        }

        /** Query parameter {@code max_age_days}. Maximum model age in days since its creation date. */
        public Builder maxAgeDays(long value) {
            query.put("max_age_days", value);
            return this;
        }

        /** Query parameter {@code min_intelligence_index}. Minimum Artificial Analysis Intelligence Index score (0-100); unscored models are excluded. */
        public Builder minIntelligenceIndex(String value) {
            query.put("min_intelligence_index", value);
            return this;
        }

        /** Query parameter {@code min_intelligence_index}. Minimum Artificial Analysis Intelligence Index score (0-100); unscored models are excluded. */
        public Builder minIntelligenceIndex(double value) {
            query.put("min_intelligence_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_intelligence_index}. Maximum Artificial Analysis Intelligence Index score (0-100); unscored models are excluded. */
        public Builder maxIntelligenceIndex(String value) {
            query.put("max_intelligence_index", value);
            return this;
        }

        /** Query parameter {@code max_intelligence_index}. Maximum Artificial Analysis Intelligence Index score (0-100); unscored models are excluded. */
        public Builder maxIntelligenceIndex(double value) {
            query.put("max_intelligence_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_coding_index}. Deprecated: Artificial Analysis has retired its Coding Index; no model has a score, so this matches no model. */
        public Builder minCodingIndex(String value) {
            query.put("min_coding_index", value);
            return this;
        }

        /** Query parameter {@code min_coding_index}. Deprecated: Artificial Analysis has retired its Coding Index; no model has a score, so this matches no model. */
        public Builder minCodingIndex(double value) {
            query.put("min_coding_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_coding_index}. Deprecated: Artificial Analysis has retired its Coding Index; no model has a score, so this matches no model. */
        public Builder maxCodingIndex(String value) {
            query.put("max_coding_index", value);
            return this;
        }

        /** Query parameter {@code max_coding_index}. Deprecated: Artificial Analysis has retired its Coding Index; no model has a score, so this matches no model. */
        public Builder maxCodingIndex(double value) {
            query.put("max_coding_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index; no model has a score, so this matches no model. */
        public Builder minAgenticIndex(String value) {
            query.put("min_agentic_index", value);
            return this;
        }

        /** Query parameter {@code min_agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index; no model has a score, so this matches no model. */
        public Builder minAgenticIndex(double value) {
            query.put("min_agentic_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index; no model has a score, so this matches no model. */
        public Builder maxAgenticIndex(String value) {
            query.put("max_agentic_index", value);
            return this;
        }

        /** Query parameter {@code max_agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index; no model has a score, so this matches no model. */
        public Builder maxAgenticIndex(double value) {
            query.put("max_agentic_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_finance_and_accounting_index}. Minimum Artificial Analysis Finance &amp; Accounting Index score (0-100); unscored models are excluded. */
        public Builder minFinanceAndAccountingIndex(String value) {
            query.put("min_finance_and_accounting_index", value);
            return this;
        }

        /** Query parameter {@code min_finance_and_accounting_index}. Minimum Artificial Analysis Finance &amp; Accounting Index score (0-100); unscored models are excluded. */
        public Builder minFinanceAndAccountingIndex(double value) {
            query.put("min_finance_and_accounting_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_finance_and_accounting_index}. Maximum Artificial Analysis Finance &amp; Accounting Index score (0-100); unscored models are excluded. */
        public Builder maxFinanceAndAccountingIndex(String value) {
            query.put("max_finance_and_accounting_index", value);
            return this;
        }

        /** Query parameter {@code max_finance_and_accounting_index}. Maximum Artificial Analysis Finance &amp; Accounting Index score (0-100); unscored models are excluded. */
        public Builder maxFinanceAndAccountingIndex(double value) {
            query.put("max_finance_and_accounting_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_strategy_and_ops_index}. Minimum Artificial Analysis Strategy &amp; Ops Index score (0-100); unscored models are excluded. */
        public Builder minStrategyAndOpsIndex(String value) {
            query.put("min_strategy_and_ops_index", value);
            return this;
        }

        /** Query parameter {@code min_strategy_and_ops_index}. Minimum Artificial Analysis Strategy &amp; Ops Index score (0-100); unscored models are excluded. */
        public Builder minStrategyAndOpsIndex(double value) {
            query.put("min_strategy_and_ops_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_strategy_and_ops_index}. Maximum Artificial Analysis Strategy &amp; Ops Index score (0-100); unscored models are excluded. */
        public Builder maxStrategyAndOpsIndex(String value) {
            query.put("max_strategy_and_ops_index", value);
            return this;
        }

        /** Query parameter {@code max_strategy_and_ops_index}. Maximum Artificial Analysis Strategy &amp; Ops Index score (0-100); unscored models are excluded. */
        public Builder maxStrategyAndOpsIndex(double value) {
            query.put("max_strategy_and_ops_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_legal_index}. Minimum Artificial Analysis Legal Index score (0-100); unscored models are excluded. */
        public Builder minLegalIndex(String value) {
            query.put("min_legal_index", value);
            return this;
        }

        /** Query parameter {@code min_legal_index}. Minimum Artificial Analysis Legal Index score (0-100); unscored models are excluded. */
        public Builder minLegalIndex(double value) {
            query.put("min_legal_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_legal_index}. Maximum Artificial Analysis Legal Index score (0-100); unscored models are excluded. */
        public Builder maxLegalIndex(String value) {
            query.put("max_legal_index", value);
            return this;
        }

        /** Query parameter {@code max_legal_index}. Maximum Artificial Analysis Legal Index score (0-100); unscored models are excluded. */
        public Builder maxLegalIndex(double value) {
            query.put("max_legal_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_healthcare_and_medical_index}. Minimum Artificial Analysis Healthcare &amp; Medical Index score (0-100); unscored models are excluded. */
        public Builder minHealthcareAndMedicalIndex(String value) {
            query.put("min_healthcare_and_medical_index", value);
            return this;
        }

        /** Query parameter {@code min_healthcare_and_medical_index}. Minimum Artificial Analysis Healthcare &amp; Medical Index score (0-100); unscored models are excluded. */
        public Builder minHealthcareAndMedicalIndex(double value) {
            query.put("min_healthcare_and_medical_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_healthcare_and_medical_index}. Maximum Artificial Analysis Healthcare &amp; Medical Index score (0-100); unscored models are excluded. */
        public Builder maxHealthcareAndMedicalIndex(String value) {
            query.put("max_healthcare_and_medical_index", value);
            return this;
        }

        /** Query parameter {@code max_healthcare_and_medical_index}. Maximum Artificial Analysis Healthcare &amp; Medical Index score (0-100); unscored models are excluded. */
        public Builder maxHealthcareAndMedicalIndex(double value) {
            query.put("max_healthcare_and_medical_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_engineering_index}. Minimum Artificial Analysis Engineering Index score (0-100); unscored models are excluded. */
        public Builder minEngineeringIndex(String value) {
            query.put("min_engineering_index", value);
            return this;
        }

        /** Query parameter {@code min_engineering_index}. Minimum Artificial Analysis Engineering Index score (0-100); unscored models are excluded. */
        public Builder minEngineeringIndex(double value) {
            query.put("min_engineering_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_engineering_index}. Maximum Artificial Analysis Engineering Index score (0-100); unscored models are excluded. */
        public Builder maxEngineeringIndex(String value) {
            query.put("max_engineering_index", value);
            return this;
        }

        /** Query parameter {@code max_engineering_index}. Maximum Artificial Analysis Engineering Index score (0-100); unscored models are excluded. */
        public Builder maxEngineeringIndex(double value) {
            query.put("max_engineering_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_economics_index}. Minimum Artificial Analysis Economics Index score (0-100); unscored models are excluded. */
        public Builder minEconomicsIndex(String value) {
            query.put("min_economics_index", value);
            return this;
        }

        /** Query parameter {@code min_economics_index}. Minimum Artificial Analysis Economics Index score (0-100); unscored models are excluded. */
        public Builder minEconomicsIndex(double value) {
            query.put("min_economics_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_economics_index}. Maximum Artificial Analysis Economics Index score (0-100); unscored models are excluded. */
        public Builder maxEconomicsIndex(String value) {
            query.put("max_economics_index", value);
            return this;
        }

        /** Query parameter {@code max_economics_index}. Maximum Artificial Analysis Economics Index score (0-100); unscored models are excluded. */
        public Builder maxEconomicsIndex(double value) {
            query.put("max_economics_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_cyber_index}. Minimum Artificial Analysis Cyber Index score (0-100); unscored models are excluded. */
        public Builder minCyberIndex(String value) {
            query.put("min_cyber_index", value);
            return this;
        }

        /** Query parameter {@code min_cyber_index}. Minimum Artificial Analysis Cyber Index score (0-100); unscored models are excluded. */
        public Builder minCyberIndex(double value) {
            query.put("min_cyber_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_cyber_index}. Maximum Artificial Analysis Cyber Index score (0-100); unscored models are excluded. */
        public Builder maxCyberIndex(String value) {
            query.put("max_cyber_index", value);
            return this;
        }

        /** Query parameter {@code max_cyber_index}. Maximum Artificial Analysis Cyber Index score (0-100); unscored models are excluded. */
        public Builder maxCyberIndex(double value) {
            query.put("max_cyber_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_openness_index}. Minimum Artificial Analysis Openness Index score (0-100); unscored models are excluded. */
        public Builder minOpennessIndex(String value) {
            query.put("min_openness_index", value);
            return this;
        }

        /** Query parameter {@code min_openness_index}. Minimum Artificial Analysis Openness Index score (0-100); unscored models are excluded. */
        public Builder minOpennessIndex(double value) {
            query.put("min_openness_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_openness_index}. Maximum Artificial Analysis Openness Index score (0-100); unscored models are excluded. */
        public Builder maxOpennessIndex(String value) {
            query.put("max_openness_index", value);
            return this;
        }

        /** Query parameter {@code max_openness_index}. Maximum Artificial Analysis Openness Index score (0-100); unscored models are excluded. */
        public Builder maxOpennessIndex(double value) {
            query.put("max_openness_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_multilingual_index}. Minimum Artificial Analysis Multilingual Index score (0-100); unscored models are excluded. */
        public Builder minMultilingualIndex(String value) {
            query.put("min_multilingual_index", value);
            return this;
        }

        /** Query parameter {@code min_multilingual_index}. Minimum Artificial Analysis Multilingual Index score (0-100); unscored models are excluded. */
        public Builder minMultilingualIndex(double value) {
            query.put("min_multilingual_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_multilingual_index}. Maximum Artificial Analysis Multilingual Index score (0-100); unscored models are excluded. */
        public Builder maxMultilingualIndex(String value) {
            query.put("max_multilingual_index", value);
            return this;
        }

        /** Query parameter {@code max_multilingual_index}. Maximum Artificial Analysis Multilingual Index score (0-100); unscored models are excluded. */
        public Builder maxMultilingualIndex(double value) {
            query.put("max_multilingual_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_decision_index}. Minimum Artificial Analysis Decision Index score (0-100); unscored models are excluded. */
        public Builder minDecisionIndex(String value) {
            query.put("min_decision_index", value);
            return this;
        }

        /** Query parameter {@code min_decision_index}. Minimum Artificial Analysis Decision Index score (0-100); unscored models are excluded. */
        public Builder minDecisionIndex(double value) {
            query.put("min_decision_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_decision_index}. Maximum Artificial Analysis Decision Index score (0-100); unscored models are excluded. */
        public Builder maxDecisionIndex(String value) {
            query.put("max_decision_index", value);
            return this;
        }

        /** Query parameter {@code max_decision_index}. Maximum Artificial Analysis Decision Index score (0-100); unscored models are excluded. */
        public Builder maxDecisionIndex(double value) {
            query.put("max_decision_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_coding_agent_index}. Minimum Artificial Analysis Coding Agent Index score (0-100); unscored models are excluded. */
        public Builder minCodingAgentIndex(String value) {
            query.put("min_coding_agent_index", value);
            return this;
        }

        /** Query parameter {@code min_coding_agent_index}. Minimum Artificial Analysis Coding Agent Index score (0-100); unscored models are excluded. */
        public Builder minCodingAgentIndex(double value) {
            query.put("min_coding_agent_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_coding_agent_index}. Maximum Artificial Analysis Coding Agent Index score (0-100); unscored models are excluded. */
        public Builder maxCodingAgentIndex(String value) {
            query.put("max_coding_agent_index", value);
            return this;
        }

        /** Query parameter {@code max_coding_agent_index}. Maximum Artificial Analysis Coding Agent Index score (0-100); unscored models are excluded. */
        public Builder maxCodingAgentIndex(double value) {
            query.put("max_coding_agent_index", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code min_tool_success_rate}. Minimum tool-calling success rate, as a fraction in [0, 1] (e.g. 0.9 = 90% of requests finishing with a tool_calls finish reason). */
        public Builder minToolSuccessRate(String value) {
            query.put("min_tool_success_rate", value);
            return this;
        }

        /** Query parameter {@code min_tool_success_rate}. Minimum tool-calling success rate, as a fraction in [0, 1] (e.g. 0.9 = 90% of requests finishing with a tool_calls finish reason). */
        public Builder minToolSuccessRate(double value) {
            query.put("min_tool_success_rate", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Query parameter {@code max_tool_success_rate}. Maximum tool-calling success rate, as a fraction in [0, 1]. */
        public Builder maxToolSuccessRate(String value) {
            query.put("max_tool_success_rate", value);
            return this;
        }

        /** Query parameter {@code max_tool_success_rate}. Maximum tool-calling success rate, as a fraction in [0, 1]. */
        public Builder maxToolSuccessRate(double value) {
            query.put("max_tool_success_rate", java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString());
            return this;
        }

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        @Override
        public GetModelsRequest build() {

            return new GetModelsRequest(this);
        }

        @Override
        public GetModelsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetModelsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetModelsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
