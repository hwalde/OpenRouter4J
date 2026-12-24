package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Network egress policy for the container. "disabled" blocks all outbound internet; "allowlist" permits only hosts matching the listed hostnames or * glob patterns (ports 80/443, DNS via Cloudflare resolvers). The policy is fixed when a container starts: sending a different policy to a warm container fails the request with a 409. Omitted: defaults to "disabled" (no outbound internet). For unrestricted egress, use an allowlist of ["*"].
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContainerNetworkPolicy extends JsonValue {

    private ContainerNetworkPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContainerNetworkPolicy of(Object raw) {
        return raw == null ? null : new ContainerNetworkPolicy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ContainerNetworkPolicyDisabled} form. */
    public static ContainerNetworkPolicy of(ContainerNetworkPolicyDisabled value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerNetworkPolicyDisabled}, or {@code null} when it has another form */
    public ContainerNetworkPolicyDisabled asContainerNetworkPolicyDisabled() {
        return Json.<ContainerNetworkPolicyDisabled>as(raw(), ContainerNetworkPolicyDisabled::matches, ContainerNetworkPolicyDisabled::of);
    }

    /** Creates this value from its {@code ContainerNetworkPolicyAllowlist} form. */
    public static ContainerNetworkPolicy of(ContainerNetworkPolicyAllowlist value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerNetworkPolicyAllowlist}, or {@code null} when it has another form */
    public ContainerNetworkPolicyAllowlist asContainerNetworkPolicyAllowlist() {
        return Json.<ContainerNetworkPolicyAllowlist>as(raw(), ContainerNetworkPolicyAllowlist::matches, ContainerNetworkPolicyAllowlist::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
