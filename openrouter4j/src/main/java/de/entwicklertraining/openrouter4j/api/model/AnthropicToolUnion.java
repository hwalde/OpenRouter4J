package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An Anthropic tool definition: a client-defined tool with a JSON Schema `input_schema`, or a server tool (bash, text editor, web search).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AnthropicToolUnion extends JsonValue {

    private AnthropicToolUnion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicToolUnion of(Object raw) {
        return raw == null ? null : new AnthropicToolUnion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicToolUnionCustom} form. */
    public static AnthropicToolUnion of(AnthropicToolUnionCustom value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUnionCustom}, or {@code null} when it has another form */
    public AnthropicToolUnionCustom asAnthropicToolUnionCustom() {
        return Json.<AnthropicToolUnionCustom>as(raw(), AnthropicToolUnionCustom::matches, AnthropicToolUnionCustom::of);
    }

    /** Creates this value from its {@code AnthropicToolUnionBash20250124} form. */
    public static AnthropicToolUnion of(AnthropicToolUnionBash20250124 value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUnionBash20250124}, or {@code null} when it has another form */
    public AnthropicToolUnionBash20250124 asAnthropicToolUnionBash20250124() {
        return Json.<AnthropicToolUnionBash20250124>as(raw(), AnthropicToolUnionBash20250124::matches, AnthropicToolUnionBash20250124::of);
    }

    /** Creates this value from its {@code AnthropicToolUnionTextEditor20250124} form. */
    public static AnthropicToolUnion of(AnthropicToolUnionTextEditor20250124 value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUnionTextEditor20250124}, or {@code null} when it has another form */
    public AnthropicToolUnionTextEditor20250124 asAnthropicToolUnionTextEditor20250124() {
        return Json.<AnthropicToolUnionTextEditor20250124>as(raw(), AnthropicToolUnionTextEditor20250124::matches, AnthropicToolUnionTextEditor20250124::of);
    }

    /** Creates this value from its {@code AnthropicToolUnionWebSearch20250305} form. */
    public static AnthropicToolUnion of(AnthropicToolUnionWebSearch20250305 value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUnionWebSearch20250305}, or {@code null} when it has another form */
    public AnthropicToolUnionWebSearch20250305 asAnthropicToolUnionWebSearch20250305() {
        return Json.<AnthropicToolUnionWebSearch20250305>as(raw(), AnthropicToolUnionWebSearch20250305::matches, AnthropicToolUnionWebSearch20250305::of);
    }

    /** Creates this value from its {@code AnthropicToolUnionWebSearch20260209} form. */
    public static AnthropicToolUnion of(AnthropicToolUnionWebSearch20260209 value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUnionWebSearch20260209}, or {@code null} when it has another form */
    public AnthropicToolUnionWebSearch20260209 asAnthropicToolUnionWebSearch20260209() {
        return Json.<AnthropicToolUnionWebSearch20260209>as(raw(), AnthropicToolUnionWebSearch20260209::matches, AnthropicToolUnionWebSearch20260209::of);
    }

    /** @return JSON field {@code cache_control}, which every form has, or {@code null} when absent */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /** @return JSON field {@code name}, which every form has, or {@code null} when absent */
    public String name() {
        return get("name", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
