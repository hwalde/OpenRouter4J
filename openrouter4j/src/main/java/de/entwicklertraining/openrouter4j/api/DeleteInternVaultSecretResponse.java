package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /vault/interns/{internId}/secrets/{name}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteInternVaultSecretResponse extends OpenRouterResponse<DeleteInternVaultSecretRequest> {

    DeleteInternVaultSecretResponse(JSONObject json, DeleteInternVaultSecretRequest request) {
        super(json, request);
    }
}
