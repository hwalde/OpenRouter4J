package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /vault/interns/{internId}/connections}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternConnectionsResponse extends OpenRouterResponse<ListInternConnectionsRequest> {

    ListInternConnectionsResponse(JSONObject json, ListInternConnectionsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListInternConnectionsResult body() {
        return ListInternConnectionsResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ListInternConnectionsResultDataItem> data() {
        return Json.getList(json, "data", Json.list(ListInternConnectionsResultDataItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code routing}, {@code null} (a list or map: empty) when absent
     */
    public VaultRoutingTable routing() {
        return Json.get(json, "routing", VaultRoutingTable::of);
    }

    /**
     * The routing table as the plain lines the intern reads in its instructions' Connections section, or a notice that it could not be read; null for a caller other than the intern.
     *
     * @return JSON field {@code routing_text}, {@code null} (a list or map: empty) when absent
     */
    public String routingText() {
        return Json.get(json, "routing_text", Json::string);
    }
}
