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
public final class CompletionResponse extends JsonValue {

    private CompletionResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CompletionResponse of(Object raw) {
        return raw == null ? null : new CompletionResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "choices") && raw != null;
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
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code created}, {@code null} (a list or map: empty) when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code system_fingerprint}, {@code null} (a list or map: empty) when absent
     */
    public String systemFingerprint() {
        return get("system_fingerprint", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code choices}, {@code null} (a list or map: empty) when absent
     */
    public List<CompletionChoice> choices() {
        return getList("choices", Json.list(CompletionChoice::of));
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ChatUsage usage() {
        return get("usage", ChatUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}.  */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code system_fingerprint}.  */
        public Builder systemFingerprint(String value) {
            Json.put(json, "system_fingerprint", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code system_fingerprint}. */
        public Builder systemFingerprintNull() {
            json.put("system_fingerprint", JSONObject.NULL);
            return this;
        }

        /** Sets {@code choices}.  */
        public Builder choices(List<CompletionChoice> value) {
            Json.put(json, "choices", value);
            return this;
        }

        /** Sets {@code choices}.  */
        public Builder choices(CompletionChoice... values) {
            Json.put(json, "choices", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code choices}.  */
        public Builder addChoice(CompletionChoice value) {
            Json.add(json, "choices", value);
            return this;
        }

        /** Adds one entry to {@code choices}.  */
        public Builder addChoice(UnaryOperator<CompletionChoice.Builder> spec) {
            Json.add(json, "choices", spec.apply(CompletionChoice.builder()).build());
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(ChatUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<ChatUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(ChatUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CompletionResponse build() {

            Json.require(json, "id");

            Json.require(json, "choices");

            return of(Json.copy(json));
        }
    }
}
