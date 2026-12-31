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
public final class ThreeDModelPricing extends JsonValue {

    private ThreeDModelPricing(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDModelPricing of(Object raw) {
        return raw == null ? null : new ThreeDModelPricing(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "request") && raw != null;
    }

    /**
     * Base USD per successful generation; not a quote.
     *
     * @return JSON field {@code request}, {@code null} (a list or map: empty) when absent
     */
    public String request() {
        return get("request", Json::string);
    }

    /**
     * Base USD per successful generation from an image; not a quote.
     *
     * @return JSON field {@code image_request}, {@code null} (a list or map: empty) when absent
     */
    public String imageRequest() {
        return get("image_request", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code request}. Base USD per successful generation; not a quote. */
        public Builder request(String value) {
            Json.put(json, "request", value);
            return this;
        }

        /** Sets {@code image_request}. Base USD per successful generation from an image; not a quote. */
        public Builder imageRequest(String value) {
            Json.put(json, "image_request", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDModelPricing build() {

            Json.require(json, "request");

            return of(Json.copy(json));
        }
    }
}
