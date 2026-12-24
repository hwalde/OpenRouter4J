package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A single version of a preset.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetPresetVersionResponse extends JsonValue {

    private GetPresetVersionResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetPresetVersionResponse of(Object raw) {
        return raw == null ? null : new GetPresetVersionResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PresetDesignatedVersion data() {
        return get("data", PresetDesignatedVersion::of);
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
        public Builder data(PresetDesignatedVersion value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(UnaryOperator<PresetDesignatedVersion.Builder> spec) {
            Json.put(json, "data", spec.apply(PresetDesignatedVersion.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code data}. */
        public Builder dataNull() {
            json.put("data", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetPresetVersionResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
