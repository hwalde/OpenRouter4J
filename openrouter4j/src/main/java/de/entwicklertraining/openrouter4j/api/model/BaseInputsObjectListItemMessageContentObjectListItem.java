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
public final class BaseInputsObjectListItemMessageContentObjectListItem extends JsonValue {

    private BaseInputsObjectListItemMessageContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsObjectListItemMessageContentObjectListItem of(Object raw) {
        return raw == null ? null : new BaseInputsObjectListItemMessageContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code InputText} form. */
    public static BaseInputsObjectListItemMessageContentObjectListItem of(InputText value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputText}, or {@code null} when it has another form */
    public InputText asInputText() {
        return Json.<InputText>as(raw(), InputText::matches, InputText::of);
    }

    /** Creates this value from its {@code InputImage} form. */
    public static BaseInputsObjectListItemMessageContentObjectListItem of(InputImage value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputImage}, or {@code null} when it has another form */
    public InputImage asInputImage() {
        return Json.<InputImage>as(raw(), InputImage::matches, InputImage::of);
    }

    /** Creates this value from its {@code InputFile} form. */
    public static BaseInputsObjectListItemMessageContentObjectListItem of(InputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputFile}, or {@code null} when it has another form */
    public InputFile asInputFile() {
        return Json.<InputFile>as(raw(), InputFile::matches, InputFile::of);
    }

    /** Creates this value from its {@code InputAudio} form. */
    public static BaseInputsObjectListItemMessageContentObjectListItem of(InputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputAudio}, or {@code null} when it has another form */
    public InputAudio asInputAudio() {
        return Json.<InputAudio>as(raw(), InputAudio::matches, InputAudio::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
