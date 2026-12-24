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
public final class ChatAssistantImagesItem extends JsonValue {

    private ChatAssistantImagesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatAssistantImagesItem of(Object raw) {
        return raw == null ? null : new ChatAssistantImagesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "image_url") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public ChatAssistantImagesItemImageUrl imageUrl() {
        return get("image_url", ChatAssistantImagesItemImageUrl::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(ChatAssistantImagesItemImageUrl value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(UnaryOperator<ChatAssistantImagesItemImageUrl.Builder> spec) {
            Json.put(json, "image_url", spec.apply(ChatAssistantImagesItemImageUrl.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatAssistantImagesItem build() {

            Json.require(json, "image_url");

            return of(Json.copy(json));
        }
    }
}
