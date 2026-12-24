package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:subagent server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputSubagentServerToolItem extends JsonValue {

    private OutputSubagentServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputSubagentServerToolItem of(Object raw) {
        return raw == null ? null : new OutputSubagentServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:subagent") && raw != null;
    }

    /**
     * EXPERIMENTAL — subject to change without notice. The `call_id` of the tool call that spawned this subagent. This id will also be included as the `subagent_id` on any `function_call` items created by the subagent. This must be returned in the request so the `function_call` can be matched with the correct subagent. A suspended `in_progress` item is announced once and never re-emitted or terminally closed — completion arrives as a new item with the same `call_id`.
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     * Error message when the subagent task did not produce an outcome. Set together with `status: 'failed'` on the terminal item.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Provider-safe function name of the specific subagent instance that produced this item (e.g. `openrouter_subagent__1`). Present only on items from non-default instances — the second and later subagent entries in the request `tools` array. The first (default) instance omits it, even when multiple subagents are configured. When a replayed item echoes this field back, the transcript rehydrates the call under that instance's tool. This identity is positional: it is derived from the index of the subagent entry in the request `tools` array, so keep the order of subagent entries stable across requests in a conversation.
     *
     * @return JSON field {@code instance_name}, {@code null} (a list or map: empty) when absent
     */
    public String instanceName() {
        return get("instance_name", Json::string);
    }

    /**
     * Slug of the worker model that executed the task.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Configured name of the subagent that executed the task (the `name` on its tool entry). Present only for named subagents; omitted for an unnamed (default) subagent.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * The worker model's result (the outcome text returned to the delegating model).
     *
     * @return JSON field {@code outcome}, {@code null} (a list or map: empty) when absent
     */
    public String outcome() {
        return get("outcome", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public FailableToolCallStatus status() {
        return get("status", FailableToolCallStatus::of);
    }

    /**
     * The task description the delegating model sent to the worker.
     *
     * @return JSON field {@code task_description}, {@code null} (a list or map: empty) when absent
     */
    public String taskDescription() {
        return get("task_description", Json::string);
    }

    /**
     * The short task identifier the delegating model supplied.
     *
     * @return JSON field {@code task_name}, {@code null} (a list or map: empty) when absent
     */
    public String taskName() {
        return get("task_name", Json::string);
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
            json.put("type", "openrouter:subagent");
        }

        /** Sets {@code call_id}. EXPERIMENTAL — subject to change without notice. The `call_id` of the tool call that spawned this subagent. This id will also be included as the `subagent_id` on any `function_call` items created by the subagent. This must be returned in the request so the `function_call` can be matched with the correct subagent. A suspended `in_progress` item is announced once and never re-emitted or terminally closed — completion arrives as a new item with the same `call_id`. */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code error}. Error message when the subagent task did not produce an outcome. Set together with `status: 'failed'` on the terminal item. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code instance_name}. Provider-safe function name of the specific subagent instance that produced this item (e.g. `openrouter_subagent__1`). Present only on items from non-default instances — the second and later subagent entries in the request `tools` array. The first (default) instance omits it, even when multiple subagents are configured. When a replayed item echoes this field back, the transcript rehydrates the call under that instance's tool. This identity is positional: it is derived from the index of the subagent entry in the request `tools` array, so keep the order of subagent entries stable across requests in a conversation. */
        public Builder instanceName(String value) {
            Json.put(json, "instance_name", value);
            return this;
        }

        /** Sets {@code model}. Slug of the worker model that executed the task. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code name}. Configured name of the subagent that executed the task (the `name` on its tool entry). Present only for named subagents; omitted for an unnamed (default) subagent. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code outcome}. The worker model's result (the outcome text returned to the delegating model). */
        public Builder outcome(String value) {
            Json.put(json, "outcome", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(FailableToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", FailableToolCallStatus.of(value));
            return this;
        }

        /** Sets {@code task_description}. The task description the delegating model sent to the worker. */
        public Builder taskDescription(String value) {
            Json.put(json, "task_description", value);
            return this;
        }

        /** Sets {@code task_name}. The short task identifier the delegating model supplied. */
        public Builder taskName(String value) {
            Json.put(json, "task_name", value);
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

        public OutputSubagentServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
