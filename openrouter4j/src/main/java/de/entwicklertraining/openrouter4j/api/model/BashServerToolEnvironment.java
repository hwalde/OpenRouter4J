package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Execution environment for the bash server tool.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BashServerToolEnvironment extends JsonValue {

    private BashServerToolEnvironment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BashServerToolEnvironment of(Object raw) {
        return raw == null ? null : new BashServerToolEnvironment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ContainerAutoEnvironment} form. */
    public static BashServerToolEnvironment of(ContainerAutoEnvironment value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerAutoEnvironment}, or {@code null} when it has another form */
    public ContainerAutoEnvironment asContainerAutoEnvironment() {
        return Json.<ContainerAutoEnvironment>as(raw(), ContainerAutoEnvironment::matches, ContainerAutoEnvironment::of);
    }

    /** Creates this value from its {@code ContainerReferenceEnvironment} form. */
    public static BashServerToolEnvironment of(ContainerReferenceEnvironment value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContainerReferenceEnvironment}, or {@code null} when it has another form */
    public ContainerReferenceEnvironment asContainerReferenceEnvironment() {
        return Json.<ContainerReferenceEnvironment>as(raw(), ContainerReferenceEnvironment::matches, ContainerReferenceEnvironment::of);
    }
}
