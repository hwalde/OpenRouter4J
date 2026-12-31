package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Submit a 3D generation job: {@code POST /api/alpha/3d}
 *
 * <p>
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Create3dGenerationRequest extends OpenRouterRequest<Create3dGenerationResponse> {

    private final String url;
    private final String body;

    private Create3dGenerationRequest(Builder b) {
        super(b);
        this.url = "/3d" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public Create3dGenerationResponse createResponse(String responseBody) {
        return new Create3dGenerationResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, Create3dGenerationRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public Create3dGenerationRequest build() {
            if (whole == null) {

                Json.require(json, "model");

            }

            return new Create3dGenerationRequest(this);
        }

        @Override
        public Create3dGenerationResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public Create3dGenerationResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public Create3dGenerationResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
