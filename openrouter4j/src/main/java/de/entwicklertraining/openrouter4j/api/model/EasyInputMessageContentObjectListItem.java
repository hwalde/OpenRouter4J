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
public final class EasyInputMessageContentObjectListItem extends JsonValue {

    private EasyInputMessageContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EasyInputMessageContentObjectListItem of(Object raw) {
        return raw == null ? null : new EasyInputMessageContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code InputText} form. */
    public static EasyInputMessageContentObjectListItem of(InputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputText}, or {@code null} when it has another form */
    public InputText asInputText() {
        return Json.<InputText>as(raw(), InputText::matches, InputText::of);
    }

    /** Creates this value from its {@code EasyInputMessageContentObjectListItemObject} form. */
    public static EasyInputMessageContentObjectListItem of(EasyInputMessageContentObjectListItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code EasyInputMessageContentObjectListItemObject}, or {@code null} when it has another form */
    public EasyInputMessageContentObjectListItemObject asEasyInputMessageContentObjectListItemObject() {
        return Json.<EasyInputMessageContentObjectListItemObject>as(raw(), EasyInputMessageContentObjectListItemObject::matches, EasyInputMessageContentObjectListItemObject::of);
    }

    /** Creates this value from its {@code InputFile} form. */
    public static EasyInputMessageContentObjectListItem of(InputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputFile}, or {@code null} when it has another form */
    public InputFile asInputFile() {
        return Json.<InputFile>as(raw(), InputFile::matches, InputFile::of);
    }

    /** Creates this value from its {@code InputAudio} form. */
    public static EasyInputMessageContentObjectListItem of(InputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputAudio}, or {@code null} when it has another form */
    public InputAudio asInputAudio() {
        return Json.<InputAudio>as(raw(), InputAudio::matches, InputAudio::of);
    }

    /** Creates this value from its {@code InputVideo} form. */
    public static EasyInputMessageContentObjectListItem of(InputVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputVideo}, or {@code null} when it has another form */
    public InputVideo asInputVideo() {
        return Json.<InputVideo>as(raw(), InputVideo::matches, InputVideo::of);
    }

    /** Creates this value from its {@code InputVideoReference} form. */
    public static EasyInputMessageContentObjectListItem of(InputVideoReference value) {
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
