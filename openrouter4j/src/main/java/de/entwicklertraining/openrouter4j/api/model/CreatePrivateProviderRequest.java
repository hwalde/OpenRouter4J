package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A private provider serves only your organization, so its endpoints are recorded as retaining no prompts, training on none and publishing none, and pass every data-policy filter your account or guardrails apply.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePrivateProviderRequest extends JsonValue {

    private CreatePrivateProviderRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateProviderRequest of(Object raw) {
        return raw == null ? null : new CreatePrivateProviderRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && raw != null;
    }

    /**
     * HTTPS base URL of an OpenAI-compatible API, used by private endpoints under this provider that set no URL of their own. Without it, each endpoint must set its own. Private, internal, metadata and OpenRouter hosts are rejected.
     *
     * @return JSON field {@code base_url}, {@code null} (a list or map: empty) when absent
     */
    public String baseUrl() {
        return get("base_url", Json::string);
    }

    /**
     * Defaults to `name`.
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     * Provider name, shown in your activity, logs and Broadcast output. 2-64 letters, numbers, spaces, dots, underscores or hyphens. Cannot be changed later. Neither the name nor its slug may match a public provider name or slug (case-insensitive); other customers may use the same name.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * 2-64 lowercase letters and numbers, separated by single hyphens. Cannot be changed later. Defaults to the name lowercased, with every run of other characters replaced by a hyphen (`Acme Inference` becomes `acme-inference`).
     *
     * @return JSON field {@code slug}, {@code null} (a list or map: empty) when absent
     */
    public String slug() {
        return get("slug", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code base_url}. HTTPS base URL of an OpenAI-compatible API, used by private endpoints under this provider that set no URL of their own. Without it, each endpoint must set its own. Private, internal, metadata and OpenRouter hosts are rejected. */
        public Builder baseUrl(String value) {
            Json.put(json, "base_url", value);
            return this;
        }

        /** Sets {@code display_name}. Defaults to `name`. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code name}. Provider name, shown in your activity, logs and Broadcast output. 2-64 letters, numbers, spaces, dots, underscores or hyphens. Cannot be changed later. Neither the name nor its slug may match a public provider name or slug (case-insensitive); other customers may use the same name. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code slug}. 2-64 lowercase letters and numbers, separated by single hyphens. Cannot be changed later. Defaults to the name lowercased, with every run of other characters replaced by a hyphen (`Acme Inference` becomes `acme-inference`). */
        public Builder slug(String value) {
            Json.put(json, "slug", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreatePrivateProviderRequest build() {

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}
