package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /credits/coinbase}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateCoinbaseChargeResponse extends OpenRouterResponse<CreateCoinbaseChargeRequest> {

    CreateCoinbaseChargeResponse(JSONObject json, CreateCoinbaseChargeRequest request) {
        super(json, request);
    }
}
