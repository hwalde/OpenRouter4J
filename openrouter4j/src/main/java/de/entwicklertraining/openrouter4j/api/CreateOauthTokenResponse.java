package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /oauth/token}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateOauthTokenResponse extends OpenRouterResponse<CreateOauthTokenRequest> {

    CreateOauthTokenResponse(JSONObject json, CreateOauthTokenRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public TokenExchangeResponse body() {
        return TokenExchangeResponse.of(json);
    }

    /**
     * A short-lived JWT to send as `Authorization: Bearer` to the inference API.
     *
     * @return JSON field {@code access_token}, {@code null} (a list or map: empty) when absent
     */
    public String accessToken() {
        return Json.get(json, "access_token", Json::string);
    }

    /**
     * Seconds until the access token expires: at most 15 minutes, and never later than the subject token expires.
     *
     * @return JSON field {@code expires_in}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresIn() {
        return Json.get(json, "expires_in", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code issued_token_type}, {@code null} (a list or map: empty) when absent
     */
    public String issuedTokenType() {
        return Json.get(json, "issued_token_type", Json::string);
    }

    /**
     * The one capability the token grants, fixed by the kind of key the policy acts as: `inference` or `management`.
     *
     * @return JSON field {@code scope}, {@code null} (a list or map: empty) when absent
     */
    public String scope() {
        return Json.get(json, "scope", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code token_type}, {@code null} (a list or map: empty) when absent
     */
    public String tokenType() {
        return Json.get(json, "token_type", Json::string);
    }
}
