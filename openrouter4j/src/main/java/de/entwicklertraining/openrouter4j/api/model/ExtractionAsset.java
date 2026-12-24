package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An image or PDF sent once and referenced by its key in the `assets` map. `data_base64` is the file in standard base64 with no `data:` prefix. Which formats are read is model-specific: a format the model cannot read fails with a 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExtractionAsset extends JsonValue {

    private ExtractionAsset(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionAsset of(Object raw) {
        return raw == null ? null : new ExtractionAsset(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data_base64") && Json.has(raw, "format") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data_base64}, {@code null} (a list or map: empty) when absent
     */
    public String dataBase64() {
        return get("data_base64", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public String format() {
        return get("format", Json::string);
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
        }

        /** Sets {@code data_base64}.  */
        public Builder dataBase64(String value) {
            Json.put(json, "data_base64", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(String value) {
            Json.put(json, "format", value);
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

        public ExtractionAsset build() {

            Json.require(json, "data_base64");

            Json.require(json, "format");

            return of(Json.copy(json));
        }
    }
}
