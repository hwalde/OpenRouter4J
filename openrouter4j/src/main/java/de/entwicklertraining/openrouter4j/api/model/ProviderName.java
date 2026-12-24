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
public final class ProviderName extends JsonValue {
    public static final ProviderName HYPERBOLIC = of("Hyperbolic");
    public static final ProviderName MODAL = of("Modal");
    public static final ProviderName AKASHML = of("AkashML");
    public static final ProviderName AI21 = of("AI21");
    public static final ProviderName AIONLABS = of("AionLabs");
    public static final ProviderName ALCHEMY = of("Alchemy");
    public static final ProviderName ALIBABA = of("Alibaba");
    public static final ProviderName AMBIENT = of("Ambient");
    public static final ProviderName ANT_DIGITAL = of("Ant Digital");
    public static final ProviderName BAIDU = of("Baidu");
    public static final ProviderName AMAZON_BEDROCK = of("Amazon Bedrock");
    public static final ProviderName AMAZON_NOVA = of("Amazon Nova");
    public static final ProviderName ANTHROPIC = of("Anthropic");
    public static final ProviderName ANYSCALE = of("Anyscale");
    public static final ProviderName ARCEE_AI = of("Arcee AI");
    public static final ProviderName ASSEMBLYAI = of("AssemblyAI");
    public static final ProviderName ATLASCLOUD = of("AtlasCloud");
    public static final ProviderName AVIAN = of("Avian");
    public static final ProviderName AZURE = of("Azure");
    public static final ProviderName BASETEN = of("BaseTen");
    public static final ProviderName BYTEPLUS = of("BytePlus");
    public static final ProviderName BLACK_FOREST_LABS = of("Black Forest Labs");
    public static final ProviderName CELERIS = of("Celeris");
    public static final ProviderName CEREBRAS = of("Cerebras");
    public static final ProviderName CHUTES = of("Chutes");
    public static final ProviderName CIRRASCALE = of("Cirrascale");
    public static final ProviderName CLAUDE_PLATFORM_ON_AWS = of("Claude Platform on AWS");
    public static final ProviderName CLARIFAI = of("Clarifai");
    public static final ProviderName CLOUDFLARE = of("Cloudflare");
    public static final ProviderName COHERE = of("Cohere");
    public static final ProviderName CONFIDENTIAL_AI = of("Confidential AI");
    public static final ProviderName COREWEAVE = of("CoreWeave");
    public static final ProviderName COSINE = of("Cosine");
    public static final ProviderName CRUCIBLE = of("Crucible");
    public static final ProviderName CRUSOE = of("Crusoe");
    public static final ProviderName DARKBLOOM = of("Darkbloom");
    public static final ProviderName DATABRICKS = of("Databricks");
    public static final ProviderName DECART = of("Decart");
    public static final ProviderName DEEPGRAM = of("Deepgram");
    public static final ProviderName DEEPINFRA = of("DeepInfra");
    public static final ProviderName DEEPSEEK = of("DeepSeek");
    public static final ProviderName DEKALLM = of("DekaLLM");
    public static final ProviderName DIGITALOCEAN = of("DigitalOcean");
    public static final ProviderName DOUBLEWORD = of("Doubleword");
    public static final ProviderName ELEVENLABS = of("ElevenLabs");
    public static final ProviderName FAL = of("Fal");
    public static final ProviderName FEATHERLESS = of("Featherless");
    public static final ProviderName FIREWORKS = of("Fireworks");
    public static final ProviderName FISH_AUDIO = of("Fish Audio");
    public static final ProviderName FRIENDLI = of("Friendli");
    public static final ProviderName GMICLOUD = of("GMICloud");
    public static final ProviderName GOOGLE = of("Google");
    public static final ProviderName GOOGLE_AI_STUDIO = of("Google AI Studio");
    public static final ProviderName GROQ = of("Groq");
    public static final ProviderName HEYGEN = of("HeyGen");
    public static final ProviderName INCEPTION = of("Inception");
    public static final ProviderName INCEPTRON = of("Inceptron");
    public static final ProviderName INFERENCENET = of("InferenceNet");
    public static final ProviderName IONSTREAM = of("Ionstream");
    public static final ProviderName INFERMATIC = of("Infermatic");
    public static final ProviderName IO_NET = of("Io Net");
    public static final ProviderName INFERACT_VLLM = of("Inferact vLLM");
    public static final ProviderName INFLECTION = of("Inflection");
    public static final ProviderName INWORLD = of("Inworld");
    public static final ProviderName JUICE = of("Juice");
    public static final ProviderName KT = of("KT");
    public static final ProviderName LANGCHAIN = of("LangChain");
    public static final ProviderName LIQUID = of("Liquid");
    public static final ProviderName MAKORA = of("Makora");
    public static final ProviderName MARA = of("Mara");
    public static final ProviderName MANCER_2 = of("Mancer 2");
    public static final ProviderName META = of("Meta");
    public static final ProviderName MINIMAX = of("Minimax");
    public static final ProviderName MODELRUN = of("ModelRun");
    public static final ProviderName MISTRAL = of("Mistral");
    public static final ProviderName MODULAR = of("Modular");
    public static final ProviderName MOONSHOT_AI = of("Moonshot AI");
    public static final ProviderName MORPH = of("Morph");
    public static final ProviderName VOYAGEAI_BY_MONGODB = of("VoyageAI by MongoDB");
    public static final ProviderName TYPESAFE = of("TypeSafe");
    public static final ProviderName NEAR_AI = of("Near AI");
    public static final ProviderName NEBIUS = of("Nebius");
    public static final ProviderName NEX_AGI = of("Nex AGI");
    public static final ProviderName NEXTBIT = of("NextBit");
    public static final ProviderName NSCALE = of("Nscale");
    public static final ProviderName NOVITA = of("Novita");
    public static final ProviderName NVIDIA = of("Nvidia");
    public static final ProviderName OLLAMA = of("Ollama");
    public static final ProviderName OPENAI = of("OpenAI");
    public static final ProviderName OPENINFERENCE = of("OpenInference");
    public static final ProviderName ORNN = of("Ornn");
    public static final ProviderName PARALLEL = of("Parallel");
    public static final ProviderName PARASAIL = of("Parasail");
    public static final ProviderName PARETOALPHA = of("ParetoAlpha");
    public static final ProviderName PARETO_INFERENCE = of("Pareto Inference");
    public static final ProviderName PARTICLE_AI = of("Particle AI");
    public static final ProviderName PEARL_RESEARCH = of("Pearl Research");
    public static final ProviderName POOLSIDE = of("Poolside");
    public static final ProviderName PRIMALABS = of("PrimaLabs");
    public static final ProviderName PRIMEINTELLECT = of("PrimeIntellect");
    public static final ProviderName PERCEPTRON = of("Perceptron");
    public static final ProviderName PERPLEXITY = of("Perplexity");
    public static final ProviderName PHALA = of("Phala");
    public static final ProviderName RECRAFT = of("Recraft");
    public static final ProviderName RECURSIVE = of("Recursive");
    public static final ProviderName REFLECTION = of("Reflection");
    public static final ProviderName REKA = of("Reka");
    public static final ProviderName RELACE = of("Relace");
    public static final ProviderName RESPAN = of("Respan");
    public static final ProviderName RIVER = of("River");
    public static final ProviderName SAIL_RESEARCH = of("Sail Research");
    public static final ProviderName SAKANA_AI = of("Sakana AI");
    public static final ProviderName SAMBANOVA = of("SambaNova");
    public static final ProviderName SCALEDOWN = of("ScaleDown");
    public static final ProviderName SEED = of("Seed");
    public static final ProviderName SILICONFLOW = of("SiliconFlow");
    public static final ProviderName SOURCEFUL = of("Sourceful");
    public static final ProviderName SPEECHIFY = of("Speechify");
    public static final ProviderName STEPFUN = of("StepFun");
    public static final ProviderName STEALTH = of("Stealth");
    public static final ProviderName STREAMLAKE = of("StreamLake");
    public static final ProviderName SUBQUADRATIC = of("Subquadratic");
    public static final ProviderName SWITCHPOINT = of("Switchpoint");
    public static final ProviderName TENCENT = of("Tencent");
    public static final ProviderName TENSTORRENT = of("Tenstorrent");
    public static final ProviderName THINKING_MACHINES = of("Thinking Machines");
    public static final ProviderName TINFOIL = of("Tinfoil");
    public static final ProviderName TOGETHER = of("Together");
    public static final ProviderName UNBIASED = of("Unbiased");
    public static final ProviderName UPSTAGE = of("Upstage");
    public static final ProviderName VENICE = of("Venice");
    public static final ProviderName WAFER = of("Wafer");
    public static final ProviderName WANDB = of("WandB");
    public static final ProviderName QUIVER = of("Quiver");
    public static final ProviderName KREA = of("Krea");
    public static final ProviderName RUNWAY = of("Runway");
    public static final ProviderName XIAOMI = of("Xiaomi");
    public static final ProviderName XAI = of("xAI");
    public static final ProviderName Z_AI = of("Z.AI");
    public static final ProviderName FAKEPROVIDER = of("FakeProvider");

    private ProviderName(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderName of(Object raw) {
        return raw == null ? null : new ProviderName(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
