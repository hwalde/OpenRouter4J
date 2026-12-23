package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionRequest;
import de.entwicklertraining.openrouter4j.messages.OpenRouterMessagesRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests the preset read and management requests (URL shape, pagination,
 * {@code workspace_id} scoping across all nine preset operations,
 * slug/version URL-encoding, body reuse from the ordinary inference
 * builders, delete and restore lifecycle routes, build validation) and the
 * response accessors against the recorded JSON shapes of the OpenRouter
 * {@code /presets} endpoints.
 */
class OpenRouterPresetsTest {

    private OpenRouterClient client() {
        return new OpenRouterClient();
    }

    @Test
    void listRequestCarriesPaginationOnly() {
        OpenRouterPresetsListRequest request = client().presets().list().offset(10).limit(20).build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets?offset=10&limit=20");
        assertThat(request.getHttpMethod()).isEqualTo("GET");
        assertThat(request.getBody()).isNull();
        assertThat(request.offset()).isEqualTo(10);
        assertThat(request.limit()).isEqualTo(20);
        assertThat(request.workspaceId()).isNull();
    }

    @Test
    void getRequestEncodesTheSlug() {
        OpenRouterPresetGetRequest request = client().presets().get("my preset").build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my+preset");
        assertThat(request.getHttpMethod()).isEqualTo("GET");
        assertThat(request.slug()).isEqualTo("my+preset");
        assertThat(request.workspaceId()).isNull();
    }

    @Test
    void versionsListRequestEncodesTheSlug() {
        OpenRouterPresetVersionsListRequest request =
                client().presets().versions("my/preset").limit(5).build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my%2Fpreset/versions?limit=5");
        assertThat(request.limit()).isEqualTo(5);
        assertThat(request.offset()).isNull();
        assertThat(request.workspaceId()).isNull();

        OpenRouterPresetVersionsListRequest offsetPaged =
                client().presets().versions("my/preset").offset(10).limit(5).build();
        assertThat(offsetPaged.getRelativeUrl()).isEqualTo("/presets/my%2Fpreset/versions?offset=10&limit=5");
        assertThat(offsetPaged.offset()).isEqualTo(10);
    }

    @Test
    void upsertRoutesEncodeTheSlug() {
        OpenRouterChatCompletionRequest chatRequest = client().chat().completion()
                .model("openai/gpt-4o")
                .addMessage("user", "Hi")
                .build();
        OpenRouterPresetUpsertFromChatRequest chat = client().presets()
                .upsertFromChat("my preset")
                .body(chatRequest)
                .build();
        assertThat(chat.getRelativeUrl()).isEqualTo("/presets/my+preset/chat/completions");
        assertThat(chat.slug()).isEqualTo("my+preset");
        assertThat(chat.bodyRequest()).isSameAs(chatRequest);
        assertThat(chat.workspaceId()).isNull();

        OpenRouterMessagesRequest messagesBody = client().messages()
                .model("anthropic/claude-4.5-sonnet-20250929")
                .maxTokens(1024)
                .addMessage("user", "Hi")
                .build();
        OpenRouterPresetUpsertFromMessagesRequest messages = client().presets()
                .upsertFromMessages("my preset")
                .body(messagesBody)
                .build();
        assertThat(messages.getRelativeUrl()).isEqualTo("/presets/my+preset/messages");
        assertThat(messages.bodyRequest()).isSameAs(messagesBody);
        assertThat(messages.workspaceId()).isNull();

        OpenRouterResponsesRequest responsesBody = client().responses().model("openai/gpt-4o").input("hi").build();
        OpenRouterPresetUpsertFromResponsesRequest responses = client().presets()
                .upsertFromResponses("my preset")
                .body(responsesBody)
                .build();
        assertThat(responses.getRelativeUrl()).isEqualTo("/presets/my+preset/responses");
        assertThat(responses.bodyRequest()).isSameAs(responsesBody);
        assertThat(responses.workspaceId()).isNull();
    }

