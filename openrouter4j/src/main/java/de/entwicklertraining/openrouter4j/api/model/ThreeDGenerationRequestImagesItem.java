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
public final class ThreeDGenerationRequestImagesItem extends JsonValue {

    private ThreeDGenerationRequestImagesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationRequestImagesItem of(Object raw) {
        return raw == null ? null : new ThreeDGenerationRequestImagesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "url") && Json.has(raw, "role") && raw != null;
    }

    /**
     * Public HTTPS URL of the view.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    /**
     * Which side of the object the image shows: back_view, left_view, right_view, top_view or bottom_view.
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code url}. Public HTTPS URL of the view. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets {@code role}. Which side of the object the image shows: back_view, left_view, right_view, top_view or bottom_view. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationRequestImagesItem build() {

            Json.require(json, "url");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}
