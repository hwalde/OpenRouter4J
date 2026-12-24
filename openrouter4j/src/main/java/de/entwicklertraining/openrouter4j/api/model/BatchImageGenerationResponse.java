package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Image generation result of a batch request: image links and when they expire
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchImageGenerationResponse extends JsonValue {

    private BatchImageGenerationResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchImageGenerationResponse of(Object raw) {
        return raw == null ? null : new BatchImageGenerationResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created") && Json.has(raw, "data") && Json.has(raw, "expires_at") && raw != null;
    }

    /**
     * Unix timestamp (seconds) when the image was generated
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchImageGenerationImage> data() {
        return getList("data", Json.list(BatchImageGenerationImage::of));
    }

    /**
     * Unix timestamp (seconds) when the image URLs in `data` stop working. Download the images before then.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
    }

    /**
     * Generation ID of this request. Look up its cost and details with `GET /api/v1/generation?id=&lt;id&gt;`.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Images the provider returned without usable image data. Present only when some images of the request are missing; `data` lists the rest.
     *
     * @return JSON field {@code missing_images}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchImageGenerationMissingImage> missingImages() {
        return getList("missing_images", Json.list(BatchImageGenerationMissingImage::of));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationUsage usage() {
        return get("usage", ImageGenerationUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created}. Unix timestamp (seconds) when the image was generated */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp (seconds) when the image was generated */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(List<BatchImageGenerationImage> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(BatchImageGenerationImage... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(BatchImageGenerationImage value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<BatchImageGenerationImage.Builder> spec) {
            Json.add(json, "data", spec.apply(BatchImageGenerationImage.builder()).build());
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) when the image URLs in `data` stop working. Download the images before then. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) when the image URLs in `data` stop working. Download the images before then. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code id}. Generation ID of this request. Look up its cost and details with `GET /api/v1/generation?id=&lt;id&gt;`. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code missing_images}. Images the provider returned without usable image data. Present only when some images of the request are missing; `data` lists the rest. */
        public Builder missingImages(List<BatchImageGenerationMissingImage> value) {
            Json.put(json, "missing_images", value);
            return this;
        }

        /** Sets {@code missing_images}. Images the provider returned without usable image data. Present only when some images of the request are missing; `data` lists the rest. */
        public Builder missingImages(BatchImageGenerationMissingImage... values) {
            Json.put(json, "missing_images", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code missing_images}. Images the provider returned without usable image data. Present only when some images of the request are missing; `data` lists the rest. */
        public Builder addMissingImage(BatchImageGenerationMissingImage value) {
            Json.add(json, "missing_images", value);
            return this;
        }

        /** Adds one entry to {@code missing_images}. Images the provider returned without usable image data. Present only when some images of the request are missing; `data` lists the rest. */
        public Builder addMissingImage(UnaryOperator<BatchImageGenerationMissingImage.Builder> spec) {
            Json.add(json, "missing_images", spec.apply(BatchImageGenerationMissingImage.builder()).build());
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(ImageGenerationUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ImageGenerationUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ImageGenerationUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchImageGenerationResponse build() {

            Json.require(json, "created");

            Json.require(json, "data");

            Json.require(json, "expires_at");

            return of(Json.copy(json));
        }
    }
}
