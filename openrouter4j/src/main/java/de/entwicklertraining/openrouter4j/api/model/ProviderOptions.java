package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Provider-specific options keyed by provider slug. The provider segment is case-insensitive; an endpoint tag after `/` must match the endpoint slug exactly. Only options for the matched provider are forwarded; the rest are ignored. Unrecognized keys are silently dropped.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderOptions extends JsonValue {

    private ProviderOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderOptions of(Object raw) {
        return raw == null ? null : new ProviderOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code 01ai}, or {@code null} when absent
     */
    public Map<String, Object> n01ai() {
        return get("01ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ai21}, or {@code null} when absent
     */
    public Map<String, Object> ai21() {
        return get("ai21", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code aion-labs}, or {@code null} when absent
     */
    public Map<String, Object> aionLabs() {
        return get("aion-labs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code akashml}, or {@code null} when absent
     */
    public Map<String, Object> akashml() {
        return get("akashml", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code alchemy}, or {@code null} when absent
     */
    public Map<String, Object> alchemy() {
        return get("alchemy", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code alibaba}, or {@code null} when absent
     */
    public Map<String, Object> alibaba() {
        return get("alibaba", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-bedrock}, or {@code null} when absent
     */
    public Map<String, Object> amazonBedrock() {
        return get("amazon-bedrock", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-bedrock/claude-on-aws}, or {@code null} when absent
     */
    public Map<String, Object> amazonBedrockClaudeOnAws() {
        return get("amazon-bedrock/claude-on-aws", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-nova}, or {@code null} when absent
     */
    public Map<String, Object> amazonNova() {
        return get("amazon-nova", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ambient}, or {@code null} when absent
     */
    public Map<String, Object> ambient() {
        return get("ambient", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code antdigital}, or {@code null} when absent
     */
    public Map<String, Object> antdigital() {
        return get("antdigital", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anthropic}, or {@code null} when absent
     */
    public Map<String, Object> anthropic() {
        return get("anthropic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anthropic/2}, or {@code null} when absent
     */
    public Map<String, Object> anthropic2() {
        return get("anthropic/2", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anyscale}, or {@code null} when absent
     */
    public Map<String, Object> anyscale() {
        return get("anyscale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code arcee-ai}, or {@code null} when absent
     */
    public Map<String, Object> arceeAi() {
        return get("arcee-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code assemblyai}, or {@code null} when absent
     */
    public Map<String, Object> assemblyai() {
        return get("assemblyai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code atlas-cloud}, or {@code null} when absent
     */
    public Map<String, Object> atlasCloud() {
        return get("atlas-cloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code atoma}, or {@code null} when absent
     */
    public Map<String, Object> atoma() {
        return get("atoma", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code avian}, or {@code null} when absent
     */
    public Map<String, Object> avian() {
        return get("avian", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code azure}, or {@code null} when absent
     */
    public Map<String, Object> azure() {
        return get("azure", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code baidu}, or {@code null} when absent
     */
    public Map<String, Object> baidu() {
        return get("baidu", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code baseten}, or {@code null} when absent
     */
    public Map<String, Object> baseten() {
        return get("baseten", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code black-forest-labs}, or {@code null} when absent
     */
    public Map<String, Object> blackForestLabs() {
        return get("black-forest-labs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code byteplus}, or {@code null} when absent
     */
    public Map<String, Object> byteplus() {
        return get("byteplus", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code celeris}, or {@code null} when absent
     */
    public Map<String, Object> celeris() {
        return get("celeris", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code centml}, or {@code null} when absent
     */
    public Map<String, Object> centml() {
        return get("centml", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cerebras}, or {@code null} when absent
     */
    public Map<String, Object> cerebras() {
        return get("cerebras", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code chutes}, or {@code null} when absent
     */
    public Map<String, Object> chutes() {
        return get("chutes", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cirrascale}, or {@code null} when absent
     */
    public Map<String, Object> cirrascale() {
        return get("cirrascale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code clarifai}, or {@code null} when absent
     */
    public Map<String, Object> clarifai() {
        return get("clarifai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code claude-on-aws}, or {@code null} when absent
     */
    public Map<String, Object> claudeOnAws() {
        return get("claude-on-aws", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cloudflare}, or {@code null} when absent
     */
    public Map<String, Object> cloudflare() {
        return get("cloudflare", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cohere}, or {@code null} when absent
     */
    public Map<String, Object> cohere() {
        return get("cohere", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code confidential-ai}, or {@code null} when absent
     */
    public Map<String, Object> confidentialAi() {
        return get("confidential-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code coreweave}, or {@code null} when absent
     */
    public Map<String, Object> coreweave() {
        return get("coreweave", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cosine}, or {@code null} when absent
     */
    public Map<String, Object> cosine() {
        return get("cosine", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crofai}, or {@code null} when absent
     */
    public Map<String, Object> crofai() {
        return get("crofai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crucible}, or {@code null} when absent
     */
    public Map<String, Object> crucible() {
        return get("crucible", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crusoe}, or {@code null} when absent
     */
    public Map<String, Object> crusoe() {
        return get("crusoe", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code darkbloom}, or {@code null} when absent
     */
    public Map<String, Object> darkbloom() {
        return get("darkbloom", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code databricks}, or {@code null} when absent
     */
    public Map<String, Object> databricks() {
        return get("databricks", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code decart}, or {@code null} when absent
     */
    public Map<String, Object> decart() {
        return get("decart", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepgram}, or {@code null} when absent
     */
    public Map<String, Object> deepgram() {
        return get("deepgram", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepinfra}, or {@code null} when absent
     */
    public Map<String, Object> deepinfra() {
        return get("deepinfra", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepseek}, or {@code null} when absent
     */
    public Map<String, Object> deepseek() {
        return get("deepseek", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code dekallm}, or {@code null} when absent
     */
    public Map<String, Object> dekallm() {
        return get("dekallm", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code digitalocean}, or {@code null} when absent
     */
    public Map<String, Object> digitalocean() {
        return get("digitalocean", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code doubleword}, or {@code null} when absent
     */
    public Map<String, Object> doubleword() {
        return get("doubleword", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code elevenlabs}, or {@code null} when absent
     */
    public Map<String, Object> elevenlabs() {
        return get("elevenlabs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code enfer}, or {@code null} when absent
     */
    public Map<String, Object> enfer() {
        return get("enfer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fake-provider}, or {@code null} when absent
     */
    public Map<String, Object> fakeProvider() {
        return get("fake-provider", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fal}, or {@code null} when absent
     */
    public Map<String, Object> fal() {
        return get("fal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code featherless}, or {@code null} when absent
     */
    public Map<String, Object> featherless() {
        return get("featherless", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fireworks}, or {@code null} when absent
     */
    public Map<String, Object> fireworks() {
        return get("fireworks", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fish-audio}, or {@code null} when absent
     */
    public Map<String, Object> fishAudio() {
        return get("fish-audio", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code friendli}, or {@code null} when absent
     */
    public Map<String, Object> friendli() {
        return get("friendli", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code gmicloud}, or {@code null} when absent
     */
    public Map<String, Object> gmicloud() {
        return get("gmicloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code google-ai-studio}, or {@code null} when absent
     */
    public Map<String, Object> googleAiStudio() {
        return get("google-ai-studio", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code google-vertex}, or {@code null} when absent
     */
    public Map<String, Object> googleVertex() {
        return get("google-vertex", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code gopomelo}, or {@code null} when absent
     */
    public Map<String, Object> gopomelo() {
        return get("gopomelo", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code groq}, or {@code null} when absent
     */
    public Map<String, Object> groq() {
        return get("groq", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code heygen}, or {@code null} when absent
     */
    public Map<String, Object> heygen() {
        return get("heygen", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code huggingface}, or {@code null} when absent
     */
    public Map<String, Object> huggingface() {
        return get("huggingface", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code hyperbolic}, or {@code null} when absent
     */
    public Map<String, Object> hyperbolic() {
        return get("hyperbolic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code hyperbolic-quantized}, or {@code null} when absent
     */
    public Map<String, Object> hyperbolicQuantized() {
        return get("hyperbolic-quantized", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inception}, or {@code null} when absent
     */
    public Map<String, Object> inception() {
        return get("inception", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inceptron}, or {@code null} when absent
     */
    public Map<String, Object> inceptron() {
        return get("inceptron", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inferact-vllm}, or {@code null} when absent
     */
    public Map<String, Object> inferactVllm() {
        return get("inferact-vllm", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inference-net}, or {@code null} when absent
     */
    public Map<String, Object> inferenceNet() {
        return get("inference-net", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code infermatic}, or {@code null} when absent
     */
    public Map<String, Object> infermatic() {
        return get("infermatic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inflection}, or {@code null} when absent
     */
    public Map<String, Object> inflection() {
        return get("inflection", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inocloud}, or {@code null} when absent
     */
    public Map<String, Object> inocloud() {
        return get("inocloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inworld}, or {@code null} when absent
     */
    public Map<String, Object> inworld() {
        return get("inworld", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code io-net}, or {@code null} when absent
     */
    public Map<String, Object> ioNet() {
        return get("io-net", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ionstream}, or {@code null} when absent
     */
    public Map<String, Object> ionstream() {
        return get("ionstream", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code juice}, or {@code null} when absent
     */
    public Map<String, Object> juice() {
        return get("juice", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code klusterai}, or {@code null} when absent
     */
    public Map<String, Object> klusterai() {
        return get("klusterai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code krea}, or {@code null} when absent
     */
    public Map<String, Object> krea() {
        return get("krea", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code kt}, or {@code null} when absent
     */
    public Map<String, Object> kt() {
        return get("kt", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lambda}, or {@code null} when absent
     */
    public Map<String, Object> lambda() {
        return get("lambda", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code langchain}, or {@code null} when absent
     */
    public Map<String, Object> langchain() {
        return get("langchain", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lepton}, or {@code null} when absent
     */
    public Map<String, Object> lepton() {
        return get("lepton", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code liquid}, or {@code null} when absent
     */
    public Map<String, Object> liquid() {
        return get("liquid", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lynn}, or {@code null} when absent
     */
    public Map<String, Object> lynn() {
        return get("lynn", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lynn-private}, or {@code null} when absent
     */
    public Map<String, Object> lynnPrivate() {
        return get("lynn-private", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code makora}, or {@code null} when absent
     */
    public Map<String, Object> makora() {
        return get("makora", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mancer}, or {@code null} when absent
     */
    public Map<String, Object> mancer() {
        return get("mancer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mancer-old}, or {@code null} when absent
     */
    public Map<String, Object> mancerOld() {
        return get("mancer-old", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mara}, or {@code null} when absent
     */
    public Map<String, Object> mara() {
        return get("mara", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, or {@code null} when absent
     */
    public Map<String, Object> meta() {
        return get("meta", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code minimax}, or {@code null} when absent
     */
    public Map<String, Object> minimax() {
        return get("minimax", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mistral}, or {@code null} when absent
     */
    public Map<String, Object> mistral() {
        return get("mistral", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modal}, or {@code null} when absent
     */
    public Map<String, Object> modal() {
        return get("modal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modelrun}, or {@code null} when absent
     */
    public Map<String, Object> modelrun() {
        return get("modelrun", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modular}, or {@code null} when absent
     */
    public Map<String, Object> modular() {
        return get("modular", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code moonshotai}, or {@code null} when absent
     */
    public Map<String, Object> moonshotai() {
        return get("moonshotai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code morph}, or {@code null} when absent
     */
    public Map<String, Object> morph() {
        return get("morph", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ncompass}, or {@code null} when absent
     */
    public Map<String, Object> ncompass() {
        return get("ncompass", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code near-ai}, or {@code null} when absent
     */
    public Map<String, Object> nearAi() {
        return get("near-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nebius}, or {@code null} when absent
     */
    public Map<String, Object> nebius() {
        return get("nebius", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nex-agi}, or {@code null} when absent
     */
    public Map<String, Object> nexAgi() {
        return get("nex-agi", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nextbit}, or {@code null} when absent
     */
    public Map<String, Object> nextbit() {
        return get("nextbit", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nineteen}, or {@code null} when absent
     */
    public Map<String, Object> nineteen() {
        return get("nineteen", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code novita}, or {@code null} when absent
     */
    public Map<String, Object> novita() {
        return get("novita", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nscale}, or {@code null} when absent
     */
    public Map<String, Object> nscale() {
        return get("nscale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nvidia}, or {@code null} when absent
     */
    public Map<String, Object> nvidia() {
        return get("nvidia", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code octoai}, or {@code null} when absent
     */
    public Map<String, Object> octoai() {
        return get("octoai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ollama}, or {@code null} when absent
     */
    public Map<String, Object> ollama() {
        return get("ollama", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code open-inference}, or {@code null} when absent
     */
    public Map<String, Object> openInference() {
        return get("open-inference", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code openai}, or {@code null} when absent
     */
    public Map<String, Object> openai() {
        return get("openai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ornn}, or {@code null} when absent
     */
    public Map<String, Object> ornn() {
        return get("ornn", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code parallel}, or {@code null} when absent
     */
    public Map<String, Object> parallel() {
        return get("parallel", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code parasail}, or {@code null} when absent
     */
    public Map<String, Object> parasail() {
        return get("parasail", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pareto-alpha}, or {@code null} when absent
     */
    public Map<String, Object> paretoAlpha() {
        return get("pareto-alpha", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pareto-inference}, or {@code null} when absent
     */
    public Map<String, Object> paretoInference() {
        return get("pareto-inference", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code particle-ai}, or {@code null} when absent
     */
    public Map<String, Object> particleAi() {
        return get("particle-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pearl-research}, or {@code null} when absent
     */
    public Map<String, Object> pearlResearch() {
        return get("pearl-research", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code perceptron}, or {@code null} when absent
     */
    public Map<String, Object> perceptron() {
        return get("perceptron", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code perplexity}, or {@code null} when absent
     */
    public Map<String, Object> perplexity() {
        return get("perplexity", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code phala}, or {@code null} when absent
     */
    public Map<String, Object> phala() {
        return get("phala", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code poolside}, or {@code null} when absent
     */
    public Map<String, Object> poolside() {
        return get("poolside", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code primalabs}, or {@code null} when absent
     */
    public Map<String, Object> primalabs() {
        return get("primalabs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code primeintellect}, or {@code null} when absent
     */
    public Map<String, Object> primeintellect() {
        return get("primeintellect", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code quiver}, or {@code null} when absent
     */
    public Map<String, Object> quiver() {
        return get("quiver", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recraft}, or {@code null} when absent
     */
    public Map<String, Object> recraft() {
        return get("recraft", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recursal}, or {@code null} when absent
     */
    public Map<String, Object> recursal() {
        return get("recursal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recursive}, or {@code null} when absent
     */
    public Map<String, Object> recursive() {
        return get("recursive", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code reflection}, or {@code null} when absent
     */
    public Map<String, Object> reflection() {
        return get("reflection", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code reka}, or {@code null} when absent
     */
    public Map<String, Object> reka() {
        return get("reka", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code relace}, or {@code null} when absent
     */
    public Map<String, Object> relace() {
        return get("relace", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code replicate}, or {@code null} when absent
     */
    public Map<String, Object> replicate() {
        return get("replicate", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code respan}, or {@code null} when absent
     */
    public Map<String, Object> respan() {
        return get("respan", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code river}, or {@code null} when absent
     */
    public Map<String, Object> river() {
        return get("river", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code runway}, or {@code null} when absent
     */
    public Map<String, Object> runway() {
        return get("runway", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sail-research}, or {@code null} when absent
     */
    public Map<String, Object> sailResearch() {
        return get("sail-research", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sakana}, or {@code null} when absent
     */
    public Map<String, Object> sakana() {
        return get("sakana", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sakana-ai}, or {@code null} when absent
     */
    public Map<String, Object> sakanaAi() {
        return get("sakana-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sambanova}, or {@code null} when absent
     */
    public Map<String, Object> sambanova() {
        return get("sambanova", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sambanova-cloaked}, or {@code null} when absent
     */
    public Map<String, Object> sambanovaCloaked() {
        return get("sambanova-cloaked", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code scaledown}, or {@code null} when absent
     */
    public Map<String, Object> scaledown() {
        return get("scaledown", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code seed}, or {@code null} when absent
     */
    public Map<String, Object> seed() {
        return get("seed", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sf-compute}, or {@code null} when absent
     */
    public Map<String, Object> sfCompute() {
        return get("sf-compute", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code siliconflow}, or {@code null} when absent
     */
    public Map<String, Object> siliconflow() {
        return get("siliconflow", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sourceful}, or {@code null} when absent
     */
    public Map<String, Object> sourceful() {
        return get("sourceful", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code speechify}, or {@code null} when absent
     */
    public Map<String, Object> speechify() {
        return get("speechify", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code stealth}, or {@code null} when absent
     */
    public Map<String, Object> stealth() {
        return get("stealth", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code stepfun}, or {@code null} when absent
     */
    public Map<String, Object> stepfun() {
        return get("stepfun", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code streamlake}, or {@code null} when absent
     */
    public Map<String, Object> streamlake() {
        return get("streamlake", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code subquadratic}, or {@code null} when absent
     */
    public Map<String, Object> subquadratic() {
        return get("subquadratic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code switchpoint}, or {@code null} when absent
     */
    public Map<String, Object> switchpoint() {
        return get("switchpoint", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code targon}, or {@code null} when absent
     */
    public Map<String, Object> targon() {
        return get("targon", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tencent}, or {@code null} when absent
     */
    public Map<String, Object> tencent() {
        return get("tencent", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tenstorrent}, or {@code null} when absent
     */
    public Map<String, Object> tenstorrent() {
        return get("tenstorrent", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code thinkingmachines}, or {@code null} when absent
     */
    public Map<String, Object> thinkingmachines() {
        return get("thinkingmachines", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tinfoil}, or {@code null} when absent
     */
    public Map<String, Object> tinfoil() {
        return get("tinfoil", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code together}, or {@code null} when absent
     */
    public Map<String, Object> together() {
        return get("together", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code together-lite}, or {@code null} when absent
     */
    public Map<String, Object> togetherLite() {
        return get("together-lite", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code typesafe}, or {@code null} when absent
     */
    public Map<String, Object> typesafe() {
        return get("typesafe", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ubicloud}, or {@code null} when absent
     */
    public Map<String, Object> ubicloud() {
        return get("ubicloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code unbiased}, or {@code null} when absent
     */
    public Map<String, Object> unbiased() {
        return get("unbiased", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code upstage}, or {@code null} when absent
     */
    public Map<String, Object> upstage() {
        return get("upstage", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code venice}, or {@code null} when absent
     */
    public Map<String, Object> venice() {
        return get("venice", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code voyageai}, or {@code null} when absent
     */
    public Map<String, Object> voyageai() {
        return get("voyageai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wafer}, or {@code null} when absent
     */
    public Map<String, Object> wafer() {
        return get("wafer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wandb}, or {@code null} when absent
     */
    public Map<String, Object> wandb() {
        return get("wandb", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wandb-legacy}, or {@code null} when absent
     */
    public Map<String, Object> wandbLegacy() {
        return get("wandb-legacy", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code xai}, or {@code null} when absent
     */
    public Map<String, Object> xai() {
        return get("xai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code xiaomi}, or {@code null} when absent
     */
    public Map<String, Object> xiaomi() {
        return get("xiaomi", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code z-ai}, or {@code null} when absent
     */
    public Map<String, Object> zAi() {
        return get("z-ai", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code 01ai}.  */
        public Builder n01ai(Map<String, Object> value) {
            Json.put(json, "01ai", value);
            return this;
        }

        /** Sets {@code 01ai}.  */
        public Builder n01ai(org.json.JSONObject value) {
            Json.put(json, "01ai", value);
            return this;
        }

        /** Sets {@code ai21}.  */
        public Builder ai21(Map<String, Object> value) {
            Json.put(json, "ai21", value);
            return this;
        }

        /** Sets {@code ai21}.  */
        public Builder ai21(org.json.JSONObject value) {
            Json.put(json, "ai21", value);
            return this;
        }

        /** Sets {@code aion-labs}.  */
        public Builder aionLabs(Map<String, Object> value) {
            Json.put(json, "aion-labs", value);
            return this;
        }

        /** Sets {@code aion-labs}.  */
        public Builder aionLabs(org.json.JSONObject value) {
            Json.put(json, "aion-labs", value);
            return this;
        }

        /** Sets {@code akashml}.  */
        public Builder akashml(Map<String, Object> value) {
            Json.put(json, "akashml", value);
            return this;
        }

        /** Sets {@code akashml}.  */
        public Builder akashml(org.json.JSONObject value) {
            Json.put(json, "akashml", value);
            return this;
        }

        /** Sets {@code alchemy}.  */
        public Builder alchemy(Map<String, Object> value) {
            Json.put(json, "alchemy", value);
            return this;
        }

        /** Sets {@code alchemy}.  */
        public Builder alchemy(org.json.JSONObject value) {
            Json.put(json, "alchemy", value);
            return this;
        }

        /** Sets {@code alibaba}.  */
        public Builder alibaba(Map<String, Object> value) {
            Json.put(json, "alibaba", value);
            return this;
        }

        /** Sets {@code alibaba}.  */
        public Builder alibaba(org.json.JSONObject value) {
            Json.put(json, "alibaba", value);
            return this;
        }

        /** Sets {@code amazon-bedrock}.  */
        public Builder amazonBedrock(Map<String, Object> value) {
            Json.put(json, "amazon-bedrock", value);
            return this;
        }

        /** Sets {@code amazon-bedrock}.  */
        public Builder amazonBedrock(org.json.JSONObject value) {
            Json.put(json, "amazon-bedrock", value);
            return this;
        }

        /** Sets {@code amazon-bedrock/claude-on-aws}.  */
        public Builder amazonBedrockClaudeOnAws(Map<String, Object> value) {
            Json.put(json, "amazon-bedrock/claude-on-aws", value);
            return this;
        }

        /** Sets {@code amazon-bedrock/claude-on-aws}.  */
        public Builder amazonBedrockClaudeOnAws(org.json.JSONObject value) {
            Json.put(json, "amazon-bedrock/claude-on-aws", value);
            return this;
        }

        /** Sets {@code amazon-nova}.  */
        public Builder amazonNova(Map<String, Object> value) {
            Json.put(json, "amazon-nova", value);
            return this;
        }

        /** Sets {@code amazon-nova}.  */
        public Builder amazonNova(org.json.JSONObject value) {
            Json.put(json, "amazon-nova", value);
            return this;
        }

        /** Sets {@code ambient}.  */
        public Builder ambient(Map<String, Object> value) {
            Json.put(json, "ambient", value);
            return this;
        }

        /** Sets {@code ambient}.  */
        public Builder ambient(org.json.JSONObject value) {
            Json.put(json, "ambient", value);
            return this;
        }

        /** Sets {@code antdigital}.  */
        public Builder antdigital(Map<String, Object> value) {
            Json.put(json, "antdigital", value);
            return this;
        }

        /** Sets {@code antdigital}.  */
        public Builder antdigital(org.json.JSONObject value) {
            Json.put(json, "antdigital", value);
            return this;
        }

        /** Sets {@code anthropic}.  */
        public Builder anthropic(Map<String, Object> value) {
            Json.put(json, "anthropic", value);
            return this;
        }

        /** Sets {@code anthropic}.  */
        public Builder anthropic(org.json.JSONObject value) {
            Json.put(json, "anthropic", value);
            return this;
        }

        /** Sets {@code anthropic/2}.  */
        public Builder anthropic2(Map<String, Object> value) {
            Json.put(json, "anthropic/2", value);
            return this;
        }

        /** Sets {@code anthropic/2}.  */
        public Builder anthropic2(org.json.JSONObject value) {
            Json.put(json, "anthropic/2", value);
            return this;
        }

        /** Sets {@code anyscale}.  */
        public Builder anyscale(Map<String, Object> value) {
            Json.put(json, "anyscale", value);
            return this;
        }

        /** Sets {@code anyscale}.  */
        public Builder anyscale(org.json.JSONObject value) {
            Json.put(json, "anyscale", value);
            return this;
        }

        /** Sets {@code arcee-ai}.  */
        public Builder arceeAi(Map<String, Object> value) {
            Json.put(json, "arcee-ai", value);
            return this;
        }

        /** Sets {@code arcee-ai}.  */
        public Builder arceeAi(org.json.JSONObject value) {
            Json.put(json, "arcee-ai", value);
            return this;
        }

        /** Sets {@code assemblyai}.  */
        public Builder assemblyai(Map<String, Object> value) {
            Json.put(json, "assemblyai", value);
            return this;
        }

        /** Sets {@code assemblyai}.  */
        public Builder assemblyai(org.json.JSONObject value) {
            Json.put(json, "assemblyai", value);
            return this;
        }

        /** Sets {@code atlas-cloud}.  */
        public Builder atlasCloud(Map<String, Object> value) {
            Json.put(json, "atlas-cloud", value);
            return this;
        }

        /** Sets {@code atlas-cloud}.  */
        public Builder atlasCloud(org.json.JSONObject value) {
            Json.put(json, "atlas-cloud", value);
            return this;
        }

        /** Sets {@code atoma}.  */
        public Builder atoma(Map<String, Object> value) {
            Json.put(json, "atoma", value);
            return this;
        }

        /** Sets {@code atoma}.  */
        public Builder atoma(org.json.JSONObject value) {
            Json.put(json, "atoma", value);
            return this;
        }

        /** Sets {@code avian}.  */
        public Builder avian(Map<String, Object> value) {
            Json.put(json, "avian", value);
            return this;
        }

        /** Sets {@code avian}.  */
        public Builder avian(org.json.JSONObject value) {
            Json.put(json, "avian", value);
            return this;
        }

        /** Sets {@code azure}.  */
        public Builder azure(Map<String, Object> value) {
            Json.put(json, "azure", value);
            return this;
        }

        /** Sets {@code azure}.  */
        public Builder azure(org.json.JSONObject value) {
            Json.put(json, "azure", value);
            return this;
        }

        /** Sets {@code baidu}.  */
        public Builder baidu(Map<String, Object> value) {
            Json.put(json, "baidu", value);
            return this;
        }

        /** Sets {@code baidu}.  */
        public Builder baidu(org.json.JSONObject value) {
            Json.put(json, "baidu", value);
            return this;
        }

        /** Sets {@code baseten}.  */
        public Builder baseten(Map<String, Object> value) {
            Json.put(json, "baseten", value);
            return this;
        }

        /** Sets {@code baseten}.  */
        public Builder baseten(org.json.JSONObject value) {
            Json.put(json, "baseten", value);
            return this;
        }

        /** Sets {@code black-forest-labs}.  */
        public Builder blackForestLabs(Map<String, Object> value) {
            Json.put(json, "black-forest-labs", value);
            return this;
        }

        /** Sets {@code black-forest-labs}.  */
        public Builder blackForestLabs(org.json.JSONObject value) {
            Json.put(json, "black-forest-labs", value);
            return this;
        }

        /** Sets {@code byteplus}.  */
        public Builder byteplus(Map<String, Object> value) {
            Json.put(json, "byteplus", value);
            return this;
        }

        /** Sets {@code byteplus}.  */
        public Builder byteplus(org.json.JSONObject value) {
            Json.put(json, "byteplus", value);
            return this;
        }

        /** Sets {@code celeris}.  */
        public Builder celeris(Map<String, Object> value) {
            Json.put(json, "celeris", value);
            return this;
        }

        /** Sets {@code celeris}.  */
        public Builder celeris(org.json.JSONObject value) {
            Json.put(json, "celeris", value);
            return this;
        }

        /** Sets {@code centml}.  */
        public Builder centml(Map<String, Object> value) {
            Json.put(json, "centml", value);
            return this;
        }

        /** Sets {@code centml}.  */
        public Builder centml(org.json.JSONObject value) {
            Json.put(json, "centml", value);
            return this;
        }

        /** Sets {@code cerebras}.  */
        public Builder cerebras(Map<String, Object> value) {
            Json.put(json, "cerebras", value);
            return this;
        }

        /** Sets {@code cerebras}.  */
        public Builder cerebras(org.json.JSONObject value) {
            Json.put(json, "cerebras", value);
            return this;
        }

        /** Sets {@code chutes}.  */
        public Builder chutes(Map<String, Object> value) {
            Json.put(json, "chutes", value);
            return this;
        }

        /** Sets {@code chutes}.  */
        public Builder chutes(org.json.JSONObject value) {
            Json.put(json, "chutes", value);
            return this;
        }

        /** Sets {@code cirrascale}.  */
        public Builder cirrascale(Map<String, Object> value) {
            Json.put(json, "cirrascale", value);
            return this;
        }

        /** Sets {@code cirrascale}.  */
        public Builder cirrascale(org.json.JSONObject value) {
            Json.put(json, "cirrascale", value);
            return this;
        }

        /** Sets {@code clarifai}.  */
        public Builder clarifai(Map<String, Object> value) {
            Json.put(json, "clarifai", value);
            return this;
        }

        /** Sets {@code clarifai}.  */
        public Builder clarifai(org.json.JSONObject value) {
            Json.put(json, "clarifai", value);
            return this;
        }

        /** Sets {@code claude-on-aws}.  */
        public Builder claudeOnAws(Map<String, Object> value) {
            Json.put(json, "claude-on-aws", value);
            return this;
        }

        /** Sets {@code claude-on-aws}.  */
        public Builder claudeOnAws(org.json.JSONObject value) {
            Json.put(json, "claude-on-aws", value);
            return this;
        }

        /** Sets {@code cloudflare}.  */
        public Builder cloudflare(Map<String, Object> value) {
            Json.put(json, "cloudflare", value);
            return this;
        }

        /** Sets {@code cloudflare}.  */
        public Builder cloudflare(org.json.JSONObject value) {
            Json.put(json, "cloudflare", value);
            return this;
        }

        /** Sets {@code cohere}.  */
        public Builder cohere(Map<String, Object> value) {
            Json.put(json, "cohere", value);
            return this;
        }

        /** Sets {@code cohere}.  */
        public Builder cohere(org.json.JSONObject value) {
            Json.put(json, "cohere", value);
            return this;
        }

        /** Sets {@code confidential-ai}.  */
        public Builder confidentialAi(Map<String, Object> value) {
            Json.put(json, "confidential-ai", value);
            return this;
        }

        /** Sets {@code confidential-ai}.  */
        public Builder confidentialAi(org.json.JSONObject value) {
            Json.put(json, "confidential-ai", value);
            return this;
        }

        /** Sets {@code coreweave}.  */
        public Builder coreweave(Map<String, Object> value) {
            Json.put(json, "coreweave", value);
            return this;
        }

        /** Sets {@code coreweave}.  */
        public Builder coreweave(org.json.JSONObject value) {
            Json.put(json, "coreweave", value);
            return this;
        }

        /** Sets {@code cosine}.  */
        public Builder cosine(Map<String, Object> value) {
            Json.put(json, "cosine", value);
            return this;
        }

        /** Sets {@code cosine}.  */
        public Builder cosine(org.json.JSONObject value) {
            Json.put(json, "cosine", value);
            return this;
        }

        /** Sets {@code crofai}.  */
        public Builder crofai(Map<String, Object> value) {
            Json.put(json, "crofai", value);
            return this;
        }

        /** Sets {@code crofai}.  */
        public Builder crofai(org.json.JSONObject value) {
            Json.put(json, "crofai", value);
            return this;
        }

        /** Sets {@code crucible}.  */
        public Builder crucible(Map<String, Object> value) {
            Json.put(json, "crucible", value);
            return this;
        }

        /** Sets {@code crucible}.  */
        public Builder crucible(org.json.JSONObject value) {
            Json.put(json, "crucible", value);
            return this;
        }

        /** Sets {@code crusoe}.  */
        public Builder crusoe(Map<String, Object> value) {
            Json.put(json, "crusoe", value);
            return this;
        }

        /** Sets {@code crusoe}.  */
        public Builder crusoe(org.json.JSONObject value) {
            Json.put(json, "crusoe", value);
            return this;
        }

        /** Sets {@code darkbloom}.  */
        public Builder darkbloom(Map<String, Object> value) {
            Json.put(json, "darkbloom", value);
            return this;
        }

        /** Sets {@code darkbloom}.  */
        public Builder darkbloom(org.json.JSONObject value) {
            Json.put(json, "darkbloom", value);
            return this;
        }

        /** Sets {@code databricks}.  */
        public Builder databricks(Map<String, Object> value) {
            Json.put(json, "databricks", value);
            return this;
        }

        /** Sets {@code databricks}.  */
        public Builder databricks(org.json.JSONObject value) {
            Json.put(json, "databricks", value);
            return this;
        }

        /** Sets {@code decart}.  */
        public Builder decart(Map<String, Object> value) {
            Json.put(json, "decart", value);
            return this;
        }

        /** Sets {@code decart}.  */
        public Builder decart(org.json.JSONObject value) {
            Json.put(json, "decart", value);
            return this;
        }

        /** Sets {@code deepgram}.  */
        public Builder deepgram(Map<String, Object> value) {
            Json.put(json, "deepgram", value);
            return this;
        }

        /** Sets {@code deepgram}.  */
        public Builder deepgram(org.json.JSONObject value) {
            Json.put(json, "deepgram", value);
            return this;
        }

        /** Sets {@code deepinfra}.  */
        public Builder deepinfra(Map<String, Object> value) {
            Json.put(json, "deepinfra", value);
            return this;
        }

        /** Sets {@code deepinfra}.  */
        public Builder deepinfra(org.json.JSONObject value) {
            Json.put(json, "deepinfra", value);
            return this;
        }

        /** Sets {@code deepseek}.  */
        public Builder deepseek(Map<String, Object> value) {
            Json.put(json, "deepseek", value);
            return this;
        }

        /** Sets {@code deepseek}.  */
        public Builder deepseek(org.json.JSONObject value) {
            Json.put(json, "deepseek", value);
            return this;
        }

        /** Sets {@code dekallm}.  */
        public Builder dekallm(Map<String, Object> value) {
            Json.put(json, "dekallm", value);
            return this;
        }

        /** Sets {@code dekallm}.  */
        public Builder dekallm(org.json.JSONObject value) {
            Json.put(json, "dekallm", value);
            return this;
        }

        /** Sets {@code digitalocean}.  */
        public Builder digitalocean(Map<String, Object> value) {
            Json.put(json, "digitalocean", value);
            return this;
        }

        /** Sets {@code digitalocean}.  */
        public Builder digitalocean(org.json.JSONObject value) {
            Json.put(json, "digitalocean", value);
            return this;
        }

        /** Sets {@code doubleword}.  */
        public Builder doubleword(Map<String, Object> value) {
            Json.put(json, "doubleword", value);
            return this;
        }

        /** Sets {@code doubleword}.  */
        public Builder doubleword(org.json.JSONObject value) {
            Json.put(json, "doubleword", value);
            return this;
        }

        /** Sets {@code elevenlabs}.  */
        public Builder elevenlabs(Map<String, Object> value) {
            Json.put(json, "elevenlabs", value);
            return this;
        }

        /** Sets {@code elevenlabs}.  */
        public Builder elevenlabs(org.json.JSONObject value) {
            Json.put(json, "elevenlabs", value);
            return this;
        }

        /** Sets {@code enfer}.  */
        public Builder enfer(Map<String, Object> value) {
            Json.put(json, "enfer", value);
            return this;
        }

        /** Sets {@code enfer}.  */
        public Builder enfer(org.json.JSONObject value) {
            Json.put(json, "enfer", value);
            return this;
        }

        /** Sets {@code fake-provider}.  */
        public Builder fakeProvider(Map<String, Object> value) {
            Json.put(json, "fake-provider", value);
            return this;
        }

        /** Sets {@code fake-provider}.  */
        public Builder fakeProvider(org.json.JSONObject value) {
            Json.put(json, "fake-provider", value);
            return this;
        }

        /** Sets {@code fal}.  */
        public Builder fal(Map<String, Object> value) {
            Json.put(json, "fal", value);
            return this;
        }

        /** Sets {@code fal}.  */
        public Builder fal(org.json.JSONObject value) {
            Json.put(json, "fal", value);
            return this;
        }

        /** Sets {@code featherless}.  */
        public Builder featherless(Map<String, Object> value) {
            Json.put(json, "featherless", value);
            return this;
        }

        /** Sets {@code featherless}.  */
        public Builder featherless(org.json.JSONObject value) {
            Json.put(json, "featherless", value);
            return this;
        }

        /** Sets {@code fireworks}.  */
        public Builder fireworks(Map<String, Object> value) {
            Json.put(json, "fireworks", value);
            return this;
        }

        /** Sets {@code fireworks}.  */
        public Builder fireworks(org.json.JSONObject value) {
            Json.put(json, "fireworks", value);
            return this;
        }

        /** Sets {@code fish-audio}.  */
        public Builder fishAudio(Map<String, Object> value) {
            Json.put(json, "fish-audio", value);
            return this;
        }

        /** Sets {@code fish-audio}.  */
        public Builder fishAudio(org.json.JSONObject value) {
            Json.put(json, "fish-audio", value);
            return this;
        }

        /** Sets {@code friendli}.  */
        public Builder friendli(Map<String, Object> value) {
            Json.put(json, "friendli", value);
            return this;
        }

        /** Sets {@code friendli}.  */
        public Builder friendli(org.json.JSONObject value) {
            Json.put(json, "friendli", value);
            return this;
        }

        /** Sets {@code gmicloud}.  */
        public Builder gmicloud(Map<String, Object> value) {
            Json.put(json, "gmicloud", value);
            return this;
        }

        /** Sets {@code gmicloud}.  */
        public Builder gmicloud(org.json.JSONObject value) {
            Json.put(json, "gmicloud", value);
            return this;
        }

        /** Sets {@code google-ai-studio}.  */
        public Builder googleAiStudio(Map<String, Object> value) {
            Json.put(json, "google-ai-studio", value);
            return this;
        }

        /** Sets {@code google-ai-studio}.  */
        public Builder googleAiStudio(org.json.JSONObject value) {
            Json.put(json, "google-ai-studio", value);
            return this;
        }

        /** Sets {@code google-vertex}.  */
        public Builder googleVertex(Map<String, Object> value) {
            Json.put(json, "google-vertex", value);
            return this;
        }

        /** Sets {@code google-vertex}.  */
        public Builder googleVertex(org.json.JSONObject value) {
            Json.put(json, "google-vertex", value);
            return this;
        }

        /** Sets {@code gopomelo}.  */
        public Builder gopomelo(Map<String, Object> value) {
            Json.put(json, "gopomelo", value);
            return this;
        }

        /** Sets {@code gopomelo}.  */
        public Builder gopomelo(org.json.JSONObject value) {
            Json.put(json, "gopomelo", value);
            return this;
        }

        /** Sets {@code groq}.  */
        public Builder groq(Map<String, Object> value) {
            Json.put(json, "groq", value);
            return this;
        }

        /** Sets {@code groq}.  */
        public Builder groq(org.json.JSONObject value) {
            Json.put(json, "groq", value);
            return this;
        }

        /** Sets {@code heygen}.  */
        public Builder heygen(Map<String, Object> value) {
            Json.put(json, "heygen", value);
            return this;
        }

        /** Sets {@code heygen}.  */
        public Builder heygen(org.json.JSONObject value) {
            Json.put(json, "heygen", value);
            return this;
        }

        /** Sets {@code huggingface}.  */
        public Builder huggingface(Map<String, Object> value) {
            Json.put(json, "huggingface", value);
            return this;
        }

        /** Sets {@code huggingface}.  */
        public Builder huggingface(org.json.JSONObject value) {
            Json.put(json, "huggingface", value);
            return this;
        }

        /** Sets {@code hyperbolic}.  */
        public Builder hyperbolic(Map<String, Object> value) {
            Json.put(json, "hyperbolic", value);
            return this;
        }

        /** Sets {@code hyperbolic}.  */
        public Builder hyperbolic(org.json.JSONObject value) {
            Json.put(json, "hyperbolic", value);
            return this;
        }

        /** Sets {@code hyperbolic-quantized}.  */
        public Builder hyperbolicQuantized(Map<String, Object> value) {
            Json.put(json, "hyperbolic-quantized", value);
            return this;
        }

        /** Sets {@code hyperbolic-quantized}.  */
        public Builder hyperbolicQuantized(org.json.JSONObject value) {
            Json.put(json, "hyperbolic-quantized", value);
            return this;
        }

        /** Sets {@code inception}.  */
        public Builder inception(Map<String, Object> value) {
            Json.put(json, "inception", value);
            return this;
        }

        /** Sets {@code inception}.  */
        public Builder inception(org.json.JSONObject value) {
            Json.put(json, "inception", value);
            return this;
        }

        /** Sets {@code inceptron}.  */
        public Builder inceptron(Map<String, Object> value) {
            Json.put(json, "inceptron", value);
            return this;
        }

        /** Sets {@code inceptron}.  */
        public Builder inceptron(org.json.JSONObject value) {
            Json.put(json, "inceptron", value);
            return this;
        }

        /** Sets {@code inferact-vllm}.  */
        public Builder inferactVllm(Map<String, Object> value) {
            Json.put(json, "inferact-vllm", value);
            return this;
        }

        /** Sets {@code inferact-vllm}.  */
        public Builder inferactVllm(org.json.JSONObject value) {
            Json.put(json, "inferact-vllm", value);
            return this;
        }

        /** Sets {@code inference-net}.  */
        public Builder inferenceNet(Map<String, Object> value) {
            Json.put(json, "inference-net", value);
            return this;
        }

        /** Sets {@code inference-net}.  */
        public Builder inferenceNet(org.json.JSONObject value) {
            Json.put(json, "inference-net", value);
            return this;
        }

        /** Sets {@code infermatic}.  */
        public Builder infermatic(Map<String, Object> value) {
            Json.put(json, "infermatic", value);
            return this;
        }

        /** Sets {@code infermatic}.  */
        public Builder infermatic(org.json.JSONObject value) {
            Json.put(json, "infermatic", value);
            return this;
        }

        /** Sets {@code inflection}.  */
        public Builder inflection(Map<String, Object> value) {
            Json.put(json, "inflection", value);
            return this;
        }

        /** Sets {@code inflection}.  */
        public Builder inflection(org.json.JSONObject value) {
            Json.put(json, "inflection", value);
            return this;
        }

        /** Sets {@code inocloud}.  */
        public Builder inocloud(Map<String, Object> value) {
            Json.put(json, "inocloud", value);
            return this;
        }

        /** Sets {@code inocloud}.  */
        public Builder inocloud(org.json.JSONObject value) {
            Json.put(json, "inocloud", value);
            return this;
        }

        /** Sets {@code inworld}.  */
        public Builder inworld(Map<String, Object> value) {
            Json.put(json, "inworld", value);
            return this;
        }

        /** Sets {@code inworld}.  */
        public Builder inworld(org.json.JSONObject value) {
            Json.put(json, "inworld", value);
            return this;
        }

        /** Sets {@code io-net}.  */
        public Builder ioNet(Map<String, Object> value) {
            Json.put(json, "io-net", value);
            return this;
        }

        /** Sets {@code io-net}.  */
        public Builder ioNet(org.json.JSONObject value) {
            Json.put(json, "io-net", value);
            return this;
        }

        /** Sets {@code ionstream}.  */
        public Builder ionstream(Map<String, Object> value) {
            Json.put(json, "ionstream", value);
            return this;
        }

        /** Sets {@code ionstream}.  */
        public Builder ionstream(org.json.JSONObject value) {
            Json.put(json, "ionstream", value);
            return this;
        }

        /** Sets {@code juice}.  */
        public Builder juice(Map<String, Object> value) {
            Json.put(json, "juice", value);
            return this;
        }

        /** Sets {@code juice}.  */
        public Builder juice(org.json.JSONObject value) {
            Json.put(json, "juice", value);
            return this;
        }

        /** Sets {@code klusterai}.  */
        public Builder klusterai(Map<String, Object> value) {
            Json.put(json, "klusterai", value);
            return this;
        }

        /** Sets {@code klusterai}.  */
        public Builder klusterai(org.json.JSONObject value) {
            Json.put(json, "klusterai", value);
            return this;
        }

        /** Sets {@code krea}.  */
        public Builder krea(Map<String, Object> value) {
            Json.put(json, "krea", value);
            return this;
        }

        /** Sets {@code krea}.  */
        public Builder krea(org.json.JSONObject value) {
            Json.put(json, "krea", value);
            return this;
        }

        /** Sets {@code kt}.  */
        public Builder kt(Map<String, Object> value) {
            Json.put(json, "kt", value);
            return this;
        }

        /** Sets {@code kt}.  */
        public Builder kt(org.json.JSONObject value) {
            Json.put(json, "kt", value);
            return this;
        }

        /** Sets {@code lambda}.  */
        public Builder lambda(Map<String, Object> value) {
            Json.put(json, "lambda", value);
            return this;
        }

        /** Sets {@code lambda}.  */
        public Builder lambda(org.json.JSONObject value) {
            Json.put(json, "lambda", value);
            return this;
        }

        /** Sets {@code langchain}.  */
        public Builder langchain(Map<String, Object> value) {
            Json.put(json, "langchain", value);
            return this;
        }

        /** Sets {@code langchain}.  */
        public Builder langchain(org.json.JSONObject value) {
            Json.put(json, "langchain", value);
            return this;
        }

        /** Sets {@code lepton}.  */
        public Builder lepton(Map<String, Object> value) {
            Json.put(json, "lepton", value);
            return this;
        }

        /** Sets {@code lepton}.  */
        public Builder lepton(org.json.JSONObject value) {
            Json.put(json, "lepton", value);
            return this;
        }

        /** Sets {@code liquid}.  */
        public Builder liquid(Map<String, Object> value) {
            Json.put(json, "liquid", value);
            return this;
        }

        /** Sets {@code liquid}.  */
        public Builder liquid(org.json.JSONObject value) {
            Json.put(json, "liquid", value);
            return this;
        }

        /** Sets {@code lynn}.  */
        public Builder lynn(Map<String, Object> value) {
            Json.put(json, "lynn", value);
            return this;
        }

        /** Sets {@code lynn}.  */
        public Builder lynn(org.json.JSONObject value) {
            Json.put(json, "lynn", value);
            return this;
        }

        /** Sets {@code lynn-private}.  */
        public Builder lynnPrivate(Map<String, Object> value) {
            Json.put(json, "lynn-private", value);
            return this;
        }

        /** Sets {@code lynn-private}.  */
        public Builder lynnPrivate(org.json.JSONObject value) {
            Json.put(json, "lynn-private", value);
            return this;
        }

        /** Sets {@code makora}.  */
        public Builder makora(Map<String, Object> value) {
            Json.put(json, "makora", value);
            return this;
        }

        /** Sets {@code makora}.  */
        public Builder makora(org.json.JSONObject value) {
            Json.put(json, "makora", value);
            return this;
        }

        /** Sets {@code mancer}.  */
        public Builder mancer(Map<String, Object> value) {
            Json.put(json, "mancer", value);
            return this;
        }

        /** Sets {@code mancer}.  */
        public Builder mancer(org.json.JSONObject value) {
            Json.put(json, "mancer", value);
            return this;
        }

        /** Sets {@code mancer-old}.  */
        public Builder mancerOld(Map<String, Object> value) {
            Json.put(json, "mancer-old", value);
            return this;
        }

        /** Sets {@code mancer-old}.  */
        public Builder mancerOld(org.json.JSONObject value) {
            Json.put(json, "mancer-old", value);
            return this;
        }

        /** Sets {@code mara}.  */
        public Builder mara(Map<String, Object> value) {
            Json.put(json, "mara", value);
            return this;
        }

        /** Sets {@code mara}.  */
        public Builder mara(org.json.JSONObject value) {
            Json.put(json, "mara", value);
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(Map<String, Object> value) {
            Json.put(json, "meta", value);
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(org.json.JSONObject value) {
            Json.put(json, "meta", value);
            return this;
        }

        /** Sets {@code minimax}.  */
        public Builder minimax(Map<String, Object> value) {
            Json.put(json, "minimax", value);
            return this;
        }

        /** Sets {@code minimax}.  */
        public Builder minimax(org.json.JSONObject value) {
            Json.put(json, "minimax", value);
            return this;
        }

        /** Sets {@code mistral}.  */
        public Builder mistral(Map<String, Object> value) {
            Json.put(json, "mistral", value);
            return this;
        }

        /** Sets {@code mistral}.  */
        public Builder mistral(org.json.JSONObject value) {
            Json.put(json, "mistral", value);
            return this;
        }

        /** Sets {@code modal}.  */
        public Builder modal(Map<String, Object> value) {
            Json.put(json, "modal", value);
            return this;
        }

        /** Sets {@code modal}.  */
        public Builder modal(org.json.JSONObject value) {
            Json.put(json, "modal", value);
            return this;
        }

        /** Sets {@code modelrun}.  */
        public Builder modelrun(Map<String, Object> value) {
            Json.put(json, "modelrun", value);
            return this;
        }

        /** Sets {@code modelrun}.  */
        public Builder modelrun(org.json.JSONObject value) {
            Json.put(json, "modelrun", value);
            return this;
        }

        /** Sets {@code modular}.  */
        public Builder modular(Map<String, Object> value) {
            Json.put(json, "modular", value);
            return this;
        }

        /** Sets {@code modular}.  */
        public Builder modular(org.json.JSONObject value) {
            Json.put(json, "modular", value);
            return this;
        }

        /** Sets {@code moonshotai}.  */
        public Builder moonshotai(Map<String, Object> value) {
            Json.put(json, "moonshotai", value);
            return this;
        }

        /** Sets {@code moonshotai}.  */
        public Builder moonshotai(org.json.JSONObject value) {
            Json.put(json, "moonshotai", value);
            return this;
        }

        /** Sets {@code morph}.  */
        public Builder morph(Map<String, Object> value) {
            Json.put(json, "morph", value);
            return this;
        }

        /** Sets {@code morph}.  */
        public Builder morph(org.json.JSONObject value) {
            Json.put(json, "morph", value);
            return this;
        }

        /** Sets {@code ncompass}.  */
        public Builder ncompass(Map<String, Object> value) {
            Json.put(json, "ncompass", value);
            return this;
        }

        /** Sets {@code ncompass}.  */
        public Builder ncompass(org.json.JSONObject value) {
            Json.put(json, "ncompass", value);
            return this;
        }

        /** Sets {@code near-ai}.  */
        public Builder nearAi(Map<String, Object> value) {
            Json.put(json, "near-ai", value);
            return this;
        }

        /** Sets {@code near-ai}.  */
        public Builder nearAi(org.json.JSONObject value) {
            Json.put(json, "near-ai", value);
            return this;
        }

        /** Sets {@code nebius}.  */
        public Builder nebius(Map<String, Object> value) {
            Json.put(json, "nebius", value);
            return this;
        }

        /** Sets {@code nebius}.  */
        public Builder nebius(org.json.JSONObject value) {
            Json.put(json, "nebius", value);
            return this;
        }

        /** Sets {@code nex-agi}.  */
        public Builder nexAgi(Map<String, Object> value) {
            Json.put(json, "nex-agi", value);
            return this;
        }

        /** Sets {@code nex-agi}.  */
        public Builder nexAgi(org.json.JSONObject value) {
            Json.put(json, "nex-agi", value);
            return this;
        }

        /** Sets {@code nextbit}.  */
        public Builder nextbit(Map<String, Object> value) {
            Json.put(json, "nextbit", value);
            return this;
        }

        /** Sets {@code nextbit}.  */
        public Builder nextbit(org.json.JSONObject value) {
            Json.put(json, "nextbit", value);
            return this;
        }

        /** Sets {@code nineteen}.  */
        public Builder nineteen(Map<String, Object> value) {
            Json.put(json, "nineteen", value);
            return this;
        }

        /** Sets {@code nineteen}.  */
        public Builder nineteen(org.json.JSONObject value) {
            Json.put(json, "nineteen", value);
            return this;
        }

        /** Sets {@code novita}.  */
        public Builder novita(Map<String, Object> value) {
            Json.put(json, "novita", value);
            return this;
        }

        /** Sets {@code novita}.  */
        public Builder novita(org.json.JSONObject value) {
            Json.put(json, "novita", value);
            return this;
        }

        /** Sets {@code nscale}.  */
        public Builder nscale(Map<String, Object> value) {
            Json.put(json, "nscale", value);
            return this;
        }

        /** Sets {@code nscale}.  */
        public Builder nscale(org.json.JSONObject value) {
            Json.put(json, "nscale", value);
            return this;
        }

        /** Sets {@code nvidia}.  */
        public Builder nvidia(Map<String, Object> value) {
            Json.put(json, "nvidia", value);
            return this;
        }

        /** Sets {@code nvidia}.  */
        public Builder nvidia(org.json.JSONObject value) {
            Json.put(json, "nvidia", value);
            return this;
        }

        /** Sets {@code octoai}.  */
        public Builder octoai(Map<String, Object> value) {
            Json.put(json, "octoai", value);
            return this;
        }

        /** Sets {@code octoai}.  */
        public Builder octoai(org.json.JSONObject value) {
            Json.put(json, "octoai", value);
            return this;
        }

        /** Sets {@code ollama}.  */
        public Builder ollama(Map<String, Object> value) {
            Json.put(json, "ollama", value);
            return this;
        }

        /** Sets {@code ollama}.  */
        public Builder ollama(org.json.JSONObject value) {
            Json.put(json, "ollama", value);
            return this;
        }

        /** Sets {@code open-inference}.  */
        public Builder openInference(Map<String, Object> value) {
            Json.put(json, "open-inference", value);
            return this;
        }

        /** Sets {@code open-inference}.  */
        public Builder openInference(org.json.JSONObject value) {
            Json.put(json, "open-inference", value);
            return this;
        }

        /** Sets {@code openai}.  */
        public Builder openai(Map<String, Object> value) {
            Json.put(json, "openai", value);
            return this;
        }

        /** Sets {@code openai}.  */
        public Builder openai(org.json.JSONObject value) {
            Json.put(json, "openai", value);
            return this;
        }

        /** Sets {@code ornn}.  */
        public Builder ornn(Map<String, Object> value) {
            Json.put(json, "ornn", value);
            return this;
        }

        /** Sets {@code ornn}.  */
        public Builder ornn(org.json.JSONObject value) {
            Json.put(json, "ornn", value);
            return this;
        }

        /** Sets {@code parallel}.  */
        public Builder parallel(Map<String, Object> value) {
            Json.put(json, "parallel", value);
            return this;
        }

        /** Sets {@code parallel}.  */
        public Builder parallel(org.json.JSONObject value) {
            Json.put(json, "parallel", value);
            return this;
        }

        /** Sets {@code parasail}.  */
        public Builder parasail(Map<String, Object> value) {
            Json.put(json, "parasail", value);
            return this;
        }

        /** Sets {@code parasail}.  */
        public Builder parasail(org.json.JSONObject value) {
            Json.put(json, "parasail", value);
            return this;
        }

        /** Sets {@code pareto-alpha}.  */
        public Builder paretoAlpha(Map<String, Object> value) {
            Json.put(json, "pareto-alpha", value);
            return this;
        }

        /** Sets {@code pareto-alpha}.  */
        public Builder paretoAlpha(org.json.JSONObject value) {
            Json.put(json, "pareto-alpha", value);
            return this;
        }

        /** Sets {@code pareto-inference}.  */
        public Builder paretoInference(Map<String, Object> value) {
            Json.put(json, "pareto-inference", value);
            return this;
        }

        /** Sets {@code pareto-inference}.  */
        public Builder paretoInference(org.json.JSONObject value) {
            Json.put(json, "pareto-inference", value);
            return this;
        }

        /** Sets {@code particle-ai}.  */
        public Builder particleAi(Map<String, Object> value) {
            Json.put(json, "particle-ai", value);
            return this;
        }

        /** Sets {@code particle-ai}.  */
        public Builder particleAi(org.json.JSONObject value) {
            Json.put(json, "particle-ai", value);
            return this;
        }

        /** Sets {@code pearl-research}.  */
        public Builder pearlResearch(Map<String, Object> value) {
            Json.put(json, "pearl-research", value);
            return this;
        }

        /** Sets {@code pearl-research}.  */
        public Builder pearlResearch(org.json.JSONObject value) {
            Json.put(json, "pearl-research", value);
            return this;
        }

        /** Sets {@code perceptron}.  */
        public Builder perceptron(Map<String, Object> value) {
            Json.put(json, "perceptron", value);
            return this;
        }

        /** Sets {@code perceptron}.  */
        public Builder perceptron(org.json.JSONObject value) {
            Json.put(json, "perceptron", value);
            return this;
        }

        /** Sets {@code perplexity}.  */
        public Builder perplexity(Map<String, Object> value) {
            Json.put(json, "perplexity", value);
            return this;
        }

        /** Sets {@code perplexity}.  */
        public Builder perplexity(org.json.JSONObject value) {
            Json.put(json, "perplexity", value);
            return this;
        }

        /** Sets {@code phala}.  */
        public Builder phala(Map<String, Object> value) {
            Json.put(json, "phala", value);
            return this;
        }

        /** Sets {@code phala}.  */
        public Builder phala(org.json.JSONObject value) {
            Json.put(json, "phala", value);
            return this;
        }

        /** Sets {@code poolside}.  */
        public Builder poolside(Map<String, Object> value) {
            Json.put(json, "poolside", value);
            return this;
        }

        /** Sets {@code poolside}.  */
        public Builder poolside(org.json.JSONObject value) {
            Json.put(json, "poolside", value);
            return this;
        }

        /** Sets {@code primalabs}.  */
        public Builder primalabs(Map<String, Object> value) {
            Json.put(json, "primalabs", value);
            return this;
        }

        /** Sets {@code primalabs}.  */
        public Builder primalabs(org.json.JSONObject value) {
            Json.put(json, "primalabs", value);
            return this;
        }

        /** Sets {@code primeintellect}.  */
        public Builder primeintellect(Map<String, Object> value) {
            Json.put(json, "primeintellect", value);
            return this;
        }

        /** Sets {@code primeintellect}.  */
        public Builder primeintellect(org.json.JSONObject value) {
            Json.put(json, "primeintellect", value);
            return this;
        }

        /** Sets {@code quiver}.  */
        public Builder quiver(Map<String, Object> value) {
            Json.put(json, "quiver", value);
            return this;
        }

        /** Sets {@code quiver}.  */
        public Builder quiver(org.json.JSONObject value) {
            Json.put(json, "quiver", value);
            return this;
        }

        /** Sets {@code recraft}.  */
        public Builder recraft(Map<String, Object> value) {
            Json.put(json, "recraft", value);
            return this;
        }

        /** Sets {@code recraft}.  */
        public Builder recraft(org.json.JSONObject value) {
            Json.put(json, "recraft", value);
            return this;
        }

        /** Sets {@code recursal}.  */
        public Builder recursal(Map<String, Object> value) {
            Json.put(json, "recursal", value);
            return this;
        }

        /** Sets {@code recursal}.  */
        public Builder recursal(org.json.JSONObject value) {
            Json.put(json, "recursal", value);
            return this;
        }

        /** Sets {@code recursive}.  */
        public Builder recursive(Map<String, Object> value) {
            Json.put(json, "recursive", value);
            return this;
        }

        /** Sets {@code recursive}.  */
        public Builder recursive(org.json.JSONObject value) {
            Json.put(json, "recursive", value);
            return this;
        }

        /** Sets {@code reflection}.  */
        public Builder reflection(Map<String, Object> value) {
            Json.put(json, "reflection", value);
            return this;
        }

        /** Sets {@code reflection}.  */
        public Builder reflection(org.json.JSONObject value) {
            Json.put(json, "reflection", value);
            return this;
        }

        /** Sets {@code reka}.  */
        public Builder reka(Map<String, Object> value) {
            Json.put(json, "reka", value);
            return this;
        }

        /** Sets {@code reka}.  */
        public Builder reka(org.json.JSONObject value) {
            Json.put(json, "reka", value);
            return this;
        }

        /** Sets {@code relace}.  */
        public Builder relace(Map<String, Object> value) {
            Json.put(json, "relace", value);
            return this;
        }

        /** Sets {@code relace}.  */
        public Builder relace(org.json.JSONObject value) {
            Json.put(json, "relace", value);
            return this;
        }

        /** Sets {@code replicate}.  */
        public Builder replicate(Map<String, Object> value) {
            Json.put(json, "replicate", value);
            return this;
        }

        /** Sets {@code replicate}.  */
        public Builder replicate(org.json.JSONObject value) {
            Json.put(json, "replicate", value);
            return this;
        }

        /** Sets {@code respan}.  */
        public Builder respan(Map<String, Object> value) {
            Json.put(json, "respan", value);
            return this;
        }

        /** Sets {@code respan}.  */
        public Builder respan(org.json.JSONObject value) {
            Json.put(json, "respan", value);
            return this;
        }

        /** Sets {@code river}.  */
        public Builder river(Map<String, Object> value) {
            Json.put(json, "river", value);
            return this;
        }

        /** Sets {@code river}.  */
        public Builder river(org.json.JSONObject value) {
            Json.put(json, "river", value);
            return this;
        }

        /** Sets {@code runway}.  */
        public Builder runway(Map<String, Object> value) {
            Json.put(json, "runway", value);
            return this;
        }

        /** Sets {@code runway}.  */
        public Builder runway(org.json.JSONObject value) {
            Json.put(json, "runway", value);
            return this;
        }

        /** Sets {@code sail-research}.  */
        public Builder sailResearch(Map<String, Object> value) {
            Json.put(json, "sail-research", value);
            return this;
        }

        /** Sets {@code sail-research}.  */
        public Builder sailResearch(org.json.JSONObject value) {
            Json.put(json, "sail-research", value);
            return this;
        }

        /** Sets {@code sakana}.  */
        public Builder sakana(Map<String, Object> value) {
            Json.put(json, "sakana", value);
            return this;
        }

        /** Sets {@code sakana}.  */
        public Builder sakana(org.json.JSONObject value) {
            Json.put(json, "sakana", value);
            return this;
        }

        /** Sets {@code sakana-ai}.  */
        public Builder sakanaAi(Map<String, Object> value) {
            Json.put(json, "sakana-ai", value);
            return this;
        }

        /** Sets {@code sakana-ai}.  */
        public Builder sakanaAi(org.json.JSONObject value) {
            Json.put(json, "sakana-ai", value);
            return this;
        }

        /** Sets {@code sambanova}.  */
        public Builder sambanova(Map<String, Object> value) {
            Json.put(json, "sambanova", value);
            return this;
        }

        /** Sets {@code sambanova}.  */
        public Builder sambanova(org.json.JSONObject value) {
            Json.put(json, "sambanova", value);
            return this;
        }

        /** Sets {@code sambanova-cloaked}.  */
        public Builder sambanovaCloaked(Map<String, Object> value) {
            Json.put(json, "sambanova-cloaked", value);
            return this;
        }

        /** Sets {@code sambanova-cloaked}.  */
        public Builder sambanovaCloaked(org.json.JSONObject value) {
            Json.put(json, "sambanova-cloaked", value);
            return this;
        }

        /** Sets {@code scaledown}.  */
        public Builder scaledown(Map<String, Object> value) {
            Json.put(json, "scaledown", value);
            return this;
        }

        /** Sets {@code scaledown}.  */
        public Builder scaledown(org.json.JSONObject value) {
            Json.put(json, "scaledown", value);
            return this;
        }

        /** Sets {@code seed}.  */
        public Builder seed(Map<String, Object> value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}.  */
        public Builder seed(org.json.JSONObject value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code sf-compute}.  */
        public Builder sfCompute(Map<String, Object> value) {
            Json.put(json, "sf-compute", value);
            return this;
        }

        /** Sets {@code sf-compute}.  */
        public Builder sfCompute(org.json.JSONObject value) {
            Json.put(json, "sf-compute", value);
            return this;
        }

        /** Sets {@code siliconflow}.  */
        public Builder siliconflow(Map<String, Object> value) {
            Json.put(json, "siliconflow", value);
            return this;
        }

        /** Sets {@code siliconflow}.  */
        public Builder siliconflow(org.json.JSONObject value) {
            Json.put(json, "siliconflow", value);
            return this;
        }

        /** Sets {@code sourceful}.  */
        public Builder sourceful(Map<String, Object> value) {
            Json.put(json, "sourceful", value);
            return this;
        }

        /** Sets {@code sourceful}.  */
        public Builder sourceful(org.json.JSONObject value) {
            Json.put(json, "sourceful", value);
            return this;
        }

        /** Sets {@code speechify}.  */
        public Builder speechify(Map<String, Object> value) {
            Json.put(json, "speechify", value);
            return this;
        }

        /** Sets {@code speechify}.  */
        public Builder speechify(org.json.JSONObject value) {
            Json.put(json, "speechify", value);
            return this;
        }

        /** Sets {@code stealth}.  */
        public Builder stealth(Map<String, Object> value) {
            Json.put(json, "stealth", value);
            return this;
        }

        /** Sets {@code stealth}.  */
        public Builder stealth(org.json.JSONObject value) {
            Json.put(json, "stealth", value);
            return this;
        }

        /** Sets {@code stepfun}.  */
        public Builder stepfun(Map<String, Object> value) {
            Json.put(json, "stepfun", value);
            return this;
        }

        /** Sets {@code stepfun}.  */
        public Builder stepfun(org.json.JSONObject value) {
            Json.put(json, "stepfun", value);
            return this;
        }

        /** Sets {@code streamlake}.  */
        public Builder streamlake(Map<String, Object> value) {
            Json.put(json, "streamlake", value);
            return this;
        }

        /** Sets {@code streamlake}.  */
        public Builder streamlake(org.json.JSONObject value) {
            Json.put(json, "streamlake", value);
            return this;
        }

        /** Sets {@code subquadratic}.  */
        public Builder subquadratic(Map<String, Object> value) {
            Json.put(json, "subquadratic", value);
            return this;
        }

        /** Sets {@code subquadratic}.  */
        public Builder subquadratic(org.json.JSONObject value) {
            Json.put(json, "subquadratic", value);
            return this;
        }

        /** Sets {@code switchpoint}.  */
        public Builder switchpoint(Map<String, Object> value) {
            Json.put(json, "switchpoint", value);
            return this;
        }

        /** Sets {@code switchpoint}.  */
        public Builder switchpoint(org.json.JSONObject value) {
            Json.put(json, "switchpoint", value);
            return this;
        }

        /** Sets {@code targon}.  */
        public Builder targon(Map<String, Object> value) {
            Json.put(json, "targon", value);
            return this;
        }

        /** Sets {@code targon}.  */
        public Builder targon(org.json.JSONObject value) {
            Json.put(json, "targon", value);
            return this;
        }

        /** Sets {@code tencent}.  */
        public Builder tencent(Map<String, Object> value) {
            Json.put(json, "tencent", value);
            return this;
        }

        /** Sets {@code tencent}.  */
        public Builder tencent(org.json.JSONObject value) {
            Json.put(json, "tencent", value);
            return this;
        }

        /** Sets {@code tenstorrent}.  */
        public Builder tenstorrent(Map<String, Object> value) {
            Json.put(json, "tenstorrent", value);
            return this;
        }

        /** Sets {@code tenstorrent}.  */
        public Builder tenstorrent(org.json.JSONObject value) {
            Json.put(json, "tenstorrent", value);
            return this;
        }

        /** Sets {@code thinkingmachines}.  */
        public Builder thinkingmachines(Map<String, Object> value) {
            Json.put(json, "thinkingmachines", value);
            return this;
        }

        /** Sets {@code thinkingmachines}.  */
        public Builder thinkingmachines(org.json.JSONObject value) {
            Json.put(json, "thinkingmachines", value);
            return this;
        }

        /** Sets {@code tinfoil}.  */
        public Builder tinfoil(Map<String, Object> value) {
            Json.put(json, "tinfoil", value);
            return this;
        }

        /** Sets {@code tinfoil}.  */
        public Builder tinfoil(org.json.JSONObject value) {
            Json.put(json, "tinfoil", value);
            return this;
        }

        /** Sets {@code together}.  */
        public Builder together(Map<String, Object> value) {
            Json.put(json, "together", value);
            return this;
        }

        /** Sets {@code together}.  */
        public Builder together(org.json.JSONObject value) {
            Json.put(json, "together", value);
            return this;
        }

        /** Sets {@code together-lite}.  */
        public Builder togetherLite(Map<String, Object> value) {
            Json.put(json, "together-lite", value);
            return this;
        }

        /** Sets {@code together-lite}.  */
        public Builder togetherLite(org.json.JSONObject value) {
            Json.put(json, "together-lite", value);
            return this;
        }

        /** Sets {@code typesafe}.  */
        public Builder typesafe(Map<String, Object> value) {
            Json.put(json, "typesafe", value);
            return this;
        }

        /** Sets {@code typesafe}.  */
        public Builder typesafe(org.json.JSONObject value) {
            Json.put(json, "typesafe", value);
            return this;
        }

        /** Sets {@code ubicloud}.  */
        public Builder ubicloud(Map<String, Object> value) {
            Json.put(json, "ubicloud", value);
            return this;
        }

        /** Sets {@code ubicloud}.  */
        public Builder ubicloud(org.json.JSONObject value) {
            Json.put(json, "ubicloud", value);
            return this;
        }

        /** Sets {@code unbiased}.  */
        public Builder unbiased(Map<String, Object> value) {
            Json.put(json, "unbiased", value);
            return this;
        }

        /** Sets {@code unbiased}.  */
        public Builder unbiased(org.json.JSONObject value) {
            Json.put(json, "unbiased", value);
            return this;
        }

        /** Sets {@code upstage}.  */
        public Builder upstage(Map<String, Object> value) {
            Json.put(json, "upstage", value);
            return this;
        }

        /** Sets {@code upstage}.  */
        public Builder upstage(org.json.JSONObject value) {
            Json.put(json, "upstage", value);
            return this;
        }

        /** Sets {@code venice}.  */
        public Builder venice(Map<String, Object> value) {
            Json.put(json, "venice", value);
            return this;
        }

        /** Sets {@code venice}.  */
        public Builder venice(org.json.JSONObject value) {
            Json.put(json, "venice", value);
            return this;
        }

        /** Sets {@code voyageai}.  */
        public Builder voyageai(Map<String, Object> value) {
            Json.put(json, "voyageai", value);
            return this;
        }

        /** Sets {@code voyageai}.  */
        public Builder voyageai(org.json.JSONObject value) {
            Json.put(json, "voyageai", value);
            return this;
        }

        /** Sets {@code wafer}.  */
        public Builder wafer(Map<String, Object> value) {
            Json.put(json, "wafer", value);
            return this;
        }

        /** Sets {@code wafer}.  */
        public Builder wafer(org.json.JSONObject value) {
            Json.put(json, "wafer", value);
            return this;
        }

        /** Sets {@code wandb}.  */
        public Builder wandb(Map<String, Object> value) {
            Json.put(json, "wandb", value);
            return this;
        }

        /** Sets {@code wandb}.  */
        public Builder wandb(org.json.JSONObject value) {
            Json.put(json, "wandb", value);
            return this;
        }

        /** Sets {@code wandb-legacy}.  */
        public Builder wandbLegacy(Map<String, Object> value) {
            Json.put(json, "wandb-legacy", value);
            return this;
        }

        /** Sets {@code wandb-legacy}.  */
        public Builder wandbLegacy(org.json.JSONObject value) {
            Json.put(json, "wandb-legacy", value);
            return this;
        }

        /** Sets {@code xai}.  */
        public Builder xai(Map<String, Object> value) {
            Json.put(json, "xai", value);
            return this;
        }

        /** Sets {@code xai}.  */
        public Builder xai(org.json.JSONObject value) {
            Json.put(json, "xai", value);
            return this;
        }

        /** Sets {@code xiaomi}.  */
        public Builder xiaomi(Map<String, Object> value) {
            Json.put(json, "xiaomi", value);
            return this;
        }

        /** Sets {@code xiaomi}.  */
        public Builder xiaomi(org.json.JSONObject value) {
            Json.put(json, "xiaomi", value);
            return this;
        }

        /** Sets {@code z-ai}.  */
        public Builder zAi(Map<String, Object> value) {
            Json.put(json, "z-ai", value);
            return this;
        }

        /** Sets {@code z-ai}.  */
        public Builder zAi(org.json.JSONObject value) {
            Json.put(json, "z-ai", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderOptions build() {

            return of(json);
        }
    }
}
