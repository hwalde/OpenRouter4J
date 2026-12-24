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
public final class MessagesRequestPluginsItem extends JsonValue {

    private MessagesRequestPluginsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestPluginsItem of(Object raw) {
        return raw == null ? null : new MessagesRequestPluginsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AutoRouterPlugin} form. */
    public static MessagesRequestPluginsItem of(AutoRouterPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code AutoRouterPlugin}, or {@code null} when it has another form */
    public AutoRouterPlugin asAutoRouterPlugin() {
        return Json.<AutoRouterPlugin>as(raw(), AutoRouterPlugin::matches, AutoRouterPlugin::of);
    }

    /** Creates this value from its {@code AutoBetaRouterPlugin} form. */
    public static MessagesRequestPluginsItem of(AutoBetaRouterPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code AutoBetaRouterPlugin}, or {@code null} when it has another form */
    public AutoBetaRouterPlugin asAutoBetaRouterPlugin() {
        return Json.<AutoBetaRouterPlugin>as(raw(), AutoBetaRouterPlugin::matches, AutoBetaRouterPlugin::of);
    }

    /** Creates this value from its {@code ModerationPlugin} form. */
    public static MessagesRequestPluginsItem of(ModerationPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModerationPlugin}, or {@code null} when it has another form */
    public ModerationPlugin asModerationPlugin() {
        return Json.<ModerationPlugin>as(raw(), ModerationPlugin::matches, ModerationPlugin::of);
    }

    /** Creates this value from its {@code WebSearchPlugin} form. */
    public static MessagesRequestPluginsItem of(WebSearchPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchPlugin}, or {@code null} when it has another form */
    public WebSearchPlugin asWebSearchPlugin() {
        return Json.<WebSearchPlugin>as(raw(), WebSearchPlugin::matches, WebSearchPlugin::of);
    }

    /** Creates this value from its {@code WebFetchPlugin} form. */
    public static MessagesRequestPluginsItem of(WebFetchPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebFetchPlugin}, or {@code null} when it has another form */
    public WebFetchPlugin asWebFetchPlugin() {
        return Json.<WebFetchPlugin>as(raw(), WebFetchPlugin::matches, WebFetchPlugin::of);
    }

    /** Creates this value from its {@code FileParserPlugin} form. */
    public static MessagesRequestPluginsItem of(FileParserPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code FileParserPlugin}, or {@code null} when it has another form */
    public FileParserPlugin asFileParserPlugin() {
        return Json.<FileParserPlugin>as(raw(), FileParserPlugin::matches, FileParserPlugin::of);
    }

    /** Creates this value from its {@code ResponseHealingPlugin} form. */
    public static MessagesRequestPluginsItem of(ResponseHealingPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code ResponseHealingPlugin}, or {@code null} when it has another form */
    public ResponseHealingPlugin asResponseHealingPlugin() {
        return Json.<ResponseHealingPlugin>as(raw(), ResponseHealingPlugin::matches, ResponseHealingPlugin::of);
    }

    /** Creates this value from its {@code ContextCompressionPlugin} form. */
    public static MessagesRequestPluginsItem of(ContextCompressionPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContextCompressionPlugin}, or {@code null} when it has another form */
    public ContextCompressionPlugin asContextCompressionPlugin() {
        return Json.<ContextCompressionPlugin>as(raw(), ContextCompressionPlugin::matches, ContextCompressionPlugin::of);
    }

    /** Creates this value from its {@code ParetoRouterPlugin} form. */
    public static MessagesRequestPluginsItem of(ParetoRouterPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code ParetoRouterPlugin}, or {@code null} when it has another form */
    public ParetoRouterPlugin asParetoRouterPlugin() {
        return Json.<ParetoRouterPlugin>as(raw(), ParetoRouterPlugin::matches, ParetoRouterPlugin::of);
    }

    /** Creates this value from its {@code FusionPlugin} form. */
    public static MessagesRequestPluginsItem of(FusionPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionPlugin}, or {@code null} when it has another form */
    public FusionPlugin asFusionPlugin() {
        return Json.<FusionPlugin>as(raw(), FusionPlugin::matches, FusionPlugin::of);
    }

    /** Creates this value from its {@code SwitchyardRouterPlugin} form. */
    public static MessagesRequestPluginsItem of(SwitchyardRouterPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code SwitchyardRouterPlugin}, or {@code null} when it has another form */
    public SwitchyardRouterPlugin asSwitchyardRouterPlugin() {
        return Json.<SwitchyardRouterPlugin>as(raw(), SwitchyardRouterPlugin::matches, SwitchyardRouterPlugin::of);
    }

    /** Creates this value from its {@code JevRouterPlugin} form. */
    public static MessagesRequestPluginsItem of(JevRouterPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code JevRouterPlugin}, or {@code null} when it has another form */
    public JevRouterPlugin asJevRouterPlugin() {
        return Json.<JevRouterPlugin>as(raw(), JevRouterPlugin::matches, JevRouterPlugin::of);
    }

    /** Creates this value from its {@code AlignmentPlugin} form. */
    public static MessagesRequestPluginsItem of(AlignmentPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code AlignmentPlugin}, or {@code null} when it has another form */
    public AlignmentPlugin asAlignmentPlugin() {
        return Json.<AlignmentPlugin>as(raw(), AlignmentPlugin::matches, AlignmentPlugin::of);
    }

    /** Creates this value from its {@code ArmorPlugin} form. */
    public static MessagesRequestPluginsItem of(ArmorPlugin value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorPlugin}, or {@code null} when it has another form */
    public ArmorPlugin asArmorPlugin() {
        return Json.<ArmorPlugin>as(raw(), ArmorPlugin::matches, ArmorPlugin::of);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }
}
