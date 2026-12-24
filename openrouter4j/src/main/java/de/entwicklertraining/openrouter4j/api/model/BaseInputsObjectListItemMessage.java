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
public final class BaseInputsObjectListItemMessage extends JsonValue {

    private BaseInputsObjectListItemMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsObjectListItemMessage of(Object raw) {
        return raw == null ? null : new BaseInputsObjectListItemMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "content") && Json.has(raw, "role") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public BaseInputsObjectListItemMessageContent content() {
        return get("content", BaseInputsObjectListItemMessageContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code phase}, {@code null} (a list or map: empty) when absent
     */
    public String phase() {
        return get("phase", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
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
        public Builder content(BaseInputsObjectListItemMessageContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<BaseInputsObjectListItemMessageContentObjectListItem> value) {
            Json.put(json, "content", BaseInputsObjectListItemMessageContent.ofListBaseInputsObjectListItemMessageContentObjectListItem(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(BaseInputsObjectListItemMessageContentObjectListItem... values) {
            Json.put(json, "content", BaseInputsObjectListItemMessageContent.ofListBaseInputsObjectListItemMessageContentObjectListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", BaseInputsObjectListItemMessageContent.of(value));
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

        public BaseInputsObjectListItemMessage build() {

            Json.require(json, "content");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}
