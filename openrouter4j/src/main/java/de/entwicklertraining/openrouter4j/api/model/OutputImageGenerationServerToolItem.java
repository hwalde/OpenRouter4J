package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:image_generation server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputImageGenerationServerToolItem extends JsonValue {

    private OutputImageGenerationServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputImageGenerationServerToolItem of(Object raw) {
        return raw == null ? null : new OutputImageGenerationServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:image_generation") && raw != null;
    }

    /**
     * The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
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
     * @return JSON field {@code imageB64}, {@code null} (a list or map: empty) when absent
     */
    public String imageB64() {
        return get("imageB64", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code imageUrl}, {@code null} (a list or map: empty) when absent
     */
    public String imageUrl() {
        return get("imageUrl", Json::string);
    }

    /**
     * The prompt (possibly rewritten) that the image was generated from.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * The generated image as a base64-encoded string or URL, matching OpenAI image_generation_call format
     *
     * @return JSON field {@code result}, {@code null} (a list or map: empty) when absent
     */
    public String result() {
        return get("result", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code revisedPrompt}, {@code null} (a list or map: empty) when absent
     */
    public String revisedPrompt() {
        return get("revisedPrompt", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public FailableToolCallStatus status() {
        return get("status", FailableToolCallStatus::of);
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
            json.put("type", "openrouter:image_generation");
        }

        /** Sets {@code error}. The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code imageB64}.  */
        public Builder imageB64(String value) {
            Json.put(json, "imageB64", value);
            return this;
        }

        /** Sets {@code imageUrl}.  */
        public Builder imageUrl(String value) {
            Json.put(json, "imageUrl", value);
            return this;
        }

        /** Sets {@code prompt}. The prompt (possibly rewritten) that the image was generated from. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code result}. The generated image as a base64-encoded string or URL, matching OpenAI image_generation_call format */
        public Builder result(String value) {
            Json.put(json, "result", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code result}. */
        public Builder resultNull() {
            json.put("result", JSONObject.NULL);
            return this;
        }

        /** Sets {@code revisedPrompt}.  */
        public Builder revisedPrompt(String value) {
            Json.put(json, "revisedPrompt", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(FailableToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", FailableToolCallStatus.of(value));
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

        public OutputImageGenerationServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
