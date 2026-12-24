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
public final class ProviderRoutingProblem extends JsonValue {

    private ProviderRoutingProblem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderRoutingProblem of(Object raw) {
        return raw == null ? null : new ProviderRoutingProblem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ProviderRoutingProblemWithCode} form. */
    public static ProviderRoutingProblem of(ProviderRoutingProblemWithCode value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingProblemWithCode}, or {@code null} when it has another form */
    public ProviderRoutingProblemWithCode asProviderRoutingProblemWithCode() {
        return Json.<ProviderRoutingProblemWithCode>as(raw(), ProviderRoutingProblemWithCode::matches, ProviderRoutingProblemWithCode::of);
    }

    /** Creates this value from its {@code ProviderRoutingProblemWithCode2} form. */
    public static ProviderRoutingProblem of(ProviderRoutingProblemWithCode2 value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingProblemWithCode2}, or {@code null} when it has another form */
    public ProviderRoutingProblemWithCode2 asProviderRoutingProblemWithCode2() {
        return Json.<ProviderRoutingProblemWithCode2>as(raw(), ProviderRoutingProblemWithCode2::matches, ProviderRoutingProblemWithCode2::of);
    }

    /** Creates this value from its {@code ProviderRoutingProblemWithCode3} form. */
    public static ProviderRoutingProblem of(ProviderRoutingProblemWithCode3 value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingProblemWithCode3}, or {@code null} when it has another form */
    public ProviderRoutingProblemWithCode3 asProviderRoutingProblemWithCode3() {
        return Json.<ProviderRoutingProblemWithCode3>as(raw(), ProviderRoutingProblemWithCode3::matches, ProviderRoutingProblemWithCode3::of);
    }

    /** Creates this value from its {@code ProviderRoutingProblemWithCode4} form. */
    public static ProviderRoutingProblem of(ProviderRoutingProblemWithCode4 value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingProblemWithCode4}, or {@code null} when it has another form */
    public ProviderRoutingProblemWithCode4 asProviderRoutingProblemWithCode4() {
        return Json.<ProviderRoutingProblemWithCode4>as(raw(), ProviderRoutingProblemWithCode4::matches, ProviderRoutingProblemWithCode4::of);
    }

    /** Creates this value from its {@code ProviderRoutingProblemWithCode5} form. */
    public static ProviderRoutingProblem of(ProviderRoutingProblemWithCode5 value) {
        return of((Object) value);
    }

    /** @return this value as {@code ProviderRoutingProblemWithCode5}, or {@code null} when it has another form */
    public ProviderRoutingProblemWithCode5 asProviderRoutingProblemWithCode5() {
        return Json.<ProviderRoutingProblemWithCode5>as(raw(), ProviderRoutingProblemWithCode5::matches, ProviderRoutingProblemWithCode5::of);
    }

    /** @return JSON field {@code code}, which every form has, or {@code null} when absent */
    public String code() {
        return get("code", Json::string);
    }
}
