package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Error event in the stream
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesErrorEvent extends JsonValue {

    private MessagesErrorEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesErrorEvent of(Object raw) {
        return raw == null ? null : new MessagesErrorEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public MessagesErrorEventError error() {
        return get("error", MessagesErrorEventError::of);
    }

    /**
     *
     *
     * @return JSON field {@code openrouter_metadata}, {@code null} (a list or map: empty) when absent
     */
    public OpenRouterMetadata openrouterMetadata() {
        return get("openrouter_metadata", OpenRouterMetadata::of);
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
            json.put("type", "error");
        }

        /** Sets {@code error}.  */
        public Builder error(MessagesErrorEventError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<MessagesErrorEventError.Builder> spec) {
            Json.put(json, "error", spec.apply(MessagesErrorEventError.builder()).build());
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(OpenRouterMetadata value) {
            Json.put(json, "openrouter_metadata", value);
            return this;
        }

        /** Sets {@code openrouter_metadata}.  */
        public Builder openrouterMetadata(UnaryOperator<OpenRouterMetadata.Builder> spec) {
            Json.put(json, "openrouter_metadata", spec.apply(OpenRouterMetadata.builder()).build());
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

        public MessagesErrorEvent build() {

            Json.require(json, "error");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
