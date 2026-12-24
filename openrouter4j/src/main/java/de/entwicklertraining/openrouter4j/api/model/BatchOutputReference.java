package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The output location of a batch submitted with `input`, whose `results` are `null`. Returned only by `GET /batches/{id}`, once the batch has ended and the provider reported an output folder or table. Batch lists and responses for a batch with an unpaid charge leave it out.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchOutputReference extends JsonValue {

    private BatchOutputReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchOutputReference of(Object raw) {
        return raw == null ? null : new BatchOutputReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "uri") && raw != null;
    }

    /**
     * URI of the batch output in your own storage. For a Cloud Storage input file it is the output folder, in the form `gs://bucket/folder`, and the files are in the provider batch output format. For a BigQuery input table it is the output table, in the form `bq://project.dataset.table`.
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

        /** Sets {@code uri}. URI of the batch output in your own storage. For a Cloud Storage input file it is the output folder, in the form `gs://bucket/folder`, and the files are in the provider batch output format. For a BigQuery input table it is the output table, in the form `bq://project.dataset.table`. */
        public Builder uri(String value) {
            Json.put(json, "uri", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchOutputReference build() {

            Json.require(json, "uri");

            return of(Json.copy(json));
        }
    }
}
