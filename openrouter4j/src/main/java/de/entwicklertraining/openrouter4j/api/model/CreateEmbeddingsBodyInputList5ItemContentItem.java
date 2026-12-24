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
public final class CreateEmbeddingsBodyInputList5ItemContentItem extends JsonValue {

    private CreateEmbeddingsBodyInputList5ItemContentItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsBodyInputList5ItemContentItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code CreateEmbeddingsBodyInputList5ItemContentItemText} form. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(CreateEmbeddingsBodyInputList5ItemContentItemText value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreateEmbeddingsBodyInputList5ItemContentItemText}, or {@code null} when it has another form */
    public CreateEmbeddingsBodyInputList5ItemContentItemText asCreateEmbeddingsBodyInputList5ItemContentItemText() {
        return Json.<CreateEmbeddingsBodyInputList5ItemContentItemText>as(raw(), CreateEmbeddingsBodyInputList5ItemContentItemText::matches, CreateEmbeddingsBodyInputList5ItemContentItemText::of);
    }

    /** Creates this value from its {@code CreateEmbeddingsBodyInputList5ItemContentItemImageUrl} form. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(CreateEmbeddingsBodyInputList5ItemContentItemImageUrl value) {
        return of((Object) value);
    }

    /** @return this value as {@code CreateEmbeddingsBodyInputList5ItemContentItemImageUrl}, or {@code null} when it has another form */
    public CreateEmbeddingsBodyInputList5ItemContentItemImageUrl asCreateEmbeddingsBodyInputList5ItemContentItemImageUrl() {
        return Json.<CreateEmbeddingsBodyInputList5ItemContentItemImageUrl>as(raw(), CreateEmbeddingsBodyInputList5ItemContentItemImageUrl::matches, CreateEmbeddingsBodyInputList5ItemContentItemImageUrl::of);
    }

    /** Creates this value from its {@code ContentPartInputAudio} form. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(ContentPartInputAudio value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputAudio}, or {@code null} when it has another form */
    public ContentPartInputAudio asContentPartInputAudio() {
        return Json.<ContentPartInputAudio>as(raw(), ContentPartInputAudio::matches, ContentPartInputAudio::of);
    }

    /** Creates this value from its {@code ContentPartInputVideo} form. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(ContentPartInputVideo value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputVideo}, or {@code null} when it has another form */
    public ContentPartInputVideo asContentPartInputVideo() {
        return Json.<ContentPartInputVideo>as(raw(), ContentPartInputVideo::matches, ContentPartInputVideo::of);
    }

    /** Creates this value from its {@code ContentPartInputFile} form. */
    public static CreateEmbeddingsBodyInputList5ItemContentItem of(ContentPartInputFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartInputFile}, or {@code null} when it has another form */
    public ContentPartInputFile asContentPartInputFile() {
        return Json.<ContentPartInputFile>as(raw(), ContentPartInputFile::matches, ContentPartInputFile::of);
    }
}
