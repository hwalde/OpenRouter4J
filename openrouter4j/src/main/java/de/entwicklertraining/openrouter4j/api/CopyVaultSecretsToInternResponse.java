package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /vault/interns/{internId}/secrets/copy}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CopyVaultSecretsToInternResponse extends OpenRouterResponse<CopyVaultSecretsToInternRequest> {

    CopyVaultSecretsToInternResponse(JSONObject json, CopyVaultSecretsToInternRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public VaultSecretCopyResponse body() {
        return VaultSecretCopyResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<VaultSecret> data() {
        return Json.getList(json, "data", Json.list(VaultSecret::of));
    }
}
