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
public final class MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation extends JsonValue {

    private MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(Object raw) {
        return raw == null ? null : new MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicCitationCharLocation} form. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(AnthropicCitationCharLocation value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationCharLocation}, or {@code null} when it has another form */
    public AnthropicCitationCharLocation asAnthropicCitationCharLocation() {
        return Json.<AnthropicCitationCharLocation>as(raw(), AnthropicCitationCharLocation::matches, AnthropicCitationCharLocation::of);
    }

    /** Creates this value from its {@code AnthropicCitationPageLocation} form. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(AnthropicCitationPageLocation value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationPageLocation}, or {@code null} when it has another form */
    public AnthropicCitationPageLocation asAnthropicCitationPageLocation() {
        return Json.<AnthropicCitationPageLocation>as(raw(), AnthropicCitationPageLocation::matches, AnthropicCitationPageLocation::of);
    }

    /** Creates this value from its {@code AnthropicCitationContentBlockLocation} form. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(AnthropicCitationContentBlockLocation value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationContentBlockLocation}, or {@code null} when it has another form */
    public AnthropicCitationContentBlockLocation asAnthropicCitationContentBlockLocation() {
        return Json.<AnthropicCitationContentBlockLocation>as(raw(), AnthropicCitationContentBlockLocation::matches, AnthropicCitationContentBlockLocation::of);
    }

    /** Creates this value from its {@code AnthropicCitationWebSearchResultLocation} form. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(AnthropicCitationWebSearchResultLocation value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationWebSearchResultLocation}, or {@code null} when it has another form */
    public AnthropicCitationWebSearchResultLocation asAnthropicCitationWebSearchResultLocation() {
        return Json.<AnthropicCitationWebSearchResultLocation>as(raw(), AnthropicCitationWebSearchResultLocation::matches, AnthropicCitationWebSearchResultLocation::of);
    }

    /** Creates this value from its {@code AnthropicCitationSearchResultLocation} form. */
    public static MessagesContentBlockDeltaEventDeltaCitationsDeltaCitation of(AnthropicCitationSearchResultLocation value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCitationSearchResultLocation}, or {@code null} when it has another form */
    public AnthropicCitationSearchResultLocation asAnthropicCitationSearchResultLocation() {
        return Json.<AnthropicCitationSearchResultLocation>as(raw(), AnthropicCitationSearchResultLocation::matches, AnthropicCitationSearchResultLocation::of);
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
