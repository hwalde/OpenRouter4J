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
public final class ThreeDGenerationRequest extends JsonValue {

    private ThreeDGenerationRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationRequest of(Object raw) {
        return raw == null ? null : new ThreeDGenerationRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model") && raw != null;
    }

    /**
     * Model slug, see the 3D model list.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Text prompt. Send exactly one of prompt and image_url.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * Public HTTPS URL of the input image; the 3D guide also names base64 data:image/ URIs. Send exactly one of prompt and image_url.
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public String imageUrl() {
        return get("image_url", Json::string);
    }

    /**
     * Additional views of the object, at most five, with image_url.
     *
     * @return JSON field {@code images}, {@code null} (a list or map: empty) when absent
     */
    public List<ThreeDGenerationRequestImagesItem> images() {
        return getList("images", Json.list(ThreeDGenerationRequestImagesItem::of));
    }

    /**
     * Mesh format: glb, obj, fbx, usdz, stl, usd or 3mf, as far as the model lists it; omit for the endpoint default.
     *
     * @return JSON field {@code output_format}, {@code null} (a list or map: empty) when absent
     */
    public String outputFormat() {
        return get("output_format", Json::string);
    }

    /**
     * Physically based materials, where the model lists it.
     *
     * @return JSON field {@code enable_pbr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enablePbr() {
        return get("enable_pbr", Json::bool);
    }

    /**
     * Target number of faces, where the model lists a range.
     *
     * @return JSON field {@code face_count}, {@code null} (a list or map: empty) when absent
     */
    public Long faceCount() {
        return get("face_count", Json::integer);
    }

    /**
     * Seed, where supported.
     *
     * @return JSON field {@code seed}, {@code null} (a list or map: empty) when absent
     */
    public Long seed() {
        return get("seed", Json::integer);
    }

    /**
     * Public HTTPS URL that receives the 3d.generation.completed or 3d.generation.failed webhook.
     *
     * @return JSON field {@code callback_url}, {@code null} (a list or map: empty) when absent
     */
    public String callbackUrl() {
        return get("callback_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationRequestProvider provider() {
        return get("provider", ThreeDGenerationRequestProvider::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code model}. Model slug, see the 3D model list. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code prompt}. Text prompt. Send exactly one of prompt and image_url. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code image_url}. Public HTTPS URL of the input image; the 3D guide also names base64 data:image/ URIs. Send exactly one of prompt and image_url. */
        public Builder imageUrl(String value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code images}. Additional views of the object, at most five, with image_url. */
        public Builder images(List<ThreeDGenerationRequestImagesItem> value) {
            Json.put(json, "images", value);
            return this;
        }

        /** Sets {@code images}. Additional views of the object, at most five, with image_url. */
        public Builder images(ThreeDGenerationRequestImagesItem... values) {
            Json.put(json, "images", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code images}. Additional views of the object, at most five, with image_url. */
        public Builder addImage(ThreeDGenerationRequestImagesItem value) {
            Json.add(json, "images", value);
            return this;
        }

        /** Adds one entry to {@code images}. Additional views of the object, at most five, with image_url. */
        public Builder addImage(UnaryOperator<ThreeDGenerationRequestImagesItem.Builder> spec) {
            Json.add(json, "images", spec.apply(ThreeDGenerationRequestImagesItem.builder()).build());
            return this;
        }

        /** Sets {@code output_format}. Mesh format: glb, obj, fbx, usdz, stl, usd or 3mf, as far as the model lists it; omit for the endpoint default. */
        public Builder outputFormat(String value) {
            Json.put(json, "output_format", value);
            return this;
        }

        /** Sets {@code enable_pbr}. Physically based materials, where the model lists it. */
        public Builder enablePbr(Boolean value) {
            Json.put(json, "enable_pbr", value);
            return this;
        }

        /** Sets {@code enable_pbr}. Physically based materials, where the model lists it. */
        public Builder enablePbr(boolean value) {
            Json.put(json, "enable_pbr", value);
            return this;
        }

        /** Sets {@code face_count}. Target number of faces, where the model lists a range. */
        public Builder faceCount(Long value) {
            Json.put(json, "face_count", value);
            return this;
        }

        /** Sets {@code face_count}. Target number of faces, where the model lists a range. */
        public Builder faceCount(long value) {
            Json.put(json, "face_count", value);
            return this;
        }

        /** Sets {@code seed}. Seed, where supported. */
        public Builder seed(Long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. Seed, where supported. */
        public Builder seed(long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code callback_url}. Public HTTPS URL that receives the 3d.generation.completed or 3d.generation.failed webhook. */
        public Builder callbackUrl(String value) {
            Json.put(json, "callback_url", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(ThreeDGenerationRequestProvider value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<ThreeDGenerationRequestProvider.Builder> spec) {
            Json.put(json, "provider", spec.apply(ThreeDGenerationRequestProvider.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationRequest build() {

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
