package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /vault/interns/{internId}/effective-secrets}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListInternEffectiveVaultSecretsResponse extends OpenRouterResponse<ListInternEffectiveVaultSecretsRequest> {

    ListInternEffectiveVaultSecretsResponse(JSONObject json, ListInternEffectiveVaultSecretsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public VaultEffectiveSecretListResponse body() {
        return VaultEffectiveSecretListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<VaultEffectiveSecret> data() {
        return Json.get(json, "data", Json.list(VaultEffectiveSecret::of));
    }

    /**
     * True when more secrets exist beyond this page. Request the next page with `offset` increased by the number of returned entries.
     *
     * @return JSON field {@code has_more}, or {@code null} when absent
     */
    public Boolean hasMore() {
        return Json.get(json, "has_more", Json::bool);
    }
}
