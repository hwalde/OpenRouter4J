package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A transparent PNG overlay (arrows, circles, annotations) with the same dimensions as the first reference image, as a base64 data URL or HTTP(S) URL, guiding where an edit applies. Image-to-image requests only; honored by models with markup-guided editing (OpenAI gpt-image-2.6) and ignored otherwise.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationRequestMarkup extends JsonValue {

    private ImageGenerationRequestMarkup(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationRequestMarkup of(Object raw) {
        return raw == null ? null : new ImageGenerationRequestMarkup(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_url") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public ContentPartImageImageUrl imageUrl() {
        return get("image_url", ContentPartImageImageUrl::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "image_url");
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(ContentPartImageImageUrl value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(UnaryOperator<ContentPartImageImageUrl.Builder> spec) {
            Json.put(json, "image_url", spec.apply(ContentPartImageImageUrl.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationRequestMarkup build() {

            Json.require(json, "image_url");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
