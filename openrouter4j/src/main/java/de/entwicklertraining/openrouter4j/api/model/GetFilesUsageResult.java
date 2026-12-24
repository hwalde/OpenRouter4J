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
public final class GetFilesUsageResult extends JsonValue {

    private GetFilesUsageResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetFilesUsageResult of(Object raw) {
        return raw == null ? null : new GetFilesUsageResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "limit_bytes") && Json.has(raw, "used_bytes") && Json.has(raw, "workspace") && raw != null;
    }

    /**
     * Entity storage cap in bytes; `null` when the entity has no cap.
     *
     * @return JSON field {@code limit_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long limitBytes() {
        return get("limit_bytes", Json::integer);
    }

    /**
     * Bytes stored across every workspace of the entity.
     *
     * @return JSON field {@code used_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long usedBytes() {
        return get("used_bytes", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code workspace}, {@code null} (a list or map: empty) when absent
     */
    public GetFilesUsageResultWorkspace workspace() {
        return get("workspace", GetFilesUsageResultWorkspace::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code limit_bytes}. Entity storage cap in bytes; `null` when the entity has no cap. */
        public Builder limitBytes(Long value) {
            Json.put(json, "limit_bytes", value);
            return this;
        }

        /** Sets {@code limit_bytes}. Entity storage cap in bytes; `null` when the entity has no cap. */
        public Builder limitBytes(long value) {
            Json.put(json, "limit_bytes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_bytes}. */
        public Builder limitBytesNull() {
            json.put("limit_bytes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code used_bytes}. Bytes stored across every workspace of the entity. */
        public Builder usedBytes(Long value) {
            Json.put(json, "used_bytes", value);
            return this;
        }

        /** Sets {@code used_bytes}. Bytes stored across every workspace of the entity. */
        public Builder usedBytes(long value) {
            Json.put(json, "used_bytes", value);
            return this;
        }

        /** Sets {@code workspace}.  */
        public Builder workspace(GetFilesUsageResultWorkspace value) {
            Json.put(json, "workspace", value);
            return this;
        }

        /** Sets {@code workspace}.  */
        public Builder workspace(UnaryOperator<GetFilesUsageResultWorkspace.Builder> spec) {
            Json.put(json, "workspace", spec.apply(GetFilesUsageResultWorkspace.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetFilesUsageResult build() {

            Json.require(json, "limit_bytes");

            Json.require(json, "used_bytes");

            Json.require(json, "workspace");

            return of(Json.copy(json));
        }
    }
}
