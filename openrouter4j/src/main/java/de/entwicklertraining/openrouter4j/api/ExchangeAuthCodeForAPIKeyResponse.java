package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /auth/keys}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExchangeAuthCodeForAPIKeyResponse extends OpenRouterResponse<ExchangeAuthCodeForAPIKeyRequest> {

    ExchangeAuthCodeForAPIKeyResponse(JSONObject json, ExchangeAuthCodeForAPIKeyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ExchangeAuthCodeForAPIKeyResult body() {
        return ExchangeAuthCodeForAPIKeyResult.of(json);
    }

    /**
     * The API key to use for OpenRouter requests
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return Json.get(json, "key", Json::string);
    }

    /**
     * User ID associated with the API key
     *
     * @return JSON field {@code user_id}, {@code null} (a list or map: empty) when absent
     */
    public String userId() {
        return Json.get(json, "user_id", Json::string);
    }
}