    @Test
    void versionGetRequestEncodesSlugAndVersion() {
        OpenRouterPresetVersionGetRequest request =
                client().presets().version("my preset", "latest").build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my+preset/versions/latest");
        assertThat(request.slug()).isEqualTo("my+preset");
        assertThat(request.version()).isEqualTo("latest");
        assertThat(request.workspaceId()).isNull();
    }

    @Test
    void versionGetRequestRejectsMissingSlugAndVersion() {
        assertThatThrownBy(() -> new OpenRouterPresetVersionGetRequest.Builder(client(), "slug", null).build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("version");
        assertThatThrownBy(() -> new OpenRouterPresetGetRequest.Builder(client(), null).build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("slug");
    }

    @Test
    void upsertFromChatSendsTheChatBodyVerbatimOnTheManagementRoute() {
        OpenRouterChatCompletionRequest chatRequest = client().chat().completion()
                .model("openai/gpt-4o")
                .addMessage("system", "You are terse.")
                .addMessage("user", "Hi")
                .temperature(0.2)
                .build();
        OpenRouterPresetUpsertFromChatRequest request = client().presets()
                .upsertFromChat("my-preset")
                .body(chatRequest)
                .build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my-preset/chat/completions");
        assertThat(request.getHttpMethod()).isEqualTo("POST");
        JSONObject body = new JSONObject(request.getBody());
        assertThat(body.getString("model")).isEqualTo("openai/gpt-4o");
        assertThat(body.getDouble("temperature")).isEqualTo(0.2);
        assertThat(body.getJSONArray("messages").length()).isEqualTo(2);
    }

    @Test
    void upsertFromChatRejectsMissingBody() {
        assertThatThrownBy(() -> client().presets().upsertFromChat("my-preset").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("body");
    }

    @Test
    void upsertFromMessagesSendsTheMessagesBodyVerbatimOnTheManagementRoute() {
        OpenRouterMessagesRequest messagesRequest = client().messages()
                .model("anthropic/claude-4.5-sonnet-20250929")
                .maxTokens(1024)
                .addMessage("user", "Hi")
                .build();
        OpenRouterPresetUpsertFromMessagesRequest request = client().presets()
                .upsertFromMessages("my-preset")
                .body(messagesRequest)
                .build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my-preset/messages");
        assertThat(request.getHttpMethod()).isEqualTo("POST");
        JSONObject body = new JSONObject(request.getBody());
        assertThat(body.getString("model")).isEqualTo("anthropic/claude-4.5-sonnet-20250929");
        assertThat(body.getInt("max_tokens")).isEqualTo(1024);
    }

    @Test
    void upsertFromResponsesSendsTheResponsesBodyVerbatimOnTheManagementRoute() {
        OpenRouterResponsesRequest responsesRequest = client().responses()
                .model("openai/gpt-4o")
                .input("Tell me a joke")
                .build();
        OpenRouterPresetUpsertFromResponsesRequest request = client().presets()
                .upsertFromResponses("my-preset")
                .body(responsesRequest)
                .build();
        assertThat(request.getRelativeUrl()).isEqualTo("/presets/my-preset/responses");
        assertThat(request.getHttpMethod()).isEqualTo("POST");
        JSONObject body = new JSONObject(request.getBody());
        assertThat(body.getString("model")).isEqualTo("openai/gpt-4o");
        assertThat(body.getString("input")).isEqualTo("Tell me a joke");
    }

    @Test
    void workspaceIdScopingEmitsQueryParamOnlyWhenSetAndUnsetsWithNullAcrossAllPresetBuilders() {
        String ws = "ws_750e8400/test space";
        String encodedWs = "ws_750e8400%2Ftest+space";

        // 1. list
        OpenRouterPresetsListRequest listScoped = client().presets().list()
                .offset(5)
                .limit(10)
                .workspaceId(ws)
                .build();
        assertThat(listScoped.getRelativeUrl())
                .isEqualTo("/presets?offset=5&limit=10&workspace_id=" + encodedWs);
        assertThat(listScoped.workspaceId()).isEqualTo(ws);
        OpenRouterPresetsListRequest listUnset = client().presets().list()
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(listUnset.getRelativeUrl()).isEqualTo("/presets");
        assertThat(listUnset.workspaceId()).isNull();

        // 2. get
        OpenRouterPresetGetRequest getScoped = client().presets().get("my-preset")
                .workspaceId(ws)
                .build();
        assertThat(getScoped.getRelativeUrl()).isEqualTo("/presets/my-preset?workspace_id=" + encodedWs);
        assertThat(getScoped.workspaceId()).isEqualTo(ws);
        OpenRouterPresetGetRequest getUnset = client().presets().get("my-preset")
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(getUnset.getRelativeUrl()).isEqualTo("/presets/my-preset");
        assertThat(getUnset.workspaceId()).isNull();

        // 3. versions list
        OpenRouterPresetVersionsListRequest versionsScoped = client().presets().versions("my-preset")
                .offset(0)
                .limit(25)
                .workspaceId(ws)
                .build();
        assertThat(versionsScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/versions?offset=0&limit=25&workspace_id=" + encodedWs);
        assertThat(versionsScoped.workspaceId()).isEqualTo(ws);
        OpenRouterPresetVersionsListRequest versionsUnset = client().presets().versions("my-preset")
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(versionsUnset.getRelativeUrl()).isEqualTo("/presets/my-preset/versions");
        assertThat(versionsUnset.workspaceId()).isNull();

        // 4. version get
        OpenRouterPresetVersionGetRequest versionScoped = client().presets().version("my-preset", "2")
                .workspaceId(ws)
                .build();
        assertThat(versionScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/versions/2?workspace_id=" + encodedWs);
        assertThat(versionScoped.workspaceId()).isEqualTo(ws);
        OpenRouterPresetVersionGetRequest versionUnset = client().presets().version("my-preset", "2")
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(versionUnset.getRelativeUrl()).isEqualTo("/presets/my-preset/versions/2");
        assertThat(versionUnset.workspaceId()).isNull();

        // 5. upsertFromChat - query param only, never injected into JSON body
        OpenRouterChatCompletionRequest chatBody = client().chat().completion()
                .model("openai/gpt-4o")
                .addMessage("user", "Hi")
                .build();
        OpenRouterPresetUpsertFromChatRequest chatScoped = client().presets().upsertFromChat("my-preset")
                .body(chatBody)
                .workspaceId(ws)
                .build();
        assertThat(chatScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/chat/completions?workspace_id=" + encodedWs);
        assertThat(chatScoped.workspaceId()).isEqualTo(ws);
        assertThat(new JSONObject(chatScoped.getBody()).has("workspace_id")).isFalse();
        assertThat(client().presets().upsertFromChat("my-preset")
                .body(chatBody)
                .workspaceId(ws)
                .workspaceId(null)
                .build()
                .getRelativeUrl()).isEqualTo("/presets/my-preset/chat/completions");

        // 6. upsertFromMessages - query param only, never injected into JSON body
        OpenRouterMessagesRequest msgBody = client().messages()
                .model("anthropic/claude-4.5-sonnet-20250929")
                .maxTokens(256)
                .addMessage("user", "Hi")
                .build();
        OpenRouterPresetUpsertFromMessagesRequest msgScoped = client().presets().upsertFromMessages("my-preset")
                .body(msgBody)
                .workspaceId(ws)
                .build();
        assertThat(msgScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/messages?workspace_id=" + encodedWs);
        assertThat(msgScoped.workspaceId()).isEqualTo(ws);
        assertThat(new JSONObject(msgScoped.getBody()).has("workspace_id")).isFalse();
        assertThat(client().presets().upsertFromMessages("my-preset")
                .body(msgBody)
                .workspaceId(ws)
                .workspaceId(null)
                .build()
                .getRelativeUrl()).isEqualTo("/presets/my-preset/messages");

        // 7. upsertFromResponses - query param only, never injected into JSON body
        OpenRouterResponsesRequest respBody = client().responses()
                .model("openai/gpt-4o")
                .input("Hi")
                .build();
        OpenRouterPresetUpsertFromResponsesRequest respScoped = client().presets().upsertFromResponses("my-preset")
                .body(respBody)
                .workspaceId(ws)
                .build();
        assertThat(respScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/responses?workspace_id=" + encodedWs);
        assertThat(respScoped.workspaceId()).isEqualTo(ws);
        assertThat(new JSONObject(respScoped.getBody()).has("workspace_id")).isFalse();
        assertThat(client().presets().upsertFromResponses("my-preset")
                .body(respBody)
                .workspaceId(ws)
                .workspaceId(null)
                .build()
                .getRelativeUrl()).isEqualTo("/presets/my-preset/responses");
    }

    @Test
    void deleteAndRestoreRequestsEmitExpectedMethodUrlBodyScopingAndParseFixtures() {
        String ws = "ws_750e8400/test space";
        String encodedWs = "ws_750e8400%2Ftest+space";

        // DELETE /presets/{slug} - unscoped, scoped, and unset-back-to-null
        OpenRouterPresetDeleteRequest deleteUnscoped = client().presets().delete("my preset").build();
        assertThat(deleteUnscoped.getRelativeUrl()).isEqualTo("/presets/my+preset");
        assertThat(deleteUnscoped.getHttpMethod()).isEqualTo("DELETE");
        assertThat(deleteUnscoped.getBody()).isNull();
        assertThat(deleteUnscoped.slug()).isEqualTo("my+preset");
        assertThat(deleteUnscoped.workspaceId()).isNull();

        OpenRouterPresetDeleteRequest deleteScoped = client().presets().delete("my-preset")
                .workspaceId(ws)
                .build();
        assertThat(deleteScoped.getRelativeUrl()).isEqualTo("/presets/my-preset?workspace_id=" + encodedWs);
        assertThat(deleteScoped.getBody()).isNull();
        assertThat(deleteScoped.workspaceId()).isEqualTo(ws);

        OpenRouterPresetDeleteRequest deleteUnset = client().presets().delete("my-preset")
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(deleteUnset.getRelativeUrl()).isEqualTo("/presets/my-preset");
        assertThat(deleteUnset.workspaceId()).isNull();

        // POST /presets/{slug}/restore - unscoped, scoped, and unset-back-to-null
        OpenRouterPresetRestoreRequest restoreUnscoped = client().presets().restore("my preset").build();
        assertThat(restoreUnscoped.getRelativeUrl()).isEqualTo("/presets/my+preset/restore");
        assertThat(restoreUnscoped.getHttpMethod()).isEqualTo("POST");
        assertThat(new JSONObject(restoreUnscoped.getBody()).toMap()).isEmpty();
        assertThat(restoreUnscoped.slug()).isEqualTo("my+preset");
        assertThat(restoreUnscoped.workspaceId()).isNull();

        OpenRouterPresetRestoreRequest restoreScoped = client().presets().restore("my-preset")
                .workspaceId(ws)
                .build();
        assertThat(restoreScoped.getRelativeUrl())
                .isEqualTo("/presets/my-preset/restore?workspace_id=" + encodedWs);
        assertThat(new JSONObject(restoreScoped.getBody()).toMap()).isEmpty();
        assertThat(restoreScoped.workspaceId()).isEqualTo(ws);

        OpenRouterPresetRestoreRequest restoreUnset = client().presets().restore("my-preset")
                .workspaceId(ws)
                .workspaceId(null)
                .build();
        assertThat(restoreUnset.getRelativeUrl()).isEqualTo("/presets/my-preset/restore");
        assertThat(restoreUnset.workspaceId()).isNull();

        // Response fixtures for delete (status: archived) and restore (status: active)
        OpenRouterPresetDeleteResponse deleteResponse = deleteUnscoped.createResponse("""
                {
                  "data": {
                    "created_at": "2026-04-20T10:00:00Z",
                    "creator_user_id": "user_2dHFtVWx2n56w6HkM0000000000",
                    "description": null,
                    "designated_version": {
                      "config": {"model": "openai/gpt-4o", "temperature": 0.7},
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "id": "550e8400-e29b-41d4-a716-446655440000",
                      "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                      "system_prompt": "You are a helpful assistant.",
                      "updated_at": "2026-04-20T10:00:00Z",
                      "version": 1
                    },
                    "designated_version_id": "550e8400-e29b-41d4-a716-446655440000",
                    "id": "650e8400-e29b-41d4-a716-446655440001",
                    "name": "my-preset",
                    "slug": "my-preset",
                    "status": "archived",
                    "status_updated_at": "2026-11-14T05:00:00Z",
                    "updated_at": "2026-11-14T05:00:00Z",
                    "workspace_id": "750e8400-e29b-41d4-a716-446655440002"
                  }
                }
                """);
        assertThat(deleteResponse.preset()).isNotNull();
        assertThat(deleteResponse.preset().status()).isEqualTo("archived");
        assertThat(deleteResponse.preset().designatedVersion().version()).isEqualTo(1);

        OpenRouterPresetRestoreResponse restoreResponse = restoreUnscoped.createResponse("""
                {
                  "data": {
                    "created_at": "2026-04-20T10:00:00Z",
                    "creator_user_id": "user_2dHFtVWx2n56w6HkM0000000000",
                    "description": null,
                    "designated_version": {
                      "config": {"model": "openai/gpt-4o", "temperature": 0.7},
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "id": "550e8400-e29b-41d4-a716-446655440000",
                      "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                      "system_prompt": "You are a helpful assistant.",
                      "updated_at": "2026-04-20T10:00:00Z",
                      "version": 1
                    },
                    "designated_version_id": "550e8400-e29b-41d4-a716-446655440000",
                    "id": "650e8400-e29b-41d4-a716-446655440001",
                    "name": "my-preset",
                    "slug": "my-preset",
                    "status": "active",
                    "status_updated_at": "2026-11-14T05:05:00Z",
                    "updated_at": "2026-11-14T05:05:00Z",
                    "workspace_id": "750e8400-e29b-41d4-a716-446655440002"
                  }
                }
                """);
        assertThat(restoreResponse.preset()).isNotNull();
        assertThat(restoreResponse.preset().status()).isEqualTo("active");
        assertThat(restoreResponse.preset().designatedVersion().version()).isEqualTo(1);

        // Empty/null body tolerance
        assertThat(deleteUnscoped.createResponse("{}").preset()).isNull();
        assertThat(deleteUnscoped.createResponse("").preset()).isNull();
        assertThat(restoreUnscoped.createResponse("{}").preset()).isNull();
        assertThat(restoreUnscoped.createResponse("").preset()).isNull();
    }

    @Test
    void presetBuildersRejectBlankWorkspaceIdAndDotSegmentSlugsLoudly() {
        // Blank workspaceId rejected on all 9 preset builders
        assertThatThrownBy(() -> client().presets().list().workspaceId("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().get("s").workspaceId(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().versions("s").workspaceId("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().version("s", "1").workspaceId(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().upsertFromChat("s").workspaceId("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().upsertFromMessages("s").workspaceId(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().upsertFromResponses("s").workspaceId("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().delete("s").workspaceId(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> client().presets().restore("s").workspaceId("  "))
                .isInstanceOf(IllegalArgumentException.class);

        // Dot-segment and blank slugs rejected on by-slug routes
        for (String badSlug : new String[]{null, "", "   ", ".", ".."}) {
            assertThatThrownBy(() -> client().presets().get(badSlug).build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().versions(badSlug).build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().version(badSlug, "1").build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().delete(badSlug).build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().restore(badSlug).build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().upsertFromChat(badSlug)
                    .body(client().chat().completion().model("m").addMessage("user", "hi").build())
                    .build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().upsertFromMessages(badSlug)
                    .body(client().messages().model("m").maxTokens(1).addMessage("user", "hi").build())
                    .build())
                    .isInstanceOf(IllegalStateException.class);
            assertThatThrownBy(() -> client().presets().upsertFromResponses(badSlug)
                    .body(client().responses().model("m").input("hi").build())
                    .build())
                    .isInstanceOf(IllegalStateException.class);
        }
        assertThatThrownBy(() -> client().presets().version("ok", ".").build())
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> client().presets().version("ok", "..").build())
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void listResponseSurfacesTheRecordedFixture() {
        OpenRouterPresetsListResponse response = listResponseOf("""
                {
                  "data": [
                    {
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_user_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "description": null,
                      "designated_version_id": "550e8400-e29b-41d4-a716-446655440000",
                      "id": "650e8400-e29b-41d4-a716-446655440001",
                      "name": "my-preset",
                      "slug": "my-preset",
                      "status": "active",
                      "status_updated_at": null,
                      "updated_at": "2026-04-20T10:00:00Z",
                      "workspace_id": "750e8400-e29b-41d4-a716-446655440002"
                    }
                  ],
                  "total_count": 1
                }
                """);
        assertThat(response.totalCount()).isEqualTo(1L);
        assertThat(response.presets()).hasSize(1);
        OpenRouterPreset preset = response.presets().get(0);
        assertThat(preset.id()).isEqualTo("650e8400-e29b-41d4-a716-446655440001");
        assertThat(preset.slug()).isEqualTo("my-preset");
        assertThat(preset.name()).isEqualTo("my-preset");
        assertThat(preset.status()).isEqualTo("active");
        assertThat(preset.description()).isNull();
        assertThat(preset.designatedVersionId()).isEqualTo("550e8400-e29b-41d4-a716-446655440000");
        assertThat(preset.designatedVersion()).isNull();
    }

    @Test
    void getResponseSurfacesTheDesignatedVersion() {
        OpenRouterPresetGetResponse response = getResponseOf("""
                {
                  "data": {
                    "created_at": "2026-04-20T10:00:00Z",
                    "creator_user_id": "user_2dHFtVWx2n56w6HkM0000000000",
                    "description": null,
                    "designated_version": {
                      "config": {"model": "openai/gpt-4o", "temperature": 0.7},
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "id": "550e8400-e29b-41d4-a716-446655440000",
                      "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                      "system_prompt": "You are a helpful assistant.",
                      "updated_at": "2026-04-20T10:00:00Z",
                      "version": 1
                    },
                    "designated_version_id": "550e8400-e29b-41d4-a716-446655440000",
                    "id": "650e8400-e29b-41d4-a716-446655440001",
                    "name": "my-preset",
                    "slug": "my-preset",
                    "status": "active",
                    "status_updated_at": null,
                    "updated_at": "2026-04-20T10:00:00Z",
                    "workspace_id": "750e8400-e29b-41d4-a716-446655440002"
                  }
                }
                """);
        OpenRouterPreset preset = response.preset();
        assertThat(preset).isNotNull();
        OpenRouterPresetVersion version = preset.designatedVersion();
        assertThat(version).isNotNull();
        assertThat(version.id()).isEqualTo("550e8400-e29b-41d4-a716-446655440000");
        assertThat(version.presetId()).isEqualTo("650e8400-e29b-41d4-a716-446655440001");
        assertThat(version.version()).isEqualTo(1);
        assertThat(version.systemPrompt()).isEqualTo("You are a helpful assistant.");
        assertThat(version.config().getDouble("temperature")).isEqualTo(0.7);
    }

    @Test
    void versionsListAndVersionGetSurfacesTheRecordedFixture() {
        OpenRouterPresetVersionsListResponse list = versionsListResponseOf("""
                {
                  "data": [
                    {
                      "config": {"model": "openai/gpt-4o"},
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "id": "550e8400-e29b-41d4-a716-446655440000",
                      "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                      "system_prompt": "You are a helpful assistant.",
                      "updated_at": "2026-04-20T10:00:00Z",
                      "version": 1
                    }
                  ],
                  "total_count": 1
                }
                """);
        assertThat(list.totalCount()).isEqualTo(1L);
        assertThat(list.versions()).hasSize(1);
        assertThat(list.versions().get(0).version()).isEqualTo(1);

        OpenRouterPresetVersionGetResponse single = versionGetResponseOf("""
                {
                  "data": {
                    "config": {"model": "openai/gpt-4o"},
                    "created_at": "2026-04-20T10:00:00Z",
                    "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                    "id": "550e8400-e29b-41d4-a716-446655440000",
                    "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                    "system_prompt": null,
                    "updated_at": "2026-04-20T10:00:00Z",
                    "version": 2
                  }
                }
                """);
        assertThat(single.version().version()).isEqualTo(2);
        assertThat(single.version().systemPrompt()).isNull();
    }

    @Test
    void upsertResponseSurfacesTheCreatedPreset() {
        OpenRouterPresetUpsertFromChatRequest request = client().presets()
                .upsertFromChat("my-preset")
                .body(client().chat().completion().model("openai/gpt-4o").addMessage("user", "Hi").build())
                .build();
        OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromChatRequest> response =
                request.createResponse("""
                {
                  "data": {
                    "created_at": "2026-04-20T10:00:00Z",
                    "creator_user_id": "user_2dHFtVWx2n56w6HkM0000000000",
                    "description": null,
                    "designated_version": {
                      "config": {"model": "openai/gpt-4o", "temperature": 0.7},
                      "created_at": "2026-04-20T10:00:00Z",
                      "creator_id": "user_2dHFtVWx2n56w6HkM0000000000",
                      "id": "550e8400-e29b-41d4-a716-446655440000",
                      "preset_id": "650e8400-e29b-41d4-a716-446655440001",
                      "system_prompt": "You are a helpful assistant.",
                      "updated_at": "2026-04-20T10:00:00Z",
                      "version": 3
                    },
                    "designated_version_id": "550e8400-e29b-41d4-a716-446655440000",
                    "id": "650e8400-e29b-41d4-a716-446655440001",
                    "name": "my-preset",
                    "slug": "my-preset",
                    "status": "active",
                    "status_updated_at": null,
                    "updated_at": "2026-04-20T10:00:00Z",
                    "workspace_id": "750e8400-e29b-41d4-a716-446655440002"
                  }
                }
                """);
        assertThat(response.preset()).isNotNull();
        assertThat(response.preset().slug()).isEqualTo("my-preset");
        assertThat(response.preset().designatedVersion().version()).isEqualTo(3);
    }

    @Test
    void responsesOnEmptyBodyReturnNullsAndEmptyLists() {
        assertThat(listResponseOf("{}").presets()).isEmpty();
        assertThat(listResponseOf("{}").totalCount()).isNull();
        assertThat(getResponseOf("{}").preset()).isNull();
        assertThat(versionsListResponseOf("{}").versions()).isEmpty();
        assertThat(versionGetResponseOf("{}").version()).isNull();
    }

    private OpenRouterPresetsListResponse listResponseOf(String json) {
        OpenRouterPresetsListRequest request = client().presets().list().build();
        return request.createResponse(json);
    }

    private OpenRouterPresetGetResponse getResponseOf(String json) {
        OpenRouterPresetGetRequest request = client().presets().get("my-preset").build();
        return request.createResponse(json);
    }

    private OpenRouterPresetVersionsListResponse versionsListResponseOf(String json) {
        OpenRouterPresetVersionsListRequest request = client().presets().versions("my-preset").build();
        return request.createResponse(json);
    }

    private OpenRouterPresetVersionGetResponse versionGetResponseOf(String json) {
        OpenRouterPresetVersionGetRequest request = client().presets().version("my-preset", "1").build();
        return request.createResponse(json);
    }
}
