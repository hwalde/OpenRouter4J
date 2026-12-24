package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The upstream provider this credential authenticates against, as a lowercase slug (e.g. `openai`, `anthropic`, `amazon-bedrock`).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BYOKProviderSlug extends JsonValue {
    public static final BYOKProviderSlug AI21 = of("ai21");
    public static final BYOKProviderSlug AION_LABS = of("aion-labs");
    public static final BYOKProviderSlug AKASHML = of("akashml");
    public static final BYOKProviderSlug ALCHEMY = of("alchemy");
    public static final BYOKProviderSlug ALIBABA = of("alibaba");
    public static final BYOKProviderSlug AMAZON_BEDROCK = of("amazon-bedrock");
    public static final BYOKProviderSlug AMAZON_BEDROCK_CLAUDE_ON_AWS = of("amazon-bedrock/claude-on-aws");
    public static final BYOKProviderSlug AMAZON_NOVA = of("amazon-nova");
    public static final BYOKProviderSlug AMBIENT = of("ambient");
    public static final BYOKProviderSlug ANTDIGITAL = of("antdigital");
    public static final BYOKProviderSlug ANTHROPIC = of("anthropic");
    public static final BYOKProviderSlug ANTHROPIC_2 = of("anthropic/2");
    public static final BYOKProviderSlug ANYSCALE = of("anyscale");
    public static final BYOKProviderSlug ARCEE_AI = of("arcee-ai");
    public static final BYOKProviderSlug ASSEMBLYAI = of("assemblyai");
    public static final BYOKProviderSlug ATLAS_CLOUD = of("atlas-cloud");
    public static final BYOKProviderSlug AVIAN = of("avian");
    public static final BYOKProviderSlug AZURE = of("azure");
    public static final BYOKProviderSlug BAIDU = of("baidu");
    public static final BYOKProviderSlug BASETEN = of("baseten");
    public static final BYOKProviderSlug BLACK_FOREST_LABS = of("black-forest-labs");
    public static final BYOKProviderSlug BYTEPLUS = of("byteplus");
    public static final BYOKProviderSlug CELERIS = of("celeris");
    public static final BYOKProviderSlug CEREBRAS = of("cerebras");
    public static final BYOKProviderSlug CHUTES = of("chutes");
    public static final BYOKProviderSlug CIRRASCALE = of("cirrascale");
    public static final BYOKProviderSlug CLARIFAI = of("clarifai");
    public static final BYOKProviderSlug CLAUDE_ON_AWS = of("claude-on-aws");
    public static final BYOKProviderSlug CLOUDFLARE = of("cloudflare");
    public static final BYOKProviderSlug COHERE = of("cohere");
    public static final BYOKProviderSlug CONFIDENTIAL_AI = of("confidential-ai");
    public static final BYOKProviderSlug COREWEAVE = of("coreweave");
    public static final BYOKProviderSlug COSINE = of("cosine");
    public static final BYOKProviderSlug CRUSOE = of("crusoe");
    public static final BYOKProviderSlug DARKBLOOM = of("darkbloom");
    public static final BYOKProviderSlug DATABRICKS = of("databricks");
    public static final BYOKProviderSlug DECART = of("decart");
    public static final BYOKProviderSlug DEEPGRAM = of("deepgram");
    public static final BYOKProviderSlug DEEPINFRA = of("deepinfra");
    public static final BYOKProviderSlug DEEPSEEK = of("deepseek");
    public static final BYOKProviderSlug DEKALLM = of("dekallm");
    public static final BYOKProviderSlug DIGITALOCEAN = of("digitalocean");
    public static final BYOKProviderSlug DOUBLEWORD = of("doubleword");
    public static final BYOKProviderSlug ELEVENLABS = of("elevenlabs");
    public static final BYOKProviderSlug FAL = of("fal");
    public static final BYOKProviderSlug FEATHERLESS = of("featherless");
    public static final BYOKProviderSlug FIREWORKS = of("fireworks");
    public static final BYOKProviderSlug FISH_AUDIO = of("fish-audio");
    public static final BYOKProviderSlug FRIENDLI = of("friendli");
    public static final BYOKProviderSlug GMICLOUD = of("gmicloud");
    public static final BYOKProviderSlug GOOGLE_AI_STUDIO = of("google-ai-studio");
    public static final BYOKProviderSlug GOOGLE_VERTEX = of("google-vertex");
    public static final BYOKProviderSlug GROQ = of("groq");
    public static final BYOKProviderSlug HEYGEN = of("heygen");
    public static final BYOKProviderSlug HYPERBOLIC = of("hyperbolic");
    public static final BYOKProviderSlug INCEPTION = of("inception");
    public static final BYOKProviderSlug INCEPTRON = of("inceptron");
    public static final BYOKProviderSlug INFERACT_VLLM = of("inferact-vllm");
    public static final BYOKProviderSlug INFERENCE_NET = of("inference-net");
    public static final BYOKProviderSlug INFERMATIC = of("infermatic");
    public static final BYOKProviderSlug INFLECTION = of("inflection");
    public static final BYOKProviderSlug INWORLD = of("inworld");
    public static final BYOKProviderSlug IO_NET = of("io-net");
    public static final BYOKProviderSlug IONSTREAM = of("ionstream");
    public static final BYOKProviderSlug JUICE = of("juice");
    public static final BYOKProviderSlug KREA = of("krea");
    public static final BYOKProviderSlug KT = of("kt");
    public static final BYOKProviderSlug LANGCHAIN = of("langchain");
    public static final BYOKProviderSlug LIQUID = of("liquid");
    public static final BYOKProviderSlug MAKORA = of("makora");
    public static final BYOKProviderSlug MANCER = of("mancer");
    public static final BYOKProviderSlug MARA = of("mara");
    public static final BYOKProviderSlug META = of("meta");
    public static final BYOKProviderSlug MINIMAX = of("minimax");
    public static final BYOKProviderSlug MISTRAL = of("mistral");
    public static final BYOKProviderSlug MODAL = of("modal");
    public static final BYOKProviderSlug MODELRUN = of("modelrun");
    public static final BYOKProviderSlug MODULAR = of("modular");
    public static final BYOKProviderSlug MOONSHOTAI = of("moonshotai");
    public static final BYOKProviderSlug MORPH = of("morph");
    public static final BYOKProviderSlug NEAR_AI = of("near-ai");
    public static final BYOKProviderSlug NEBIUS = of("nebius");
    public static final BYOKProviderSlug NEX_AGI = of("nex-agi");
    public static final BYOKProviderSlug NEXTBIT = of("nextbit");
    public static final BYOKProviderSlug NOVITA = of("novita");
    public static final BYOKProviderSlug NSCALE = of("nscale");
    public static final BYOKProviderSlug NVIDIA = of("nvidia");
    public static final BYOKProviderSlug OLLAMA = of("ollama");
    public static final BYOKProviderSlug OPEN_INFERENCE = of("open-inference");
    public static final BYOKProviderSlug OPENAI = of("openai");
    public static final BYOKProviderSlug ORNN = of("ornn");
    public static final BYOKProviderSlug PARALLEL = of("parallel");
    public static final BYOKProviderSlug PARASAIL = of("parasail");
    public static final BYOKProviderSlug PARETO_ALPHA = of("pareto-alpha");
    public static final BYOKProviderSlug PARETO_INFERENCE = of("pareto-inference");
    public static final BYOKProviderSlug PARTICLE_AI = of("particle-ai");
    public static final BYOKProviderSlug PEARL_RESEARCH = of("pearl-research");
    public static final BYOKProviderSlug PERCEPTRON = of("perceptron");
    public static final BYOKProviderSlug PERPLEXITY = of("perplexity");
    public static final BYOKProviderSlug PHALA = of("phala");
    public static final BYOKProviderSlug POOLSIDE = of("poolside");
    public static final BYOKProviderSlug PRIMALABS = of("primalabs");
    public static final BYOKProviderSlug PRIMEINTELLECT = of("primeintellect");
    public static final BYOKProviderSlug QUIVER = of("quiver");
    public static final BYOKProviderSlug RECRAFT = of("recraft");
    public static final BYOKProviderSlug RECURSIVE = of("recursive");
    public static final BYOKProviderSlug REFLECTION = of("reflection");
    public static final BYOKProviderSlug REKA = of("reka");
    public static final BYOKProviderSlug RELACE = of("relace");
    public static final BYOKProviderSlug RESPAN = of("respan");
    public static final BYOKProviderSlug RIVER = of("river");
    public static final BYOKProviderSlug RUNWAY = of("runway");
    public static final BYOKProviderSlug SAIL_RESEARCH = of("sail-research");
    public static final BYOKProviderSlug SAKANA = of("sakana");
    public static final BYOKProviderSlug SAKANA_AI = of("sakana-ai");
    public static final BYOKProviderSlug SAMBANOVA = of("sambanova");
    public static final BYOKProviderSlug SCALEDOWN = of("scaledown");
    public static final BYOKProviderSlug SEED = of("seed");
    public static final BYOKProviderSlug SILICONFLOW = of("siliconflow");
    public static final BYOKProviderSlug SOURCEFUL = of("sourceful");
    public static final BYOKProviderSlug SPEECHIFY = of("speechify");
    public static final BYOKProviderSlug STEPFUN = of("stepfun");
    public static final BYOKProviderSlug STREAMLAKE = of("streamlake");
    public static final BYOKProviderSlug SUBQUADRATIC = of("subquadratic");
    public static final BYOKProviderSlug SWITCHPOINT = of("switchpoint");
    public static final BYOKProviderSlug TENCENT = of("tencent");
    public static final BYOKProviderSlug TENSTORRENT = of("tenstorrent");
    public static final BYOKProviderSlug THINKINGMACHINES = of("thinkingmachines");
    public static final BYOKProviderSlug TINFOIL = of("tinfoil");
    public static final BYOKProviderSlug TOGETHER = of("together");
    public static final BYOKProviderSlug TYPESAFE = of("typesafe");
    public static final BYOKProviderSlug UNBIASED = of("unbiased");
    public static final BYOKProviderSlug UPSTAGE = of("upstage");
    public static final BYOKProviderSlug VENICE = of("venice");
    public static final BYOKProviderSlug VOYAGEAI = of("voyageai");
    public static final BYOKProviderSlug WAFER = of("wafer");
    public static final BYOKProviderSlug WANDB = of("wandb");
    public static final BYOKProviderSlug WANDB_LEGACY = of("wandb-legacy");
    public static final BYOKProviderSlug XAI = of("xai");
    public static final BYOKProviderSlug XIAOMI = of("xiaomi");
    public static final BYOKProviderSlug Z_AI = of("z-ai");

    private BYOKProviderSlug(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BYOKProviderSlug of(Object raw) {
        return raw == null ? null : new BYOKProviderSlug(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
