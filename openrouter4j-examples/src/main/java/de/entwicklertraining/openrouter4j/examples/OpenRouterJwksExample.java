package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.OAuthJwksKeysItem;

/**
 * Demonstrates the JWKS discovery endpoint (GET /oauth/jwks): the RFC 7517
 * JWK Set with the public keys OpenRouter signs access tokens with. These
 * are the keys that verify the short-lived access token the
 * workload-identity federation ({@code client.exchangeWorkloadIdentityToken()})
 * hands out - pick the entry whose {@code kid} matches the token header and
 * feed its material to a standard JWS verification library: curve plus x/y
 * coordinates for the EC keys the spec documents. Fields the spec does not
 * document (such as the {@code n}/{@code e} of an RSA key) stay readable
 * through {@code field(name)}.
 */
public class OpenRouterJwksExample {

    public static void main(String[] args) throws Exception {
        OpenRouterClient client = new OpenRouterClient();

        var response = client.oauthJwks().execute();

        System.out.println("signing keys: " + response.keys().size());
        for (OAuthJwksKeysItem jwk : response.keys()) {
            System.out.println("  kid=" + jwk.kid()
                    + " kty=" + jwk.kty()
                    + " alg=" + jwk.alg()
                    + " use=" + jwk.use());
            if ("EC".equals(jwk.kty())) {
                System.out.println("    crv=" + jwk.crv()
                        + " x=" + jwk.x()
                        + " y=" + jwk.y());
            } else if ("RSA".equals(jwk.kty())) {
                System.out.println("    n=" + jwk.field("n")
                        + " e=" + jwk.field("e"));
            }
        }
    }
}
