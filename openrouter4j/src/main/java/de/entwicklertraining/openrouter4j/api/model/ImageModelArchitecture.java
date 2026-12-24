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
public final class ImageModelArchitecture extends JsonValue {

    private ImageModelArchitecture(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageModelArchitecture of(Object raw) {
        return raw == null ? null : new ImageModelArchitecture(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_modalities") && Json.has(raw, "output_modalities") && raw != null;
    }

    /**
     * Supported input modalities
     *
     * @return JSON field {@code input_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageInputModality> inputModalities() {
        return getList("input_modalities", Json.list(ImageInputModality::of));
    }

    /**
     * Supported output modalities
     *
     * @return JSON field {@code output_modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageOutputModality> outputModalities() {
        return getList("output_modalities", Json.list(ImageOutputModality::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(List<ImageInputModality> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(ImageInputModality... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code input_modalities}. Supported input modalities */
        public Builder inputModalities(String... values) {
            Json.put(json, "input_modalities", java.util.Arrays.stream(values).map(ImageInputModality::of).toList());
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Supported input modalities */
        public Builder addInputModality(ImageInputModality value) {
            Json.add(json, "input_modalities", value);
            return this;
        }

        /** Adds one entry to {@code input_modalities}. Supported input modalities */
        public Builder addInputModality(String value) {
            Json.add(json, "input_modalities", ImageInputModality.of(value));
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(List<ImageOutputModality> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(ImageOutputModality... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code output_modalities}. Supported output modalities */
        public Builder outputModalities(String... values) {
            Json.put(json, "output_modalities", java.util.Arrays.stream(values).map(ImageOutputModality::of).toList());
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Supported output modalities */
        public Builder addOutputModality(ImageOutputModality value) {
            Json.add(json, "output_modalities", value);
            return this;
        }

        /** Adds one entry to {@code output_modalities}. Supported output modalities */
        public Builder addOutputModality(String value) {
            Json.add(json, "output_modalities", ImageOutputModality.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageModelArchitecture build() {

            Json.require(json, "input_modalities");

            Json.require(json, "output_modalities");

            return of(Json.copy(json));
        }
    }
}
