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
public final class EmbeddingsInputWithContentListItem extends JsonValue {

    private EmbeddingsInputWithContentListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EmbeddingsInputWithContentListItem of(Object raw) {
        return raw == null ? null : new EmbeddingsInputWithContentListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "content") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<EmbeddingsInputWithContentListItemContentItem> content() {
        return getList("content", Json.list(EmbeddingsInputWithContentListItemContentItem::of));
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
        public Builder content(List<EmbeddingsInputWithContentListItemContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(EmbeddingsInputWithContentListItemContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(EmbeddingsInputWithContentListItemContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(EmbeddingsInputWithContentListItemContentItemText value) {
            Json.add(json, "content", EmbeddingsInputWithContentListItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(EmbeddingsInputWithContentListItemContentItemImageUrl value) {
            Json.add(json, "content", EmbeddingsInputWithContentListItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ContentPartInputAudio value) {
            Json.add(json, "content", EmbeddingsInputWithContentListItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ContentPartInputVideo value) {
            Json.add(json, "content", EmbeddingsInputWithContentListItemContentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(ContentPartInputFile value) {
            Json.add(json, "content", EmbeddingsInputWithContentListItemContentItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public EmbeddingsInputWithContentListItem build() {

            Json.require(json, "content");

            return of(Json.copy(json));
        }
    }
}
