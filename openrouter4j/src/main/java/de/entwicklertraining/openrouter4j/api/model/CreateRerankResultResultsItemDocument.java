package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The document object echoing the original input (text and/or image)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankResultResultsItemDocument extends JsonValue {

    private CreateRerankResultResultsItemDocument(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankResultResultsItemDocument of(Object raw) {
        return raw == null ? null : new CreateRerankResultResultsItemDocument(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * The image (URL or data URI) from the original document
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

        /** Sets {@code image}. The image (URL or data URI) from the original document */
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

        public CreateRerankResultResultsItemDocument build() {

            return of(Json.copy(json));
        }
    }
}
