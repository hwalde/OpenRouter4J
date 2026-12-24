package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Response format configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatRequestResponseFormat extends JsonValue {

    private ChatRequestResponseFormat(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatRequestResponseFormat of(Object raw) {
        return raw == null ? null : new ChatRequestResponseFormat(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatFormatTextConfig} form. */
    public static ChatRequestResponseFormat of(ChatFormatTextConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFormatTextConfig}, or {@code null} when it has another form */
    public ChatFormatTextConfig asChatFormatTextConfig() {
        return Json.<ChatFormatTextConfig>as(raw(), ChatFormatTextConfig::matches, ChatFormatTextConfig::of);
    }

    /** Creates this value from its {@code ChatFormatJsonObjectConfig} form. */
    public static ChatRequestResponseFormat of(ChatFormatJsonObjectConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFormatJsonObjectConfig}, or {@code null} when it has another form */
    public ChatFormatJsonObjectConfig asChatFormatJsonObjectConfig() {
        return Json.<ChatFormatJsonObjectConfig>as(raw(), ChatFormatJsonObjectConfig::matches, ChatFormatJsonObjectConfig::of);
    }

    /** Creates this value from its {@code ChatFormatJsonSchemaConfig} form. */
    public static ChatRequestResponseFormat of(ChatFormatJsonSchemaConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFormatJsonSchemaConfig}, or {@code null} when it has another form */
    public ChatFormatJsonSchemaConfig asChatFormatJsonSchemaConfig() {
        return Json.<ChatFormatJsonSchemaConfig>as(raw(), ChatFormatJsonSchemaConfig::matches, ChatFormatJsonSchemaConfig::of);
    }

    /** Creates this value from its {@code ChatFormatGrammarConfig} form. */
    public static ChatRequestResponseFormat of(ChatFormatGrammarConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFormatGrammarConfig}, or {@code null} when it has another form */
    public ChatFormatGrammarConfig asChatFormatGrammarConfig() {
        return Json.<ChatFormatGrammarConfig>as(raw(), ChatFormatGrammarConfig::matches, ChatFormatGrammarConfig::of);
    }

    /** Creates this value from its {@code ChatFormatPythonConfig} form. */
    public static ChatRequestResponseFormat of(ChatFormatPythonConfig value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFormatPythonConfig}, or {@code null} when it has another form */
    public ChatFormatPythonConfig asChatFormatPythonConfig() {
        return Json.<ChatFormatPythonConfig>as(raw(), ChatFormatPythonConfig::matches, ChatFormatPythonConfig::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
