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
public final class CustomToolCallOutputItemOutputListItem extends JsonValue {

    private CustomToolCallOutputItemOutputListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomToolCallOutputItemOutputListItem of(Object raw) {
        return raw == null ? null : new CustomToolCallOutputItemOutputListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code InputText} form. */
    public static CustomToolCallOutputItemOutputListItem of(InputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputText}, or {@code null} when it has another form */
    public InputText asInputText() {
        return Json.<InputText>as(raw(), InputText::matches, InputText::of);
    }

    /** Creates this value from its {@code CustomToolCallOutputItemOutputListItemObject} form. */
    public static CustomToolCallOutputItemOutputListItem of(CustomToolCallOutputItemOutputListItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolCallOutputItemOutputListItemObject}, or {@code null} when it has another form */
    public CustomToolCallOutputItemOutputListItemObject asCustomToolCallOutputItemOutputListItemObject() {
        return Json.<CustomToolCallOutputItemOutputListItemObject>as(raw(), CustomToolCallOutputItemOutputListItemObject::matches, CustomToolCallOutputItemOutputListItemObject::of);
    }

    /** Creates this value from its {@code InputFile} form. */
    public static CustomToolCallOutputItemOutputListItem of(InputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputFile}, or {@code null} when it has another form */
    public InputFile asInputFile() {
        return Json.<InputFile>as(raw(), InputFile::matches, InputFile::of);
    }

    /** Creates this value from its {@code InputAudio} form. */
    public static CustomToolCallOutputItemOutputListItem of(InputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputAudio}, or {@code null} when it has another form */
    public InputAudio asInputAudio() {
        return Json.<InputAudio>as(raw(), InputAudio::matches, InputAudio::of);
    }

    /** Creates this value from its {@code InputVideo} form. */
    public static CustomToolCallOutputItemOutputListItem of(InputVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputVideo}, or {@code null} when it has another form */
    public InputVideo asInputVideo() {
        return Json.<InputVideo>as(raw(), InputVideo::matches, InputVideo::of);
    }
}
