package de.entwicklertraining.openrouter4j.files;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests {@code GET /files/usage} ({@link OpenRouterFileUsageRequest} and
 * {@link OpenRouterFileUsageResponse}).
 */
class OpenRouterFileUsageRequestTest {

    private OpenRouterClient client() {
        return new OpenRouterClient();
    }

    @Test
    void requestUsesGetNoBodyAndOptionalWorkspaceIdQuery() {
        OpenRouterFileUsageRequest defaultReq = client().files().usage().build();
        assertThat(defaultReq.getRelativeUrl()).isEqualTo("/files/usage");
        assertThat(defaultReq.getHttpMethod()).isEqualTo("GET");
        assertThat(defaultReq.getBody()).isNull();
        assertThat(defaultReq.workspaceId()).isNull();

        OpenRouterFileUsageRequest scoped = client().files().usage()
                .workspaceId("ws 1/a:b")
                .build();
        assertThat(scoped.getRelativeUrl()).isEqualTo("/files/usage?workspace_id=ws+1%2Fa%3Ab");
        assertThat(scoped.workspaceId()).isEqualTo("ws 1/a:b");

        OpenRouterFileUsageRequest unsetAgain = client().files().usage()
                .workspaceId("a103d8b6-42f0-4e50-9a3c-bf41e2c3c1a7")
                .workspaceId(null)
                .build();
        assertThat(unsetAgain.getRelativeUrl()).isEqualTo("/files/usage");
        assertThat(unsetAgain.workspaceId()).isNull();
    }

    @Test
    void blankWorkspaceIdIsRejectedLoudly() {
        assertThatThrownBy(() -> client().files().usage().workspaceId(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().files().usage().workspaceId("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void responseParsesCappedAndUncappedFixtures() {
        OpenRouterFileUsageRequest req = client().files().usage().build();

        OpenRouterFileUsageResponse capped = req.createResponse("""
                {
                  "used_bytes": 8589934592,
                  "limit_bytes": 10737418240,
                  "workspace": {
                    "workspace_id": "11111111-1111-4111-8111-111111111111",
                    "file_bytes": 5368709120,
                    "session_bytes": 3221225472
                  }
                }
                """);
        assertThat(capped.usedBytes()).isEqualTo(8589934592L);
        assertThat(capped.limitBytes()).isEqualTo(10737418240L);
        assertThat(capped.workspace()).isNotNull();
        assertThat(capped.workspace().workspaceId()).isEqualTo("11111111-1111-4111-8111-111111111111");
        assertThat(capped.workspace().fileBytes()).isEqualTo(5368709120L);
        assertThat(capped.workspace().sessionBytes()).isEqualTo(3221225472L);
        assertThat(capped.workspace().json().getLong("file_bytes")).isEqualTo(5368709120L);

        OpenRouterFileUsageResponse uncapped = req.createResponse("""
                {
                  "used_bytes": 0,
                  "limit_bytes": null,
                  "workspace": {
                    "workspace_id": "ws-2",
                    "file_bytes": 0,
                    "session_bytes": 0
                  }
                }
                """);
        assertThat(uncapped.usedBytes()).isEqualTo(0L);
        assertThat(uncapped.limitBytes()).isNull();
        assertThat(uncapped.workspace()).isNotNull();
        assertThat(uncapped.workspace().workspaceId()).isEqualTo("ws-2");
        assertThat(uncapped.workspace().fileBytes()).isEqualTo(0L);
        assertThat(uncapped.workspace().sessionBytes()).isEqualTo(0L);
    }

    @Test
    void responseSwallowsEmptyAndMalformedShapesWithoutCoercion() {
        OpenRouterFileUsageRequest req = client().files().usage().build();

        for (String empty : new String[]{null, "", "  \n", "{}"}) {
            OpenRouterFileUsageResponse resp = req.createResponse(empty);
            assertThat(resp.usedBytes()).isNull();
            assertThat(resp.limitBytes()).isNull();
            assertThat(resp.workspace()).isNull();
        }

        OpenRouterFileUsageResponse wrongTypes = req.createResponse("""
                {
                  "used_bytes": "1024",
                  "limit_bytes": true,
                  "workspace": "not-an-object"
                }
                """);
        assertThat(wrongTypes.usedBytes()).isNull();
        assertThat(wrongTypes.limitBytes()).isNull();
        assertThat(wrongTypes.workspace()).isNull();

        OpenRouterFileUsageResponse wrongWorkspaceFields = req.createResponse("""
                {
                  "used_bytes": 10,
                  "limit_bytes": 100,
                  "workspace": {
                    "workspace_id": 42,
                    "file_bytes": "5",
                    "session_bytes": false
                  }
                }
                """);
        assertThat(wrongWorkspaceFields.workspace()).isNotNull();
        assertThat(wrongWorkspaceFields.workspace().workspaceId()).isNull();
        assertThat(wrongWorkspaceFields.workspace().fileBytes()).isNull();
        assertThat(wrongWorkspaceFields.workspace().sessionBytes()).isNull();
    }
}
