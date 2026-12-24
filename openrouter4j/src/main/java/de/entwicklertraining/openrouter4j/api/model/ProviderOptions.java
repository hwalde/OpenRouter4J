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
     * @return JSON field {@code 01ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> n01ai() {
        return getMap("01ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ai21}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ai21() {
        return getMap("ai21", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code aion-labs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> aionLabs() {
        return getMap("aion-labs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code akashml}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> akashml() {
        return getMap("akashml", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code alchemy}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> alchemy() {
        return getMap("alchemy", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code alibaba}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> alibaba() {
        return getMap("alibaba", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-bedrock}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> amazonBedrock() {
        return getMap("amazon-bedrock", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-bedrock/claude-on-aws}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> amazonBedrockClaudeOnAws() {
        return getMap("amazon-bedrock/claude-on-aws", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code amazon-nova}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> amazonNova() {
        return getMap("amazon-nova", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ambient}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ambient() {
        return getMap("ambient", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code antdigital}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> antdigital() {
        return getMap("antdigital", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anthropic}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> anthropic() {
        return getMap("anthropic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anthropic/2}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> anthropic2() {
        return getMap("anthropic/2", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code anyscale}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> anyscale() {
        return getMap("anyscale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code arcee-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> arceeAi() {
        return getMap("arcee-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code assemblyai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> assemblyai() {
        return getMap("assemblyai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code atlas-cloud}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> atlasCloud() {
        return getMap("atlas-cloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code atoma}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> atoma() {
        return getMap("atoma", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code avian}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> avian() {
        return getMap("avian", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code azure}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> azure() {
        return getMap("azure", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code baidu}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> baidu() {
        return getMap("baidu", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code baseten}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> baseten() {
        return getMap("baseten", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code black-forest-labs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> blackForestLabs() {
        return getMap("black-forest-labs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code byteplus}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> byteplus() {
        return getMap("byteplus", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code celeris}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> celeris() {
        return getMap("celeris", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code centml}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> centml() {
        return getMap("centml", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cerebras}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> cerebras() {
        return getMap("cerebras", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code chutes}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> chutes() {
        return getMap("chutes", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cirrascale}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> cirrascale() {
        return getMap("cirrascale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code clarifai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> clarifai() {
        return getMap("clarifai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code claude-on-aws}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> claudeOnAws() {
        return getMap("claude-on-aws", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cloudflare}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> cloudflare() {
        return getMap("cloudflare", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cohere}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> cohere() {
        return getMap("cohere", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code confidential-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> confidentialAi() {
        return getMap("confidential-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code coreweave}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> coreweave() {
        return getMap("coreweave", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code cosine}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> cosine() {
        return getMap("cosine", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crofai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> crofai() {
        return getMap("crofai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crucible}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> crucible() {
        return getMap("crucible", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code crusoe}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> crusoe() {
        return getMap("crusoe", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code darkbloom}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> darkbloom() {
        return getMap("darkbloom", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code databricks}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> databricks() {
        return getMap("databricks", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code decart}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> decart() {
        return getMap("decart", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepgram}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> deepgram() {
        return getMap("deepgram", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepinfra}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> deepinfra() {
        return getMap("deepinfra", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code deepseek}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> deepseek() {
        return getMap("deepseek", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code dekallm}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> dekallm() {
        return getMap("dekallm", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code digitalocean}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> digitalocean() {
        return getMap("digitalocean", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code doubleword}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> doubleword() {
        return getMap("doubleword", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code elevenlabs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> elevenlabs() {
        return getMap("elevenlabs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code enfer}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> enfer() {
        return getMap("enfer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fake-provider}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> fakeProvider() {
        return getMap("fake-provider", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fal}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> fal() {
        return getMap("fal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code featherless}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> featherless() {
        return getMap("featherless", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fireworks}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> fireworks() {
        return getMap("fireworks", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code fish-audio}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> fishAudio() {
        return getMap("fish-audio", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code friendli}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> friendli() {
        return getMap("friendli", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code gmicloud}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> gmicloud() {
        return getMap("gmicloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code google-ai-studio}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> googleAiStudio() {
        return getMap("google-ai-studio", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code google-vertex}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> googleVertex() {
        return getMap("google-vertex", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code gopomelo}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> gopomelo() {
        return getMap("gopomelo", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code groq}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> groq() {
        return getMap("groq", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code heygen}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> heygen() {
        return getMap("heygen", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code huggingface}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> huggingface() {
        return getMap("huggingface", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code hyperbolic}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> hyperbolic() {
        return getMap("hyperbolic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code hyperbolic-quantized}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> hyperbolicQuantized() {
        return getMap("hyperbolic-quantized", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inception}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inception() {
        return getMap("inception", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inceptron}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inceptron() {
        return getMap("inceptron", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inferact-vllm}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inferactVllm() {
        return getMap("inferact-vllm", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inference-net}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inferenceNet() {
        return getMap("inference-net", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code infermatic}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> infermatic() {
        return getMap("infermatic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inflection}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inflection() {
        return getMap("inflection", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inocloud}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inocloud() {
        return getMap("inocloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code inworld}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inworld() {
        return getMap("inworld", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code io-net}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ioNet() {
        return getMap("io-net", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ionstream}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ionstream() {
        return getMap("ionstream", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code juice}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> juice() {
        return getMap("juice", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code klusterai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> klusterai() {
        return getMap("klusterai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code krea}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> krea() {
        return getMap("krea", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code kt}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> kt() {
        return getMap("kt", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lambda}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> lambda() {
        return getMap("lambda", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code langchain}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> langchain() {
        return getMap("langchain", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lepton}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> lepton() {
        return getMap("lepton", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code liquid}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> liquid() {
        return getMap("liquid", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lynn}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> lynn() {
        return getMap("lynn", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code lynn-private}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> lynnPrivate() {
        return getMap("lynn-private", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code makora}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> makora() {
        return getMap("makora", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mancer}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> mancer() {
        return getMap("mancer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mancer-old}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> mancerOld() {
        return getMap("mancer-old", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mara}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> mara() {
        return getMap("mara", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> meta() {
        return getMap("meta", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code minimax}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> minimax() {
        return getMap("minimax", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code mistral}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> mistral() {
        return getMap("mistral", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modal}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> modal() {
        return getMap("modal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modelrun}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> modelrun() {
        return getMap("modelrun", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code modular}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> modular() {
        return getMap("modular", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code moonshotai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> moonshotai() {
        return getMap("moonshotai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code morph}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> morph() {
        return getMap("morph", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ncompass}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ncompass() {
        return getMap("ncompass", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code near-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nearAi() {
        return getMap("near-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nebius}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nebius() {
        return getMap("nebius", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nex-agi}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nexAgi() {
        return getMap("nex-agi", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nextbit}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nextbit() {
        return getMap("nextbit", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nineteen}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nineteen() {
        return getMap("nineteen", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code novita}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> novita() {
        return getMap("novita", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nscale}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nscale() {
        return getMap("nscale", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code nvidia}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> nvidia() {
        return getMap("nvidia", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code octoai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> octoai() {
        return getMap("octoai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ollama}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ollama() {
        return getMap("ollama", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code open-inference}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> openInference() {
        return getMap("open-inference", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code openai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> openai() {
        return getMap("openai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ornn}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ornn() {
        return getMap("ornn", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code parallel}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parallel() {
        return getMap("parallel", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code parasail}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parasail() {
        return getMap("parasail", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pareto-alpha}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> paretoAlpha() {
        return getMap("pareto-alpha", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pareto-inference}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> paretoInference() {
        return getMap("pareto-inference", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code particle-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> particleAi() {
        return getMap("particle-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code pearl-research}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> pearlResearch() {
        return getMap("pearl-research", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code perceptron}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> perceptron() {
        return getMap("perceptron", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code perplexity}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> perplexity() {
        return getMap("perplexity", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code phala}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> phala() {
        return getMap("phala", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code poolside}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> poolside() {
        return getMap("poolside", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code primalabs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> primalabs() {
        return getMap("primalabs", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code primeintellect}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> primeintellect() {
        return getMap("primeintellect", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code quiver}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> quiver() {
        return getMap("quiver", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recraft}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> recraft() {
        return getMap("recraft", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recursal}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> recursal() {
        return getMap("recursal", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code recursive}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> recursive() {
        return getMap("recursive", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code reflection}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> reflection() {
        return getMap("reflection", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code reka}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> reka() {
        return getMap("reka", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code relace}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> relace() {
        return getMap("relace", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code replicate}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> replicate() {
        return getMap("replicate", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code respan}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> respan() {
        return getMap("respan", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code river}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> river() {
        return getMap("river", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code runway}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> runway() {
        return getMap("runway", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sail-research}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sailResearch() {
        return getMap("sail-research", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sakana}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sakana() {
        return getMap("sakana", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sakana-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sakanaAi() {
        return getMap("sakana-ai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sambanova}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sambanova() {
        return getMap("sambanova", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sambanova-cloaked}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sambanovaCloaked() {
        return getMap("sambanova-cloaked", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code scaledown}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> scaledown() {
        return getMap("scaledown", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code seed}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> seed() {
        return getMap("seed", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sf-compute}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sfCompute() {
        return getMap("sf-compute", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code siliconflow}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> siliconflow() {
        return getMap("siliconflow", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code sourceful}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> sourceful() {
        return getMap("sourceful", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code speechify}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> speechify() {
        return getMap("speechify", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code stealth}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> stealth() {
        return getMap("stealth", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code stepfun}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> stepfun() {
        return getMap("stepfun", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code streamlake}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> streamlake() {
        return getMap("streamlake", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code subquadratic}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> subquadratic() {
        return getMap("subquadratic", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code switchpoint}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> switchpoint() {
        return getMap("switchpoint", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code targon}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> targon() {
        return getMap("targon", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tencent}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> tencent() {
        return getMap("tencent", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tenstorrent}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> tenstorrent() {
        return getMap("tenstorrent", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code thinkingmachines}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> thinkingmachines() {
        return getMap("thinkingmachines", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code tinfoil}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> tinfoil() {
        return getMap("tinfoil", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code together}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> together() {
        return getMap("together", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code together-lite}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> togetherLite() {
        return getMap("together-lite", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code typesafe}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> typesafe() {
        return getMap("typesafe", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code ubicloud}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> ubicloud() {
        return getMap("ubicloud", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code unbiased}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> unbiased() {
        return getMap("unbiased", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code upstage}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> upstage() {
        return getMap("upstage", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code venice}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> venice() {
        return getMap("venice", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code voyageai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> voyageai() {
        return getMap("voyageai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wafer}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> wafer() {
        return getMap("wafer", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wandb}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> wandb() {
        return getMap("wandb", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code wandb-legacy}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> wandbLegacy() {
        return getMap("wandb-legacy", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code xai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> xai() {
        return getMap("xai", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code xiaomi}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> xiaomi() {
        return getMap("xiaomi", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code z-ai}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> zAi() {
        return getMap("z-ai", Json.map(Json::any));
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

        /** Adds one entry to {@code 01ai}.  */
        public Builder addN01ai(String key, Object value) {
            Json.entry(json, "01ai", key, value);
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

        /** Adds one entry to {@code ai21}.  */
        public Builder addAi21(String key, Object value) {
            Json.entry(json, "ai21", key, value);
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

        /** Adds one entry to {@code aion-labs}.  */
        public Builder addAionLab(String key, Object value) {
            Json.entry(json, "aion-labs", key, value);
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

        /** Adds one entry to {@code akashml}.  */
        public Builder addAkashml(String key, Object value) {
            Json.entry(json, "akashml", key, value);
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

        /** Adds one entry to {@code alchemy}.  */
        public Builder addAlchemy(String key, Object value) {
            Json.entry(json, "alchemy", key, value);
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

        /** Adds one entry to {@code alibaba}.  */
        public Builder addAlibaba(String key, Object value) {
            Json.entry(json, "alibaba", key, value);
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

        /** Adds one entry to {@code amazon-bedrock}.  */
        public Builder addAmazonBedrock(String key, Object value) {
            Json.entry(json, "amazon-bedrock", key, value);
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

        /** Adds one entry to {@code amazon-bedrock/claude-on-aws}.  */
        public Builder addAmazonBedrockClaudeOnAw(String key, Object value) {
            Json.entry(json, "amazon-bedrock/claude-on-aws", key, value);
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

        /** Adds one entry to {@code amazon-nova}.  */
        public Builder addAmazonNova(String key, Object value) {
            Json.entry(json, "amazon-nova", key, value);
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

        /** Adds one entry to {@code ambient}.  */
        public Builder addAmbient(String key, Object value) {
            Json.entry(json, "ambient", key, value);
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

        /** Adds one entry to {@code antdigital}.  */
        public Builder addAntdigital(String key, Object value) {
            Json.entry(json, "antdigital", key, value);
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

        /** Adds one entry to {@code anthropic}.  */
        public Builder addAnthropic(String key, Object value) {
            Json.entry(json, "anthropic", key, value);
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

        /** Adds one entry to {@code anthropic/2}.  */
        public Builder addAnthropic2(String key, Object value) {
            Json.entry(json, "anthropic/2", key, value);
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

        /** Adds one entry to {@code anyscale}.  */
        public Builder addAnyscale(String key, Object value) {
            Json.entry(json, "anyscale", key, value);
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

        /** Adds one entry to {@code arcee-ai}.  */
        public Builder addArceeAi(String key, Object value) {
            Json.entry(json, "arcee-ai", key, value);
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

        /** Adds one entry to {@code assemblyai}.  */
        public Builder addAssemblyai(String key, Object value) {
            Json.entry(json, "assemblyai", key, value);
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

        /** Adds one entry to {@code atlas-cloud}.  */
        public Builder addAtlasCloud(String key, Object value) {
            Json.entry(json, "atlas-cloud", key, value);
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

        /** Adds one entry to {@code atoma}.  */
        public Builder addAtoma(String key, Object value) {
            Json.entry(json, "atoma", key, value);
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

        /** Adds one entry to {@code avian}.  */
        public Builder addAvian(String key, Object value) {
            Json.entry(json, "avian", key, value);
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

        /** Adds one entry to {@code azure}.  */
        public Builder addAzure(String key, Object value) {
            Json.entry(json, "azure", key, value);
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

        /** Adds one entry to {@code baidu}.  */
        public Builder addBaidu(String key, Object value) {
            Json.entry(json, "baidu", key, value);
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

        /** Adds one entry to {@code baseten}.  */
        public Builder addBaseten(String key, Object value) {
            Json.entry(json, "baseten", key, value);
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

        /** Adds one entry to {@code black-forest-labs}.  */
        public Builder addBlackForestLab(String key, Object value) {
            Json.entry(json, "black-forest-labs", key, value);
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

        /** Adds one entry to {@code byteplus}.  */
        public Builder addByteplu(String key, Object value) {
            Json.entry(json, "byteplus", key, value);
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

        /** Adds one entry to {@code celeris}.  */
        public Builder addCeleri(String key, Object value) {
            Json.entry(json, "celeris", key, value);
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

        /** Adds one entry to {@code centml}.  */
        public Builder addCentml(String key, Object value) {
            Json.entry(json, "centml", key, value);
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

        /** Adds one entry to {@code cerebras}.  */
        public Builder addCerebra(String key, Object value) {
            Json.entry(json, "cerebras", key, value);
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

        /** Adds one entry to {@code chutes}.  */
        public Builder addChute(String key, Object value) {
            Json.entry(json, "chutes", key, value);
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

        /** Adds one entry to {@code cirrascale}.  */
        public Builder addCirrascale(String key, Object value) {
            Json.entry(json, "cirrascale", key, value);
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

        /** Adds one entry to {@code clarifai}.  */
        public Builder addClarifai(String key, Object value) {
            Json.entry(json, "clarifai", key, value);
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

        /** Adds one entry to {@code claude-on-aws}.  */
        public Builder addClaudeOnAw(String key, Object value) {
            Json.entry(json, "claude-on-aws", key, value);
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

        /** Adds one entry to {@code cloudflare}.  */
        public Builder addCloudflare(String key, Object value) {
            Json.entry(json, "cloudflare", key, value);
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

        /** Adds one entry to {@code cohere}.  */
        public Builder addCohere(String key, Object value) {
            Json.entry(json, "cohere", key, value);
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

        /** Adds one entry to {@code confidential-ai}.  */
        public Builder addConfidentialAi(String key, Object value) {
            Json.entry(json, "confidential-ai", key, value);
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

        /** Adds one entry to {@code coreweave}.  */
        public Builder addCoreweave(String key, Object value) {
            Json.entry(json, "coreweave", key, value);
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

        /** Adds one entry to {@code cosine}.  */
        public Builder addCosine(String key, Object value) {
            Json.entry(json, "cosine", key, value);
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

        /** Adds one entry to {@code crofai}.  */
        public Builder addCrofai(String key, Object value) {
            Json.entry(json, "crofai", key, value);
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

        /** Adds one entry to {@code crucible}.  */
        public Builder addCrucible(String key, Object value) {
            Json.entry(json, "crucible", key, value);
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

        /** Adds one entry to {@code crusoe}.  */
        public Builder addCrusoe(String key, Object value) {
            Json.entry(json, "crusoe", key, value);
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

        /** Adds one entry to {@code darkbloom}.  */
        public Builder addDarkbloom(String key, Object value) {
            Json.entry(json, "darkbloom", key, value);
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

        /** Adds one entry to {@code databricks}.  */
        public Builder addDatabrick(String key, Object value) {
            Json.entry(json, "databricks", key, value);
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

        /** Adds one entry to {@code decart}.  */
        public Builder addDecart(String key, Object value) {
            Json.entry(json, "decart", key, value);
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

        /** Adds one entry to {@code deepgram}.  */
        public Builder addDeepgram(String key, Object value) {
            Json.entry(json, "deepgram", key, value);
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

        /** Adds one entry to {@code deepinfra}.  */
        public Builder addDeepinfra(String key, Object value) {
            Json.entry(json, "deepinfra", key, value);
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

        /** Adds one entry to {@code deepseek}.  */
        public Builder addDeepseek(String key, Object value) {
            Json.entry(json, "deepseek", key, value);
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

        /** Adds one entry to {@code dekallm}.  */
        public Builder addDekallm(String key, Object value) {
            Json.entry(json, "dekallm", key, value);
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

        /** Adds one entry to {@code digitalocean}.  */
        public Builder addDigitalocean(String key, Object value) {
            Json.entry(json, "digitalocean", key, value);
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

        /** Adds one entry to {@code doubleword}.  */
        public Builder addDoubleword(String key, Object value) {
            Json.entry(json, "doubleword", key, value);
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

        /** Adds one entry to {@code elevenlabs}.  */
        public Builder addElevenlab(String key, Object value) {
            Json.entry(json, "elevenlabs", key, value);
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

        /** Adds one entry to {@code enfer}.  */
        public Builder addEnfer(String key, Object value) {
            Json.entry(json, "enfer", key, value);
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

        /** Adds one entry to {@code fake-provider}.  */
        public Builder addFakeProvider(String key, Object value) {
            Json.entry(json, "fake-provider", key, value);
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

        /** Adds one entry to {@code fal}.  */
        public Builder addFal(String key, Object value) {
            Json.entry(json, "fal", key, value);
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

        /** Adds one entry to {@code featherless}.  */
        public Builder addFeatherless(String key, Object value) {
            Json.entry(json, "featherless", key, value);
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

        /** Adds one entry to {@code fireworks}.  */
        public Builder addFirework(String key, Object value) {
            Json.entry(json, "fireworks", key, value);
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

        /** Adds one entry to {@code fish-audio}.  */
        public Builder addFishAudio(String key, Object value) {
            Json.entry(json, "fish-audio", key, value);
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

        /** Adds one entry to {@code friendli}.  */
        public Builder addFriendli(String key, Object value) {
            Json.entry(json, "friendli", key, value);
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

        /** Adds one entry to {@code gmicloud}.  */
        public Builder addGmicloud(String key, Object value) {
            Json.entry(json, "gmicloud", key, value);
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

        /** Adds one entry to {@code google-ai-studio}.  */
        public Builder addGoogleAiStudio(String key, Object value) {
            Json.entry(json, "google-ai-studio", key, value);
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

        /** Adds one entry to {@code google-vertex}.  */
        public Builder addGoogleVertex(String key, Object value) {
            Json.entry(json, "google-vertex", key, value);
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

        /** Adds one entry to {@code gopomelo}.  */
        public Builder addGopomelo(String key, Object value) {
            Json.entry(json, "gopomelo", key, value);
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

        /** Adds one entry to {@code groq}.  */
        public Builder addGroq(String key, Object value) {
            Json.entry(json, "groq", key, value);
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

        /** Adds one entry to {@code heygen}.  */
        public Builder addHeygen(String key, Object value) {
            Json.entry(json, "heygen", key, value);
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

        /** Adds one entry to {@code huggingface}.  */
        public Builder addHuggingface(String key, Object value) {
            Json.entry(json, "huggingface", key, value);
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

        /** Adds one entry to {@code hyperbolic}.  */
        public Builder addHyperbolic(String key, Object value) {
            Json.entry(json, "hyperbolic", key, value);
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

        /** Adds one entry to {@code hyperbolic-quantized}.  */
        public Builder addHyperbolicQuantized(String key, Object value) {
            Json.entry(json, "hyperbolic-quantized", key, value);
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

        /** Adds one entry to {@code inception}.  */
        public Builder addInception(String key, Object value) {
            Json.entry(json, "inception", key, value);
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

        /** Adds one entry to {@code inceptron}.  */
        public Builder addInceptron(String key, Object value) {
            Json.entry(json, "inceptron", key, value);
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

        /** Adds one entry to {@code inferact-vllm}.  */
        public Builder addInferactVllm(String key, Object value) {
            Json.entry(json, "inferact-vllm", key, value);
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

        /** Adds one entry to {@code inference-net}.  */
        public Builder addInferenceNet(String key, Object value) {
            Json.entry(json, "inference-net", key, value);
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

        /** Adds one entry to {@code infermatic}.  */
        public Builder addInfermatic(String key, Object value) {
            Json.entry(json, "infermatic", key, value);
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

        /** Adds one entry to {@code inflection}.  */
        public Builder addInflection(String key, Object value) {
            Json.entry(json, "inflection", key, value);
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

        /** Adds one entry to {@code inocloud}.  */
        public Builder addInocloud(String key, Object value) {
            Json.entry(json, "inocloud", key, value);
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

        /** Adds one entry to {@code inworld}.  */
        public Builder addInworld(String key, Object value) {
            Json.entry(json, "inworld", key, value);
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

        /** Adds one entry to {@code io-net}.  */
        public Builder addIoNet(String key, Object value) {
            Json.entry(json, "io-net", key, value);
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

        /** Adds one entry to {@code ionstream}.  */
        public Builder addIonstream(String key, Object value) {
            Json.entry(json, "ionstream", key, value);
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

        /** Adds one entry to {@code juice}.  */
        public Builder addJuice(String key, Object value) {
            Json.entry(json, "juice", key, value);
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

        /** Adds one entry to {@code klusterai}.  */
        public Builder addKlusterai(String key, Object value) {
            Json.entry(json, "klusterai", key, value);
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

        /** Adds one entry to {@code krea}.  */
        public Builder addKrea(String key, Object value) {
            Json.entry(json, "krea", key, value);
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

        /** Adds one entry to {@code kt}.  */
        public Builder addKt(String key, Object value) {
            Json.entry(json, "kt", key, value);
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

        /** Adds one entry to {@code lambda}.  */
        public Builder addLambda(String key, Object value) {
            Json.entry(json, "lambda", key, value);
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

        /** Adds one entry to {@code langchain}.  */
        public Builder addLangchain(String key, Object value) {
            Json.entry(json, "langchain", key, value);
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

        /** Adds one entry to {@code lepton}.  */
        public Builder addLepton(String key, Object value) {
            Json.entry(json, "lepton", key, value);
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

        /** Adds one entry to {@code liquid}.  */
        public Builder addLiquid(String key, Object value) {
            Json.entry(json, "liquid", key, value);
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

        /** Adds one entry to {@code lynn}.  */
        public Builder addLynn(String key, Object value) {
            Json.entry(json, "lynn", key, value);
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

        /** Adds one entry to {@code lynn-private}.  */
        public Builder addLynnPrivate(String key, Object value) {
            Json.entry(json, "lynn-private", key, value);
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

        /** Adds one entry to {@code makora}.  */
        public Builder addMakora(String key, Object value) {
            Json.entry(json, "makora", key, value);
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

        /** Adds one entry to {@code mancer}.  */
        public Builder addMancer(String key, Object value) {
            Json.entry(json, "mancer", key, value);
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

        /** Adds one entry to {@code mancer-old}.  */
        public Builder addMancerOld(String key, Object value) {
            Json.entry(json, "mancer-old", key, value);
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

        /** Adds one entry to {@code mara}.  */
        public Builder addMara(String key, Object value) {
            Json.entry(json, "mara", key, value);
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

        /** Adds one entry to {@code meta}.  */
        public Builder addMeta(String key, Object value) {
            Json.entry(json, "meta", key, value);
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

        /** Adds one entry to {@code minimax}.  */
        public Builder addMinimax(String key, Object value) {
            Json.entry(json, "minimax", key, value);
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

        /** Adds one entry to {@code mistral}.  */
        public Builder addMistral(String key, Object value) {
            Json.entry(json, "mistral", key, value);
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

        /** Adds one entry to {@code modal}.  */
        public Builder addModal(String key, Object value) {
            Json.entry(json, "modal", key, value);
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

        /** Adds one entry to {@code modelrun}.  */
        public Builder addModelrun(String key, Object value) {
            Json.entry(json, "modelrun", key, value);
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

        /** Adds one entry to {@code modular}.  */
        public Builder addModular(String key, Object value) {
            Json.entry(json, "modular", key, value);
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

        /** Adds one entry to {@code moonshotai}.  */
        public Builder addMoonshotai(String key, Object value) {
            Json.entry(json, "moonshotai", key, value);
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

        /** Adds one entry to {@code morph}.  */
        public Builder addMorph(String key, Object value) {
            Json.entry(json, "morph", key, value);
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

        /** Adds one entry to {@code ncompass}.  */
        public Builder addNcompass(String key, Object value) {
            Json.entry(json, "ncompass", key, value);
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

        /** Adds one entry to {@code near-ai}.  */
        public Builder addNearAi(String key, Object value) {
            Json.entry(json, "near-ai", key, value);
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

        /** Adds one entry to {@code nebius}.  */
        public Builder addNebiu(String key, Object value) {
            Json.entry(json, "nebius", key, value);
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

        /** Adds one entry to {@code nex-agi}.  */
        public Builder addNexAgi(String key, Object value) {
            Json.entry(json, "nex-agi", key, value);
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

        /** Adds one entry to {@code nextbit}.  */
        public Builder addNextbit(String key, Object value) {
            Json.entry(json, "nextbit", key, value);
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

        /** Adds one entry to {@code nineteen}.  */
        public Builder addNineteen(String key, Object value) {
            Json.entry(json, "nineteen", key, value);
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

        /** Adds one entry to {@code novita}.  */
        public Builder addNovita(String key, Object value) {
            Json.entry(json, "novita", key, value);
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

        /** Adds one entry to {@code nscale}.  */
        public Builder addNscale(String key, Object value) {
            Json.entry(json, "nscale", key, value);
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

        /** Adds one entry to {@code nvidia}.  */
        public Builder addNvidia(String key, Object value) {
            Json.entry(json, "nvidia", key, value);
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

        /** Adds one entry to {@code octoai}.  */
        public Builder addOctoai(String key, Object value) {
            Json.entry(json, "octoai", key, value);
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

        /** Adds one entry to {@code ollama}.  */
        public Builder addOllama(String key, Object value) {
            Json.entry(json, "ollama", key, value);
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

        /** Adds one entry to {@code open-inference}.  */
        public Builder addOpenInference(String key, Object value) {
            Json.entry(json, "open-inference", key, value);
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

        /** Adds one entry to {@code openai}.  */
        public Builder addOpenai(String key, Object value) {
            Json.entry(json, "openai", key, value);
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

        /** Adds one entry to {@code ornn}.  */
        public Builder addOrnn(String key, Object value) {
            Json.entry(json, "ornn", key, value);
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

        /** Adds one entry to {@code parallel}.  */
        public Builder addParallel(String key, Object value) {
            Json.entry(json, "parallel", key, value);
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

        /** Adds one entry to {@code parasail}.  */
        public Builder addParasail(String key, Object value) {
            Json.entry(json, "parasail", key, value);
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

        /** Adds one entry to {@code pareto-alpha}.  */
        public Builder addParetoAlpha(String key, Object value) {
            Json.entry(json, "pareto-alpha", key, value);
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

        /** Adds one entry to {@code pareto-inference}.  */
        public Builder addParetoInference(String key, Object value) {
            Json.entry(json, "pareto-inference", key, value);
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

        /** Adds one entry to {@code particle-ai}.  */
        public Builder addParticleAi(String key, Object value) {
            Json.entry(json, "particle-ai", key, value);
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

        /** Adds one entry to {@code pearl-research}.  */
        public Builder addPearlResearch(String key, Object value) {
            Json.entry(json, "pearl-research", key, value);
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

        /** Adds one entry to {@code perceptron}.  */
        public Builder addPerceptron(String key, Object value) {
            Json.entry(json, "perceptron", key, value);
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

        /** Adds one entry to {@code perplexity}.  */
        public Builder addPerplexity(String key, Object value) {
            Json.entry(json, "perplexity", key, value);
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

        /** Adds one entry to {@code phala}.  */
        public Builder addPhala(String key, Object value) {
            Json.entry(json, "phala", key, value);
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

        /** Adds one entry to {@code poolside}.  */
        public Builder addPoolside(String key, Object value) {
            Json.entry(json, "poolside", key, value);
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

        /** Adds one entry to {@code primalabs}.  */
        public Builder addPrimalab(String key, Object value) {
            Json.entry(json, "primalabs", key, value);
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

        /** Adds one entry to {@code primeintellect}.  */
        public Builder addPrimeintellect(String key, Object value) {
            Json.entry(json, "primeintellect", key, value);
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

        /** Adds one entry to {@code quiver}.  */
        public Builder addQuiver(String key, Object value) {
            Json.entry(json, "quiver", key, value);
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

        /** Adds one entry to {@code recraft}.  */
        public Builder addRecraft(String key, Object value) {
            Json.entry(json, "recraft", key, value);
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

        /** Adds one entry to {@code recursal}.  */
        public Builder addRecursal(String key, Object value) {
            Json.entry(json, "recursal", key, value);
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

        /** Adds one entry to {@code recursive}.  */
        public Builder addRecursive(String key, Object value) {
            Json.entry(json, "recursive", key, value);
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

        /** Adds one entry to {@code reflection}.  */
        public Builder addReflection(String key, Object value) {
            Json.entry(json, "reflection", key, value);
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

        /** Adds one entry to {@code reka}.  */
        public Builder addReka(String key, Object value) {
            Json.entry(json, "reka", key, value);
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

        /** Adds one entry to {@code relace}.  */
        public Builder addRelace(String key, Object value) {
            Json.entry(json, "relace", key, value);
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

        /** Adds one entry to {@code replicate}.  */
        public Builder addReplicate(String key, Object value) {
            Json.entry(json, "replicate", key, value);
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

        /** Adds one entry to {@code respan}.  */
        public Builder addRespan(String key, Object value) {
            Json.entry(json, "respan", key, value);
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

        /** Adds one entry to {@code river}.  */
        public Builder addRiver(String key, Object value) {
            Json.entry(json, "river", key, value);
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

        /** Adds one entry to {@code runway}.  */
        public Builder addRunway(String key, Object value) {
            Json.entry(json, "runway", key, value);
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

        /** Adds one entry to {@code sail-research}.  */
        public Builder addSailResearch(String key, Object value) {
            Json.entry(json, "sail-research", key, value);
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

        /** Adds one entry to {@code sakana}.  */
        public Builder addSakana(String key, Object value) {
            Json.entry(json, "sakana", key, value);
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

        /** Adds one entry to {@code sakana-ai}.  */
        public Builder addSakanaAi(String key, Object value) {
            Json.entry(json, "sakana-ai", key, value);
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

        /** Adds one entry to {@code sambanova}.  */
        public Builder addSambanova(String key, Object value) {
            Json.entry(json, "sambanova", key, value);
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

        /** Adds one entry to {@code sambanova-cloaked}.  */
        public Builder addSambanovaCloaked(String key, Object value) {
            Json.entry(json, "sambanova-cloaked", key, value);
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

        /** Adds one entry to {@code scaledown}.  */
        public Builder addScaledown(String key, Object value) {
            Json.entry(json, "scaledown", key, value);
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

        /** Adds one entry to {@code seed}.  */
        public Builder addSeed(String key, Object value) {
            Json.entry(json, "seed", key, value);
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

        /** Adds one entry to {@code sf-compute}.  */
        public Builder addSfCompute(String key, Object value) {
            Json.entry(json, "sf-compute", key, value);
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

        /** Adds one entry to {@code siliconflow}.  */
        public Builder addSiliconflow(String key, Object value) {
            Json.entry(json, "siliconflow", key, value);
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

        /** Adds one entry to {@code sourceful}.  */
        public Builder addSourceful(String key, Object value) {
            Json.entry(json, "sourceful", key, value);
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

        /** Adds one entry to {@code speechify}.  */
        public Builder addSpeechify(String key, Object value) {
            Json.entry(json, "speechify", key, value);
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

        /** Adds one entry to {@code stealth}.  */
        public Builder addStealth(String key, Object value) {
            Json.entry(json, "stealth", key, value);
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

        /** Adds one entry to {@code stepfun}.  */
        public Builder addStepfun(String key, Object value) {
            Json.entry(json, "stepfun", key, value);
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

        /** Adds one entry to {@code streamlake}.  */
        public Builder addStreamlake(String key, Object value) {
            Json.entry(json, "streamlake", key, value);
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

        /** Adds one entry to {@code subquadratic}.  */
        public Builder addSubquadratic(String key, Object value) {
            Json.entry(json, "subquadratic", key, value);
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

        /** Adds one entry to {@code switchpoint}.  */
        public Builder addSwitchpoint(String key, Object value) {
            Json.entry(json, "switchpoint", key, value);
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

        /** Adds one entry to {@code targon}.  */
        public Builder addTargon(String key, Object value) {
            Json.entry(json, "targon", key, value);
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

        /** Adds one entry to {@code tencent}.  */
        public Builder addTencent(String key, Object value) {
            Json.entry(json, "tencent", key, value);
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

        /** Adds one entry to {@code tenstorrent}.  */
        public Builder addTenstorrent(String key, Object value) {
            Json.entry(json, "tenstorrent", key, value);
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

        /** Adds one entry to {@code thinkingmachines}.  */
        public Builder addThinkingmachine(String key, Object value) {
            Json.entry(json, "thinkingmachines", key, value);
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

        /** Adds one entry to {@code tinfoil}.  */
        public Builder addTinfoil(String key, Object value) {
            Json.entry(json, "tinfoil", key, value);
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

        /** Adds one entry to {@code together}.  */
        public Builder addTogether(String key, Object value) {
            Json.entry(json, "together", key, value);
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

        /** Adds one entry to {@code together-lite}.  */
        public Builder addTogetherLite(String key, Object value) {
            Json.entry(json, "together-lite", key, value);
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

        /** Adds one entry to {@code typesafe}.  */
        public Builder addTypesafe(String key, Object value) {
            Json.entry(json, "typesafe", key, value);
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

        /** Adds one entry to {@code ubicloud}.  */
        public Builder addUbicloud(String key, Object value) {
            Json.entry(json, "ubicloud", key, value);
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

        /** Adds one entry to {@code unbiased}.  */
        public Builder addUnbiased(String key, Object value) {
            Json.entry(json, "unbiased", key, value);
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

        /** Adds one entry to {@code upstage}.  */
        public Builder addUpstage(String key, Object value) {
            Json.entry(json, "upstage", key, value);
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

        /** Adds one entry to {@code venice}.  */
        public Builder addVenice(String key, Object value) {
            Json.entry(json, "venice", key, value);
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

        /** Adds one entry to {@code voyageai}.  */
        public Builder addVoyageai(String key, Object value) {
            Json.entry(json, "voyageai", key, value);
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

        /** Adds one entry to {@code wafer}.  */
        public Builder addWafer(String key, Object value) {
            Json.entry(json, "wafer", key, value);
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

        /** Adds one entry to {@code wandb}.  */
        public Builder addWandb(String key, Object value) {
            Json.entry(json, "wandb", key, value);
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

        /** Adds one entry to {@code wandb-legacy}.  */
        public Builder addWandbLegacy(String key, Object value) {
            Json.entry(json, "wandb-legacy", key, value);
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

        /** Adds one entry to {@code xai}.  */
        public Builder addXai(String key, Object value) {
            Json.entry(json, "xai", key, value);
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

        /** Adds one entry to {@code xiaomi}.  */
        public Builder addXiaomi(String key, Object value) {
            Json.entry(json, "xiaomi", key, value);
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

        /** Adds one entry to {@code z-ai}.  */
        public Builder addZAi(String key, Object value) {
            Json.entry(json, "z-ai", key, value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderOptions build() {

            return of(Json.copy(json));
        }
    }
}
