package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.model.ContentFilterBuiltinEntryInput;
import de.entwicklertraining.openrouter4j.api.model.ContentFilterEntry;
import de.entwicklertraining.openrouter4j.api.model.Guardrail;
import de.entwicklertraining.openrouter4j.api.model.KeyAssignment;

import java.util.List;

/**
 * Demonstrates the guardrail endpoints. All of them require a
 * <a href="https://openrouter.ai/docs/guides/overview/auth/management-api-keys">management key</a>
 * - a normal inference key is rejected with an authorization error.
 *
 * <p>Guardrails are OpenRouter's server-side request policy layer: allowed
 * models/providers, data regions, spend limits, content filters and
 * zero-data-retention enforcement. A created guardrail enforces nothing until
 * it is assigned to API keys or members. This example creates a guardrail,
 * assigns an API key to it and deletes it again.
 */
public class OpenRouterGuardrailsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // 1. List the guardrails of the account.
        List<Guardrail> guardrails = client.guardrails().list().execute().data();
        System.out.println("Guardrails: " + guardrails.size());
        for (Guardrail guardrail : guardrails) {
            System.out.printf("  %s, providers: %s, limit: %s USD per %s%n",
                    guardrail.name(),
                    guardrail.allowedProviders(),
                    guardrail.limitUsd(),
                    guardrail.resetInterval());
        }

        // 2. Which API keys are governed by guardrails today (global list)?
        List<KeyAssignment> assignments = client.guardrails().allKeyAssignments().limit(10).execute().data();
        System.out.println("Key assignments: " + assignments.size());

        // 3. Create a guardrail: EU traffic only, two providers, a monthly
        //    spend limit of 50 USD (limit_usd and reset_interval must always
        //    be set together), a builtin content filter, and the two
        //    safety-retention switches (false allows only ZDR endpoints for
        //    ZDR-only requests; a guardrail can only be more restrictive than
        //    the account setting) plus the first-party harness model rule.
        Guardrail created = client.guardrails().create()
                .name("Example EU Guardrail")
                .description("Created by OpenRouterGuardrailsExample")
                .allowedProviders("openai", "anthropic")
                .allowedDataRegions("europe")
                .limitUsd(50.0)
                .resetInterval("monthly")
                .contentFilterBuiltins(ContentFilterBuiltinEntryInput.builder()
                        .slug("email").action("redact").build())
                .allowSafetyRetentionGoogle(false)
                .allowSafetyRetentionOther(false)
                .enforceFirstPartyHarnessModels(true)
                .execute()
                .data();
        String id = created.id();
        System.out.println("Created guardrail " + id);

        // 3b. Custom regex content filters: each entry
        //     carries action (block/redact/flag), pattern and an optional
        //     label. Each variant gets its own request, so a broken variant
        //     cannot hide behind the other.
        String regexId = client.guardrails().create()
                .name("Example Regex Guardrail")
                .contentFilters(ContentFilterEntry.builder()
                        .action("redact")
                        .pattern("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+")
                        .label("[EMAIL]")
                        .build())
                .execute()
                .data().id();
        System.out.println("Created regex-filter guardrail " + regexId);
        client.guardrails().delete(regexId).execute();

        // 4. Assign an existing API key (by hash, see client.keys().list()).
        //    client.guardrails().assignKeys(id).keyHashes("<key hash>").execute();
        //    ... and members by user id (see client.organization().members()):
        //    client.guardrails().assignMembers(id).memberUserIds("<user id>").execute();

        // 5. Read the guardrail back.
        Guardrail fetched = client.guardrails().get(id).execute().data();
        System.out.println("Fetched guardrail " + fetched.name()
                + ", regions: " + fetched.allowedDataRegions()
                + ", safety retention (google/other): "
                + fetched.allowSafetyRetentionGoogle() + "/" + fetched.allowSafetyRetentionOther()
                + ", harness models first-party: " + fetched.enforceFirstPartyHarnessModels());

        // 5b. The switches can also be changed later (unset fields are left
        //     unchanged on PATCH).
        client.guardrails().update(id)
                .allowSafetyRetentionGoogle(true)
                .execute();

        // 6. Delete it (permanent).
        Boolean deleted = client.guardrails().delete(id).execute().deleted();
        System.out.println("Deleted: " + deleted);
    }
}
