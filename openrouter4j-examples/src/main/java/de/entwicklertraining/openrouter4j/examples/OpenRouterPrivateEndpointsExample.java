package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.ManagedPrivateEndpoint;
import de.entwicklertraining.openrouter4j.api.model.PrivateEndpoint;
import de.entwicklertraining.openrouter4j.api.model.PrivateEndpointListItem;
import de.entwicklertraining.openrouter4j.api.model.PrivateEndpointValidation;

import java.util.List;

/**
 * Demonstrates the private endpoints management surface (management key and
 * the private endpoints entitlement required):
 *
 * - POST /private-endpoints (create a draft, with pricing, settings and an
 *   idempotency key)
 * - POST /private-endpoints/{id}/validate (live validation with a workspace's
 *   BYOK credential)
 * - POST /private-endpoints/{id}/activate (make the validated draft routable)
 * - GET /private-endpoints/{id} (read the full endpoint incl. the parameters
 *   the create response does not echo)
 * - GET /private-endpoints (list, drafts included)
 * - PATCH /private-endpoints/{id} (partial update; ...Null() clears)
 * - POST /private-endpoints/{id}/disable and /enable (pause and resume routing)
 * - DELETE /private-endpoints/{id} (with draft_only)
 *
 * The draft lifecycle in one call is {@code create()...activate(a -> a.workspaceId(id))}.
 */
public class OpenRouterPrivateEndpointsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // Create a draft. The response is a ManagedPrivateEndpoint and does
        // NOT echo declared_parameters or tested_parameters - read those with
        // get(). The Idempotency-Key header makes retries safe (a repeated
        // key with the same request replays the first endpoint).
        ManagedPrivateEndpoint draft = client.privateEndpoints().create()
                .modelPermaslug("openai/gpt-4o-2024-08-06")
                .providerSlug("azure")
                .upstreamModelId("gpt-4o-prod")
                .baseUrl("https://contoso.openai.azure.com")
                .declaredParameters("tools", "tool_choice", "temperature")
                .declaredRegion("europe")
                .declaredZdr(true)
                .pricing(p -> p.prompt("0.0000025").completion("0.00001"))
                .settings(s -> s
                        .contextLength(128000)
                        .reasoning(r -> r.supported(true)))
                .idempotencyKey("wayfair-gpt-4o-eastus-2026-09")
                .execute()
                .data();
        System.out.println("Created draft " + draft.id() + " (" + draft.status() + ")");

        // Validate the draft against the upstream with a workspace's BYOK
        // credential. Failed checks are not an error: the call answers 200
        // with passed=false and the failed checks.
        PrivateEndpointValidation validation = client.privateEndpoints()
                .validate(draft.id())
                .workspaceId("550e8400-e29b-41d4-a716-446655440000")
                .execute()
                .data();
        System.out.println("Validation passed: " + validation.passed()
                + " (" + validation.checks().size() + " checks)");

        // Activate the validated draft - 409 when never validated, when the
        // validation is stale, or when it is already active.
        ManagedPrivateEndpoint active = client.privateEndpoints()
                .activate(draft.id())
                .execute()
                .data();
        System.out.println("Active: " + active.status());

        // The full endpoint view carries the upstream configuration, pricing
        // and the declared/tested parameters the managed view omits.
        PrivateEndpoint endpoint = client.privateEndpoints()
                .get(draft.id())
                .execute()
                .data();
        System.out.println("Endpoint " + endpoint.id()
                + " upstream=" + endpoint.upstreamModelId()
                + " declared=" + endpoint.declaredParameters()
                + " tested=" + endpoint.testedParameters());

        // List all endpoints of the organization, drafts included.
        List<PrivateEndpointListItem> all = client.privateEndpoints()
                .list()
                .execute()
                .data();
        System.out.println("Endpoints: " + all.size());
        all.forEach(row -> System.out.println("  " + row.id()
                + " " + row.status() + " " + row.modelPermaslug()));

        // PATCH: only the fields present change. The settings object is a
        // partial update itself - the ...Null() methods send an explicit null,
        // which here clears the prompt cap and restores the provider default
        // for a flag (a setter called with null would just not send the field).
        PrivateEndpoint updated = client.privateEndpoints()
                .update(draft.id())
                .settings(s -> s
                        .maxPromptTokensNull()
                        .completions(c -> c.chatNull()))
                .execute()
                .data();
        System.out.println("Updated: max_prompt_tokens="
                + updated.settings().maxPromptTokens());

        // Pause and resume routing without deleting the endpoint.
        System.out.println("Disabled: " + client.privateEndpoints()
                .disable(draft.id()).execute().data().status());
        System.out.println("Enabled: " + client.privateEndpoints()
                .enable(draft.id()).execute().data().status());

        // Delete it. draftOnly("true") refuses (409) when it was ever
        // activated - drop the flag to delete unconditionally.
        String deleted = client.privateEndpoints()
                .delete(draft.id())
                .draftOnly("true")
                .execute()
                .data()
                .id();
        System.out.println("Deleted: " + deleted);
    }
}
