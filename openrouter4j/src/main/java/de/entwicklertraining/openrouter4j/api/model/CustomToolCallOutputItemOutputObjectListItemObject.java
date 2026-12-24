package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Image input content item. Provide either an image_url (a URL or a base64 data URL) or the file_id of an uploaded image. prompt_cache_breakpoint is forwarded only for image_url inputs; it is ignored when the image is sent by file_id.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CustomToolCallOutputItemOutputObjectListItemObject extends JsonValue {

    private CustomToolCallOutputItemOutputObjectListItemObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomToolCallOutputItemOutputObjectListItemObject of(Object raw) {
        return raw == null ? null : new CustomToolCallOutputItemOutputObjectListItemObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_image") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code detail}, {@code null} (a list or map: empty) when absent
     */
    public String detail() {
        return get("detail", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public String imageUrl() {
        return get("image_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_cache_breakpoint}, {@code null} (a list or map: empty) when absent
     */
    public PromptCacheBreakpoint promptCacheBreakpoint() {
        return get("prompt_cache_breakpoint", PromptCacheBreakpoint::of);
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
            json.put("type", "input_image");
        }

        /** Sets {@code detail}.  */
        public Builder detail(String value) {
            Json.put(json, "detail", value);
            return this;
        }

        /** Sets {@code file_id}.  */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code file_id}. */
        public Builder fileIdNull() {
            json.put("file_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(String value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code image_url}. */
        public Builder imageUrlNull() {
            json.put("image_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_cache_breakpoint}.  */
        public Builder promptCacheBreakpoint(PromptCacheBreakpoint value) {
            Json.put(json, "prompt_cache_breakpoint", value);
            return this;
        }

        /** Sets {@code prompt_cache_breakpoint}.  */
        public Builder promptCacheBreakpoint(UnaryOperator<PromptCacheBreakpoint.Builder> spec) {
            Json.put(json, "prompt_cache_breakpoint", spec.apply(PromptCacheBreakpoint.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_breakpoint}. */
        public Builder promptCacheBreakpointNull() {
            json.put("prompt_cache_breakpoint", JSONObject.NULL);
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

        public CustomToolCallOutputItemOutputObjectListItemObject build() {

            Json.require(json, "detail");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
