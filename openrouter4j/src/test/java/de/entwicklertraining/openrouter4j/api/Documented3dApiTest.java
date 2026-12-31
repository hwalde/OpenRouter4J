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

/** The 3D Generation API, which comes from {@code generator/overlay.json}. */
class Documented3dApiTest {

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
        assertThat(body.getJSONArray("images").getJSONObject(0).getString("role")).isEqualTo("back_view");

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
}
