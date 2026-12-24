package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /credits/purchases/setup}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListCreditsPurchasesSetupResponse extends OpenRouterResponse<ListCreditsPurchasesSetupRequest> {

    private final String text;

    ListCreditsPurchasesSetupResponse(String text, ListCreditsPurchasesSetupRequest request) {
        super(new JSONObject(), request);
        this.text = text;
    }

    /** @return the response text */
    public String text() {
        return text;
    }
}
