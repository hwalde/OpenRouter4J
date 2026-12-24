package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.ListScimGroupMappingsResponse;
import de.entwicklertraining.openrouter4j.api.model.ScimGroup;
import de.entwicklertraining.openrouter4j.api.model.ScimGroupMapping;
import de.entwicklertraining.openrouter4j.api.model.ScimSyncJob;

/**
 * Demonstrates the SCIM provisioning surface: group-to-workspace mappings,
 * the SCIM groups and the directory-sync jobs (management key required for
 * all of them - a normal inference key is rejected with an authorization
 * error).
 *
 * <p>Traps: re-creating the same mapping with the same role succeeds and
 * re-applies it, but a different role for an existing mapping is rejected
 * with HTTP 409 - use {@code updateGroupMapping} to change a role. Deleting
 * a mapping with {@code keepMembers("false")} removes the workspace access of
 * members that arrived through the SCIM group.
 */
public class OpenRouterScimExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // List the SCIM groups of the organization - the group ids are the
        // scim_group_id values the mapping endpoints accept. The display_name
        // and external_id filters are exact matches (not substring searches);
        // omit them to list every group.
        for (ScimGroup group : client.scim().groups()
                .displayName("Engineering")
                .execute().data()) {
            System.out.println("Group " + group.displayName() + " (" + group.id() + ")");
        }

        // The same list filtered by the external identity-provider id.
        for (ScimGroup group : client.scim().groups()
                .externalId("idp-group-42")
                .execute().data()) {
            System.out.println("IdP group " + group.externalId() + " -> " + group.id());
        }

        // List the existing group-to-workspace mappings.
        ListScimGroupMappingsResponse mappings =
                client.scim().groupMappings().limit(50).execute();
        System.out.println("Total mappings: " + mappings.totalCount());
        for (ScimGroupMapping mapping : mappings.data()) {
            System.out.println("  group " + mapping.scimGroupId() + " -> workspace "
                    + mapping.workspaceId() + " as " + mapping.role());
        }

        // Create (or re-apply) a mapping: same role as an existing mapping
        // re-applies it; a different role for an existing mapping is a 409.
        ScimGroupMapping created = client.scim().createGroupMapping()
                .role("member")
                .scimGroupId("550e8400-e29b-41d4-a716-446655440000")
                .workspaceId("660e8400-e29b-41d4-a716-446655440000")
                .execute()
                .data();
        System.out.println("Mapping id: " + (created == null ? null : created.id()));

        // Change the role of an existing mapping (PATCH, role only).
        if (created != null) {
            System.out.println("Updated role: "
                    + client.scim().updateGroupMapping(created.id()).role("admin").execute().data().role());
        }

        // Start a directory sync and poll it (terminal states: succeeded, failed).
        ScimSyncJob job = client.scim().startSyncJob().execute().data();
        if (job != null) {
            System.out.println("Sync job " + job.id() + " queued");
            ScimSyncJob polled = client.scim().syncJob(job.id()).execute().data();
            System.out.println("Sync status: " + polled.status()
                    + (polled.errorMessage() != null ? " (" + polled.errorMessage() + ")" : ""));
        }

        // Deleting a mapping is destructive and mutates organization state,
        // so it is left commented out; keepMembers("false") removes the
        // workspace access of members that arrived through the SCIM group:
        // client.scim().deleteGroupMapping(created.id()).keepMembers("false").execute();
    }
}
