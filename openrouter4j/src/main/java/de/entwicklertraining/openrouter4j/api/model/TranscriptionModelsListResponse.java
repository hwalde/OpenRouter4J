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
public final class TranscriptionModelsListResponse extends JsonValue {

    private TranscriptionModelsListResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TranscriptionModelsListResponse of(Object raw) {
        return raw == null ? null : new TranscriptionModelsListResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<TranscriptionModel> data() {
        return get("data", Json.list(TranscriptionModel::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<TranscriptionModel> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(TranscriptionModel... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TranscriptionModelsListResponse build() {

            Json.require(json, "data");

            return of(json);
        }
    }
}
