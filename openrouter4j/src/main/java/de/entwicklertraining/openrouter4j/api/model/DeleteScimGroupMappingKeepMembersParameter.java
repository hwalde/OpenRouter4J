package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Required. Whether to keep workspace members after deleting the mapping. `false` **removes** SCIM-managed workspace memberships that no surviving mapping grants (including members of this group and any stale SCIM-managed memberships outside it); `true` deletes the mapping while converting current members of an active mapped group to manually-managed (retaining the lower of their stored role and the deleted mapping's role) if no other mapping grants them access to the workspace (surviving mappings to the same workspace take precedence and keep the member SCIM-managed with their remaining role; orphaned SCIM memberships and members of a soft-deleted group are still revoked). There is deliberately no default — omitting it returns `400` so the destructive path cannot be reached by accident. Mirrors the dashboard, whose `DeleteMappingSchema.keepMembers` is likewise required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteScimGroupMappingKeepMembersParameter extends JsonValue {

    private DeleteScimGroupMappingKeepMembersParameter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeleteScimGroupMappingKeepMembersParameter of(Object raw) {
        return raw == null ? null : new DeleteScimGroupMappingKeepMembersParameter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static DeleteScimGroupMappingKeepMembersParameter of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Boolean} form. */
    public static DeleteScimGroupMappingKeepMembersParameter of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), Json::isBoolean, Json::bool);
    }
}
