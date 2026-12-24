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
public final class EmbeddingsInputWithContentListItemContentItem extends JsonValue {

    private EmbeddingsInputWithContentListItemContentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EmbeddingsInputWithContentListItemContentItem of(Object raw) {
        return raw == null ? null : new EmbeddingsInputWithContentListItemContentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code EmbeddingsInputWithContentListItemContentItemText} form. */
    public static EmbeddingsInputWithContentListItemContentItem of(EmbeddingsInputWithContentListItemContentItemText value) {
        return of((Object) value);
    }

    /** @return this value as {@code EmbeddingsInputWithContentListItemContentItemText}, or {@code null} when it has another form */
    public EmbeddingsInputWithContentListItemContentItemText asEmbeddingsInputWithContentListItemContentItemText() {
        return Json.<EmbeddingsInputWithContentListItemContentItemText>as(raw(), EmbeddingsInputWithContentListItemContentItemText::matches, EmbeddingsInputWithContentListItemContentItemText::of);
    }

    /** Creates this value from its {@code EmbeddingsInputWithContentListItemContentItemImageUrl} form. */
    public static EmbeddingsInputWithContentListItemContentItem of(EmbeddingsInputWithContentListItemContentItemImageUrl value) {
        return of((Object) value);
    }

    /** @return this value as {@code EmbeddingsInputWithContentListItemContentItemImageUrl}, or {@code null} when it has another form */
    public EmbeddingsInputWithContentListItemContentItemImageUrl asEmbeddingsInputWithContentListItemContentItemImageUrl() {
        return Json.<EmbeddingsInputWithContentListItemContentItemImageUrl>as(raw(), EmbeddingsInputWithContentListItemContentItemImageUrl::matches, EmbeddingsInputWithContentListItemContentItemImageUrl::of);
    }

    /** Creates this value from its {@code ContentPartInputAudio} form. */
    public static EmbeddingsInputWithContentListItemContentItem of(ContentPartInputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputAudio}, or {@code null} when it has another form */
    public ContentPartInputAudio asContentPartInputAudio() {
        return Json.<ContentPartInputAudio>as(raw(), ContentPartInputAudio::matches, ContentPartInputAudio::of);
    }

    /** Creates this value from its {@code ContentPartInputVideo} form. */
    public static EmbeddingsInputWithContentListItemContentItem of(ContentPartInputVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputVideo}, or {@code null} when it has another form */
    public ContentPartInputVideo asContentPartInputVideo() {
        return Json.<ContentPartInputVideo>as(raw(), ContentPartInputVideo::matches, ContentPartInputVideo::of);
    }

    /** Creates this value from its {@code ContentPartInputFile} form. */
    public static EmbeddingsInputWithContentListItemContentItem of(ContentPartInputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputFile}, or {@code null} when it has another form */
    public ContentPartInputFile asContentPartInputFile() {
        return Json.<ContentPartInputFile>as(raw(), ContentPartInputFile::matches, ContentPartInputFile::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
