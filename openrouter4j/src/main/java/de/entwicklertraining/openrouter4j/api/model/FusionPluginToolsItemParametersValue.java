package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FusionPluginToolsItemParametersValue extends JsonValue {

    private FusionPluginToolsItemParametersValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionPluginToolsItemParametersValue of(Object raw) {
        return raw == null ? null : new FusionPluginToolsItemParametersValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static FusionPluginToolsItemParametersValue of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code Double} form. */
    public static FusionPluginToolsItemParametersValue of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), Json::isNumber, Json::number);
    }

    /** Creates this value from its {@code Boolean} form. */
    public static FusionPluginToolsItemParametersValue of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), Json::isBoolean, Json::bool);
    }

    /** Creates this value from its {@code List<FusionPluginToolsItemParametersValueObjectListItem>} form. */
    public static FusionPluginToolsItemParametersValue ofListFusionPluginToolsItemParametersValueObjectListItem(List<FusionPluginToolsItemParametersValueObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<FusionPluginToolsItemParametersValueObjectListItem>}, or {@code null} when it has another form */
    public List<FusionPluginToolsItemParametersValueObjectListItem> asListFusionPluginToolsItemParametersValueObjectListItem() {
        return Json.<List<FusionPluginToolsItemParametersValueObjectListItem>>as(raw(), Json.isList(FusionPluginToolsItemParametersValueObjectListItem::matches), Json.list(FusionPluginToolsItemParametersValueObjectListItem::of));
    }

    /** Creates this value from its {@code Map<String, FusionPluginToolsItemParametersValueObjectValue>} form. */
    public static FusionPluginToolsItemParametersValue ofMapStringFusionPluginToolsItemParametersValueObjectValue(Map<String, FusionPluginToolsItemParametersValueObjectValue> value) {
        return of((Object) value);
    }

    /** @return this value as {@code Map<String, FusionPluginToolsItemParametersValueObjectValue>}, or {@code null} when it has another form */
    public Map<String, FusionPluginToolsItemParametersValueObjectValue> asMapStringFusionPluginToolsItemParametersValueObjectValue() {
        return Json.<Map<String, FusionPluginToolsItemParametersValueObjectValue>>as(raw(), Json::isObject, Json.map(FusionPluginToolsItemParametersValueObjectValue::of));
    }
}
