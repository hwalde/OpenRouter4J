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
public final class CreateEmbeddingsBodyInputList5ItemContentItemImageUrl extends JsonValue {

    private CreateEmbeddingsBodyInputList5ItemContentItemImageUrl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsBodyInputList5ItemContentItemImageUrl of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsBodyInputList5ItemContentItemImageUrl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_url") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, or {@code null} when absent
     */
    public CreateEmbeddingsBodyInputList5ItemContentItemImageUrlImageUrl imageUrl() {
        return get("image_url", CreateEmbeddingsBodyInputList5ItemContentItemImageUrlImageUrl::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
        public Builder imageUrl(CreateEmbeddingsBodyInputList5ItemContentItemImageUrlImageUrl value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(UnaryOperator<CreateEmbeddingsBodyInputList5ItemContentItemImageUrlImageUrl.Builder> spec) {
            Json.put(json, "image_url", spec.apply(CreateEmbeddingsBodyInputList5ItemContentItemImageUrlImageUrl.builder()).build());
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

        public CreateEmbeddingsBodyInputList5ItemContentItemImageUrl build() {

            Json.require(json, "image_url");

            Json.require(json, "type");

            return of(json);
        }
    }
}
