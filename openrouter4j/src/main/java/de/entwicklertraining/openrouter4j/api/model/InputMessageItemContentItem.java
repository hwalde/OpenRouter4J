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
public final class InputMessageItemContentItem extends JsonValue {

    private InputMessageItemContentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputMessageItemContentItem of(Object raw) {
        return raw == null ? null : new InputMessageItemContentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code InputText} form. */
    public static InputMessageItemContentItem of(InputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputText}, or {@code null} when it has another form */
    public InputText asInputText() {
        return Json.<InputText>as(raw(), InputText::matches, InputText::of);
    }

    /** Creates this value from its {@code InputMessageItemContentItemObject} form. */
    public static InputMessageItemContentItem of(InputMessageItemContentItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputMessageItemContentItemObject}, or {@code null} when it has another form */
    public InputMessageItemContentItemObject asInputMessageItemContentItemObject() {
        return Json.<InputMessageItemContentItemObject>as(raw(), InputMessageItemContentItemObject::matches, InputMessageItemContentItemObject::of);
    }

    /** Creates this value from its {@code InputFile} form. */
    public static InputMessageItemContentItem of(InputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputFile}, or {@code null} when it has another form */
    public InputFile asInputFile() {
        return Json.<InputFile>as(raw(), InputFile::matches, InputFile::of);
    }

    /** Creates this value from its {@code InputAudio} form. */
    public static InputMessageItemContentItem of(InputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputAudio}, or {@code null} when it has another form */
    public InputAudio asInputAudio() {
        return Json.<InputAudio>as(raw(), InputAudio::matches, InputAudio::of);
    }

    /** Creates this value from its {@code InputVideo} form. */
    public static InputMessageItemContentItem of(InputVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputVideo}, or {@code null} when it has another form */
    public InputVideo asInputVideo() {
        return Json.<InputVideo>as(raw(), InputVideo::matches, InputVideo::of);
    }

    /** Creates this value from its {@code InputVideoReference} form. */
    public static InputMessageItemContentItem of(InputVideoReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputVideoReference}, or {@code null} when it has another form */
    public InputVideoReference asInputVideoReference() {
        return Json.<InputVideoReference>as(raw(), InputVideoReference::matches, InputVideoReference::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
