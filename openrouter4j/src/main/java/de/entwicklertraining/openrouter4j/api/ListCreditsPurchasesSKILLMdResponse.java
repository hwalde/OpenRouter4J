package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /credits/purchases/SKILL.md}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListCreditsPurchasesSKILLMdResponse extends OpenRouterResponse<ListCreditsPurchasesSKILLMdRequest> {

    private final String text;

    ListCreditsPurchasesSKILLMdResponse(String text, ListCreditsPurchasesSKILLMdRequest request) {
        super(new JSONObject(), request);
        this.text = text;
    }

    /** @return the response text */
    public String text() {
        return text;
    }
}
