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
public final class ServerToolInputName extends JsonValue {

    private ServerToolInputName(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolInputName of(Object raw) {
        return raw == null ? null : new ServerToolInputName(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * API formats that accept this spelling in `tools[].type`
     *
     * @return JSON field {@code api_formats}, or {@code null} when absent
     */
    public List<String> apiFormats() {
        return get("api_formats", Json.list(Json::string));
    }

    /**
     * What the call surfaces as on each accepting API format when requested under this spelling; a format is absent when the call is not visible to the caller
     *
     * @return JSON field {@code output_names}, or {@code null} when absent
     */
    public List<ServerToolOutputName> outputNames() {
        return get("output_names", Json.list(ServerToolOutputName::of));
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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

        /** Sets {@code api_formats}. API formats that accept this spelling in `tools[].type` */
        public Builder apiFormats(List<String> value) {
            Json.put(json, "api_formats", value);
            return this;
        }

        /** Sets {@code api_formats}. API formats that accept this spelling in `tools[].type` */
        public Builder apiFormats(String... values) {
            Json.put(json, "api_formats", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code output_names}. What the call surfaces as on each accepting API format when requested under this spelling; a format is absent when the call is not visible to the caller */
        public Builder outputNames(List<ServerToolOutputName> value) {
            Json.put(json, "output_names", value);
            return this;
        }

        /** Sets {@code output_names}. What the call surfaces as on each accepting API format when requested under this spelling; a format is absent when the call is not visible to the caller */
        public Builder outputNames(ServerToolOutputName... values) {
            Json.put(json, "output_names", java.util.Arrays.asList(values));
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

        public ServerToolInputName build() {

            Json.require(json, "api_formats");

            Json.require(json, "output_names");

            Json.require(json, "type");

            return of(json);
        }
    }
}
