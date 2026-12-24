package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Complete non-streaming response from the Responses API
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenResponsesResult extends JsonValue {

    private OpenResponsesResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenResponsesResult of(Object raw) {
        return raw == null ? null : new OpenResponsesResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "response") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code background}, {@code null} (a list or map: empty) when absent
     */
    public Boolean background() {
        return get("background", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code completed_at}, {@code null} (a list or map: empty) when absent
     */
    public Long completedAt() {
        return get("completed_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public Long createdAt() {
        return get("created_at", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public OpenResponsesErrorField error() {
        return get("error", OpenResponsesErrorField::of);
    }

    /**
     *
     *
     * @return JSON field {@code frequency_penalty}, {@code null} (a list or map: empty) when absent
     */
    public Double frequencyPenalty() {
        return get("frequency_penalty", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code incomplete_details}, {@code null} (a list or map: empty) when absent
     */
    public IncompleteDetails incompleteDetails() {
        return get("incomplete_details", IncompleteDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public BaseInputs instructions() {
        return get("instructions", BaseInputs::of);
    }

    /**
     *
     *
     * @return JSON field {@code max_output_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxOutputTokens() {
        return get("max_output_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code max_tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public Long maxToolCalls() {
        return get("max_tool_calls", Json::integer);
    }

    /**
     * Metadata key-value pairs for the request. Keys must be ≤64 characters and cannot contain brackets. Values must be ≤512 characters. Maximum 16 pairs allowed.
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> metadata() {
        return getMap("metadata", Json.map(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputItems> output() {
        return getList("output", Json.list(OutputItems::of));
    }

    /**
     *
     *
     * @return JSON field {@code output_text}, {@code null} (a list or map: empty) when absent
     */
    public String outputText() {
        return get("output_text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code parallel_tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public Boolean parallelToolCalls() {
        return get("parallel_tool_calls", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code presence_penalty}, {@code null} (a list or map: empty) when absent
     */
    public Double presencePenalty() {
        return get("presence_penalty", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code previous_response_id}, {@code null} (a list or map: empty) when absent
     */
    public String previousResponseId() {
        return get("previous_response_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public StoredPromptTemplate prompt() {
        return get("prompt", StoredPromptTemplate::of);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_cache_key}, {@code null} (a list or map: empty) when absent
     */
    public String promptCacheKey() {
        return get("prompt_cache_key", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_cache_options}, {@code null} (a list or map: empty) when absent
     */
    public PromptCacheOptionsEcho promptCacheOptions() {
        return get("prompt_cache_options", PromptCacheOptionsEcho::of);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public BaseReasoningConfig reasoning() {
        return get("reasoning", BaseReasoningConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code safety_identifier}, {@code null} (a list or map: empty) when absent
     */
    public String safetyIdentifier() {
        return get("safety_identifier", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public OpenAIResponsesResponseStatus status() {
        return get("status", OpenAIResponsesResponseStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code store}, {@code null} (a list or map: empty) when absent
     */
    public Boolean store() {
        return get("store", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public TextExtendedConfig text() {
        return get("text", TextExtendedConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code tool_choice}, {@code null} (a list or map: empty) when absent
     */
    public OpenAIResponsesToolChoice toolChoice() {
        return get("tool_choice", OpenAIResponsesToolChoice::of);
    }

    /**
     *
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<BaseResponsesResultToolsItem> tools() {
        return getList("tools", Json.list(BaseResponsesResultToolsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code top_logprobs}, {@code null} (a list or map: empty) when absent
     */
    public Long topLogprobs() {
        return get("top_logprobs", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code top_p}, {@code null} (a list or map: empty) when absent
     */
    public Double topP() {
        return get("top_p", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code truncation}, {@code null} (a list or map: empty) when absent
     */
    public Truncation truncation() {
        return get("truncation", Truncation::of);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public Usage usage() {
        return get("usage", Usage::of);
    }

    /**
     *
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code access_programs}, {@code null} (a list or map: empty) when absent
     */
    public OpenResponsesResultAccessPrograms accessPrograms() {
        return get("access_programs", OpenResponsesResultAccessPrograms::of);
    }

    /**
     *
     *
     * @return JSON field {@code alignment}, {@code null} (a list or map: empty) when absent
     */
    public Alignment alignment() {
        return get("alignment", Alignment::of);
    }

    /**
     *
     *
     * @return JSON field {@code error_type}, {@code null} (a list or map: empty) when absent
     */
    public ApiErrorType errorType() {
        return get("error_type", ApiErrorType::of);
    }

    /**
     * Input items the upstream provider changed before inference (OpenAI `input_transformations`). Present only when the provider reported the field; empty when it changed nothing.
     *
     * @return JSON field {@code input_transformations}, {@code null} (a list or map: empty) when absent
     */
    public List<ResponsesInputTransformation> inputTransformations() {
        return getList("input_transformations", Json.list(ResponsesInputTransformation::of));
    }

    /**
     *
     *
     * @return JSON field {@code openrouter_metadata}, {@code null} (a list or map: empty) when absent
     */
    public OpenRouterMetadata openrouterMetadata() {
        return get("openrouter_metadata", OpenRouterMetadata::of);
    }

    /**
     * The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in.
     *
     * @return JSON field {@code safeguard_results}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenResponsesResultSafeguardResultsItem> safeguardResults() {
        return getList("safeguard_results", Json.list(OpenResponsesResultSafeguardResultsItem::of));
    }

    /**
     * Notices about how OpenRouter served the request, e.g. a 12h prompt cache setting that was not applied because the provider does not support 12h. Absent when there are none.
     *
     * @return JSON field {@code warnings}, {@code null} (a list or map: empty) when absent
     */
    public List<String> warnings() {
        return getList("warnings", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "response");
        }

        /** Sets {@code background}.  */
        public Builder background(Boolean value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sets {@code background}.  */
        public Builder background(boolean value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code background}. */
        public Builder backgroundNull() {
            json.put("background", JSONObject.NULL);
            return this;
        }

        /** Sets {@code completed_at}.  */
        public Builder completedAt(Long value) {
            Json.put(json, "completed_at", value);
            return this;
        }

        /** Sets {@code completed_at}.  */
        public Builder completedAt(long value) {
            Json.put(json, "completed_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code completed_at}. */
        public Builder completedAtNull() {
            json.put("completed_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(Long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(OpenResponsesErrorField value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<OpenResponsesErrorField.Builder> spec) {
            Json.put(json, "error", spec.apply(OpenResponsesErrorField.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code frequency_penalty}.  */
        public Builder frequencyPenalty(Double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sets {@code frequency_penalty}.  */
        public Builder frequencyPenalty(double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code frequency_penalty}. */
        public Builder frequencyPenaltyNull() {
            json.put("frequency_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code incomplete_details}.  */
        public Builder incompleteDetails(IncompleteDetails value) {
            Json.put(json, "incomplete_details", value);
            return this;
        }

        /** Sets {@code incomplete_details}.  */
        public Builder incompleteDetails(UnaryOperator<IncompleteDetails.Builder> spec) {
            Json.put(json, "incomplete_details", spec.apply(IncompleteDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code incomplete_details}. */
        public Builder incompleteDetailsNull() {
            json.put("incomplete_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(BaseInputs value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", BaseInputs.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<BaseInputsObjectListItem> value) {
            Json.put(json, "instructions", BaseInputs.ofListBaseInputsObjectListItem(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(BaseInputsObjectListItem... values) {
            Json.put(json, "instructions", BaseInputs.ofListBaseInputsObjectListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code instructions}. */
        public Builder instructionsNull() {
            json.put("instructions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_output_tokens}.  */
        public Builder maxOutputTokens(Long value) {
            Json.put(json, "max_output_tokens", value);
            return this;
        }

        /** Sets {@code max_output_tokens}.  */
        public Builder maxOutputTokens(long value) {
            Json.put(json, "max_output_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_output_tokens}. */
        public Builder maxOutputTokensNull() {
            json.put("max_output_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_tool_calls}.  */
        public Builder maxToolCalls(Long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code max_tool_calls}.  */
        public Builder maxToolCalls(long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_tool_calls}. */
        public Builder maxToolCallsNull() {
            json.put("max_tool_calls", JSONObject.NULL);
            return this;
        }

        /** Sets {@code metadata}. Metadata key-value pairs for the request. Keys must be ≤64 characters and cannot contain brackets. Values must be ≤512 characters. Maximum 16 pairs allowed. */
        public Builder metadata(Map<String, String> value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Adds one entry to {@code metadata}. Metadata key-value pairs for the request. Keys must be ≤64 characters and cannot contain brackets. Values must be ≤512 characters. Maximum 16 pairs allowed. */
        public Builder addMetadata(String key, String value) {
            Json.entry(json, "metadata", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code metadata}. */
        public Builder metadataNull() {
            json.put("metadata", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(List<OutputItems> value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(OutputItems... values) {
            Json.put(json, "output", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputItems value) {
            Json.add(json, "output", value);
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputMessageItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputReasoningItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputFunctionCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputWebSearchCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputFileSearchCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputImageGenerationCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputCodeInterpreterCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputComputerCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputDatetimeItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputWebSearchServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputCodeInterpreterServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputFileSearchServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputImageGenerationServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputBrowserUseServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputBashServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputTextEditorServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputApplyPatchServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputApplyPatchCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputCompactionItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(ReasoningDeadlineItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(CurrentTimeReminderItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(ClockCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(ClockCallOutputItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputShellCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputShellCallOutputItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputShellServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputWebFetchServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputToolSearchServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputMemoryServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(McpListToolsItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(McpCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(McpApprovalRequestItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputSearchModelsServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputFusionServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputAdvisorServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputSubagentServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputFilesServerToolItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputCustomToolCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputToolSearchCallItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputArmorBlockedItem value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputItemVideoMetadataCall value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(OutputItemVideoReadCall value) {
            Json.add(json, "output", OutputItems.of(value));
            return this;
        }

        /** Sets {@code output_text}.  */
        public Builder outputText(String value) {
            Json.put(json, "output_text", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}.  */
        public Builder parallelToolCalls(Boolean value) {
            Json.put(json, "parallel_tool_calls", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}.  */
        public Builder parallelToolCalls(boolean value) {
            Json.put(json, "parallel_tool_calls", value);
            return this;
        }

        /** Sets {@code presence_penalty}.  */
        public Builder presencePenalty(Double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sets {@code presence_penalty}.  */
        public Builder presencePenalty(double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code presence_penalty}. */
        public Builder presencePenaltyNull() {
            json.put("presence_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code previous_response_id}.  */
        public Builder previousResponseId(String value) {
            Json.put(json, "previous_response_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code previous_response_id}. */
        public Builder previousResponseIdNull() {
            json.put("previous_response_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt}.  */
        public Builder prompt(StoredPromptTemplate value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code prompt}.  */
        public Builder prompt(UnaryOperator<StoredPromptTemplate.Builder> spec) {
            Json.put(json, "prompt", spec.apply(StoredPromptTemplate.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt}. */
        public Builder promptNull() {
            json.put("prompt", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_cache_key}.  */
        public Builder promptCacheKey(String value) {
            Json.put(json, "prompt_cache_key", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_key}. */
        public Builder promptCacheKeyNull() {
            json.put("prompt_cache_key", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_cache_options}.  */
        public Builder promptCacheOptions(PromptCacheOptionsEcho value) {
            Json.put(json, "prompt_cache_options", value);
            return this;
        }

        /** Sets {@code prompt_cache_options}.  */
        public Builder promptCacheOptions(UnaryOperator<PromptCacheOptionsEcho.Builder> spec) {
            Json.put(json, "prompt_cache_options", spec.apply(PromptCacheOptionsEcho.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_options}. */
        public Builder promptCacheOptionsNull() {
            json.put("prompt_cache_options", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(BaseReasoningConfig value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<BaseReasoningConfig.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(BaseReasoningConfig.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets {@code safety_identifier}.  */
        public Builder safetyIdentifier(String value) {
            Json.put(json, "safety_identifier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code safety_identifier}. */
        public Builder safetyIdentifierNull() {
            json.put("safety_identifier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}.  */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(OpenAIResponsesResponseStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", OpenAIResponsesResponseStatus.of(value));
            return this;
        }

        /** Sets {@code store}.  */
        public Builder store(Boolean value) {
            Json.put(json, "store", value);
            return this;
        }

        /** Sets {@code store}.  */
        public Builder store(boolean value) {
            Json.put(json, "store", value);
            return this;
        }

        /** Sets {@code temperature}.  */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}.  */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code temperature}. */
        public Builder temperatureNull() {
            json.put("temperature", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(TextExtendedConfig value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(UnaryOperator<TextExtendedConfig.Builder> spec) {
            Json.put(json, "text", spec.apply(TextExtendedConfig.builder()).build());
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(String value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceFunction value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceWithType value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceAllowed value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceApplyPatch value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceShell value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceMcp value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceCustom value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<BaseResponsesResultToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(BaseResponsesResultToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BaseResponsesResultToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BaseResponsesResultToolsItemObject value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(PreviewWebSearchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(Preview20250311WebSearchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(LegacyWebSearchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FileSearchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ComputerUseServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodeInterpreterServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodexLocalShellTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CustomTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(NamespaceTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ClockTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(VideoReadTool value) {
            Json.add(json, "tools", BaseResponsesResultToolsItem.of(value));
            return this;
        }

        /** Sets {@code top_logprobs}.  */
        public Builder topLogprobs(Long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sets {@code top_logprobs}.  */
        public Builder topLogprobs(long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sets {@code top_p}.  */
        public Builder topP(Double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sets {@code top_p}.  */
        public Builder topP(double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_p}. */
        public Builder topPNull() {
            json.put("top_p", JSONObject.NULL);
            return this;
        }

        /** Sets {@code truncation}.  */
        public Builder truncation(Truncation value) {
            Json.put(json, "truncation", value);
            return this;
        }

        /** Sets {@code truncation}.  */
        public Builder truncation(String value) {
            Json.put(json, "truncation", Truncation.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code truncation}. */
        public Builder truncationNull() {
            json.put("truncation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(Usage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<Usage.Builder> spec) {
            Json.put(json, "usage", spec.apply(Usage.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code usage}. */
        public Builder usageNull() {
            json.put("usage", JSONObject.NULL);
            return this;
        }

        /** Sets {@code user}.  */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user}. */
        public Builder userNull() {
            json.put("user", JSONObject.NULL);
            return this;
        }

        /** Sets {@code access_programs}.  */
        public Builder accessPrograms(OpenResponsesResultAccessPrograms value) {
            Json.put(json, "access_programs", value);
            return this;
        }

        /** Sets {@code access_programs}.  */
        public Builder accessPrograms(UnaryOperator<OpenResponsesResultAccessPrograms.Builder> spec) {
            Json.put(json, "access_programs", spec.apply(OpenResponsesResultAccessPrograms.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code access_programs}. */
        public Builder accessProgramsNull() {
            json.put("access_programs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(Alignment value) {
            Json.put(json, "alignment", value);
            return this;
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(UnaryOperator<Alignment.Builder> spec) {
            Json.put(json, "alignment", spec.apply(Alignment.builder()).build());
            return this;
        }

        /** Sets {@code error_type}.  */
        public Builder errorType(ApiErrorType value) {
            Json.put(json, "error_type", value);
            return this;
        }

        /** Sets {@code error_type}.  */
        public Builder errorType(String value) {
            Json.put(json, "error_type", ApiErrorType.of(value));
            return this;
        }

        /** Sets {@code input_transformations}. Input items the upstream provider changed before inference (OpenAI `input_transformations`). Present only when the provider reported the field; empty when it changed nothing. */
        public Builder inputTransformations(List<ResponsesInputTransformation> value) {
            Json.put(json, "input_transformations", value);
            return this;
        }

        /** Sets {@code input_transformations}. Input items the upstream provider changed before inference (OpenAI `input_transformations`). Present only when the provider reported the field; empty when it changed nothing. */
        public Builder inputTransformations(ResponsesInputTransformation... values) {
            Json.put(json, "input_transformations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_transformations}. Input items the upstream provider changed before inference (OpenAI `input_transformations`). Present only when the provider reported the field; empty when it changed nothing. */
        public Builder addInputTransformation(ResponsesInputTransformation value) {
            Json.add(json, "input_transformations", value);
            return this;
        }

        /** Adds one entry to {@code input_transformations}. Input items the upstream provider changed before inference (OpenAI `input_transformations`). Present only when the provider reported the field; empty when it changed nothing. */
        public Builder addInputTransformation(UnaryOperator<ResponsesInputTransformation.Builder> spec) {
            Json.add(json, "input_transformations", spec.apply(ResponsesInputTransformation.builder()).build());
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(OpenRouterMetadata value) {
            Json.put(json, "openrouter_metadata", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(UnaryOperator<OpenRouterMetadata.Builder> spec) {
            Json.put(json, "openrouter_metadata", spec.apply(OpenRouterMetadata.builder()).build());
            return this;
        }

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(List<OpenResponsesResultSafeguardResultsItem> value) {
            Json.put(json, "safeguard_results", value);
            return this;
        }

        /** Sets {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder safeguardResults(OpenResponsesResultSafeguardResultsItem... values) {
            Json.put(json, "safeguard_results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(OpenResponsesResultSafeguardResultsItem value) {
            Json.add(json, "safeguard_results", value);
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(AnthropicSafeguardResult value) {
            Json.add(json, "safeguard_results", OpenResponsesResultSafeguardResultsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}. The safeguard verdict for each client tool call of this response: OpenRouter Armor's, or the provider's own server-side safeguard results when it evaluated them. Present whenever a safeguard evaluated the response (even when nothing was flagged). Independent of the `openrouter_metadata` opt-in. */
        public Builder addSafeguardResult(ArmorSafeguardResult value) {
            Json.add(json, "safeguard_results", OpenResponsesResultSafeguardResultsItem.of(value));
            return this;
        }

        /** Sets {@code warnings}. Notices about how OpenRouter served the request, e.g. a 12h prompt cache setting that was not applied because the provider does not support 12h. Absent when there are none. */
        public Builder warnings(List<String> value) {
            Json.put(json, "warnings", value);
            return this;
        }

        /** Sets {@code warnings}. Notices about how OpenRouter served the request, e.g. a 12h prompt cache setting that was not applied because the provider does not support 12h. Absent when there are none. */
        public Builder warnings(String... values) {
            Json.put(json, "warnings", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code warnings}. Notices about how OpenRouter served the request, e.g. a 12h prompt cache setting that was not applied because the provider does not support 12h. Absent when there are none. */
        public Builder addWarning(String value) {
            Json.add(json, "warnings", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenResponsesResult build() {

            Json.require(json, "completed_at");

            Json.require(json, "created_at");

            Json.require(json, "error");

            Json.require(json, "frequency_penalty");

            Json.require(json, "id");

            Json.require(json, "incomplete_details");

            Json.require(json, "instructions");

            Json.require(json, "metadata");

            Json.require(json, "model");

            Json.require(json, "object");

            Json.require(json, "output");

            Json.require(json, "parallel_tool_calls");

            Json.require(json, "presence_penalty");

            Json.require(json, "status");

            Json.require(json, "temperature");

            Json.require(json, "tool_choice");

            Json.require(json, "tools");

            Json.require(json, "top_p");

            return of(Json.copy(json));
        }
    }
}
