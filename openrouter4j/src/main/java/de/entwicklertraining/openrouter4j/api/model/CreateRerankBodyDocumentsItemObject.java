package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A structured document with optional text and/or image content. At least one of `text` or `image` must be provided.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankBodyDocumentsItemObject extends JsonValue {

    private CreateRerankBodyDocumentsItemObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankBodyDocumentsItemObject of(Object raw) {
        return raw == null ? null : new CreateRerankBodyDocumentsItemObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * An image associated with the document, as a remote URL (http/https) or a base64-encoded data URI (data:image/...).
     *
     * @return JSON field {@code image}, {@code null} (a list or map: empty) when absent
     */
    public String image() {
        return get("image", Json::string);
    }

    /**
     * The document text
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code image}. An image associated with the document, as a remote URL (http/https) or a base64-encoded data URI (data:image/...). */
        public Builder image(String value) {
            Json.put(json, "image", value);
            return this;
        }

        /** Sets {@code text}. The document text */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateRerankBodyDocumentsItemObject build() {

            return of(Json.copy(json));
        }
    }
}
