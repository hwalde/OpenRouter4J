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
public final class ServerToolEngine extends JsonValue {

    private ServerToolEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolEngine of(Object raw) {
        return raw == null ? null : new ServerToolEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "byok") && Json.has(raw, "data_regions") && Json.has(raw, "default_mode") && Json.has(raw, "executed_by") && Json.has(raw, "id") && Json.has(raw, "name") && Json.has(raw, "pricing") && Json.has(raw, "pricing_doc_url") && Json.has(raw, "pricing_source") && raw != null;
    }

    /**
     * Whether the engine needs the caller's own key, saved in plugin settings: `required` (OpenRouter holds none), `optional` (OpenRouter's key is used unless the caller saved one), or `none`
     *
     * @return JSON field {@code byok}, {@code null} (a list or map: empty) when absent
     */
    public String byok() {
        return get("byok", Json::string);
    }

    /**
     * The data regions whose requests this engine serves without leaving the region. A request pinned to a region can only use engines that list it; `global` is always listed.
     *
     * @return JSON field {@code data_regions}, {@code null} (a list or map: empty) when absent
     */
    public List<String> dataRegions() {
        return getList("data_regions", Json.list(Json::string));
    }

    /**
     * The `parameters.mode` a request without one runs and bills as; null for engines without modes. The `pricing[]` row with this `mode` is what an unmoded request bills
     *
     * @return JSON field {@code default_mode}, {@code null} (a list or map: empty) when absent
     */
    public String defaultMode() {
        return get("default_mode", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code executed_by}, {@code null} (a list or map: empty) when absent
     */
    public ServerToolExecutedBy executedBy() {
        return get("executed_by", ServerToolExecutedBy::of);
    }

    /**
     * The `parameters.engine` value that selects this engine; null for the single engine of a tool without an engine parameter
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * The rows OpenRouter bills; non-empty exactly when `pricing_source` is `openrouter`
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public List<ServerToolPrice> pricing() {
        return getList("pricing", Json.list(ServerToolPrice::of));
    }

    /**
     * Where the rates are documented when `pricing_source` is `provider` or `byok`; null otherwise
     *
     * @return JSON field {@code pricing_doc_url}, {@code null} (a list or map: empty) when absent
     */
    public String pricingDocUrl() {
        return get("pricing_doc_url", Json::string);
    }

    /**
     * Who bills the engine's calls beyond the model's tokens: `openrouter` (the `pricing` rows, from the caller's credits), `provider` (a per-call tool fee from the model's provider on the inference call, at its own rates), `byok` (the engine's vendor, against the caller's own key), or `none` (no charge)
     *
     * @return JSON field {@code pricing_source}, {@code null} (a list or map: empty) when absent
     */
    public String pricingSource() {
        return get("pricing_source", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code byok}. Whether the engine needs the caller's own key, saved in plugin settings: `required` (OpenRouter holds none), `optional` (OpenRouter's key is used unless the caller saved one), or `none` */
        public Builder byok(String value) {
            Json.put(json, "byok", value);
            return this;
        }

        /** Sets {@code data_regions}. The data regions whose requests this engine serves without leaving the region. A request pinned to a region can only use engines that list it; `global` is always listed. */
        public Builder dataRegions(List<String> value) {
            Json.put(json, "data_regions", value);
            return this;
        }

        /** Sets {@code data_regions}. The data regions whose requests this engine serves without leaving the region. A request pinned to a region can only use engines that list it; `global` is always listed. */
        public Builder dataRegions(String... values) {
            Json.put(json, "data_regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data_regions}. The data regions whose requests this engine serves without leaving the region. A request pinned to a region can only use engines that list it; `global` is always listed. */
        public Builder addDataRegion(String value) {
            Json.add(json, "data_regions", value);
            return this;
        }

        /** Sets {@code default_mode}. The `parameters.mode` a request without one runs and bills as; null for engines without modes. The `pricing[]` row with this `mode` is what an unmoded request bills */
        public Builder defaultMode(String value) {
            Json.put(json, "default_mode", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_mode}. */
        public Builder defaultModeNull() {
            json.put("default_mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code executed_by}.  */
        public Builder executedBy(ServerToolExecutedBy value) {
            Json.put(json, "executed_by", value);
            return this;
        }

        /** Sets {@code executed_by}.  */
        public Builder executedBy(String value) {
            Json.put(json, "executed_by", ServerToolExecutedBy.of(value));
            return this;
        }

        /** Sets {@code id}. The `parameters.engine` value that selects this engine; null for the single engine of a tool without an engine parameter */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code pricing}. The rows OpenRouter bills; non-empty exactly when `pricing_source` is `openrouter` */
        public Builder pricing(List<ServerToolPrice> value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}. The rows OpenRouter bills; non-empty exactly when `pricing_source` is `openrouter` */
        public Builder pricing(ServerToolPrice... values) {
            Json.put(json, "pricing", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code pricing}. The rows OpenRouter bills; non-empty exactly when `pricing_source` is `openrouter` */
        public Builder addPricing(ServerToolPrice value) {
            Json.add(json, "pricing", value);
            return this;
        }

        /** Adds one entry to {@code pricing}. The rows OpenRouter bills; non-empty exactly when `pricing_source` is `openrouter` */
        public Builder addPricing(UnaryOperator<ServerToolPrice.Builder> spec) {
            Json.add(json, "pricing", spec.apply(ServerToolPrice.builder()).build());
            return this;
        }

        /** Sets {@code pricing_doc_url}. Where the rates are documented when `pricing_source` is `provider` or `byok`; null otherwise */
        public Builder pricingDocUrl(String value) {
            Json.put(json, "pricing_doc_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code pricing_doc_url}. */
        public Builder pricingDocUrlNull() {
            json.put("pricing_doc_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pricing_source}. Who bills the engine's calls beyond the model's tokens: `openrouter` (the `pricing` rows, from the caller's credits), `provider` (a per-call tool fee from the model's provider on the inference call, at its own rates), `byok` (the engine's vendor, against the caller's own key), or `none` (no charge) */
        public Builder pricingSource(String value) {
            Json.put(json, "pricing_source", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolEngine build() {

            Json.require(json, "byok");

            Json.require(json, "data_regions");

            Json.require(json, "default_mode");

            Json.require(json, "executed_by");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "pricing");

            Json.require(json, "pricing_doc_url");

            Json.require(json, "pricing_source");

            return of(Json.copy(json));
        }
    }
}
