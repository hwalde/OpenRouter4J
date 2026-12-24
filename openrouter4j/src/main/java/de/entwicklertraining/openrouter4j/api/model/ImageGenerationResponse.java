package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Image generation response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationResponse extends JsonValue {

    private ImageGenerationResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationResponse of(Object raw) {
        return raw == null ? null : new ImageGenerationResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created") && Json.has(raw, "data") && raw != null;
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
     * Generated images
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageGenerationResponseDataItem> data() {
        return getList("data", Json.list(ImageGenerationResponseDataItem::of));
    }

    /**
     * Unix timestamp (seconds) of the earliest expiry among the `url`s in `data`; treat every URL as expired after it. Present only when URLs were issued.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAt() {
        return get("expires_at", Json::integer);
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

        /** Sets {@code data}. Generated images */
        public Builder data(List<ImageGenerationResponseDataItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. Generated images */
        public Builder data(ImageGenerationResponseDataItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. Generated images */
        public Builder addData(ImageGenerationResponseDataItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. Generated images */
        public Builder addData(UnaryOperator<ImageGenerationResponseDataItem.Builder> spec) {
            Json.add(json, "data", spec.apply(ImageGenerationResponseDataItem.builder()).build());
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) of the earliest expiry among the `url`s in `data`; treat every URL as expired after it. Present only when URLs were issued. */
        public Builder expiresAt(Long value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code expires_at}. Unix timestamp (seconds) of the earliest expiry among the `url`s in `data`; treat every URL as expired after it. Present only when URLs were issued. */
        public Builder expiresAt(long value) {
            Json.put(json, "expires_at", value);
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

        public ImageGenerationResponse build() {

            Json.require(json, "created");

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
