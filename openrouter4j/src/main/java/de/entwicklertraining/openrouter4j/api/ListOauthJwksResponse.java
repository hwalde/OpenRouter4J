package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /oauth/jwks}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListOauthJwksResponse extends OpenRouterResponse<ListOauthJwksRequest> {

    ListOauthJwksResponse(JSONObject json, ListOauthJwksRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public OAuthJwks body() {
        return OAuthJwks.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code keys}, {@code null} (a list or map: empty) when absent
     */
    public List<OAuthJwksKeysItem> keys() {
        return Json.getList(json, "keys", Json.list(OAuthJwksKeysItem::of));
    }
}
