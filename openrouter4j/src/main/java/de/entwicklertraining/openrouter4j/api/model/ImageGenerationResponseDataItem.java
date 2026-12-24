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
public final class ImageGenerationResponseDataItem extends JsonValue {

    private ImageGenerationResponseDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationResponseDataItem of(Object raw) {
        return raw == null ? null : new ImageGenerationResponseDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Base64-encoded image bytes. Present unless the request asked for `response_format: "url"` and `url` was issued.
     *
     * @return JSON field {@code b64_json}, {@code null} (a list or map: empty) when absent
     */
    public String b64Json() {
        return get("b64_json", Json::string);
    }

    /** @return the decoded {@code b64_json}, or {@code null} when absent */
    public byte[] b64JsonBytes() {
        return Json.base64(b64Json());
    }

    /**
     * Encrypted provider state for continuing an edit of this image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`. Pass the entries back unchanged as `image_edit_details`, together with this image in `input_references`, on a follow-up image-to-image request to the same provider. Present only when the provider returned it.
     *
     * @return JSON field {@code image_edit_details}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageEditDetail> imageEditDetails() {
        return getList("image_edit_details", Json.list(ImageEditDetail::of));
    }

    /**
     *
     *
     * @return JSON field {@code layer}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationLayer layer() {
        return get("layer", ImageGenerationLayer::of);
    }

    /**
     * Media type (MIME type) of the image, e.g. `image/png`, `image/jpeg`, `image/webp`, `image/svg+xml`. May be omitted if the format could not be determined.
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /**
     * Signed download URL for the image bytes, issued for `response_format: "url"` requests. Valid until `expires_at`. Absent when the response fell back to `b64_json`.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code b64_json}. Base64-encoded image bytes. Present unless the request asked for `response_format: "url"` and `url` was issued. */
        public Builder b64Json(String value) {
            Json.put(json, "b64_json", value);
            return this;
        }

        /** Sets {@code image_edit_details}. Encrypted provider state for continuing an edit of this image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`. Pass the entries back unchanged as `image_edit_details`, together with this image in `input_references`, on a follow-up image-to-image request to the same provider. Present only when the provider returned it. */
        public Builder imageEditDetails(List<ImageEditDetail> value) {
            Json.put(json, "image_edit_details", value);
            return this;
        }

        /** Sets {@code image_edit_details}. Encrypted provider state for continuing an edit of this image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`. Pass the entries back unchanged as `image_edit_details`, together with this image in `input_references`, on a follow-up image-to-image request to the same provider. Present only when the provider returned it. */
        public Builder imageEditDetails(ImageEditDetail... values) {
            Json.put(json, "image_edit_details", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code image_edit_details}. Encrypted provider state for continuing an edit of this image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`. Pass the entries back unchanged as `image_edit_details`, together with this image in `input_references`, on a follow-up image-to-image request to the same provider. Present only when the provider returned it. */
        public Builder addImageEditDetail(ImageEditDetail value) {
            Json.add(json, "image_edit_details", value);
            return this;
        }

        /** Adds one entry to {@code image_edit_details}. Encrypted provider state for continuing an edit of this image, such as OpenAI gpt-image `encrypted_edit_state` or the Gemini image `thoughtSignature`. Pass the entries back unchanged as `image_edit_details`, together with this image in `input_references`, on a follow-up image-to-image request to the same provider. Present only when the provider returned it. */
        public Builder addImageEditDetail(UnaryOperator<ImageEditDetail.Builder> spec) {
            Json.add(json, "image_edit_details", spec.apply(ImageEditDetail.builder()).build());
            return this;
        }

        /** Sets {@code layer}.  */
        public Builder layer(ImageGenerationLayer value) {
            Json.put(json, "layer", value);
            return this;
        }

        /** Sets {@code layer}.  */
        public Builder layer(UnaryOperator<ImageGenerationLayer.Builder> spec) {
            Json.put(json, "layer", spec.apply(ImageGenerationLayer.builder()).build());
            return this;
        }

        /** Sets {@code media_type}. Media type (MIME type) of the image, e.g. `image/png`, `image/jpeg`, `image/webp`, `image/svg+xml`. May be omitted if the format could not be determined. */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code url}. Signed download URL for the image bytes, issued for `response_format: "url"` requests. Valid until `expires_at`. Absent when the response fell back to `b64_json`. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationResponseDataItem build() {

            return of(Json.copy(json));
        }
    }
}
