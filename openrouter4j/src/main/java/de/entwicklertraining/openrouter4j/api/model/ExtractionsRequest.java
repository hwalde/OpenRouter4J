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
public final class ExtractionsRequest extends JsonValue {

    private ExtractionsRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ExtractionsRequest of(Object raw) {
        return raw == null ? null : new ExtractionsRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "fields") && Json.has(raw, "model") && raw != null;
    }

    /**
     * Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400.
     *
     * @return JSON field {@code assets}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ExtractionAsset> assets() {
        return getMap("assets", Json.map(ExtractionAsset::of));
    }

    /**
     * Map of field name to typed field spec.
     *
     * @return JSON field {@code fields}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, ExtractionsRequestFieldsValue> fields() {
        return getMap("fields", Json.map(ExtractionsRequestFieldsValue::of));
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
     * Provider routing preferences for the request.
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferences provider() {
        return get("provider", ProviderPreferences::of);
    }

    /**
     * ISO date that anchors dates written without a year.
     *
     * @return JSON field {@code reference_date}, {@code null} (a list or map: empty) when absent
     */
    public String referenceDate() {
        return get("reference_date", Json::string);
    }

    /**
     * A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters.
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
    }

    /**
     * The text to read from. May be empty or omitted only when the request carries assets, which are then read without being referenced by key.
     *
     * @return JSON field {@code state}, {@code null} (a list or map: empty) when absent
     */
    public String state() {
        return get("state", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code trace}, {@code null} (a list or map: empty) when absent
     */
    public TraceConfig trace() {
        return get("trace", TraceConfig::of);
    }

    /**
     *
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder assets(Map<String, ExtractionAsset> value) {
            Json.put(json, "assets", value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder addAsset(String key, ExtractionAsset value) {
            Json.entry(json, "assets", key, value);
            return this;
        }

        /** Adds one entry to {@code assets}. Assets keyed by reference string. Write a reference wherever the asset belongs in `state` or a field `instructions`; every asset must be referenced at least once, unless `state` is empty or omitted, in which case the assets are read without a reference. A `state` that is exactly the sole asset's key carries no text of its own and is read as file-only. A model that reads either text or a document per request, not both (ScaleDown Extract with a PDF), takes that form or an empty or omitted `state`: any other text around the key is state text and is rejected with 400. */
        public Builder addAsset(String key, UnaryOperator<ExtractionAsset.Builder> spec) {
            Json.entry(json, "assets", key, spec.apply(ExtractionAsset.builder()).build());
            return this;
        }

        /** Sets {@code fields}. Map of field name to typed field spec. */
        public Builder fields(Map<String, ExtractionsRequestFieldsValue> value) {
            Json.put(json, "fields", value);
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionsRequestFieldsValue value) {
            Json.entry(json, "fields", key, value);
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionTextField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionNumberField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDateField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionTimeField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDatetimeField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionDurationField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionListField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionEstimateField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Adds one entry to {@code fields}. Map of field name to typed field spec. */
        public Builder addField(String key, ExtractionForecastField value) {
            Json.entry(json, "fields", key, ExtractionsRequestFieldsValue.of(value));
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reference_date}. ISO date that anchors dates written without a year. */
        public Builder referenceDate(String value) {
            Json.put(json, "reference_date", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code state}. The text to read from. May be empty or omitted only when the request carries assets, which are then read without being referenced by key. */
        public Builder state(String value) {
            Json.put(json, "state", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code user}.  */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ExtractionsRequest build() {

            Json.require(json, "fields");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
