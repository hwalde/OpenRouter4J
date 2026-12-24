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
public final class BatchResultResponseBodyMessage extends JsonValue {

    private BatchResultResponseBodyMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyMessage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "assistant") && Json.is(raw, "type", "message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code container}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicContainer container() {
        return get("container", AnthropicContainer::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<ORAnthropicContentBlock> content() {
        return getList("content", Json.list(ORAnthropicContentBlock::of));
    }

    /**
     *
     *
     * @return JSON field {@code context_management}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyMessageContextManagement contextManagement() {
        return get("context_management", BatchResultResponseBodyMessageContextManagement::of);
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
     * @return JSON field {@code input_transformations}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicInputTransformation> inputTransformations() {
        return getList("input_transformations", Json.list(AnthropicInputTransformation::of));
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
     * @return JSON field {@code openrouter_metadata}, {@code null} (a list or map: empty) when absent
     */
    public OpenRouterMetadata openrouterMetadata() {
        return get("openrouter_metadata", OpenRouterMetadata::of);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code safeguard_results}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicSafeguardResult> safeguardResults() {
        return getList("safeguard_results", Json.list(AnthropicSafeguardResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code stop_details}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicRefusalStopDetails stopDetails() {
        return get("stop_details", AnthropicRefusalStopDetails::of);
    }

    /**
     *
     *
     * @return JSON field {@code stop_reason}, {@code null} (a list or map: empty) when absent
     */
    public ORAnthropicStopReason stopReason() {
        return get("stop_reason", ORAnthropicStopReason::of);
    }

    /**
     *
     *
     * @return JSON field {@code stop_sequence}, {@code null} (a list or map: empty) when absent
     */
    public String stopSequence() {
        return get("stop_sequence", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyMessageUsage usage() {
        return get("usage", BatchResultResponseBodyMessageUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("role", "assistant");
            json.put("type", "message");
        }

        /** Sets {@code container}.  */
        public Builder container(AnthropicContainer value) {
            Json.put(json, "container", value);
            return this;
        }

        /** Sets {@code container}.  */
        public Builder container(UnaryOperator<AnthropicContainer.Builder> spec) {
            Json.put(json, "container", spec.apply(AnthropicContainer.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code container}. */
        public Builder containerNull() {
            json.put("container", JSONObject.NULL);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<ORAnthropicContentBlock> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(ORAnthropicContentBlock... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ORAnthropicContentBlock value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicTextBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicToolUseBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicThinkingBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicRedactedThinkingBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ORAnthropicServerToolUseBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicWebSearchToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicWebFetchToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicCodeExecutionToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicBashCodeExecutionToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicTextEditorCodeExecutionToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicToolSearchToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicContainerUpload value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicCompactionBlock value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicAdvisorToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ORAnthropicShellToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ORAnthropicBashToolResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ORAnthropicToolSearchResult value) {
            Json.add(json, "content", ORAnthropicContentBlock.of(value));
            return this;
        }

        /** Sets {@code context_management}.  */
        public Builder contextManagement(BatchResultResponseBodyMessageContextManagement value) {
            Json.put(json, "context_management", value);
            return this;
        }

        /** Sets {@code context_management}.  */
        public Builder contextManagement(UnaryOperator<BatchResultResponseBodyMessageContextManagement.Builder> spec) {
            Json.put(json, "context_management", spec.apply(BatchResultResponseBodyMessageContextManagement.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_management}. */
        public Builder contextManagementNull() {
            json.put("context_management", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input_transformations}.  */
        public Builder inputTransformations(List<AnthropicInputTransformation> value) {
            Json.put(json, "input_transformations", value);
            return this;
        }

        /** Sets {@code input_transformations}.  */
        public Builder inputTransformations(AnthropicInputTransformation... values) {
            Json.put(json, "input_transformations", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_transformations}.  */
        public Builder addInputTransformation(AnthropicInputTransformation value) {
            Json.add(json, "input_transformations", value);
            return this;
        }

        /** Adds one entry to {@code input_transformations}.  */
        public Builder addInputTransformation(UnaryOperator<AnthropicInputTransformation.Builder> spec) {
            Json.add(json, "input_transformations", spec.apply(AnthropicInputTransformation.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code input_transformations}. */
        public Builder inputTransformationsNull() {
            json.put("input_transformations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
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

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code safeguard_results}.  */
        public Builder safeguardResults(List<AnthropicSafeguardResult> value) {
            Json.put(json, "safeguard_results", value);
            return this;
        }

        /** Sets {@code safeguard_results}.  */
        public Builder safeguardResults(AnthropicSafeguardResult... values) {
            Json.put(json, "safeguard_results", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguard_results}.  */
        public Builder addSafeguardResult(AnthropicSafeguardResult value) {
            Json.add(json, "safeguard_results", value);
            return this;
        }

        /** Adds one entry to {@code safeguard_results}.  */
        public Builder addSafeguardResult(UnaryOperator<AnthropicSafeguardResult.Builder> spec) {
            Json.add(json, "safeguard_results", spec.apply(AnthropicSafeguardResult.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code safeguard_results}. */
        public Builder safeguardResultsNull() {
            json.put("safeguard_results", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_details}.  */
        public Builder stopDetails(AnthropicRefusalStopDetails value) {
            Json.put(json, "stop_details", value);
            return this;
        }

        /** Sets {@code stop_details}.  */
        public Builder stopDetails(UnaryOperator<AnthropicRefusalStopDetails.Builder> spec) {
            Json.put(json, "stop_details", spec.apply(AnthropicRefusalStopDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_details}. */
        public Builder stopDetailsNull() {
            json.put("stop_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_reason}.  */
        public Builder stopReason(ORAnthropicStopReason value) {
            Json.put(json, "stop_reason", value);
            return this;
        }

        /** Sets {@code stop_reason}.  */
        public Builder stopReason(String value) {
            Json.put(json, "stop_reason", ORAnthropicStopReason.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_reason}. */
        public Builder stopReasonNull() {
            json.put("stop_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_sequence}.  */
        public Builder stopSequence(String value) {
            Json.put(json, "stop_sequence", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop_sequence}. */
        public Builder stopSequenceNull() {
            json.put("stop_sequence", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(BatchResultResponseBodyMessageUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<BatchResultResponseBodyMessageUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(BatchResultResponseBodyMessageUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyMessage build() {

            Json.require(json, "container");

            Json.require(json, "content");

            Json.require(json, "id");

            Json.require(json, "model");

            Json.require(json, "role");

            Json.require(json, "stop_details");

            Json.require(json, "stop_reason");

            Json.require(json, "stop_sequence");

            Json.require(json, "type");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}
