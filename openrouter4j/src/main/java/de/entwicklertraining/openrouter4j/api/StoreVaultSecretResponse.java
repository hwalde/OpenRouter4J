package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /vault/secrets/{name}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StoreVaultSecretResponse extends OpenRouterResponse<StoreVaultSecretRequest> {

    StoreVaultSecretResponse(JSONObject json, StoreVaultSecretRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public VaultSecretResponse body() {
        return VaultSecretResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public VaultSecret data() {
        return Json.get(json, "data", VaultSecret::of);
    }
}
