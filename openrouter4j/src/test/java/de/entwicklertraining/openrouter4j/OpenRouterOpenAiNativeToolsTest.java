package de.entwicklertraining.openrouter4j;

import de.entwicklertraining.openrouter4j.chat.completion.OpenRouterChatCompletionRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Tests the OpenAI-native tool types and the web search shorthand at the
 * request-JSON level: exact emission per tool, required-field rejection,
 * presence and absence in the request body, and the verbatim escape hatch.
 */
class OpenRouterOpenAiNativeToolsTest {

    private OpenRouterChatCompletionRequest.Builder chatBuilder() {
        return new OpenRouterClient().chat().completion()
                .model("test/model")
                .addMessage("user", "Hello");
    }

    private OpenRouterResponsesRequest.Builder responsesBuilder() {
        return new OpenRouterClient().responses()
                .model("openai/gpt-4o")
                .input("hi");
    }

    // ------------------------------------------------------------------
    // Web search shorthand

    @Test
    void webSearchShorthandEmitsTypeOnlyWhenUnset() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder().build().toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type");
        assertThat(tool.getString("type")).isEqualTo("web_search_preview");
    }

    @Test
    void webSearchShorthandEmitsFlatFieldsNotParametersWrapper() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .type("web_search_preview_2025_03_11")
                .engine("exa")
                .maxResults(5)
                .maxTotalResults(50)
                .maxUses(3)
                .maxCharacters(2000)
                .mode("deep")
                .searchContextSize("medium")
                .allowedDomains(List.of("example.com"))
                .userLocation(OpenRouterWebSearchPlugin.UserLocation.builder()
                        .city("Cologne")
                        .country("DE")
                        .build())
                .xSearch(OpenRouterWebSearchServerTool.XSearchOptions.builder()
                        .allowedXHandles(List.of("openai"))
                        .enableImageUnderstanding(false)
                        .build())
                .build()
                .toJson();

        assertThat(tool.getString("type")).isEqualTo("web_search_preview_2025_03_11");
        assertThat(tool.getString("engine")).isEqualTo("exa");
        assertThat(tool.getInt("max_results")).isEqualTo(5);
        assertThat(tool.getInt("max_total_results")).isEqualTo(50);
        assertThat(tool.getInt("max_uses")).isEqualTo(3);
        assertThat(tool.getInt("max_characters")).isEqualTo(2000);
        assertThat(tool.getString("mode")).isEqualTo("deep");
        assertThat(tool.getString("search_context_size")).isEqualTo("medium");
        assertThat(tool.getJSONArray("allowed_domains").toList()).containsExactly("example.com");
        assertThat(tool.has("excluded_domains")).isFalse();
        assertThat(tool.has("parameters")).isFalse();
        JSONObject userLocation = tool.getJSONObject("user_location");
        assertThat(userLocation.getString("city")).isEqualTo("Cologne");
        assertThat(userLocation.getString("country")).isEqualTo("DE");
        JSONObject xSearch = tool.getJSONObject("x_search");
        assertThat(xSearch.getJSONArray("allowed_x_handles").toList()).containsExactly("openai");
        assertThat(xSearch.getBoolean("enable_image_understanding")).isFalse();
    }

    @Test
    void webSearchShorthandExcludedDomainsAreEmitted() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .excludedDomains(List.of("spam.example"))
                .build()
                .toJson();
        assertThat(tool.getJSONArray("excluded_domains").toList()).containsExactly("spam.example");
        assertThat(tool.has("allowed_domains")).isFalse();
        assertThat(tool.has("parameters")).isFalse();
    }

    @Test
    void webSearchShorthandEmitsBothDomainListsVerbatimWhenBothSet() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .allowedDomains(List.of("example.com"))
                .excludedDomains(List.of("spam.example"))
                .build()
                .toJson();
        assertThat(tool.getJSONArray("allowed_domains").toList()).containsExactly("example.com");
        assertThat(tool.getJSONArray("excluded_domains").toList()).containsExactly("spam.example");
    }

    @Test
    void webSearchShorthandEmptyDomainListsOmitTheFields() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .allowedDomains(List.of())
                .excludedDomains(List.of())
                .build()
                .toJson();
        assertThat(tool.has("allowed_domains")).isFalse();
        assertThat(tool.has("excluded_domains")).isFalse();
    }

    @Test
    void webSearchShorthandIsEmittedVerbatimNotConvertedByTheLibrary() {
        OpenRouterChatCompletionRequest request = chatBuilder()
                .addServerTool(OpenRouterServerTool.webSearchShorthand()
                        .searchContextSize("low")
                        .build())
                .build();
        JSONObject body = new JSONObject(request.getBody());
        JSONObject tool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("web_search_preview");
        assertThat(tool.getString("search_context_size")).isEqualTo("low");
        assertThat(tool.has("parameters")).isFalse();
    }

    @Test
    void webSearchShorthandOptionHatchPassesThroughAndRejectsType() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .option("parameters", new JSONObject().put("engine", "exa"))
                .option("future_key", "v")
                .build()
                .toJson();
        assertThat(tool.getJSONObject("parameters").getString("engine")).isEqualTo("exa");
        assertThat(tool.getString("future_key")).isEqualTo("v");

        assertThatThrownBy(() -> OpenRouterWebSearchShorthandTool.builder().option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void webSearchShorthandOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder()
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void webSearchShorthandCustomTypeIsAcceptedVerbatim() {
        JSONObject tool = OpenRouterWebSearchShorthandTool.builder("web_search_2025_08_26").build().toJson();
        assertThat(tool.getString("type")).isEqualTo("web_search_2025_08_26");
    }

    // ------------------------------------------------------------------
    // Custom tool (Responses-only)

    @Test
    void customToolTextFormEmitsNameAndTypeOnlyWhenUnset() {
        JSONObject tool = OpenRouterCustomTool.text("my_tool").toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type", "name");
        assertThat(tool.getString("type")).isEqualTo("custom");
        assertThat(tool.getString("name")).isEqualTo("my_tool");
        assertThat(tool.has("format")).isFalse();
        assertThat(tool.has("async")).isFalse();
    }

    @Test
    void customToolTwoArgTextFactoryEmitsDescription() {
        JSONObject tool = OpenRouterCustomTool.text("my_tool", "Does a thing").toJson();
        assertThat(tool.getString("name")).isEqualTo("my_tool");
        assertThat(tool.getString("description")).isEqualTo("Does a thing");
        assertThat(tool.has("format")).isFalse();
        assertThat(tool.has("async")).isFalse();
    }

    @Test
    void customToolTextFormatFormIsEmitted() {
        JSONObject tool = OpenRouterCustomTool.builder("my_tool")
                .description("Does a thing")
                .formatText()
                .async(true)
                .build()
                .toJson();
        assertThat(tool.getString("description")).isEqualTo("Does a thing");
        assertThat(tool.getJSONObject("format").toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "text"));
        assertThat(tool.getBoolean("async")).isTrue();
    }

    @Test
    void customToolGrammarFormatFormIsEmitted() {
        JSONObject tool = OpenRouterCustomTool.grammar("my_tool", "expr: \"a\"+", "lark").toJson();
        JSONObject format = tool.getJSONObject("format");
        assertThat(format.getString("type")).isEqualTo("grammar");
        assertThat(format.getString("definition")).isEqualTo("expr: \"a\"+");
        assertThat(format.getString("syntax")).isEqualTo("lark");
        assertThat(tool.has("description")).isFalse();
        assertThat(tool.has("async")).isFalse();
    }

    @Test
    void customToolAsyncFalseIsEmitted() {
        JSONObject tool = OpenRouterCustomTool.builder("my_tool").async(false).build().toJson();
        assertThat(tool.getBoolean("async")).isFalse();
    }

    @Test
    void customToolReplacesFormatFormOnSecondCall() {
        JSONObject tool = OpenRouterCustomTool.builder("my_tool")
                .formatGrammar("g", "regex")
                .formatText()
                .build()
                .toJson();
        assertThat(tool.getJSONObject("format").toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "text"));
    }

    @Test
    void customToolRejectsBlankNameAndOptionHatchOnTypedKeys() {
        assertThatThrownBy(() -> OpenRouterCustomTool.builder("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCustomTool.builder("n").option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCustomTool.builder("n").option("name", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCustomTool.grammar("n", "  ", "lark"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCustomTool.grammar("n", "g", "  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void customToolOptionHatchPassesThrough() {
        JSONObject tool = OpenRouterCustomTool.builder("my_tool")
                .option("future_key", 42)
                .build()
                .toJson();
        assertThat(tool.getInt("future_key")).isEqualTo(42);
    }

    @Test
    void customToolOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterCustomTool.builder("my_tool")
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void customToolLandsInTheResponsesToolsArray() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addTool(OpenRouterCustomTool.text("my_tool").toJson())
                .build();
        JSONObject body = new JSONObject(request.getBody());
        JSONObject tool = body.getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("custom");
        assertThat(tool.getString("name")).isEqualTo("my_tool");
    }

    @Test
    void customToolIsAbsentWhenNoToolIsAdded() {
        JSONObject body = new JSONObject(responsesBuilder().build().getBody());
        assertThat(body.has("tools")).isFalse();
    }

    // ------------------------------------------------------------------
    // MCP server tool

    @Test
    void mcpToolEmitsTypeAndServerLabelOnlyWhenUnset() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server").build().toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type", "server_label");
        assertThat(tool.getString("type")).isEqualTo("mcp");
        assertThat(tool.getString("server_label")).isEqualTo("my-server");
    }

    @Test
    void mcpToolEmitsOnlyConfiguredFields() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .serverUrl("https://example.com/mcp")
                .connectorId("connector_dropbox")
                .authorization("Bearer tok")
                .headers(Map.of("X-Custom", "v"))
                .serverDescription("My MCP server")
                .build()
                .toJson();
        assertThat(tool.getString("server_url")).isEqualTo("https://example.com/mcp");
        assertThat(tool.getString("connector_id")).isEqualTo("connector_dropbox");
        assertThat(tool.getString("authorization")).isEqualTo("Bearer tok");
        assertThat(tool.getJSONObject("headers").toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("X-Custom", "v"));
        assertThat(tool.getString("server_description")).isEqualTo("My MCP server");
        assertThat(tool.has("allowed_tools")).isFalse();
        assertThat(tool.has("require_approval")).isFalse();
    }

    @Test
    void mcpToolAllowedToolsArrayFormIsEmitted() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools("tool_a", "tool_b")
                .build()
                .toJson();
        assertThat(tool.getJSONArray("allowed_tools").toList()).containsExactly("tool_a", "tool_b");

        JSONObject viaList = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools(List.of("tool_a", "tool_b"))
                .build()
                .toJson();
        assertThat(viaList.getJSONArray("allowed_tools").toList()).containsExactly("tool_a", "tool_b");
    }

    @Test
    void mcpToolEmptyAllowedToolsAndHeadersClearAPreviouslySetValue() {
        JSONObject clearedList = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools("tool_a")
                .allowedTools(List.of())
                .build()
                .toJson();
        assertThat(clearedList.has("allowed_tools")).isFalse();

        JSONObject clearedVarargs = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools("tool_a")
                .allowedTools()
                .build()
                .toJson();
        assertThat(clearedVarargs.has("allowed_tools")).isFalse();

        JSONObject clearedHeaders = OpenRouterMcpServerTool.builder("my-server")
                .headers(Map.of("X-Custom", "v"))
                .headers(Map.of())
                .build()
                .toJson();
        assertThat(clearedHeaders.has("headers")).isFalse();
    }

    @Test
    void mcpToolOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void mcpToolEmptyAllowedToolsAndHeadersOmitTheFields() {
        JSONObject emptyList = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools(List.of())
                .build()
                .toJson();
        assertThat(emptyList.has("allowed_tools")).isFalse();

        JSONObject emptyVarargs = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools()
                .build()
                .toJson();
        assertThat(emptyVarargs.has("allowed_tools")).isFalse();

        JSONObject emptyHeaders = OpenRouterMcpServerTool.builder("my-server")
                .headers(Map.of())
                .build()
                .toJson();
        assertThat(emptyHeaders.has("headers")).isFalse();
    }

    @Test
    void mcpToolAllowedToolsObjectFormIsEmitted() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .allowedToolsObject(true, List.of("tool_a"))
                .build()
                .toJson();
        JSONObject allowed = tool.getJSONObject("allowed_tools");
        assertThat(allowed.getBoolean("read_only")).isTrue();
        assertThat(allowed.getJSONArray("tool_names").toList()).containsExactly("tool_a");
    }

    @Test
    void mcpToolAllowedToolsObjectPartialNullFormsOmitTheMissingPart() {
        JSONObject readOnlyOnly = OpenRouterMcpServerTool.builder("my-server")
                .allowedToolsObject(true, null)
                .build()
                .toJson();
        assertThat(readOnlyOnly.getJSONObject("allowed_tools").keySet()).containsExactlyInAnyOrder("read_only");

        JSONObject namesOnly = OpenRouterMcpServerTool.builder("my-server")
                .allowedToolsObject(null, List.of("t"))
                .build()
                .toJson();
        assertThat(namesOnly.getJSONObject("allowed_tools").keySet()).containsExactlyInAnyOrder("tool_names");

        JSONObject bothEmpty = OpenRouterMcpServerTool.builder("my-server")
                .allowedToolsObject(null, List.of())
                .build()
                .toJson();
        assertThat(bothEmpty.has("allowed_tools")).isFalse();
    }

    @Test
    void mcpToolAllowedToolsFormsReplaceEachOther() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .allowedTools("tool_a")
                .allowedToolsObject(false, List.of("tool_b"))
                .build()
                .toJson();
        assertThat(tool.getJSONObject("allowed_tools").getBoolean("read_only")).isFalse();

        JSONObject backToArray = OpenRouterMcpServerTool.builder("my-server")
                .allowedToolsObject(true, List.of("tool_b"))
                .allowedTools("tool_a")
                .build()
                .toJson();
        assertThat(backToArray.getJSONArray("allowed_tools").toList()).containsExactly("tool_a");
    }

    @Test
    void mcpToolRequireApprovalFormsAreEmitted() {
        JSONObject stringForm = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval("always")
                .build()
                .toJson();
        assertThat(stringForm.getString("require_approval")).isEqualTo("always");

        JSONObject objectForm = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval(true, List.of("tool_a"))
                .build()
                .toJson();
        JSONObject approval = objectForm.getJSONObject("require_approval");
        assertThat(approval.getJSONObject("always").getJSONArray("tool_names").toList())
                .containsExactly("tool_a");

        JSONObject verbatimInput = new JSONObject().put("never", new JSONObject());
        JSONObject verbatim = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval(verbatimInput)
                .build()
                .toJson();
        assertThat(verbatim.getJSONObject("require_approval").toMap()).isEqualTo(verbatimInput.toMap());
    }

    @Test
    void mcpToolRequireApprovalNeverVariantAndEmptyToolNamesAreEmitted() {
        JSONObject neverForm = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval(false, List.of("tool_a"))
                .build()
                .toJson();
        assertThat(neverForm.getJSONObject("require_approval").getJSONObject("never")
                .getJSONArray("tool_names").toList()).containsExactly("tool_a");

        JSONObject allTools = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval(true, List.of())
                .build()
                .toJson();
        JSONObject always = allTools.getJSONObject("require_approval").getJSONObject("always");
        assertThat(always.has("tool_names")).isFalse();
    }

    @Test
    void mcpToolRequireApprovalNullUnsetsAPreviouslySetValue() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .requireApproval("always")
                .requireApproval((JSONObject) null)
                .build()
                .toJson();
        assertThat(tool.has("require_approval")).isFalse();
    }

    @Test
    void mcpToolRejectsBlankServerLabelAndOptionHatchOnTypedKeys() {
        assertThatThrownBy(() -> OpenRouterMcpServerTool.builder("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterMcpServerTool.builder("s").option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterMcpServerTool.builder("s").option("server_label", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void mcpToolOptionHatchPassesThrough() {
        JSONObject tool = OpenRouterMcpServerTool.builder("my-server")
                .option("future_key", "v")
                .build()
                .toJson();
        assertThat(tool.getString("future_key")).isEqualTo("v");
    }

    @Test
    void mcpToolLandsInTheResponsesToolsArray() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addTool(OpenRouterMcpServerTool.builder("my-server")
                        .serverUrl("https://example.com/mcp")
                        .build()
                        .toJson())
                .build();
        JSONObject tool = new JSONObject(request.getBody()).getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("mcp");
        assertThat(tool.getString("server_label")).isEqualTo("my-server");
        assertThat(tool.getString("server_url")).isEqualTo("https://example.com/mcp");
    }

    // ------------------------------------------------------------------
    // Code interpreter

    @Test
    void codeInterpreterStringContainerFormIsEmitted() {
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                .container("auto")
                .build()
                .toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type", "container");
        assertThat(tool.getString("type")).isEqualTo("code_interpreter");
        assertThat(tool.getString("container")).isEqualTo("auto");
    }

    @Test
    void codeInterpreterAutoContainerObjectFormIsEmitted() {
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto(List.of("or_file_1"), "4g")
                .build()
                .toJson();
        JSONObject container = tool.getJSONObject("container");
        assertThat(container.getString("type")).isEqualTo("auto");
        assertThat(container.getJSONArray("file_ids").toList()).containsExactly("or_file_1");
        assertThat(container.getString("memory_limit")).isEqualTo("4g");
    }

    @Test
    void codeInterpreterAutoContainerWithoutOptionsEmitsTypeOnly() {
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder().containerAuto().build().toJson();
        JSONObject container = tool.getJSONObject("container");
        assertThat(container.keySet()).containsExactlyInAnyOrder("type");
        assertThat(container.getString("type")).isEqualTo("auto");
        assertThat(container.has("memory_limit")).isFalse();
    }

    @Test
    void codeInterpreterMemoryLimitEnumIsPinnedAndNullEmitsJsonNull() {
        for (String limit : List.of("1g", "4g", "16g", "64g")) {
            JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                    .containerAuto(null, limit)
                    .build()
                    .toJson();
            assertThat(tool.getJSONObject("container").getString("memory_limit")).isEqualTo(limit);
        }

        JSONObject explicitNull = OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto(null, null)
                .build()
                .toJson();
        JSONObject container = explicitNull.getJSONObject("container");
        assertThat(container.has("memory_limit")).isTrue();
        assertThat(container.isNull("memory_limit")).isTrue();

        JSONObject omitted = OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto(List.of("or_file_1"))
                .build()
                .toJson();
        assertThat(omitted.getJSONObject("container").has("memory_limit")).isFalse();
        assertThat(omitted.getJSONObject("container").getJSONArray("file_ids").toList())
                .containsExactly("or_file_1");
    }

    @Test
    void codeInterpreterVerbatimContainerObjectIsEmitted() {
        JSONObject container = new JSONObject().put("type", "auto").put("memory_limit", JSONObject.NULL);
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                .container(container)
                .build()
                .toJson();
        assertThat(tool.getJSONObject("container").getString("type")).isEqualTo("auto");
        assertThat(tool.getJSONObject("container").isNull("memory_limit")).isTrue();
    }

    @Test
    void codeInterpreterRejectsMissingOrInvalidContainerAndOptionHatchOnTypedKeys() {
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder().build())
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder().container("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto(null, "8g"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto(null, "63g"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder()
                .container("auto")
                .option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterCodeInterpreterServerTool.builder()
                .container("auto")
                .option("container", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void codeInterpreterOptionHatchPassesThrough() {
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                .container("auto")
                .option("future_key", 1)
                .build()
                .toJson();
        assertThat(tool.getInt("future_key")).isEqualTo(1);
    }

    @Test
    void codeInterpreterOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterCodeInterpreterServerTool.builder()
                .container("auto")
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void codeInterpreterContainerFormsReplaceEachOther() {
        JSONObject autoWins = OpenRouterCodeInterpreterServerTool.builder()
                .container("con_x")
                .containerAuto()
                .build()
                .toJson();
        assertThat(autoWins.getJSONObject("container").getString("type")).isEqualTo("auto");

        JSONObject stringWins = OpenRouterCodeInterpreterServerTool.builder()
                .containerAuto()
                .container("con_x")
                .build()
                .toJson();
        assertThat(stringWins.getString("container")).isEqualTo("con_x");
    }

    @Test
    void codeInterpreterLandsInTheResponsesToolsArray() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addTool(OpenRouterCodeInterpreterServerTool.builder().containerAuto().build().toJson())
                .build();
        JSONObject tool = new JSONObject(request.getBody()).getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("code_interpreter");
        assertThat(tool.getJSONObject("container").getString("type")).isEqualTo("auto");
    }

    // ------------------------------------------------------------------
    // Computer use

    @Test
    void computerUseEmitsAllThreeRequiredFields() {
        JSONObject tool = OpenRouterComputerUseServerTool.builder(1024, 768, "linux").build().toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type", "display_width", "display_height", "environment");
        assertThat(tool.getString("type")).isEqualTo("computer_use_preview");
        assertThat(tool.getInt("display_width")).isEqualTo(1024);
        assertThat(tool.getInt("display_height")).isEqualTo(768);
        assertThat(tool.getString("environment")).isEqualTo("linux");
    }

    @Test
    void computerUseRejectsMissingRequiredFieldsAndNonPositiveSizes() {
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder().build())
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder()
                .displayWidth(1024)
                .displayHeight(768)
                .build())
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder().displayWidth(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder().displayHeight(-1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder().environment("  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void computerUseRejectsOptionHatchOnTypedKeysAndPassesExtras() {
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder()
                .option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder()
                .option("display_width", 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder()
                .option("display_height", 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterComputerUseServerTool.builder()
                .option("environment", "linux"))
                .isInstanceOf(IllegalArgumentException.class);
        JSONObject tool = OpenRouterComputerUseServerTool.builder(1, 1, "browser")
                .option("future_key", true)
                .build()
                .toJson();
        assertThat(tool.getBoolean("future_key")).isTrue();
    }

    @Test
    void computerUseOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterComputerUseServerTool.builder(1, 1, "linux")
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void computerUseLandsInTheResponsesToolsArray() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addTool(OpenRouterComputerUseServerTool.builder(800, 600, "browser").build().toJson())
                .build();
        JSONObject tool = new JSONObject(request.getBody()).getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("computer_use_preview");
        assertThat(tool.getString("environment")).isEqualTo("browser");
    }

    // ------------------------------------------------------------------
    // File search

    @Test
    void fileSearchEmitsVectorStoreIdsOnlyWhenUnset() {
        JSONObject tool = OpenRouterFileSearchServerTool.builder("vs_abc").build().toJson();
        assertThat(tool.keySet()).containsExactlyInAnyOrder("type", "vector_store_ids");
        assertThat(tool.getString("type")).isEqualTo("file_search");
        assertThat(tool.getJSONArray("vector_store_ids").toList()).containsExactly("vs_abc");
    }

    @Test
    void fileSearchEmitsComparisonFilterAndRankingOptions() {
        JSONObject tool = OpenRouterFileSearchServerTool.builder(List.of("vs_a", "vs_b"))
                .maxNumResults(5)
                .filter("author", "eq", "Alice")
                .ranker("default-2024-11-15")
                .scoreThreshold(0.5)
                .build()
                .toJson();
        assertThat(tool.getJSONArray("vector_store_ids").toList()).containsExactly("vs_a", "vs_b");
        assertThat(tool.getInt("max_num_results")).isEqualTo(5);
        JSONObject filter = tool.getJSONObject("filters");
        assertThat(filter.toMap()).containsExactlyInAnyOrderEntriesOf(
                Map.of("key", "author", "type", "eq", "value", "Alice"));
        JSONObject ranking = tool.getJSONObject("ranking_options");
        assertThat(ranking.getString("ranker")).isEqualTo("default-2024-11-15");
        assertThat(ranking.getDouble("score_threshold")).isEqualTo(0.5);
    }

    @Test
    void fileSearchFilterAcceptsArrayValuesAndCompoundFilterEscapeHatch() {
        JSONObject arrayFilter = OpenRouterFileSearchServerTool.builder("vs")
                .filter("tag", "in", List.of("a", "b"))
                .build()
                .toJson();
        assertThat(arrayFilter.getJSONObject("filters").getJSONArray("value").toList())
                .containsExactly("a", "b");

        JSONObject compound = new JSONObject()
                .put("type", "and")
                .put("filters", new JSONArray()
                        .put(new JSONObject().put("key", "k").put("type", "eq").put("value", "v")));
        JSONObject compoundTool = OpenRouterFileSearchServerTool.builder("vs")
                .filters(compound)
                .build()
                .toJson();
        assertThat(compoundTool.getJSONObject("filters").toMap()).isEqualTo(compound.toMap());
        assertThat(compoundTool.getJSONObject("filters").getJSONArray("filters").getJSONObject(0)
                .getString("key")).isEqualTo("k");
    }

    @Test
    void fileSearchFilterFormsReplaceEachOtherAndNullUnsets() {
        JSONObject compound = new JSONObject().put("type", "or").put("filters", new JSONArray());
        JSONObject compoundWins = OpenRouterFileSearchServerTool.builder("vs")
                .filter("k", "eq", "v")
                .filters(compound)
                .build()
                .toJson();
        assertThat(compoundWins.getJSONObject("filters").toMap()).isEqualTo(compound.toMap());

        JSONObject comparisonWins = OpenRouterFileSearchServerTool.builder("vs")
                .filters(compound)
                .filter("k", "eq", "v")
                .build()
                .toJson();
        assertThat(comparisonWins.getJSONObject("filters").toMap()).containsExactlyInAnyOrderEntriesOf(
                Map.of("key", "k", "type", "eq", "value", "v"));

        JSONObject unset = OpenRouterFileSearchServerTool.builder("vs")
                .filters(compound)
                .filters(null)
                .build()
                .toJson();
        assertThat(unset.has("filters")).isFalse();
    }

    @Test
    void fileSearchRankingOptionsPartialStatesAreEmitted() {
        JSONObject rankerOnly = OpenRouterFileSearchServerTool.builder("vs")
                .ranker("auto")
                .build()
                .toJson();
        assertThat(rankerOnly.getJSONObject("ranking_options").keySet()).containsExactlyInAnyOrder("ranker");

        JSONObject scoreOnly = OpenRouterFileSearchServerTool.builder("vs")
                .scoreThreshold(0.5)
                .build()
                .toJson();
        assertThat(scoreOnly.getJSONObject("ranking_options").keySet())
                .containsExactlyInAnyOrder("score_threshold");
    }

    @Test
    void fileSearchRejectsEmptyOrBlankVectorStoreIdsAndOptionHatchOnTypedKeys() {
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("vs").filter("  ", "eq", "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("vs").filter("k", "  ", "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("vs").ranker("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("vs").option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterFileSearchServerTool.builder("vs").option("vector_store_ids", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void fileSearchOptionHatchPassesThroughAndLandsInTheResponsesToolsArray() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addTool(OpenRouterFileSearchServerTool.builder("vs_abc")
                        .option("future_key", "v")
                        .build()
                        .toJson())
                .build();
        JSONObject tool = new JSONObject(request.getBody()).getJSONArray("tools").getJSONObject(0);
        assertThat(tool.getString("type")).isEqualTo("file_search");
        assertThat(tool.getString("future_key")).isEqualTo("v");
    }

    @Test
    void fileSearchOptionHatchNullEmitsJsonNull() {
        JSONObject tool = OpenRouterFileSearchServerTool.builder("vs")
                .option("future_key", null)
                .build()
                .toJson();
        assertThat(tool.has("future_key")).isTrue();
        assertThat(tool.isNull("future_key")).isTrue();
    }

    @Test
    void allNewToolsShareTheToolsArrayWithFunctionTools() {
        OpenRouterResponsesRequest request = responsesBuilder()
                .addFunctionTool("get_weather", "desc", new JSONObject("{\"type\":\"object\"}"))
                .addTool(OpenRouterCustomTool.text("custom_one").toJson())
                .addTool(OpenRouterMcpServerTool.builder("srv").build().toJson())
                .addTool(OpenRouterCodeInterpreterServerTool.builder().containerAuto().build().toJson())
                .addTool(OpenRouterComputerUseServerTool.builder(1, 1, "linux").build().toJson())
                .addTool(OpenRouterFileSearchServerTool.builder("vs").build().toJson())
                .addTool(OpenRouterNamespaceTool.builder("multi_agent_v1", "Sub-agent tools")
                        .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.of("spawn_agent"))
                        .build()
                        .toJson())
                .build();
        JSONArray tools = new JSONObject(request.getBody()).getJSONArray("tools");
        assertThat(tools.length()).isEqualTo(7);
        assertThat(tools.getJSONObject(0).getString("name")).isEqualTo("get_weather");
        assertThat(tools.getJSONObject(1).getString("type")).isEqualTo("custom");
        assertThat(tools.getJSONObject(2).getString("type")).isEqualTo("mcp");
        assertThat(tools.getJSONObject(3).getString("type")).isEqualTo("code_interpreter");
        assertThat(tools.getJSONObject(4).getString("type")).isEqualTo("computer_use_preview");
        assertThat(tools.getJSONObject(5).getString("type")).isEqualTo("file_search");
        assertThat(tools.getJSONObject(6).getString("type")).isEqualTo("namespace");
    }

    // ------------------------------------------------------------------
    // Namespace tool (Responses-only)

    @Test
    void namespaceToolMinimalFormEmitsRequiredFourKeysWithFlatFunctionChild() {
        OpenRouterNamespaceTool ns = OpenRouterNamespaceTool.builder("multi_agent_v1")
                .description("Tools for spawning and managing sub-agents.")
                .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.of("spawn_agent"))
                .build();

        assertThat(ns.type()).isEqualTo("namespace");
        assertThat(ns.name()).isEqualTo("multi_agent_v1");
        assertThat(ns.description()).isEqualTo("Tools for spawning and managing sub-agents.");
        assertThat(ns.tools()).hasSize(1);
        assertThat(OpenRouterServerTool.class.isAssignableFrom(OpenRouterNamespaceTool.class)).isFalse();

        JSONObject json = ns.toJson();
        assertThat(json.keySet()).containsExactlyInAnyOrder("type", "name", "description", "tools");
        assertThat(json.getString("type")).isEqualTo("namespace");
        assertThat(json.getString("name")).isEqualTo("multi_agent_v1");
        assertThat(json.getString("description")).isEqualTo("Tools for spawning and managing sub-agents.");

        JSONArray childTools = json.getJSONArray("tools");
        assertThat(childTools.length()).isEqualTo(1);
        JSONObject child = childTools.getJSONObject(0);
        // Flat child shape - no "function" wrapper
        assertThat(child.keySet()).containsExactlyInAnyOrder("type", "name");
        assertThat(child.getString("type")).isEqualTo("function");
        assertThat(child.getString("name")).isEqualTo("spawn_agent");
        assertThat(child.has("function")).isFalse();
    }

    @Test
    void namespaceFunctionToolFullAndFalseBooleanFieldsEmitAndUnsetCleanly() {
        JSONObject params = new JSONObject()
                .put("type", "object")
                .put("properties", new JSONObject().put("task", new JSONObject().put("type", "string")));
        JSONObject outSchema = new JSONObject()
                .put("type", "object")
                .put("properties", new JSONObject().put("agent_id", new JSONObject().put("type", "string")));

        OpenRouterNamespaceTool.FunctionTool full = OpenRouterNamespaceTool.FunctionTool.builder("spawn_agent")
                .description("Spawn a sub-agent")
                .parameters(params)
                .strict(true)
                .async(true)
                .deferLoading(true)
                .allowedCallers("direct", "programmatic")
                .addAllowedCaller("custom_caller")
                .outputSchema(outSchema)
                .option("future_child_flag", "yes")
                .build();

        assertThat(full.type()).isEqualTo("function");
        assertThat(full.name()).isEqualTo("spawn_agent");
        assertThat(full.description()).isEqualTo("Spawn a sub-agent");
        assertThat(full.parameters().toMap()).isEqualTo(params.toMap());
        assertThat(full.strict()).isTrue();
        assertThat(full.async()).isTrue();
        assertThat(full.deferLoading()).isTrue();
        assertThat(full.allowedCallers()).containsExactly("direct", "programmatic", "custom_caller");
        assertThat(full.outputSchema().toMap()).isEqualTo(outSchema.toMap());

        JSONObject fullJson = full.toJson();
        assertThat(fullJson.keySet()).containsExactlyInAnyOrder(
                "type", "name", "description", "parameters", "strict", "async",
                "defer_loading", "allowed_callers", "output_schema", "future_child_flag");
        assertThat(fullJson.getBoolean("strict")).isTrue();
        assertThat(fullJson.getBoolean("async")).isTrue();
        assertThat(fullJson.getBoolean("defer_loading")).isTrue();
        assertThat(fullJson.getJSONArray("allowed_callers").toList())
                .containsExactly("direct", "programmatic", "custom_caller");
        assertThat(fullJson.getJSONObject("parameters").toMap()).isEqualTo(params.toMap());
        assertThat(fullJson.getJSONObject("output_schema").toMap()).isEqualTo(outSchema.toMap());
        assertThat(fullJson.getString("future_child_flag")).isEqualTo("yes");

        // false is a set option and is emitted on strict, async, defer_loading
        OpenRouterNamespaceTool.FunctionTool falseBooleans =
                OpenRouterNamespaceTool.FunctionTool.builder("check_status")
                        .strict(false)
                        .async(false)
                        .deferLoading(false)
                        .build();
        JSONObject falseJson = falseBooleans.toJson();
        assertThat(falseJson.keySet()).containsExactlyInAnyOrder(
                "type", "name", "strict", "async", "defer_loading");
        assertThat(falseJson.getBoolean("strict")).isFalse();
        assertThat(falseJson.getBoolean("async")).isFalse();
        assertThat(falseJson.getBoolean("defer_loading")).isFalse();

        // Set-then-null / empty unsets every optional field back to minimal {"type":"function","name":...}
        OpenRouterNamespaceTool.FunctionTool unsetAll =
                OpenRouterNamespaceTool.FunctionTool.builder("reset_agent")
                        .description("desc")
                        .description(null)
                        .parameters(params)
                        .parameters(null)
                        .strict(true)
                        .strict(null)
                        .async(true)
                        .async(null)
                        .deferLoading(true)
                        .deferLoading(null)
                        .allowedCallers("direct")
                        .allowedCallers((List<String>) null)
                        .allowedCallers("programmatic")
                        .allowedCallers((String[]) null)
                        .allowedCallers("direct")
                        .allowedCallers()
                        .outputSchema(outSchema)
                        .outputSchema(null)
                        .build();
        assertThat(unsetAll.toJson().keySet()).containsExactlyInAnyOrder("type", "name");
        assertThat(unsetAll.description()).isNull();
        assertThat(unsetAll.parameters()).isNull();
        assertThat(unsetAll.strict()).isNull();
        assertThat(unsetAll.async()).isNull();
        assertThat(unsetAll.deferLoading()).isNull();
        assertThat(unsetAll.allowedCallers()).isEmpty();
        assertThat(unsetAll.outputSchema()).isNull();
    }

    @Test
    void namespaceToolCombinesFunctionToolsCustomToolsAdaptedDefinitionsAndRawChildren() {
        OpenRouterToolDefinition chatDef = OpenRouterToolDefinition.builder("lookup_agent")
                .description("Look up an agent by id")
                .parameter("id", OpenRouterJsonSchema.stringSchema("Agent id"), true)
                .strict(true)
                .deferLoading(true)
                .cacheControl("5m")
                .build();

        JSONObject rawChild = new JSONObject()
                .put("type", "function")
                .put("name", "raw_helper")
                .put("description", "Added via addToolRaw");

        OpenRouterNamespaceTool ns = OpenRouterNamespaceTool.builder(
                        "agent_suite", "Grouped tools for agent orchestration")
                .addFunctionTool("ping_agent", "Ping an agent",
                        new JSONObject().put("type", "object"))
                .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.from(chatDef))
                .addCustomTool(OpenRouterCustomTool.grammar("emit_plan", "plan: \"STEP\"+", "lark"))
                .addToolRaw(rawChild)
                .build();

        JSONArray children = ns.toJson().getJSONArray("tools");
        assertThat(children.length()).isEqualTo(4);

        // 1: convenience 3-arg addFunctionTool
        assertThat(children.getJSONObject(0).getString("type")).isEqualTo("function");
        assertThat(children.getJSONObject(0).getString("name")).isEqualTo("ping_agent");
        assertThat(children.getJSONObject(0).getString("description")).isEqualTo("Ping an agent");

        // 2: adapted from OpenRouterToolDefinition - flat shape, no "function" wrapper, no cache_control
        JSONObject adapted = children.getJSONObject(1);
        assertThat(adapted.keySet()).containsExactlyInAnyOrder(
                "type", "name", "description", "parameters", "strict", "defer_loading");
        assertThat(adapted.getString("name")).isEqualTo("lookup_agent");
        assertThat(adapted.getBoolean("strict")).isTrue();
        assertThat(adapted.getBoolean("defer_loading")).isTrue();
        assertThat(adapted.has("function")).isFalse();
        assertThat(adapted.has("cache_control")).isFalse();

        // 3: OpenRouterCustomTool child
        JSONObject custom = children.getJSONObject(2);
        assertThat(custom.getString("type")).isEqualTo("custom");
        assertThat(custom.getString("name")).isEqualTo("emit_plan");
        assertThat(custom.getJSONObject("format").getString("type")).isEqualTo("grammar");

        // 4: verbatim raw child
        assertThat(children.getJSONObject(3).getString("name")).isEqualTo("raw_helper");
    }

    @Test
    void namespaceToolToolsRawReplacesAndClearsAndDetachedCopiesPreventMutation() {
        JSONObject callerParams = new JSONObject().put("type", "object");
        JSONObject callerOutput = new JSONObject().put("type", "object");
        JSONObject callerChildOption = new JSONObject().put("nested", "v1");

        OpenRouterNamespaceTool.FunctionTool.Builder fnBuilder =
                OpenRouterNamespaceTool.FunctionTool.builder("fn_one")
                        .parameters(callerParams)
                        .outputSchema(callerOutput)
                        .option("ext", callerChildOption);
        // Mutating caller objects before build() must not affect the built FunctionTool
        callerParams.put("mutated", true);
        callerOutput.put("mutated", true);
        callerChildOption.put("nested", "mutated");

        OpenRouterNamespaceTool.FunctionTool fn = fnBuilder.build();
        // Mutating returned accessors must not affect the FunctionTool either
        fn.parameters().put("after_build", true);
        fn.outputSchema().put("after_build", true);
        assertThat(fn.toJson().getJSONObject("parameters").has("mutated")).isFalse();
        assertThat(fn.toJson().getJSONObject("parameters").has("after_build")).isFalse();
        assertThat(fn.toJson().getJSONObject("output_schema").has("mutated")).isFalse();
        assertThat(fn.toJson().getJSONObject("output_schema").has("after_build")).isFalse();
        assertThat(fn.toJson().getJSONObject("ext").getString("nested")).isEqualTo("v1");

        // toolsRaw replaces previously added children; mutating raw template after addToolRaw/toolsRaw is a no-op
        JSONObject raw1 = new JSONObject().put("type", "function").put("name", "first");
        JSONObject raw2 = new JSONObject().put("type", "function").put("name", "second");
        JSONObject nsOptionObj = new JSONObject().put("k", "v");

        OpenRouterNamespaceTool.Builder nsBuilder = OpenRouterNamespaceTool.builder("ns", "desc")
                .addToolRaw(raw1)
                .toolsRaw(List.of(raw2))
                .option("extra_obj", nsOptionObj)
                .option("extra_null", null);
        raw1.put("name", "mutated1");
        raw2.put("name", "mutated2");
        nsOptionObj.put("k", "mutated");

        OpenRouterNamespaceTool built = nsBuilder.build();
        built.tools().get(0).put("name", "mutated_via_accessor");

        JSONObject builtJson = built.toJson();
        assertThat(builtJson.getJSONArray("tools").length()).isEqualTo(1);
        assertThat(builtJson.getJSONArray("tools").getJSONObject(0).getString("name")).isEqualTo("second");
        assertThat(builtJson.getJSONObject("extra_obj").getString("k")).isEqualTo("v");
        assertThat(builtJson.isNull("extra_null")).isTrue();
    }

    @Test
    void namespaceToolValidatesRequiredFieldsAndGuardsLoudly() {
        // Missing/blank name or description or empty tools rejected loudly
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("   "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns")
                .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.of("fn"))
                .build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("description");
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "   ")
                .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.of("fn"))
                .build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("description");
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "Valid description").build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("child tool");
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "Valid description")
                .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.of("fn"))
                .toolsRaw(List.of())
                .build())
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("child tool");

        // Escape-hatch satisfaction of description and tools
        OpenRouterNamespaceTool viaOption = OpenRouterNamespaceTool.builder("ns")
                .option("description", "From option")
                .option("tools", new JSONArray().put(new JSONObject().put("type", "function").put("name", "f")))
                .build();
        assertThat(viaOption.toJson().getString("description")).isEqualTo("From option");
        assertThat(viaOption.toJson().getJSONArray("tools").length()).isEqualTo(1);

        // Null/typed-key guards on NamespaceTool.Builder and FunctionTool.Builder
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d")
                .addFunctionTool((OpenRouterNamespaceTool.FunctionTool) null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d").addCustomTool(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d").addToolRaw(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d")
                .toolsRaw(java.util.Collections.singletonList(null)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d").option(null, "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d").option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.builder("ns", "d").option("name", "x"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.from(null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("f").allowedCallers("direct", ""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("f").addAllowedCaller("  "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("f").option(null, "v"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("f").option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNamespaceTool.FunctionTool.builder("f").option("name", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void namespaceToolLandsInTheResponsesToolsArrayAndIsAbsentWhenNotAdded() {
        OpenRouterResponsesRequest withNamespace = responsesBuilder()
                .addTool(OpenRouterNamespaceTool.builder(
                                "multi_agent_v1", "Tools for spawning and managing sub-agents.")
                        .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.builder("spawn_agent")
                                .description("Spawn a sub-agent")
                                .async(true)
                                .allowedCallers("direct", "programmatic")
                                .build())
                        .addCustomTool(OpenRouterCustomTool.text("emit_note", "Freeform note"))
                        .build()
                        .toJson())
                .build();

        JSONObject body = new JSONObject(withNamespace.getBody());
        JSONArray tools = body.getJSONArray("tools");
        assertThat(tools.length()).isEqualTo(1);
        JSONObject ns = tools.getJSONObject(0);
        assertThat(ns.getString("type")).isEqualTo("namespace");
        assertThat(ns.getString("name")).isEqualTo("multi_agent_v1");
        assertThat(ns.getString("description")).isEqualTo("Tools for spawning and managing sub-agents.");
        assertThat(ns.getJSONArray("tools").length()).isEqualTo(2);
        assertThat(ns.getJSONArray("tools").getJSONObject(0).getBoolean("async")).isTrue();
        assertThat(ns.getJSONArray("tools").getJSONObject(1).getString("type")).isEqualTo("custom");

        // Absence when not added
        JSONObject bareBody = new JSONObject(responsesBuilder().build().getBody());
        assertThat(bareBody.has("tools")).isFalse();
    }

    // ------------------------------------------------------------------
    // OpenAI-native bare tool forms: local_shell, shell, apply_patch, image_generation

    @Test
    void bareNativeToolsEmitExactSingleKeyBodiesAndSupportEscapeHatch() {
        OpenRouterLocalShellTool localShell = OpenRouterLocalShellTool.of();
        assertThat(localShell.type()).isEqualTo("local_shell");
        assertThat(localShell.toJson().toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "local_shell"));

        OpenRouterNativeShellTool shell = OpenRouterNativeShellTool.of();
        assertThat(shell.type()).isEqualTo("shell");
        assertThat(shell.toJson().toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "shell"));

        OpenRouterNativeApplyPatchTool applyPatch = OpenRouterNativeApplyPatchTool.of();
        assertThat(applyPatch.type()).isEqualTo("apply_patch");
        assertThat(applyPatch.toJson().toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "apply_patch"));

        // Responses-only posture: deliberately not OpenRouterServerTool
        assertThat(localShell).isNotInstanceOf(OpenRouterServerTool.class);
        assertThat(shell).isNotInstanceOf(OpenRouterServerTool.class);
        assertThat(applyPatch).isNotInstanceOf(OpenRouterServerTool.class);

        // Escape hatch with detached JSONObject/JSONArray copies and reserved "type" rejection on all three
        JSONObject nestedObj = new JSONObject().put("k", "v");
        JSONArray localArr = new JSONArray().put(1);
        OpenRouterLocalShellTool localWithOpt = OpenRouterLocalShellTool.builder()
                .option("extra_obj", nestedObj)
                .option("extra_arr", localArr)
                .option("nullable", null)
                .build();
        nestedObj.put("k", "mutated");
        localArr.put(2);
        JSONObject localWithOptJson = localWithOpt.toJson();
        assertThat(localWithOptJson.getJSONObject("extra_obj").getString("k")).isEqualTo("v");
        assertThat(localWithOptJson.getJSONArray("extra_arr").toList()).containsExactly(1);
        assertThat(localWithOptJson.isNull("nullable")).isTrue();

        JSONArray shellArr = new JSONArray().put(1);
        OpenRouterNativeShellTool shellWithOpt = OpenRouterNativeShellTool.builder()
                .option("future", shellArr)
                .option("n", null)
                .build();
        shellArr.put(2);
        JSONObject shellWithOptJson = shellWithOpt.toJson();
        assertThat(shellWithOptJson.keySet()).containsExactlyInAnyOrder("type", "future", "n");
        assertThat(shellWithOptJson.getString("type")).isEqualTo("shell");
        assertThat(shellWithOptJson.getJSONArray("future").toList()).containsExactly(1);
        assertThat(shellWithOptJson.isNull("n")).isTrue();

        JSONArray patchArr = new JSONArray().put(1);
        OpenRouterNativeApplyPatchTool patchWithOpt = OpenRouterNativeApplyPatchTool.builder()
                .option("future", patchArr)
                .option("n", null)
                .build();
        patchArr.put(2);
        JSONObject patchWithOptJson = patchWithOpt.toJson();
        assertThat(patchWithOptJson.keySet()).containsExactlyInAnyOrder("type", "future", "n");
        assertThat(patchWithOptJson.getString("type")).isEqualTo("apply_patch");
        assertThat(patchWithOptJson.getJSONArray("future").toList()).containsExactly(1);
        assertThat(patchWithOptJson.isNull("n")).isTrue();

        // Nested mutation of a toJson() result does not leak into subsequent toJson() calls
        localWithOpt.toJson().getJSONObject("extra_obj").put("k", "leaked");
        localWithOpt.toJson().getJSONArray("extra_arr").put(99);
        assertThat(localWithOpt.toJson().getJSONObject("extra_obj").getString("k")).isEqualTo("v");
        assertThat(localWithOpt.toJson().getJSONArray("extra_arr").toList()).containsExactly(1);

        shellWithOpt.toJson().getJSONArray("future").put(99);
        assertThat(shellWithOpt.toJson().getJSONArray("future").toList()).containsExactly(1);

        patchWithOpt.toJson().getJSONArray("future").put(99);
        assertThat(patchWithOpt.toJson().getJSONArray("future").toList()).containsExactly(1);

        // Builder reuse after build() does not mutate an already-built tool
        OpenRouterLocalShellTool.Builder localReusable = OpenRouterLocalShellTool.builder().option("a", 1);
        OpenRouterLocalShellTool localSnapshot = localReusable.build();
        localReusable.option("b", 2);
        assertThat(localSnapshot.toJson().keySet()).containsExactlyInAnyOrder("type", "a");

        OpenRouterNativeShellTool.Builder shellReusable = OpenRouterNativeShellTool.builder().option("a", 1);
        OpenRouterNativeShellTool shellSnapshot = shellReusable.build();
        shellReusable.option("b", 2);
        assertThat(shellSnapshot.toJson().keySet()).containsExactlyInAnyOrder("type", "a");

        OpenRouterNativeApplyPatchTool.Builder patchReusable = OpenRouterNativeApplyPatchTool.builder().option("a", 1);
        OpenRouterNativeApplyPatchTool patchSnapshot = patchReusable.build();
        patchReusable.option("b", 2);
        assertThat(patchSnapshot.toJson().keySet()).containsExactlyInAnyOrder("type", "a");

        assertThatThrownBy(() -> OpenRouterLocalShellTool.builder().option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterLocalShellTool.builder().option(" ", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNativeShellTool.builder().option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNativeShellTool.builder().option(null, "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNativeApplyPatchTool.builder().option("type", "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNativeApplyPatchTool.builder().option("", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void nativeImageGenerationToolEmitsMinimalAndAllTenFlatFields() {
        OpenRouterNativeImageGenerationTool minimal = OpenRouterNativeImageGenerationTool.of();
        assertThat(minimal.type()).isEqualTo("image_generation");
        assertThat(minimal).isNotInstanceOf(OpenRouterServerTool.class);
        assertThat(minimal.toJson().toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "image_generation"));
        assertThat(minimal.background()).isNull();
        assertThat(minimal.inputFidelity()).isNull();
        assertThat(minimal.isInputFidelityExplicitNull()).isFalse();
        assertThat(minimal.inputImageMask()).isNull();
        assertThat(minimal.model()).isNull();
        assertThat(minimal.moderation()).isNull();
        assertThat(minimal.outputCompression()).isNull();
        assertThat(minimal.outputFormat()).isNull();
        assertThat(minimal.partialImages()).isNull();
        assertThat(minimal.quality()).isNull();
        assertThat(minimal.size()).isNull();

        JSONObject mask = new JSONObject()
                .put("file_id", "file-abc")
                .put("image_url", "https://example.com/mask.png");
        JSONObject extraObj = new JSONObject().put("k", "v");
        JSONArray extraArr = new JSONArray().put(1);
        OpenRouterNativeImageGenerationTool full = OpenRouterNativeImageGenerationTool.builder()
                .background("transparent")
                .inputFidelity("high")
                .inputImageMask(mask)
                .model("gpt-image-1")
                .moderation("low")
                .outputCompression(85)
                .outputFormat("webp")
                .partialImages(2)
                .quality("high")
                .size("1024x1024")
                .option("future_flag", true)
                .option("extra_obj", extraObj)
                .option("extra_arr", extraArr)
                .option("nullable", null)
                .build();
        // Pre-build / post-build detached-copy checks on input_image_mask and option() values
        mask.put("file_id", "mutated");
        extraObj.put("k", "mutated");
        extraArr.put(2);

        assertThat(full.background()).isEqualTo("transparent");
        assertThat(full.inputFidelity()).isEqualTo("high");
        assertThat(full.isInputFidelityExplicitNull()).isFalse();
        assertThat(full.inputImageMask().getString("file_id")).isEqualTo("file-abc");
        assertThat(full.model()).isEqualTo("gpt-image-1");
        assertThat(full.moderation()).isEqualTo("low");
        assertThat(full.outputCompression()).isEqualTo(85);
        assertThat(full.outputFormat()).isEqualTo("webp");
        assertThat(full.partialImages()).isEqualTo(2);
        assertThat(full.quality()).isEqualTo("high");
        assertThat(full.size()).isEqualTo("1024x1024");

        // Read-back detached-copy check
        full.inputImageMask().put("file_id", "mutated-again");
        assertThat(full.inputImageMask().getString("file_id")).isEqualTo("file-abc");

        JSONObject json = full.toJson();
        assertThat(json.has("parameters")).isFalse();
        assertThat(json.isNull("nullable")).isTrue();
        assertThat(json.getJSONObject("extra_obj").getString("k")).isEqualTo("v");
        assertThat(json.getJSONArray("extra_arr").toList()).containsExactly(1);
        json.remove("nullable");
        assertThat(json.toMap()).containsExactlyInAnyOrderEntriesOf(Map.ofEntries(
                Map.entry("type", "image_generation"),
                Map.entry("background", "transparent"),
                Map.entry("input_fidelity", "high"),
                Map.entry("input_image_mask", Map.of(
                        "file_id", "file-abc",
                        "image_url", "https://example.com/mask.png")),
                Map.entry("model", "gpt-image-1"),
                Map.entry("moderation", "low"),
                Map.entry("output_compression", 85),
                Map.entry("output_format", "webp"),
                Map.entry("partial_images", 2),
                Map.entry("quality", "high"),
                Map.entry("size", "1024x1024"),
                Map.entry("future_flag", true),
                Map.entry("extra_obj", Map.of("k", "v")),
                Map.entry("extra_arr", List.of(1))));

        // Nested mutation of a toJson() result does not leak into subsequent toJson() calls
        JSONObject toMutate = full.toJson();
        toMutate.getJSONObject("input_image_mask").put("file_id", "leaked");
        toMutate.getJSONObject("extra_obj").put("k", "leaked");
        toMutate.getJSONArray("extra_arr").put(99);
        JSONObject freshAfterMutate = full.toJson();
        assertThat(freshAfterMutate.getJSONObject("input_image_mask").getString("file_id"))
                .isEqualTo("file-abc");
        assertThat(freshAfterMutate.getJSONObject("extra_obj").getString("k")).isEqualTo("v");
        assertThat(freshAfterMutate.getJSONArray("extra_arr").toList()).containsExactly(1);

        // Builder reuse after build() does not mutate an already-built tool
        OpenRouterNativeImageGenerationTool.Builder imgReusable =
                OpenRouterNativeImageGenerationTool.builder().quality("high").option("a", 1);
        OpenRouterNativeImageGenerationTool imgSnapshot = imgReusable.build();
        imgReusable.quality("low").option("b", 2);
        assertThat(imgSnapshot.quality()).isEqualTo("high");
        assertThat(imgSnapshot.toJson().keySet()).containsExactlyInAnyOrder("type", "quality", "a");
    }

    @Test
    void nativeImageGenerationToolHandlesInputFidelityTriStateNullUnsetsAndReservedOptions() {
        // Explicit JSON null for input_fidelity
        OpenRouterNativeImageGenerationTool explicitNull = OpenRouterNativeImageGenerationTool.builder()
                .inputFidelity("high")
                .inputFidelityExplicitNull()
                .build();
        assertThat(explicitNull.inputFidelity()).isNull();
        assertThat(explicitNull.isInputFidelityExplicitNull()).isTrue();
        JSONObject explicitNullJson = explicitNull.toJson();
        assertThat(explicitNullJson.has("input_fidelity")).isTrue();
        assertThat(explicitNullJson.isNull("input_fidelity")).isTrue();

        // Set then null unsets every optional field back to minimal single-key body
        OpenRouterNativeImageGenerationTool unsetAll = OpenRouterNativeImageGenerationTool.builder()
                .background("opaque").background(null)
                .inputFidelityExplicitNull().inputFidelity(null)
                .inputImageMask(new JSONObject().put("file_id", "f")).inputImageMask(null)
                .model("m").model(null)
                .moderation("auto").moderation(null)
                .outputCompression(50).outputCompression(null)
                .outputFormat("png").outputFormat(null)
                .partialImages(1).partialImages(null)
                .quality("medium").quality(null)
                .size("512x512").size(null)
                .build();
        assertThat(unsetAll.toJson().toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "image_generation"));

        // Unknown open-enum spellings pass through verbatim
        JSONObject customEnums = OpenRouterNativeImageGenerationTool.builder()
                .background("custom_bg")
                .inputFidelity("ultra")
                .moderation("strict")
                .outputFormat("avif")
                .quality("ultra")
                .build()
                .toJson();
        assertThat(customEnums.getString("background")).isEqualTo("custom_bg");
        assertThat(customEnums.getString("input_fidelity")).isEqualTo("ultra");
        assertThat(customEnums.getString("moderation")).isEqualTo("strict");
        assertThat(customEnums.getString("output_format")).isEqualTo("avif");
        assertThat(customEnums.getString("quality")).isEqualTo("ultra");

        // Reserved keys rejected on option()
        for (String reserved : List.of("type", "background", "input_fidelity", "input_image_mask",
                "model", "moderation", "output_compression", "output_format",
                "partial_images", "quality", "size")) {
            assertThatThrownBy(() -> OpenRouterNativeImageGenerationTool.builder().option(reserved, "x"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
        assertThatThrownBy(() -> OpenRouterNativeImageGenerationTool.builder().option(null, "x"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> OpenRouterNativeImageGenerationTool.builder().option("  ", "x"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void bareNativeToolsLandInTheResponsesToolsArray() {
        OpenRouterResponsesRequest req = responsesBuilder()
                .addTool(OpenRouterLocalShellTool.of().toJson())
                .addTool(OpenRouterNativeShellTool.of().toJson())
                .addTool(OpenRouterNativeApplyPatchTool.of().toJson())
                .addTool(OpenRouterNativeImageGenerationTool.builder()
                        .quality("high")
                        .outputFormat("png")
                        .build()
                        .toJson())
                .build();

        JSONArray tools = new JSONObject(req.getBody()).getJSONArray("tools");
        assertThat(tools.length()).isEqualTo(4);
        assertThat(tools.getJSONObject(0).toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "local_shell"));
        assertThat(tools.getJSONObject(1).toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "shell"));
        assertThat(tools.getJSONObject(2).toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of("type", "apply_patch"));
        assertThat(tools.getJSONObject(3).toMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "type", "image_generation",
                        "quality", "high",
                        "output_format", "png"));
    }
}
