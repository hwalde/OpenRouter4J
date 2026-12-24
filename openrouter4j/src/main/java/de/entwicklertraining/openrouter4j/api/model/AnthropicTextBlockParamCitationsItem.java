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
public final class AnthropicTextBlockParamCitationsItem extends JsonValue {

    private AnthropicTextBlockParamCitationsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextBlockParamCitationsItem of(Object raw) {
        return raw == null ? null : new AnthropicTextBlockParamCitationsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicCitationCharLocationParam} form. */
    public static AnthropicTextBlockParamCitationsItem of(AnthropicCitationCharLocationParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationCharLocationParam}, or {@code null} when it has another form */
    public AnthropicCitationCharLocationParam asAnthropicCitationCharLocationParam() {
        return Json.<AnthropicCitationCharLocationParam>as(raw(), AnthropicCitationCharLocationParam::matches, AnthropicCitationCharLocationParam::of);
    }

    /** Creates this value from its {@code AnthropicCitationPageLocationParam} form. */
    public static AnthropicTextBlockParamCitationsItem of(AnthropicCitationPageLocationParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationPageLocationParam}, or {@code null} when it has another form */
    public AnthropicCitationPageLocationParam asAnthropicCitationPageLocationParam() {
        return Json.<AnthropicCitationPageLocationParam>as(raw(), AnthropicCitationPageLocationParam::matches, AnthropicCitationPageLocationParam::of);
    }

    /** Creates this value from its {@code AnthropicCitationContentBlockLocationParam} form. */
    public static AnthropicTextBlockParamCitationsItem of(AnthropicCitationContentBlockLocationParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationContentBlockLocationParam}, or {@code null} when it has another form */
    public AnthropicCitationContentBlockLocationParam asAnthropicCitationContentBlockLocationParam() {
        return Json.<AnthropicCitationContentBlockLocationParam>as(raw(), AnthropicCitationContentBlockLocationParam::matches, AnthropicCitationContentBlockLocationParam::of);
    }

    /** Creates this value from its {@code AnthropicCitationWebSearchResultLocationParam} form. */
    public static AnthropicTextBlockParamCitationsItem of(AnthropicCitationWebSearchResultLocationParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationWebSearchResultLocationParam}, or {@code null} when it has another form */
    public AnthropicCitationWebSearchResultLocationParam asAnthropicCitationWebSearchResultLocationParam() {
        return Json.<AnthropicCitationWebSearchResultLocationParam>as(raw(), AnthropicCitationWebSearchResultLocationParam::matches, AnthropicCitationWebSearchResultLocationParam::of);
    }

    /** Creates this value from its {@code AnthropicCitationSearchResultLocationParam} form. */
    public static AnthropicTextBlockParamCitationsItem of(AnthropicCitationSearchResultLocationParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationSearchResultLocationParam}, or {@code null} when it has another form */
    public AnthropicCitationSearchResultLocationParam asAnthropicCitationSearchResultLocationParam() {
        return Json.<AnthropicCitationSearchResultLocationParam>as(raw(), AnthropicCitationSearchResultLocationParam::matches, AnthropicCitationSearchResultLocationParam::of);
    }

    /** @return JSON field {@code cited_text}, which every form has, or {@code null} when absent */
    public String citedText() {
        return get("cited_text", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
