package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /credits/purchases/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListCreditsPurchasesResponse extends OpenRouterResponse<ListCreditsPurchasesRequest> {

    ListCreditsPurchasesResponse(JSONObject json, ListCreditsPurchasesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreditPurchaseResponse body() {
        return CreditPurchaseResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CreditPurchase data() {
        return Json.get(json, "data", CreditPurchase::of);
    }
}
