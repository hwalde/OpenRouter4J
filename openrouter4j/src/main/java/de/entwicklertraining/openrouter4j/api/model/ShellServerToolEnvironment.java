package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Server-side execution environment for the shell tool. Only container-backed environments are supported; "local" shells are not.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellServerToolEnvironment extends JsonValue {

    private ShellServerToolEnvironment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellServerToolEnvironment of(Object raw) {
        return raw == null ? null : new ShellServerToolEnvironment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ContainerAutoEnvironment} form. */
    public static ShellServerToolEnvironment of(ContainerAutoEnvironment value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerAutoEnvironment}, or {@code null} when it has another form */
    public ContainerAutoEnvironment asContainerAutoEnvironment() {
        return Json.<ContainerAutoEnvironment>as(raw(), ContainerAutoEnvironment::matches, ContainerAutoEnvironment::of);
    }

    /** Creates this value from its {@code ContainerReferenceEnvironment} form. */
    public static ShellServerToolEnvironment of(ContainerReferenceEnvironment value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerReferenceEnvironment}, or {@code null} when it has another form */
    public ContainerReferenceEnvironment asContainerReferenceEnvironment() {
        return Json.<ContainerReferenceEnvironment>as(raw(), ContainerReferenceEnvironment::matches, ContainerReferenceEnvironment::of);
    }

    /** @return JSON field {@code file_ids}, which every form has, or {@code null} when absent */
    public List<String> fileIds() {
        return getList("file_ids", Json.list(Json::string));
    }

    /** @return JSON field {@code network_policy}, which every form has, or {@code null} when absent */
    public ContainerNetworkPolicy networkPolicy() {
        return get("network_policy", ContainerNetworkPolicy::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
