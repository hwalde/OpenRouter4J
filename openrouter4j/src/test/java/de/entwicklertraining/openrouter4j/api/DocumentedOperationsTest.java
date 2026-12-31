package de.entwicklertraining.openrouter4j.api;

import com.sun.net.httpserver.HttpServer;
import de.entwicklertraining.api.base.ApiClientSettings;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import org.json.JSONObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

/** Operations the specification lacks, which come from {@code generator/overlay.json}. */
class DocumentedOperationsTest {

    private HttpServer server;
    private OpenRouterClient client;
    private String seen;
    private int status = 200;
    private String answer = "{}";

    @BeforeEach
    void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", exchange -> {
            seen = exchange.getRequestMethod() + " " + exchange.getRequestURI();
            exchange.getRequestBody().readAllBytes();
            byte[] body = answer.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(status, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        client = new OpenRouterClient(ApiClientSettings.builder().build(), null,
                "http://127.0.0.1:" + server.getAddress().getPort() + "/api/v1");
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    @Test
    void submitSendsTheFieldsAndReadsTheAccepted202() {
        var builder = client.threeD().generate()
                .model("m").imageUrl("https://example.com/a.png")
                .addImage(i -> i.url("https://example.com/b.png").role("back_view"))
                .outputFormat("glb").faceCount(10_000).enablePbr(true);
        JSONObject body = new JSONObject(builder.build().getBody());
        assertThat(body.keySet()).containsExactlyInAnyOrder(
                "model", "image_url", "images", "output_format", "face_count", "enable_pbr");
        assertThat(body.toMap()).isEqualTo(new JSONObject("{\"model\":\"m\",\"image_url\":\"https://example.com/a.png\","
                + "\"images\":[{\"url\":\"https://example.com/b.png\",\"role\":\"back_view\"}],"
                + "\"output_format\":\"glb\",\"face_count\":10000,\"enable_pbr\":true}").toMap());

        status = 202;
        answer = "{\"id\":\"j1\",\"generation_id\":\"g1\",\"polling_url\":\"https://example.com/j1\"}";
        assertThat(builder.execute().id()).isEqualTo("j1");
        assertThat(seen).isEqualTo("POST /api/alpha/3d");
    }

    @Test
    void jobAndModelsUseTheAlphaBase() {
        answer = "{\"id\":\"j1\",\"model\":\"m\",\"status\":\"completed\",\"generation_id\":\"g1\","
                + "\"polling_url\":\"p\",\"unsigned_urls\":[\"u\"],\"metadata\":{\"triangle_count\":7}}";
        var job = client.threeD().job("a b").execute();
        assertThat(seen).isEqualTo("GET /api/alpha/3d/a%20b");
        assertThat(job.unsignedUrls()).containsExactly("u");
        assertThat(job.metadata().triangleCount()).isEqualTo(7L);

        answer = "{\"data\":[{\"id\":\"m\",\"name\":\"M\",\"max_prompt_characters\":null,"
                + "\"pricing\":{\"request\":\"1.4\"}}]}";
        var models = client.threeD().models().execute();
        assertThat(seen).isEqualTo("GET /api/alpha/3d/models");
        assertThat(models.data().get(0).pricing().request()).isEqualTo("1.4");
    }

    @Test
    void completionSendsThePromptAndReadsTheText() {
        var builder = client.completions().create()
                .model("m").prompt("The capital of France is").maxTokens(8).temperature(0).stop("\n")
                .provider(p -> p.order("Groq"));
        JSONObject body = new JSONObject(builder.build().getBody());
        assertThat(body.keySet()).containsExactlyInAnyOrder(
                "model", "prompt", "max_tokens", "temperature", "stop", "provider");
        assertThat(body.getJSONArray("stop").toList()).containsExactly("\n");
        assertThat(body.getJSONObject("provider").getJSONArray("order").toList()).containsExactly("Groq");
        assertThat(body.getInt("max_tokens")).isEqualTo(8);
        assertThat(body.getString("model")).isEqualTo("m");
        assertThat(body.getString("prompt")).isEqualTo("The capital of France is");
        assertThat(body.getDouble("temperature")).isZero();

        answer = "{\"id\":\"gen-1\",\"object\":\"text_completion\",\"choices\":[{\"index\":0,\"text\":\" Paris.\","
                + "\"finish_reason\":\"stop\"}],\"usage\":{\"prompt_tokens\":6,\"completion_tokens\":3,\"total_tokens\":9}}";
        var response = builder.execute();
        assertThat(seen).isEqualTo("POST /api/v1/completions");
        assertThat(response.choices().get(0).text()).isEqualTo(" Paris.");
        assertThat(response.usage().totalTokens()).isEqualTo(9L);
    }

    @Test
    void imagesAliasSendsTheSameRequestToItsOwnPath() {
        var alias = client.images().generateOpenAiCompatible().model("m").prompt("p").n(2);
        var plain = client.images().generate().model("m").prompt("p").n(2);
        assertThat(new JSONObject(alias.build().getBody()).toMap())
                .isEqualTo(new JSONObject(plain.build().getBody()).toMap());

        answer = "{\"created\":1,\"data\":[{\"b64_json\":\"AA==\"}]}";
        assertThat(alias.execute().data().get(0).b64Json()).isEqualTo("AA==");
        assertThat(seen).isEqualTo("POST /api/v1/images/generations");
    }
}
