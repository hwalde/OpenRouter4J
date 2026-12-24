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
public final class UpdateKeysResult extends JsonValue {

    private UpdateKeysResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateKeysResult of(Object raw) {
        return raw == null ? null : new UpdateKeysResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public UpdateKeysResultData data() {
        return get("data", UpdateKeysResultData::of);
    }

    /**
     * Present when the request disabled the key. Requests using the key may still succeed for up to this many seconds while the change propagates during normal operation.
     *
     * @return JSON field {@code propagation_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double propagationSeconds() {
        return get("propagation_seconds", Json::number);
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
        public Builder data(UpdateKeysResultData value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<UpdateKeysResultData.Builder> spec) {
            Json.put(json, "data", spec.apply(UpdateKeysResultData.builder()).build());
            return this;
        }

        /** Sets {@code propagation_seconds}. Present when the request disabled the key. Requests using the key may still succeed for up to this many seconds while the change propagates during normal operation. */
        public Builder propagationSeconds(Double value) {
            Json.put(json, "propagation_seconds", value);
            return this;
        }

        /** Sets {@code propagation_seconds}. Present when the request disabled the key. Requests using the key may still succeed for up to this many seconds while the change propagates during normal operation. */
        public Builder propagationSeconds(double value) {
            Json.put(json, "propagation_seconds", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateKeysResult build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
