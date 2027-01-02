package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterPermissionDeniedException;

/**
 * Lists the team members of a model provider
 * ({@code GET /providers/{provider_slug}/members}).
 *
 * Only for model providers: the API key must belong to an account that owns
 * the provider or is a member of it. Any other key gets 403.
 *
 * Pass the provider slug as the first argument.
 */
public class OpenRouterProviderMembersExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();
        String slug = args.length > 0 ? args[0] : "my-provider";

        try {
            // Not modelled: read the JSON. Each entry has an id, the role (owner or
            // member), email, is_current_user and organization
            System.out.println(client.providerApi().members(slug).execute().getJson().toString(2));
        } catch (OpenRouterPermissionDeniedException e) {
            System.out.println("This key does not belong to the provider " + slug);
        }
    }
}
