package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter-specific details of a failed response, such as the alignment object of an alignment error.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenResponsesErrorMetadata extends JsonValue {

    private OpenResponsesErrorMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenResponsesErrorMetadata of(Object raw) {
        return raw == null ? null : new OpenResponsesErrorMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code alignment}, {@code null} (a list or map: empty) when absent
     */
    public OpenResponsesErrorMetadataAlignment alignment() {
        return get("alignment", OpenResponsesErrorMetadataAlignment::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(OpenResponsesErrorMetadataAlignment value) {
            Json.put(json, "alignment", value);
            return this;
        }

        /** Sets {@code alignment}.  */
        public Builder alignment(UnaryOperator<OpenResponsesErrorMetadataAlignment.Builder> spec) {
            Json.put(json, "alignment", spec.apply(OpenResponsesErrorMetadataAlignment.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenResponsesErrorMetadata build() {

            return of(Json.copy(json));
        }
    }
}
