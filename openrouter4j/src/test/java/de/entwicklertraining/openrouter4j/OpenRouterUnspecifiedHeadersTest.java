package de.entwicklertraining.openrouter4j;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Headers and routes the OpenRouter documentation describes and the specification leaves out. */
class OpenRouterUnspecifiedHeadersTest {

    private static final String BETA = "x-anthropic-beta";
    private static final String VISIBILITY = "X-OpenRouter-App-Visibility";

    private final OpenRouterClient client = new OpenRouterClient();

    @Test
    void anthropicBetaJoinsTheValuesOnAllThreeBuilders() {
        String joined = "interleaved-thinking-2025-05-14,structured-outputs-2025-11-13";
        String[] both = {"interleaved-thinking-2025-05-14", "structured-outputs-2025-11-13"};

        assertThat(client.chat().completion().model("m").addMessage("user", "hi").anthropicBeta(both)
                .build().getAdditionalHeaders()).containsEntry(BETA, joined);
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "hi").anthropicBeta(both)
                .build().getAdditionalHeaders()).containsEntry(BETA, joined);
        assertThat(client.responses().model("m").input("hi").anthropicBeta(both)
                .build().getAdditionalHeaders()).containsEntry(BETA, joined);
    }

    @Test
    void anthropicBetaIsNotSentUnlessAsked() {
        assertThat(client.chat().completion().model("m").addMessage("user", "hi")
                .build().getAdditionalHeaders()).doesNotContainKey(BETA);
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "hi")
                .build().getAdditionalHeaders()).doesNotContainKey(BETA);
        assertThat(client.responses().model("m").input("hi")
                .build().getAdditionalHeaders()).doesNotContainKey(BETA);
    }

    @Test
    void anthropicBetaReplacesAnEarlierValue() {
        assertThat(client.chat().completion().model("m").addMessage("user", "hi")
                .header(BETA, "a").anthropicBeta("b").anthropicBeta("c").build().getAdditionalHeaders())
                .containsEntry(BETA, "c");
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "hi")
                .header(BETA, "a").anthropicBeta("b").anthropicBeta("c").build().getAdditionalHeaders())
                .containsEntry(BETA, "c");
        assertThat(client.responses().model("m").input("hi")
                .header(BETA, "a").anthropicBeta("b").anthropicBeta("c").build().getAdditionalHeaders())
                .containsEntry(BETA, "c");
    }

    @Test
    void anthropicBetaWithoutValuesRemovesTheHeader() {
        Map<String, String> chat = client.chat().completion().model("m").addMessage("user", "hi")
                .anthropicBeta("a").anthropicBeta().build().getAdditionalHeaders();
        Map<String, String> messages = client.messages().model("m").maxTokens(1).addMessage("user", "hi")
                .anthropicBeta("a").anthropicBeta((String[]) null).build().getAdditionalHeaders();
        Map<String, String> responses = client.responses().model("m").input("hi")
                .anthropicBeta("a").anthropicBeta().build().getAdditionalHeaders();

        assertThat(chat).doesNotContainKey(BETA);
        assertThat(messages).doesNotContainKey(BETA);
        assertThat(responses).doesNotContainKey(BETA);
    }

    @Test
    void anthropicBetaRejectsBlankNamesAndLineBreaks() {
        var chat = client.chat().completion();
        var messages = client.messages();
        var responses = client.responses();

        for (String[] bad : new String[][] {{"a", " "}, {null}, {"a\r\nX: y"}}) {
            assertThatThrownBy(() -> chat.anthropicBeta(bad)).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> messages.anthropicBeta(bad)).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> responses.anthropicBeta(bad)).isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Test
    void hiddenAttributionSendsTheVisibilityHeaderWithEveryKindOfRequest() {
        client.appAttribution(OpenRouterAppAttribution.builder()
                .httpReferer("https://internal.example.com").hidden(true).build());

        assertThat(client.chat().completion().model("m").addMessage("user", "hi").build().getAdditionalHeaders())
                .containsEntry(VISIBILITY, "hidden");
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "hi").build().getAdditionalHeaders())
                .containsEntry(VISIBILITY, "hidden");
        assertThat(client.responses().model("m").input("hi").build().getAdditionalHeaders())
                .containsEntry(VISIBILITY, "hidden");
        assertThat(client.providerApi().members("p").build().getAdditionalHeaders())
                .containsEntry(VISIBILITY, "hidden");
    }

    @Test
    void attributionIsPublicByDefault() {
        OpenRouterAppAttribution attribution = OpenRouterAppAttribution.builder()
                .httpReferer("https://app.example.com").build();
        client.appAttribution(attribution);

        assertThat(attribution.hidden()).isFalse();
        assertThat(client.chat().completion().model("m").addMessage("user", "hi").build().getAdditionalHeaders())
                .doesNotContainKey(VISIBILITY);
        assertThat(client.responses().model("m").input("hi").build().getAdditionalHeaders())
                .doesNotContainKey(VISIBILITY);
        assertThat(client.messages().model("m").maxTokens(1).addMessage("user", "hi").build().getAdditionalHeaders())
                .doesNotContainKey(VISIBILITY);
        assertThat(client.providerApi().members("p").build().getAdditionalHeaders())
                .doesNotContainKey(VISIBILITY);
    }

    @Test
    void aCustomHeaderWinsOverTheHiddenDefault() {
        client.appAttribution(OpenRouterAppAttribution.builder().hidden(true).build());

        assertThat(client.chat().completion().model("m").addMessage("user", "hi")
                .header(VISIBILITY, "public").build().getAdditionalHeaders())
                .containsEntry(VISIBILITY, "public");
    }

    @Test
    void providerMembersIsAGetOnTheEncodedSlug() {
        var request = client.providerApi().members("my provider").build();

        assertThat(request.getHttpMethod()).isEqualTo("GET");
        assertThat(request.getRelativeUrl()).isEqualTo("/providers/my%20provider/members");
        assertThat(request.getBody()).isNull();
    }
}
