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
public final class BaseInputsListItemMessage extends JsonValue {

    private BaseInputsListItemMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsListItemMessage of(Object raw) {
        return raw == null ? null : new BaseInputsListItemMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public BaseInputsListItemMessageContent content() {
        return get("content", BaseInputsListItemMessageContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code phase}, or {@code null} when absent
     */
    public String phase() {
        return get("phase", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, or {@code null} when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code content}.  */
        public Builder content(BaseInputsListItemMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<BaseInputsListItemMessageContentListItem> value) {
            Json.put(json, "content", BaseInputsListItemMessageContent.ofListBaseInputsListItemMessageContentListItem(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(BaseInputsListItemMessageContentListItem... values) {
            Json.put(json, "content", BaseInputsListItemMessageContent.ofListBaseInputsListItemMessageContentListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", BaseInputsListItemMessageContent.of(value));
            return this;
        }

        /** Sets {@code phase}.  */
        public Builder phase(String value) {
            Json.put(json, "phase", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code phase}. */
        public Builder phaseNull() {
            json.put("phase", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BaseInputsListItemMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(json);
        }
    }
}
