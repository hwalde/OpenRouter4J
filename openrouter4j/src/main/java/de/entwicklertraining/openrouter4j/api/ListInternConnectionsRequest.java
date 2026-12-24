package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * List the connections an intern can use: {@code GET /vault/interns/{internId}/connections}
 *
 * <p>Lists the connections in scope for the intern, by the key of their card on the dashboard's Connections tab: `github`, `slack`, `google`, a catalog MCP server such as `linear` or `notion`, or `mcp:&lt;host&gt;` for a custom MCP server. A catalog MCP server is also listed as `mcp:&lt;host&gt;`, the key it had before the catalog named it, so a feature that requires either one finds it. A connection is listed when it is stored, enabled, and not turned off or hidden for this intern, as the Connections tab lists it; whether its last test passed is not part of the rule. `ori features add` checks a feature's `ori.requires.connections` against this list. `routing` is the vault's routing table for the intern: the credentials it holds and what it would inject each for, from the same lookups the egress proxy picks a credential with, GitHub repository coverage read through the installation token and cached. `routing_text` is that table as the lines the intern reads in its instructions. Never credentials. Returns 404 for an intern the key cannot see. The scope is selected by the API key: workspace routes act on the key's active workspace and intern routes act on one intern inside that workspace. There is no default workspace and no fallback to another scope. Every vault route, including reads, requires access to the Intern API programme and returns 404 outside it. An intern's own API key is confined to that intern: it can always read the intern's secrets and effective secrets, writes to them follow the rules above, and every other intern and every workspace route answers 404. Requests on regional hostnames such as `eu.openrouter.ai` are refused. [API key](/docs/api-reference/authentication) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternConnectionsRequest extends OpenRouterRequest<ListInternConnectionsResponse> {

    private final String url;

    private ListInternConnectionsRequest(Builder b) {
        super(b);
        this.url = "/vault/interns/" + Json.segment(b.internId) + "/connections" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public ListInternConnectionsResponse createResponse(String responseBody) {
        return new ListInternConnectionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String internId) {
        return new Builder(client, internId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListInternConnectionsRequest> {

        private final OpenRouterClient client;
        private final String internId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String internId) {
            super(client);
            this.client = client;
            this.internId = internId;

        }

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        @Override
        public ListInternConnectionsRequest build() {

            return new ListInternConnectionsRequest(this);
        }

        @Override
        public ListInternConnectionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListInternConnectionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListInternConnectionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
