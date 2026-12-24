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
public final class AnthropicUsageIteration extends JsonValue {

    private AnthropicUsageIteration(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicUsageIteration of(Object raw) {
        return raw == null ? null : new AnthropicUsageIteration(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicCompactionUsageIteration} form. */
    public static AnthropicUsageIteration of(AnthropicCompactionUsageIteration value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCompactionUsageIteration}, or {@code null} when it has another form */
    public AnthropicCompactionUsageIteration asAnthropicCompactionUsageIteration() {
        return Json.<AnthropicCompactionUsageIteration>as(raw(), AnthropicCompactionUsageIteration::matches, AnthropicCompactionUsageIteration::of);
    }

    /** Creates this value from its {@code AnthropicMessageUsageIteration} form. */
    public static AnthropicUsageIteration of(AnthropicMessageUsageIteration value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicMessageUsageIteration}, or {@code null} when it has another form */
    public AnthropicMessageUsageIteration asAnthropicMessageUsageIteration() {
        return Json.<AnthropicMessageUsageIteration>as(raw(), AnthropicMessageUsageIteration::matches, AnthropicMessageUsageIteration::of);
    }

    /** Creates this value from its {@code AnthropicAdvisorMessageUsageIteration} form. */
    public static AnthropicUsageIteration of(AnthropicAdvisorMessageUsageIteration value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicAdvisorMessageUsageIteration}, or {@code null} when it has another form */
    public AnthropicAdvisorMessageUsageIteration asAnthropicAdvisorMessageUsageIteration() {
        return Json.<AnthropicAdvisorMessageUsageIteration>as(raw(), AnthropicAdvisorMessageUsageIteration::matches, AnthropicAdvisorMessageUsageIteration::of);
    }

    /** Creates this value from its {@code AnthropicUnknownUsageIteration} form. */
    public static AnthropicUsageIteration of(AnthropicUnknownUsageIteration value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicUnknownUsageIteration}, or {@code null} when it has another form */
    public AnthropicUnknownUsageIteration asAnthropicUnknownUsageIteration() {
        return Json.<AnthropicUnknownUsageIteration>as(raw(), AnthropicUnknownUsageIteration::matches, AnthropicUnknownUsageIteration::of);
    }

    /** @return JSON field {@code cache_creation}, which every form has, or {@code null} when absent */
    public AnthropicIterationCacheCreation cacheCreation() {
        return get("cache_creation", AnthropicIterationCacheCreation::of);
    }

    /** @return JSON field {@code cache_creation_input_tokens}, which every form has, or {@code null} when absent */
    public Long cacheCreationInputTokens() {
        return get("cache_creation_input_tokens", Json::integer);
    }

    /** @return JSON field {@code cache_read_input_tokens}, which every form has, or {@code null} when absent */
    public Long cacheReadInputTokens() {
        return get("cache_read_input_tokens", Json::integer);
    }

    /** @return JSON field {@code input_tokens}, which every form has, or {@code null} when absent */
    public Long inputTokens() {
        return get("input_tokens", Json::integer);
    }

    /** @return JSON field {@code output_tokens}, which every form has, or {@code null} when absent */
    public Long outputTokens() {
        return get("output_tokens", Json::integer);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
