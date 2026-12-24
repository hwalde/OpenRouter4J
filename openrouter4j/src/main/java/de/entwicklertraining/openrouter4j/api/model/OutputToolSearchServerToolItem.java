package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:tool_search server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputToolSearchServerToolItem extends JsonValue {

    private OutputToolSearchServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputToolSearchServerToolItem of(Object raw) {
        return raw == null ? null : new OutputToolSearchServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:tool_search") && raw != null;
    }

    /**
     * The JSON arguments of the model call, verbatim. Replaying the item reuses them.
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     * The ID of the model call that ran the search. Replaying the item reuses it.
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     * What the announced index added and removed since the previous one, when the request opted into `announce_catalog_changes` and the catalog changed between model turns. Replaying the item shows the same lines.
     *
     * @return JSON field {@code catalog_changes}, {@code null} (a list or map: empty) when absent
     */
    public String catalogChanges() {
        return get("catalog_changes", Json::string);
    }

    /**
     * The deferred-tool index the router showed the model with a pre-search, listing tool sources and names. Replaying the item shows the same index.
     *
     * @return JSON field {@code catalog_index}, {@code null} (a list or map: empty) when absent
     */
    public String catalogIndex() {
        return get("catalog_index", Json::string);
    }

    /**
     * Whether the model read, after the catalog index, that the listed sources are those connected so far. Replaying the item shows that note only when this is true. Its wording follows the replaying request: it names `WaitForMcpServers` only while that request carries the tool.
     *
     * @return JSON field {@code catalog_index_note}, {@code null} (a list or map: empty) when absent
     */
    public Boolean catalogIndexNote() {
        return get("catalog_index_note", Json::bool);
    }

    /**
     * The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * How the model saw the matches. `compact` means each tool by name, description, and input shape, plus a call example. Replaying the item renders the same result.
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public String format() {
        return get("format", Json::string);
    }

    /**
     * The guidance the model got when the search matched no tools.
     *
     * @return JSON field {@code hint}, {@code null} (a list or map: empty) when absent
     */
    public String hint() {
        return get("hint", Json::string);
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
     *
     *
     * @return JSON field {@code matches}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputToolSearchServerToolItemMatchesItem> matches_() {
        return getList("matches", Json.list(OutputToolSearchServerToolItemMatchesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code query}, {@code null} (a list or map: empty) when absent
     */
    public String query() {
        return get("query", Json::string);
    }

    /**
     * The other deferred tools of each source a match came from, by name, when the search listed siblings. Replaying the item shows the same names.
     *
     * @return JSON field {@code sources}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, List<String>> sources() {
        return getMap("sources", Json.map(Json.list(Json::string)));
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
     * The IDs of every tool call in the model response that ran the search, in order. Replaying the item keeps those calls in one turn.
     *
     * @return JSON field {@code turn_call_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> turnCallIds() {
        return getList("turn_call_ids", Json.list(Json::string));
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
            json.put("type", "openrouter:tool_search");
        }

        /** Sets {@code arguments}. The JSON arguments of the model call, verbatim. Replaying the item reuses them. */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sets {@code call_id}. The ID of the model call that ran the search. Replaying the item reuses it. */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code catalog_changes}. What the announced index added and removed since the previous one, when the request opted into `announce_catalog_changes` and the catalog changed between model turns. Replaying the item shows the same lines. */
        public Builder catalogChanges(String value) {
            Json.put(json, "catalog_changes", value);
            return this;
        }

        /** Sets {@code catalog_index}. The deferred-tool index the router showed the model with a pre-search, listing tool sources and names. Replaying the item shows the same index. */
        public Builder catalogIndex(String value) {
            Json.put(json, "catalog_index", value);
            return this;
        }

        /** Sets {@code catalog_index_note}. Whether the model read, after the catalog index, that the listed sources are those connected so far. Replaying the item shows that note only when this is true. Its wording follows the replaying request: it names `WaitForMcpServers` only while that request carries the tool. */
        public Builder catalogIndexNote(Boolean value) {
            Json.put(json, "catalog_index_note", value);
            return this;
        }

        /** Sets {@code catalog_index_note}. Whether the model read, after the catalog index, that the listed sources are those connected so far. Replaying the item shows that note only when this is true. Its wording follows the replaying request: it names `WaitForMcpServers` only while that request carries the tool. */
        public Builder catalogIndexNote(boolean value) {
            Json.put(json, "catalog_index_note", value);
            return this;
        }

        /** Sets {@code error}. The error message when the tool call failed before producing a result. Set together with `status: 'failed'`; absent on a successful call. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code format}. How the model saw the matches. `compact` means each tool by name, description, and input shape, plus a call example. Replaying the item renders the same result. */
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code hint}. The guidance the model got when the search matched no tools. */
        public Builder hint(String value) {
            Json.put(json, "hint", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code matches}.  */
        public Builder matches_(List<OutputToolSearchServerToolItemMatchesItem> value) {
            Json.put(json, "matches", value);
            return this;
        }

        /** Sets {@code matches}.  */
        public Builder matches_(OutputToolSearchServerToolItemMatchesItem... values) {
            Json.put(json, "matches", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code matches}.  */
        public Builder addMatches_(OutputToolSearchServerToolItemMatchesItem value) {
            Json.add(json, "matches", value);
            return this;
        }

        /** Adds one entry to {@code matches}.  */
        public Builder addMatches_(UnaryOperator<OutputToolSearchServerToolItemMatchesItem.Builder> spec) {
            Json.add(json, "matches", spec.apply(OutputToolSearchServerToolItemMatchesItem.builder()).build());
            return this;
        }

        /** Sets {@code query}.  */
        public Builder query(String value) {
            Json.put(json, "query", value);
            return this;
        }

        /** Sets {@code sources}. The other deferred tools of each source a match came from, by name, when the search listed siblings. Replaying the item shows the same names. */
        public Builder sources(Map<String, List<String>> value) {
            Json.put(json, "sources", value);
            return this;
        }

        /** Adds one entry to {@code sources}. The other deferred tools of each source a match came from, by name, when the search listed siblings. Replaying the item shows the same names. */
        public Builder addSource(String key, List<String> value) {
            Json.entry(json, "sources", key, value);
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

        /** Sets {@code turn_call_ids}. The IDs of every tool call in the model response that ran the search, in order. Replaying the item keeps those calls in one turn. */
        public Builder turnCallIds(List<String> value) {
            Json.put(json, "turn_call_ids", value);
            return this;
        }

        /** Sets {@code turn_call_ids}. The IDs of every tool call in the model response that ran the search, in order. Replaying the item keeps those calls in one turn. */
        public Builder turnCallIds(String... values) {
            Json.put(json, "turn_call_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code turn_call_ids}. The IDs of every tool call in the model response that ran the search, in order. Replaying the item keeps those calls in one turn. */
        public Builder addTurnCallId(String value) {
            Json.add(json, "turn_call_ids", value);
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

        public OutputToolSearchServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
