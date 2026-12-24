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
public final class ListInternConnectionsResult extends JsonValue {

    private ListInternConnectionsResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListInternConnectionsResult of(Object raw) {
        return raw == null ? null : new ListInternConnectionsResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<ListInternConnectionsResultDataItem> data() {
        return get("data", Json.list(ListInternConnectionsResultDataItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code routing}, or {@code null} when absent
     */
    public VaultRoutingTable routing() {
        return get("routing", VaultRoutingTable::of);
    }

    /**
     * The routing table as the plain lines the intern reads in its instructions' Connections section, or a notice that it could not be read; null for a caller other than the intern.
     *
     * @return JSON field {@code routing_text}, or {@code null} when absent
     */
    public String routingText() {
        return get("routing_text", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<ListInternConnectionsResultDataItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ListInternConnectionsResultDataItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code routing}.  */
        public Builder routing(VaultRoutingTable value) {
            Json.put(json, "routing", value);
            return this;
        }

        /** Sets {@code routing}.  */
        public Builder routing(UnaryOperator<VaultRoutingTable.Builder> spec) {
            Json.put(json, "routing", spec.apply(VaultRoutingTable.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code routing}. */
        public Builder routingNull() {
            json.put("routing", JSONObject.NULL);
            return this;
        }

        /** Sets {@code routing_text}. The routing table as the plain lines the intern reads in its instructions' Connections section, or a notice that it could not be read; null for a caller other than the intern. */
        public Builder routingText(String value) {
            Json.put(json, "routing_text", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code routing_text}. */
        public Builder routingTextNull() {
            json.put("routing_text", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListInternConnectionsResult build() {

            Json.require(json, "data");

            Json.require(json, "routing");

            Json.require(json, "routing_text");

            return of(json);
        }
    }
}
