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
public final class CreateEmbeddingsBodyInputList5Item extends JsonValue {

    private CreateEmbeddingsBodyInputList5Item(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsBodyInputList5Item of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsBodyInputList5Item(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<CreateEmbeddingsBodyInputList5ItemContentItem> content() {
        return get("content", Json.list(CreateEmbeddingsBodyInputList5ItemContentItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code content}.  */
        public Builder content(List<CreateEmbeddingsBodyInputList5ItemContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(CreateEmbeddingsBodyInputList5ItemContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateEmbeddingsBodyInputList5Item build() {

            Json.require(json, "content");

            return of(json);
        }
    }
}
