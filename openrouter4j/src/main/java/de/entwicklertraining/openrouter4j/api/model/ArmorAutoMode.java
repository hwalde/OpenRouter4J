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
public final class ArmorAutoMode extends JsonValue {

    private ArmorAutoMode(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorAutoMode of(Object raw) {
        return raw == null ? null : new ArmorAutoMode(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allow}, {@code null} (a list or map: empty) when absent
     */
    public List<ArmorAutoModeAllowItem> allow() {
        return getList("allow", Json.list(ArmorAutoModeAllowItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code environment}, {@code null} (a list or map: empty) when absent
     */
    public List<ArmorAutoModeEnvironmentItem> environment() {
        return getList("environment", Json.list(ArmorAutoModeEnvironmentItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code hard_deny}, {@code null} (a list or map: empty) when absent
     */
    public List<ArmorAutoModeHardDenyItem> hardDeny() {
        return getList("hard_deny", Json.list(ArmorAutoModeHardDenyItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code soft_deny}, {@code null} (a list or map: empty) when absent
     */
    public List<ArmorAutoModeSoftDenyItem> softDeny() {
        return getList("soft_deny", Json.list(ArmorAutoModeSoftDenyItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allow}.  */
        public Builder allow(List<ArmorAutoModeAllowItem> value) {
            Json.put(json, "allow", value);
            return this;
        }

        /** Sets {@code allow}.  */
        public Builder allow(ArmorAutoModeAllowItem... values) {
            Json.put(json, "allow", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code allow}.  */
        public Builder allow(String... values) {
            Json.put(json, "allow", java.util.Arrays.stream(values).map(ArmorAutoModeAllowItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code allow}.  */
        public Builder addAllow(ArmorAutoModeAllowItem value) {
            Json.add(json, "allow", value);
            return this;
        }

        /** Adds one entry to {@code allow}.  */
        public Builder addAllow(String value) {
            Json.add(json, "allow", ArmorAutoModeAllowItem.of(value));
            return this;
        }

        /** Adds one entry to {@code allow}.  */
        public Builder addAllow(ArmorRule value) {
            Json.add(json, "allow", ArmorAutoModeAllowItem.of(value));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(List<ArmorAutoModeEnvironmentItem> value) {
            Json.put(json, "environment", value);
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(ArmorAutoModeEnvironmentItem... values) {
            Json.put(json, "environment", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code environment}.  */
        public Builder environment(String... values) {
            Json.put(json, "environment", java.util.Arrays.stream(values).map(ArmorAutoModeEnvironmentItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code environment}.  */
        public Builder addEnvironment(ArmorAutoModeEnvironmentItem value) {
            Json.add(json, "environment", value);
            return this;
        }

        /** Adds one entry to {@code environment}.  */
        public Builder addEnvironment(String value) {
            Json.add(json, "environment", ArmorAutoModeEnvironmentItem.of(value));
            return this;
        }

        /** Adds one entry to {@code environment}.  */
        public Builder addEnvironment(ArmorEnvironmentEntry value) {
            Json.add(json, "environment", ArmorAutoModeEnvironmentItem.of(value));
            return this;
        }

        /** Sets {@code hard_deny}.  */
        public Builder hardDeny(List<ArmorAutoModeHardDenyItem> value) {
            Json.put(json, "hard_deny", value);
            return this;
        }

        /** Sets {@code hard_deny}.  */
        public Builder hardDeny(ArmorAutoModeHardDenyItem... values) {
            Json.put(json, "hard_deny", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code hard_deny}.  */
        public Builder hardDeny(String... values) {
            Json.put(json, "hard_deny", java.util.Arrays.stream(values).map(ArmorAutoModeHardDenyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code hard_deny}.  */
        public Builder addHardDeny(ArmorAutoModeHardDenyItem value) {
            Json.add(json, "hard_deny", value);
            return this;
        }

        /** Adds one entry to {@code hard_deny}.  */
        public Builder addHardDeny(String value) {
            Json.add(json, "hard_deny", ArmorAutoModeHardDenyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code hard_deny}.  */
        public Builder addHardDeny(ArmorRule value) {
            Json.add(json, "hard_deny", ArmorAutoModeHardDenyItem.of(value));
            return this;
        }

        /** Sets {@code soft_deny}.  */
        public Builder softDeny(List<ArmorAutoModeSoftDenyItem> value) {
            Json.put(json, "soft_deny", value);
            return this;
        }

        /** Sets {@code soft_deny}.  */
        public Builder softDeny(ArmorAutoModeSoftDenyItem... values) {
            Json.put(json, "soft_deny", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code soft_deny}.  */
        public Builder softDeny(String... values) {
            Json.put(json, "soft_deny", java.util.Arrays.stream(values).map(ArmorAutoModeSoftDenyItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code soft_deny}.  */
        public Builder addSoftDeny(ArmorAutoModeSoftDenyItem value) {
            Json.add(json, "soft_deny", value);
            return this;
        }

        /** Adds one entry to {@code soft_deny}.  */
        public Builder addSoftDeny(String value) {
            Json.add(json, "soft_deny", ArmorAutoModeSoftDenyItem.of(value));
            return this;
        }

        /** Adds one entry to {@code soft_deny}.  */
        public Builder addSoftDeny(ArmorRule value) {
            Json.add(json, "soft_deny", ArmorAutoModeSoftDenyItem.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ArmorAutoMode build() {

            return of(Json.copy(json));
        }
    }
}
