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
public final class CodeInterpreterFileOutput extends JsonValue {

    private CodeInterpreterFileOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CodeInterpreterFileOutput of(Object raw) {
        return raw == null ? null : new CodeInterpreterFileOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "file") && raw != null;
    }

    /**
     * Provider-issued download URL for the generated file. Typically signed and time-limited (see `expires_at`); fetch promptly rather than persisting the URL.
     *
     * @return JSON field {@code download_url}, {@code null} (a list or map: empty) when absent
     */
    public String downloadUrl() {
        return get("download_url", Json::string);
    }

    /**
     * Provider error code when generating or persisting the file failed; null or absent on success.
     *
     * @return JSON field {@code error_code}, {@code null} (a list or map: empty) when absent
     */
    public String errorCode() {
        return get("error_code", Json::string);
    }

    /**
     * When the `download_url` stops working, as an ISO 8601 timestamp. After this time the file must be regenerated.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code filename}, {@code null} (a list or map: empty) when absent
     */
    public String filename() {
        return get("filename", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code media_type}, {@code null} (a list or map: empty) when absent
     */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code sha256}, {@code null} (a list or map: empty) when absent
     */
    public String sha256() {
        return get("sha256", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long sizeBytes() {
        return get("size_bytes", Json::integer);
    }

    /**
     * Provider-reported readiness of the generated file (e.g. `ready`). Values other than `ready` indicate the artifact may not be downloadable.
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("type", "file");
        }

        /** Sets {@code download_url}. Provider-issued download URL for the generated file. Typically signed and time-limited (see `expires_at`); fetch promptly rather than persisting the URL. */
        public Builder downloadUrl(String value) {
            Json.put(json, "download_url", value);
            return this;
        }

        /** Sets {@code error_code}. Provider error code when generating or persisting the file failed; null or absent on success. */
        public Builder errorCode(String value) {
            Json.put(json, "error_code", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error_code}. */
        public Builder errorCodeNull() {
            json.put("error_code", JSONObject.NULL);
            return this;
        }

        /** Sets {@code expires_at}. When the `download_url` stops working, as an ISO 8601 timestamp. After this time the file must be regenerated. */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code filename}.  */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code media_type}.  */
        public Builder mediaType(String value) {
            Json.put(json, "media_type", value);
            return this;
        }

        /** Sets {@code sha256}.  */
        public Builder sha256(String value) {
            Json.put(json, "sha256", value);
            return this;
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(Long value) {
            Json.put(json, "size_bytes", value);
            return this;
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(long value) {
            Json.put(json, "size_bytes", value);
            return this;
        }

        /** Sets {@code status}. Provider-reported readiness of the generated file (e.g. `ready`). Values other than `ready` indicate the artifact may not be downloadable. */
        public Builder status(String value) {
            Json.put(json, "status", value);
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

        public CodeInterpreterFileOutput build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
