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
public final class ContentPartInputFile extends JsonValue {

    private ContentPartInputFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentPartInputFile of(Object raw) {
        return raw == null ? null : new ContentPartInputFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code input_file}, {@code null} (a list or map: empty) when absent
     */
    public MultimodalMedia inputFile() {
        return get("input_file", MultimodalMedia::of);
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
            json.put("type", "input_file");
        }

        /** Sets {@code input_file}.  */
        public Builder inputFile(MultimodalMedia value) {
            Json.put(json, "input_file", value);
            return this;
        }

        /** Sets {@code input_file}.  */
        public Builder inputFile(UnaryOperator<MultimodalMedia.Builder> spec) {
            Json.put(json, "input_file", spec.apply(MultimodalMedia.builder()).build());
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

        public ContentPartInputFile build() {

            Json.require(json, "input_file");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
