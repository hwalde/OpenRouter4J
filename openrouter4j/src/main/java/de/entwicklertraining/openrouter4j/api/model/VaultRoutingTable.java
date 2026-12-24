package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The intern's routing table, for the intern's own key only; null for any other caller or when the vault could not build it in time. The keys still list.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VaultRoutingTable extends JsonValue {

    private VaultRoutingTable(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VaultRoutingTable of(Object raw) {
        return raw == null ? null : new VaultRoutingTable(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code agent_id}, or {@code null} when absent
     */
    public String agentId() {
        return get("agent_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code custom_origins}, or {@code null} when absent
     */
    public List<VaultRoutingTableCustomOriginsItem> customOrigins() {
        return get("custom_origins", Json.list(VaultRoutingTableCustomOriginsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code github}, or {@code null} when absent
     */
    public VaultRoutingTableGithub github() {
        return get("github", VaultRoutingTableGithub::of);
    }

    /**
     *
     *
     * @return JSON field {@code google}, or {@code null} when absent
     */
    public VaultRoutingTableGoogle google() {
        return get("google", VaultRoutingTableGoogle::of);
    }

    /**
     * Built-in hosts the vault injects a named secret for, and whether that secret is stored.
     *
     * @return JSON field {@code host_rules}, or {@code null} when absent
     */
    public List<VaultRoutingTableHostRulesItem> hostRules() {
        return get("host_rules", Json.list(VaultRoutingTableHostRulesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code mcp_origins}, or {@code null} when absent
     */
    public List<VaultRoutingTableMcpOriginsItem> mcpOrigins() {
        return get("mcp_origins", Json.list(VaultRoutingTableMcpOriginsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code read_at}, or {@code null} when absent
     */
    public String readAt() {
        return get("read_at", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code secrets}, or {@code null} when absent
     */
    public List<VaultRoutingTableSecretsItem> secrets() {
        return get("secrets", Json.list(VaultRoutingTableSecretsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code slack}, or {@code null} when absent
     */
    public VaultRoutingTableSlack slack() {
        return get("slack", VaultRoutingTableSlack::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code agent_id}.  */
        public Builder agentId(String value) {
            Json.put(json, "agent_id", value);
            return this;
        }

        /** Sets {@code custom_origins}.  */
        public Builder customOrigins(List<VaultRoutingTableCustomOriginsItem> value) {
            Json.put(json, "custom_origins", value);
            return this;
        }

        /** Sets {@code custom_origins}.  */
        public Builder customOrigins(VaultRoutingTableCustomOriginsItem... values) {
            Json.put(json, "custom_origins", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code github}.  */
        public Builder github(VaultRoutingTableGithub value) {
            Json.put(json, "github", value);
            return this;
        }

        /** Sets {@code github}.  */
        public Builder github(UnaryOperator<VaultRoutingTableGithub.Builder> spec) {
            Json.put(json, "github", spec.apply(VaultRoutingTableGithub.builder()).build());
            return this;
        }

        /** Sets {@code google}.  */
        public Builder google(VaultRoutingTableGoogle value) {
            Json.put(json, "google", value);
            return this;
        }

        /** Sets {@code google}.  */
        public Builder google(UnaryOperator<VaultRoutingTableGoogle.Builder> spec) {
            Json.put(json, "google", spec.apply(VaultRoutingTableGoogle.builder()).build());
            return this;
        }

        /** Sets {@code host_rules}. Built-in hosts the vault injects a named secret for, and whether that secret is stored. */
        public Builder hostRules(List<VaultRoutingTableHostRulesItem> value) {
            Json.put(json, "host_rules", value);
            return this;
        }

        /** Sets {@code host_rules}. Built-in hosts the vault injects a named secret for, and whether that secret is stored. */
        public Builder hostRules(VaultRoutingTableHostRulesItem... values) {
            Json.put(json, "host_rules", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code mcp_origins}.  */
        public Builder mcpOrigins(List<VaultRoutingTableMcpOriginsItem> value) {
            Json.put(json, "mcp_origins", value);
            return this;
        }

        /** Sets {@code mcp_origins}.  */
        public Builder mcpOrigins(VaultRoutingTableMcpOriginsItem... values) {
            Json.put(json, "mcp_origins", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code read_at}.  */
        public Builder readAt(String value) {
            Json.put(json, "read_at", value);
            return this;
        }

        /** Sets {@code secrets}.  */
        public Builder secrets(List<VaultRoutingTableSecretsItem> value) {
            Json.put(json, "secrets", value);
            return this;
        }

        /** Sets {@code secrets}.  */
        public Builder secrets(VaultRoutingTableSecretsItem... values) {
            Json.put(json, "secrets", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code slack}.  */
        public Builder slack(VaultRoutingTableSlack value) {
            Json.put(json, "slack", value);
            return this;
        }

        /** Sets {@code slack}.  */
        public Builder slack(UnaryOperator<VaultRoutingTableSlack.Builder> spec) {
            Json.put(json, "slack", spec.apply(VaultRoutingTableSlack.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VaultRoutingTable build() {

            Json.require(json, "agent_id");

            Json.require(json, "custom_origins");

            Json.require(json, "github");

            Json.require(json, "google");

            Json.require(json, "host_rules");

            Json.require(json, "mcp_origins");

            Json.require(json, "read_at");

            Json.require(json, "secrets");

            Json.require(json, "slack");

            return of(json);
        }
    }
}
