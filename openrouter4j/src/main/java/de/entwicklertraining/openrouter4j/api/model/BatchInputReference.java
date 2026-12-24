package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A batch input file or table in your own storage, named in place of `requests`. Available to allowlisted callers on Google Vertex BYOK endpoints only.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchInputReference extends JsonValue {

    private BatchInputReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchInputReference of(Object raw) {
        return raw == null ? null : new BatchInputReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "uri") && raw != null;
    }

    /**
     * URI of the batch input: a Cloud Storage file in the form `gs://bucket/object`, or a BigQuery table in the form `bq://project.dataset.table`. The input stays in your project and must already be in the provider batch input format.
     *
     * @return JSON field {@code uri}, {@code null} (a list or map: empty) when absent
     */
    public String uri() {
        return get("uri", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code uri}. URI of the batch input: a Cloud Storage file in the form `gs://bucket/object`, or a BigQuery table in the form `bq://project.dataset.table`. The input stays in your project and must already be in the provider batch input format. */
        public Builder uri(String value) {
            Json.put(json, "uri", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchInputReference build() {

            Json.require(json, "uri");

            return of(Json.copy(json));
        }
    }
}
