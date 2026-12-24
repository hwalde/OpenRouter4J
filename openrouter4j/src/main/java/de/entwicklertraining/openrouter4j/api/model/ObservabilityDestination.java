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
public final class ObservabilityDestination extends JsonValue {

    private ObservabilityDestination(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityDestination of(Object raw) {
        return raw == null ? null : new ObservabilityDestination(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ObservabilityArizeDestination} form. */
    public static ObservabilityDestination of(ObservabilityArizeDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityArizeDestination}, or {@code null} when it has another form */
    public ObservabilityArizeDestination asObservabilityArizeDestination() {
        return Json.<ObservabilityArizeDestination>as(raw(), ObservabilityArizeDestination::matches, ObservabilityArizeDestination::of);
    }

    /** Creates this value from its {@code ObservabilityBraintrustDestination} form. */
    public static ObservabilityDestination of(ObservabilityBraintrustDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityBraintrustDestination}, or {@code null} when it has another form */
    public ObservabilityBraintrustDestination asObservabilityBraintrustDestination() {
        return Json.<ObservabilityBraintrustDestination>as(raw(), ObservabilityBraintrustDestination::matches, ObservabilityBraintrustDestination::of);
    }

    /** Creates this value from its {@code ObservabilityClickhouseDestination} form. */
    public static ObservabilityDestination of(ObservabilityClickhouseDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityClickhouseDestination}, or {@code null} when it has another form */
    public ObservabilityClickhouseDestination asObservabilityClickhouseDestination() {
        return Json.<ObservabilityClickhouseDestination>as(raw(), ObservabilityClickhouseDestination::matches, ObservabilityClickhouseDestination::of);
    }

    /** Creates this value from its {@code ObservabilityDatadogDestination} form. */
    public static ObservabilityDestination of(ObservabilityDatadogDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityDatadogDestination}, or {@code null} when it has another form */
    public ObservabilityDatadogDestination asObservabilityDatadogDestination() {
        return Json.<ObservabilityDatadogDestination>as(raw(), ObservabilityDatadogDestination::matches, ObservabilityDatadogDestination::of);
    }

    /** Creates this value from its {@code ObservabilityGrafanaDestination} form. */
    public static ObservabilityDestination of(ObservabilityGrafanaDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityGrafanaDestination}, or {@code null} when it has another form */
    public ObservabilityGrafanaDestination asObservabilityGrafanaDestination() {
        return Json.<ObservabilityGrafanaDestination>as(raw(), ObservabilityGrafanaDestination::matches, ObservabilityGrafanaDestination::of);
    }

    /** Creates this value from its {@code ObservabilityLangfuseDestination} form. */
    public static ObservabilityDestination of(ObservabilityLangfuseDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityLangfuseDestination}, or {@code null} when it has another form */
    public ObservabilityLangfuseDestination asObservabilityLangfuseDestination() {
        return Json.<ObservabilityLangfuseDestination>as(raw(), ObservabilityLangfuseDestination::matches, ObservabilityLangfuseDestination::of);
    }

    /** Creates this value from its {@code ObservabilityLangsmithDestination} form. */
    public static ObservabilityDestination of(ObservabilityLangsmithDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityLangsmithDestination}, or {@code null} when it has another form */
    public ObservabilityLangsmithDestination asObservabilityLangsmithDestination() {
        return Json.<ObservabilityLangsmithDestination>as(raw(), ObservabilityLangsmithDestination::matches, ObservabilityLangsmithDestination::of);
    }

    /** Creates this value from its {@code ObservabilityNewrelicDestination} form. */
    public static ObservabilityDestination of(ObservabilityNewrelicDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityNewrelicDestination}, or {@code null} when it has another form */
    public ObservabilityNewrelicDestination asObservabilityNewrelicDestination() {
        return Json.<ObservabilityNewrelicDestination>as(raw(), ObservabilityNewrelicDestination::matches, ObservabilityNewrelicDestination::of);
    }

    /** Creates this value from its {@code ObservabilityOpikDestination} form. */
    public static ObservabilityDestination of(ObservabilityOpikDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityOpikDestination}, or {@code null} when it has another form */
    public ObservabilityOpikDestination asObservabilityOpikDestination() {
        return Json.<ObservabilityOpikDestination>as(raw(), ObservabilityOpikDestination::matches, ObservabilityOpikDestination::of);
    }

    /** Creates this value from its {@code ObservabilityOtelCollectorDestination} form. */
    public static ObservabilityDestination of(ObservabilityOtelCollectorDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityOtelCollectorDestination}, or {@code null} when it has another form */
    public ObservabilityOtelCollectorDestination asObservabilityOtelCollectorDestination() {
        return Json.<ObservabilityOtelCollectorDestination>as(raw(), ObservabilityOtelCollectorDestination::matches, ObservabilityOtelCollectorDestination::of);
    }

    /** Creates this value from its {@code ObservabilityPosthogDestination} form. */
    public static ObservabilityDestination of(ObservabilityPosthogDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityPosthogDestination}, or {@code null} when it has another form */
    public ObservabilityPosthogDestination asObservabilityPosthogDestination() {
        return Json.<ObservabilityPosthogDestination>as(raw(), ObservabilityPosthogDestination::matches, ObservabilityPosthogDestination::of);
    }

    /** Creates this value from its {@code ObservabilityRampDestination} form. */
    public static ObservabilityDestination of(ObservabilityRampDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityRampDestination}, or {@code null} when it has another form */
    public ObservabilityRampDestination asObservabilityRampDestination() {
        return Json.<ObservabilityRampDestination>as(raw(), ObservabilityRampDestination::matches, ObservabilityRampDestination::of);
    }

    /** Creates this value from its {@code ObservabilityS3Destination} form. */
    public static ObservabilityDestination of(ObservabilityS3Destination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityS3Destination}, or {@code null} when it has another form */
    public ObservabilityS3Destination asObservabilityS3Destination() {
        return Json.<ObservabilityS3Destination>as(raw(), ObservabilityS3Destination::matches, ObservabilityS3Destination::of);
    }

    /** Creates this value from its {@code ObservabilitySentryDestination} form. */
    public static ObservabilityDestination of(ObservabilitySentryDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilitySentryDestination}, or {@code null} when it has another form */
    public ObservabilitySentryDestination asObservabilitySentryDestination() {
        return Json.<ObservabilitySentryDestination>as(raw(), ObservabilitySentryDestination::matches, ObservabilitySentryDestination::of);
    }

    /** Creates this value from its {@code ObservabilitySnowflakeDestination} form. */
    public static ObservabilityDestination of(ObservabilitySnowflakeDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilitySnowflakeDestination}, or {@code null} when it has another form */
    public ObservabilitySnowflakeDestination asObservabilitySnowflakeDestination() {
        return Json.<ObservabilitySnowflakeDestination>as(raw(), ObservabilitySnowflakeDestination::matches, ObservabilitySnowflakeDestination::of);
    }

    /** Creates this value from its {@code ObservabilityWeaveDestination} form. */
    public static ObservabilityDestination of(ObservabilityWeaveDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityWeaveDestination}, or {@code null} when it has another form */
    public ObservabilityWeaveDestination asObservabilityWeaveDestination() {
        return Json.<ObservabilityWeaveDestination>as(raw(), ObservabilityWeaveDestination::matches, ObservabilityWeaveDestination::of);
    }

    /** Creates this value from its {@code ObservabilityWebhookDestination} form. */
    public static ObservabilityDestination of(ObservabilityWebhookDestination value) {
        return of((Object) value);
    }

    /** @return this value as {@code ObservabilityWebhookDestination}, or {@code null} when it has another form */
    public ObservabilityWebhookDestination asObservabilityWebhookDestination() {
        return Json.<ObservabilityWebhookDestination>as(raw(), ObservabilityWebhookDestination::matches, ObservabilityWebhookDestination::of);
    }

    /** @return JSON field {@code api_key_hashes}, which every form has, or {@code null} when absent */
    public List<String> apiKeyHashes() {
        return getList("api_key_hashes", Json.list(Json::string));
    }

    /** @return JSON field {@code broadcast_generation_cost}, which every form has, or {@code null} when absent */
    public Boolean broadcastGenerationCost() {
        return get("broadcast_generation_cost", Json::bool);
    }

    /** @return JSON field {@code broadcast_generation_cost_allocation}, which every form has, or {@code null} when absent */
    public Boolean broadcastGenerationCostAllocation() {
        return get("broadcast_generation_cost_allocation", Json::bool);
    }

    /** @return JSON field {@code broadcast_generation_identity}, which every form has, or {@code null} when absent */
    public Boolean broadcastGenerationIdentity() {
        return get("broadcast_generation_identity", Json::bool);
    }

    /** @return JSON field {@code broadcast_generation_request_context}, which every form has, or {@code null} when absent */
    public Boolean broadcastGenerationRequestContext() {
        return get("broadcast_generation_request_context", Json::bool);
    }

    /** @return JSON field {@code created_at}, which every form has, or {@code null} when absent */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /** @return JSON field {@code enabled}, which every form has, or {@code null} when absent */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /** @return JSON field {@code filter_rules}, which every form has, or {@code null} when absent */
    public ObservabilityFilterRulesConfig filterRules() {
        return get("filter_rules", ObservabilityFilterRulesConfig::of);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }

    /** @return JSON field {@code name}, which every form has, or {@code null} when absent */
    public String name() {
        return get("name", Json::string);
    }

    /** @return JSON field {@code privacy_mode}, which every form has, or {@code null} when absent */
    public Boolean privacyMode() {
        return get("privacy_mode", Json::bool);
    }

    /** @return JSON field {@code regions}, which every form has, or {@code null} when absent */
    public List<ObservabilityDataRegion> regions() {
        return getList("regions", Json.list(ObservabilityDataRegion::of));
    }

    /** @return JSON field {@code sampling_rate}, which every form has, or {@code null} when absent */
    public Double samplingRate() {
        return get("sampling_rate", Json::number);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }

    /** @return JSON field {@code updated_at}, which every form has, or {@code null} when absent */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /** @return JSON field {@code workspace_id}, which every form has, or {@code null} when absent */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }
}
