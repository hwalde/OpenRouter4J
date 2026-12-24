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
public final class OutputImageGenerationCallItem extends JsonValue {

    private OutputImageGenerationCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputImageGenerationCallItem of(Object raw) {
        return raw == null ? null : new OutputImageGenerationCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_generation_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code result}, {@code null} (a list or map: empty) when absent
     */
    public String result() {
        return get("result", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ImageGenerationStatus status() {
        return get("status", ImageGenerationStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * The prompt (possibly rewritten) that the image was generated from.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "image_generation_call");
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code result}.  */
        public Builder result(String value) {
            Json.put(json, "result", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code result}. */
        public Builder resultNull() {
            json.put("result", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ImageGenerationStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ImageGenerationStatus.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code prompt}. The prompt (possibly rewritten) that the image was generated from. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputImageGenerationCallItem build() {

            Json.require(json, "id");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
