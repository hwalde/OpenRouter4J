package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A web page retrieved via web search during a fusion run.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FusionSource extends JsonValue {

    private FusionSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionSource of(Object raw) {
        return raw == null ? null : new FusionSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "title") && Json.has(raw, "url") && raw != null;
    }

    /**
     * Title of the retrieved web page.
     *
     * @return JSON field {@code title}, {@code null} (a list or map: empty) when absent
     */
    public String title() {
        return get("title", Json::string);
    }

    /**
     * URL of the web page a panel or the analyst retrieved during the run.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code title}. Title of the retrieved web page. */
        public Builder title(String value) {
            Json.put(json, "title", value);
            return this;
        }

        /** Sets {@code url}. URL of the web page a panel or the analyst retrieved during the run. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionSource build() {

            Json.require(json, "title");

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
