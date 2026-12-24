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
public final class PrivateEndpointSettingsInputs extends JsonValue {

    private PrivateEndpointSettingsInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointSettingsInputs of(Object raw) {
        return raw == null ? null : new PrivateEndpointSettingsInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "audio") && Json.has(raw, "base64_files") && Json.has(raw, "base64_images") && Json.has(raw, "file_urls") && Json.has(raw, "image_urls") && raw != null;
    }

    /**
     * Accepts audio input. `null` keeps the provider default.
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public Boolean audio() {
        return get("audio", Json::bool);
    }

    /**
     * Accepts base64 file data. `null` keeps the provider default.
     *
     * @return JSON field {@code base64_files}, {@code null} (a list or map: empty) when absent
     */
    public Boolean base64Files() {
        return get("base64_files", Json::bool);
    }

    /**
     * Accepts base64 image data. `null` keeps the provider default.
     *
     * @return JSON field {@code base64_images}, {@code null} (a list or map: empty) when absent
     */
    public Boolean base64Images() {
        return get("base64_images", Json::bool);
    }

    /**
     * Accepts file URLs. `null` keeps the provider default.
     *
     * @return JSON field {@code file_urls}, {@code null} (a list or map: empty) when absent
     */
    public Boolean fileUrls() {
        return get("file_urls", Json::bool);
    }

    /**
     * Accepts image URLs. `null` keeps the provider default.
     *
     * @return JSON field {@code image_urls}, {@code null} (a list or map: empty) when absent
     */
    public Boolean imageUrls() {
        return get("image_urls", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}. Accepts audio input. `null` keeps the provider default. */
        public Builder audio(Boolean value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}. Accepts audio input. `null` keeps the provider default. */
        public Builder audio(boolean value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code audio}. */
        public Builder audioNull() {
            json.put("audio", JSONObject.NULL);
            return this;
        }

        /** Sets {@code base64_files}. Accepts base64 file data. `null` keeps the provider default. */
        public Builder base64Files(Boolean value) {
            Json.put(json, "base64_files", value);
            return this;
        }

        /** Sets {@code base64_files}. Accepts base64 file data. `null` keeps the provider default. */
        public Builder base64Files(boolean value) {
            Json.put(json, "base64_files", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code base64_files}. */
        public Builder base64FilesNull() {
            json.put("base64_files", JSONObject.NULL);
            return this;
        }

        /** Sets {@code base64_images}. Accepts base64 image data. `null` keeps the provider default. */
        public Builder base64Images(Boolean value) {
            Json.put(json, "base64_images", value);
            return this;
        }

        /** Sets {@code base64_images}. Accepts base64 image data. `null` keeps the provider default. */
        public Builder base64Images(boolean value) {
            Json.put(json, "base64_images", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code base64_images}. */
        public Builder base64ImagesNull() {
            json.put("base64_images", JSONObject.NULL);
            return this;
        }

        /** Sets {@code file_urls}. Accepts file URLs. `null` keeps the provider default. */
        public Builder fileUrls(Boolean value) {
            Json.put(json, "file_urls", value);
            return this;
        }

        /** Sets {@code file_urls}. Accepts file URLs. `null` keeps the provider default. */
        public Builder fileUrls(boolean value) {
            Json.put(json, "file_urls", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code file_urls}. */
        public Builder fileUrlsNull() {
            json.put("file_urls", JSONObject.NULL);
            return this;
        }

        /** Sets {@code image_urls}. Accepts image URLs. `null` keeps the provider default. */
        public Builder imageUrls(Boolean value) {
            Json.put(json, "image_urls", value);
            return this;
        }

        /** Sets {@code image_urls}. Accepts image URLs. `null` keeps the provider default. */
        public Builder imageUrls(boolean value) {
            Json.put(json, "image_urls", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code image_urls}. */
        public Builder imageUrlsNull() {
            json.put("image_urls", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointSettingsInputs build() {

            Json.require(json, "audio");

            Json.require(json, "base64_files");

            Json.require(json, "base64_images");

            Json.require(json, "file_urls");

            Json.require(json, "image_urls");

            return of(Json.copy(json));
        }
    }
}
