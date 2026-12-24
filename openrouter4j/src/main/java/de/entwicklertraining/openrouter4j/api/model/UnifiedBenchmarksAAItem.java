package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One model's Artificial Analysis index scores. Each score is the model's best on that index across the configurations Artificial Analysis evaluated (for example reasoning levels), so two indexes of one model can come from different configurations. The deprecated Coding Index and Agentic Index fields are null for every model: Artificial Analysis has retired those indexes.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UnifiedBenchmarksAAItem extends JsonValue {

    private UnifiedBenchmarksAAItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksAAItem of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksAAItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "source", "artificial-analysis") && raw != null;
    }

    /**
     * Deprecated: Artificial Analysis has retired its Agentic Index and no longer publishes it. Always null.
     *
     * @return JSON field {@code agentic_index}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Double agenticIndex() {
        return get("agentic_index", Json::number);
    }

    /**
     * Artificial Analysis Coding Agent Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Each configuration pairs the model with a coding agent and reasoning effort; the score is the best across them. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code coding_agent_index}, {@code null} (a list or map: empty) when absent
     */
    public Double codingAgentIndex() {
        return get("coding_agent_index", Json::number);
    }

    /**
     * Coding agent the `coding_agent_index` score was measured in, as Artificial Analysis names it. Null when `coding_agent_index` is null or its configuration names no agent.
     *
     * @return JSON field {@code coding_agent_name}, {@code null} (a list or map: empty) when absent
     */
    public String codingAgentName() {
        return get("coding_agent_name", Json::string);
    }

    /**
     * Deprecated: Artificial Analysis has retired its Coding Index and no longer publishes it. Always null.
     *
     * @return JSON field {@code coding_index}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Double codingIndex() {
        return get("coding_index", Json::number);
    }

    /**
     * Artificial Analysis Cyber Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code cyber_index}, {@code null} (a list or map: empty) when absent
     */
    public Double cyberIndex() {
        return get("cyber_index", Json::number);
    }

    /**
     * Artificial Analysis Decision Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Published for decision models and for the language models Artificial Analysis evaluates on decision tasks. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code decision_index}, {@code null} (a list or map: empty) when absent
     */
    public Double decisionIndex() {
        return get("decision_index", Json::number);
    }

    /**
     * Model name as listed on Artificial Analysis.
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     * Artificial Analysis Economics Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code economics_index}, {@code null} (a list or map: empty) when absent
     */
    public Double economicsIndex() {
        return get("economics_index", Json::number);
    }

    /**
     * Artificial Analysis Engineering Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code engineering_index}, {@code null} (a list or map: empty) when absent
     */
    public Double engineeringIndex() {
        return get("engineering_index", Json::number);
    }

    /**
     * Artificial Analysis Finance &amp; Accounting Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code finance_and_accounting_index}, {@code null} (a list or map: empty) when absent
     */
    public Double financeAndAccountingIndex() {
        return get("finance_and_accounting_index", Json::number);
    }

    /**
     * Artificial Analysis Healthcare &amp; Medical Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code healthcare_and_medical_index}, {@code null} (a list or map: empty) when absent
     */
    public Double healthcareAndMedicalIndex() {
        return get("healthcare_and_medical_index", Json::number);
    }

    /**
     * Artificial Analysis Intelligence Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code intelligence_index}, {@code null} (a list or map: empty) when absent
     */
    public Double intelligenceIndex() {
        return get("intelligence_index", Json::number);
    }

    /**
     * Artificial Analysis Legal Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code legal_index}, {@code null} (a list or map: empty) when absent
     */
    public Double legalIndex() {
        return get("legal_index", Json::number);
    }

    /**
     * Stable OpenRouter model identifier.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Artificial Analysis Multilingual Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code multilingual_index}, {@code null} (a list or map: empty) when absent
     */
    public Double multilingualIndex() {
        return get("multilingual_index", Json::number);
    }

    /**
     * Artificial Analysis Openness Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code openness_index}, {@code null} (a list or map: empty) when absent
     */
    public Double opennessIndex() {
        return get("openness_index", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarkPricing pricing() {
        return get("pricing", UnifiedBenchmarkPricing::of);
    }

    /**
     * Benchmark source discriminator.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * Artificial Analysis Strategy &amp; Ops Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model.
     *
     * @return JSON field {@code strategy_and_ops_index}, {@code null} (a list or map: empty) when absent
     */
    public Double strategyAndOpsIndex() {
        return get("strategy_and_ops_index", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("source", "artificial-analysis");
        }

        /** Sets {@code agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index and no longer publishes it. Always null. */
        @Deprecated
        public Builder agenticIndex(Double value) {
            Json.put(json, "agentic_index", value);
            return this;
        }

        /** Sets {@code agentic_index}. Deprecated: Artificial Analysis has retired its Agentic Index and no longer publishes it. Always null. */
        @Deprecated
        public Builder agenticIndex(double value) {
            Json.put(json, "agentic_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code agentic_index}. */
        public Builder agenticIndexNull() {
            json.put("agentic_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code coding_agent_index}. Artificial Analysis Coding Agent Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Each configuration pairs the model with a coding agent and reasoning effort; the score is the best across them. Null when Artificial Analysis has not published a score for the model. */
        public Builder codingAgentIndex(Double value) {
            Json.put(json, "coding_agent_index", value);
            return this;
        }

        /** Sets {@code coding_agent_index}. Artificial Analysis Coding Agent Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Each configuration pairs the model with a coding agent and reasoning effort; the score is the best across them. Null when Artificial Analysis has not published a score for the model. */
        public Builder codingAgentIndex(double value) {
            Json.put(json, "coding_agent_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code coding_agent_index}. */
        public Builder codingAgentIndexNull() {
            json.put("coding_agent_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code coding_agent_name}. Coding agent the `coding_agent_index` score was measured in, as Artificial Analysis names it. Null when `coding_agent_index` is null or its configuration names no agent. */
        public Builder codingAgentName(String value) {
            Json.put(json, "coding_agent_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code coding_agent_name}. */
        public Builder codingAgentNameNull() {
            json.put("coding_agent_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code coding_index}. Deprecated: Artificial Analysis has retired its Coding Index and no longer publishes it. Always null. */
        @Deprecated
        public Builder codingIndex(Double value) {
            Json.put(json, "coding_index", value);
            return this;
        }

        /** Sets {@code coding_index}. Deprecated: Artificial Analysis has retired its Coding Index and no longer publishes it. Always null. */
        @Deprecated
        public Builder codingIndex(double value) {
            Json.put(json, "coding_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code coding_index}. */
        public Builder codingIndexNull() {
            json.put("coding_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cyber_index}. Artificial Analysis Cyber Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder cyberIndex(Double value) {
            Json.put(json, "cyber_index", value);
            return this;
        }

        /** Sets {@code cyber_index}. Artificial Analysis Cyber Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder cyberIndex(double value) {
            Json.put(json, "cyber_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cyber_index}. */
        public Builder cyberIndexNull() {
            json.put("cyber_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code decision_index}. Artificial Analysis Decision Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Published for decision models and for the language models Artificial Analysis evaluates on decision tasks. Null when Artificial Analysis has not published a score for the model. */
        public Builder decisionIndex(Double value) {
            Json.put(json, "decision_index", value);
            return this;
        }

        /** Sets {@code decision_index}. Artificial Analysis Decision Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Published for decision models and for the language models Artificial Analysis evaluates on decision tasks. Null when Artificial Analysis has not published a score for the model. */
        public Builder decisionIndex(double value) {
            Json.put(json, "decision_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code decision_index}. */
        public Builder decisionIndexNull() {
            json.put("decision_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code display_name}. Model name as listed on Artificial Analysis. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code economics_index}. Artificial Analysis Economics Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder economicsIndex(Double value) {
            Json.put(json, "economics_index", value);
            return this;
        }

        /** Sets {@code economics_index}. Artificial Analysis Economics Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder economicsIndex(double value) {
            Json.put(json, "economics_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code economics_index}. */
        public Builder economicsIndexNull() {
            json.put("economics_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code engineering_index}. Artificial Analysis Engineering Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder engineeringIndex(Double value) {
            Json.put(json, "engineering_index", value);
            return this;
        }

        /** Sets {@code engineering_index}. Artificial Analysis Engineering Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder engineeringIndex(double value) {
            Json.put(json, "engineering_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code engineering_index}. */
        public Builder engineeringIndexNull() {
            json.put("engineering_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code finance_and_accounting_index}. Artificial Analysis Finance &amp; Accounting Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder financeAndAccountingIndex(Double value) {
            Json.put(json, "finance_and_accounting_index", value);
            return this;
        }

        /** Sets {@code finance_and_accounting_index}. Artificial Analysis Finance &amp; Accounting Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder financeAndAccountingIndex(double value) {
            Json.put(json, "finance_and_accounting_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finance_and_accounting_index}. */
        public Builder financeAndAccountingIndexNull() {
            json.put("finance_and_accounting_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code healthcare_and_medical_index}. Artificial Analysis Healthcare &amp; Medical Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder healthcareAndMedicalIndex(Double value) {
            Json.put(json, "healthcare_and_medical_index", value);
            return this;
        }

        /** Sets {@code healthcare_and_medical_index}. Artificial Analysis Healthcare &amp; Medical Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder healthcareAndMedicalIndex(double value) {
            Json.put(json, "healthcare_and_medical_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code healthcare_and_medical_index}. */
        public Builder healthcareAndMedicalIndexNull() {
            json.put("healthcare_and_medical_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code intelligence_index}. Artificial Analysis Intelligence Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder intelligenceIndex(Double value) {
            Json.put(json, "intelligence_index", value);
            return this;
        }

        /** Sets {@code intelligence_index}. Artificial Analysis Intelligence Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder intelligenceIndex(double value) {
            Json.put(json, "intelligence_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code intelligence_index}. */
        public Builder intelligenceIndexNull() {
            json.put("intelligence_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code legal_index}. Artificial Analysis Legal Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder legalIndex(Double value) {
            Json.put(json, "legal_index", value);
            return this;
        }

        /** Sets {@code legal_index}. Artificial Analysis Legal Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder legalIndex(double value) {
            Json.put(json, "legal_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code legal_index}. */
        public Builder legalIndexNull() {
            json.put("legal_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_permaslug}. Stable OpenRouter model identifier. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code multilingual_index}. Artificial Analysis Multilingual Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder multilingualIndex(Double value) {
            Json.put(json, "multilingual_index", value);
            return this;
        }

        /** Sets {@code multilingual_index}. Artificial Analysis Multilingual Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder multilingualIndex(double value) {
            Json.put(json, "multilingual_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code multilingual_index}. */
        public Builder multilingualIndexNull() {
            json.put("multilingual_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code openness_index}. Artificial Analysis Openness Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder opennessIndex(Double value) {
            Json.put(json, "openness_index", value);
            return this;
        }

        /** Sets {@code openness_index}. Artificial Analysis Openness Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. Null when Artificial Analysis has not published a score for the model. */
        public Builder opennessIndex(double value) {
            Json.put(json, "openness_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code openness_index}. */
        public Builder opennessIndexNull() {
            json.put("openness_index", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnifiedBenchmarkPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<UnifiedBenchmarkPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(UnifiedBenchmarkPricing.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code pricing}. */
        public Builder pricingNull() {
            json.put("pricing", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source}. Benchmark source discriminator. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code strategy_and_ops_index}. Artificial Analysis Strategy &amp; Ops Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder strategyAndOpsIndex(Double value) {
            Json.put(json, "strategy_and_ops_index", value);
            return this;
        }

        /** Sets {@code strategy_and_ops_index}. Artificial Analysis Strategy &amp; Ops Index score, on a 0-100 scale: the model's best across the configurations Artificial Analysis evaluated. Higher is better. One of the six Artificial Analysis Capability Indexes. Null when Artificial Analysis has not published a score for the model. */
        public Builder strategyAndOpsIndex(double value) {
            Json.put(json, "strategy_and_ops_index", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code strategy_and_ops_index}. */
        public Builder strategyAndOpsIndexNull() {
            json.put("strategy_and_ops_index", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksAAItem build() {

            Json.require(json, "agentic_index");

            Json.require(json, "coding_agent_index");

            Json.require(json, "coding_agent_name");

            Json.require(json, "coding_index");

            Json.require(json, "cyber_index");

            Json.require(json, "decision_index");

            Json.require(json, "display_name");

            Json.require(json, "economics_index");

            Json.require(json, "engineering_index");

            Json.require(json, "finance_and_accounting_index");

            Json.require(json, "healthcare_and_medical_index");

            Json.require(json, "intelligence_index");

            Json.require(json, "legal_index");

            Json.require(json, "model_permaslug");

            Json.require(json, "multilingual_index");

            Json.require(json, "openness_index");

            Json.require(json, "pricing");

            Json.require(json, "source");

            Json.require(json, "strategy_and_ops_index");

            return of(Json.copy(json));
        }
    }
}
