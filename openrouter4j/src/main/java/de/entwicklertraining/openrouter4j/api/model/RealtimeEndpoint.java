package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One provider's realtime endpoint for a model.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class RealtimeEndpoint extends JsonValue {

    private RealtimeEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RealtimeEndpoint of(Object raw) {
        return raw == null ? null : new RealtimeEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * The provider of this endpoint.
     *
     * @return JSON field {@code provider_slug}, {@code null} (a list or map: empty) when absent
     */
    public String providerSlug() {
        return get("provider_slug", Json::string);
    }

    /**
     * The provider's native realtime protocol, for example meta_realtime.
     *
     * @return JSON field {@code protocol}, {@code null} (a list or map: empty) when absent
     */
    public String protocol() {
        return get("protocol", Json::string);
    }

    /**
     * The event format to use on the WebSocket, for example openai_realtime. Check it before choosing client events.
     *
     * @return JSON field {@code event_schema}, {@code null} (a list or map: empty) when absent
     */
    public String eventSchema() {
        return get("event_schema", Json::string);
    }

    /**
     * Who can run delegated work: client (your app) or server (the provider's backend model, whose tokens are billed too).
     *
     * @return JSON field {@code delegation_modes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> delegationModes() {
        return getList("delegation_modes", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code provider_slug}. The provider of this endpoint. */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sets {@code protocol}. The provider's native realtime protocol, for example meta_realtime. */
        public Builder protocol(String value) {
            Json.put(json, "protocol", value);
            return this;
        }

        /** Sets {@code event_schema}. The event format to use on the WebSocket, for example openai_realtime. Check it before choosing client events. */
        public Builder eventSchema(String value) {
            Json.put(json, "event_schema", value);
            return this;
        }

        /** Sets {@code delegation_modes}. Who can run delegated work: client (your app) or server (the provider's backend model, whose tokens are billed too). */
        public Builder delegationModes(List<String> value) {
            Json.put(json, "delegation_modes", value);
            return this;
        }

        /** Sets {@code delegation_modes}. Who can run delegated work: client (your app) or server (the provider's backend model, whose tokens are billed too). */
        public Builder delegationModes(String... values) {
            Json.put(json, "delegation_modes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code delegation_modes}. Who can run delegated work: client (your app) or server (the provider's backend model, whose tokens are billed too). */
        public Builder addDelegationMode(String value) {
            Json.add(json, "delegation_modes", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RealtimeEndpoint build() {

            return of(Json.copy(json));
        }
    }
}
