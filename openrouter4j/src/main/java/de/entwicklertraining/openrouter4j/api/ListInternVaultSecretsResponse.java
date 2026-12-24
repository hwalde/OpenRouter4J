package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /vault/interns/{internId}/secrets}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternVaultSecretsResponse extends OpenRouterResponse<ListInternVaultSecretsRequest> {

    ListInternVaultSecretsResponse(JSONObject json, ListInternVaultSecretsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public VaultSecretListResponse body() {
        return VaultSecretListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultSecret> data() {
        return Json.getList(json, "data", Json.list(VaultSecret::of));
    }

    /**
     * True when more secrets exist beyond this page. Request the next page with `offset` increased by the number of returned entries.
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return Json.get(json, "has_more", Json::bool);
    }
}
