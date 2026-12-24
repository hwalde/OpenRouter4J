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
public final class ChatAssistantImagesItemImageUrl extends JsonValue {

    private ChatAssistantImagesItemImageUrl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatAssistantImagesItemImageUrl of(Object raw) {
        return raw == null ? null : new ChatAssistantImagesItemImageUrl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "url") && raw != null;
    }

    /**
     * URL or base64-encoded data of the generated image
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

        /** Sets {@code url}. URL or base64-encoded data of the generated image */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatAssistantImagesItemImageUrl build() {

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
