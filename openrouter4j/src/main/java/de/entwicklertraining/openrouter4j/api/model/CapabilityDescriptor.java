package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A typed descriptor for one supported request parameter.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CapabilityDescriptor extends JsonValue {

    private CapabilityDescriptor(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CapabilityDescriptor of(Object raw) {
        return raw == null ? null : new CapabilityDescriptor(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code EnumCapability} form. */
    public static CapabilityDescriptor of(EnumCapability value) {
        return of((Object) value);
    }

    /** @return this value as {@code EnumCapability}, or {@code null} when it has another form */
    public EnumCapability asEnumCapability() {
        return Json.<EnumCapability>as(raw(), EnumCapability::matches, EnumCapability::of);
    }

    /** Creates this value from its {@code RangeCapability} form. */
    public static CapabilityDescriptor of(RangeCapability value) {
        return of((Object) value);
    }

    /** @return this value as {@code RangeCapability}, or {@code null} when it has another form */
    public RangeCapability asRangeCapability() {
        return Json.<RangeCapability>as(raw(), RangeCapability::matches, RangeCapability::of);
    }

    /** Creates this value from its {@code BooleanCapability} form. */
    public static CapabilityDescriptor of(BooleanCapability value) {
        return of((Object) value);
    }

    /** @return this value as {@code BooleanCapability}, or {@code null} when it has another form */
    public BooleanCapability asBooleanCapability() {
        return Json.<BooleanCapability>as(raw(), BooleanCapability::matches, BooleanCapability::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
