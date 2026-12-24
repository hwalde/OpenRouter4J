package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Opt-in versioned router-level deferred-tool protocol. Replay assistant reasoning unchanged on continuation. The portable profile needs the catalog unchanged across a continuation; the universal profile accepts a changed catalog and, with `announce_catalog_changes`, tells the model about it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeferredToolsControl extends JsonValue {

    private DeferredToolsControl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DeferredToolsControl of(Object raw) {
        return raw == null ? null : new DeferredToolsControl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "protocol", "v1") && Json.is(raw, "validation", "runtime") && raw != null;
    }

    /**
     * Universal profile only. When true, a catalog whose deferred tools changed between two of the model's own turns (a client that connects MCP servers while the model works) is re-announced before the next model turn, with the sources added, changed and removed since the previous index, or that no deferred tools remain. Applies when the router lists the catalog itself; a client whose own tool search was adopted lists its deferred tools itself and is not re-announced. The announcement shares the result budget of the turn and is skipped when it does not fit. Absent or false: the catalog index is announced on a user turn only.
     *
     * @return JSON field {@code announce_catalog_changes}, {@code null} (a list or map: empty) when absent
     */
    public Boolean announceCatalogChanges() {
        return get("announce_catalog_changes", Json::bool);
    }

    /**
     * How a universal `tool_search` query reaches the client's own tool search. Absent or `keywords`: a `select:` query becomes the words of the selected names and the limit is always filled. `native`: a `select:` query passes through verbatim when the client search documents `select:`, and the limit field is sent only when the model gave one, unless the client search requires it, in which case its documented default is sent. A tool the client sent with `defer_loading: true` that universal keeps direct is forwarded with that flag, so the provider loads it through the client search as it would without universal. Experimental.
     *
     * @return JSON field {@code cascade_mode}, {@code null} (a list or map: empty) when absent
     */
    public String cascadeMode() {
        return get("cascade_mode", Json::string);
    }

    /**
     * Universal profile only. Caller text announced to the model with the deferred catalog before its first turn, for example which sources the task needs. Repeated only when it changes. Trimmed before the length bounds apply. Recorded in the `catalog_index` discovery record of the response, so it is replayed with the conversation.
     *
     * @return JSON field {@code hint}, {@code null} (a list or map: empty) when absent
     */
    public String hint() {
        return get("hint", Json::string);
    }

    /**
     * How the universal profile exposes the hidden catalog to the provider. Absent or `wrappers`: the `tool_search` and `tool_exec` tools. `code_mode` is retired and rejected with HTTP 400 (kept in the enum for schema backward compatibility).
     *
     * @return JSON field {@code interface}, {@code null} (a list or map: empty) when absent
     */
    public String interface_() {
        return get("interface", Json::string);
    }

    /**
     * Universal profile only. When fewer tools than this would be deferred, the universal profile defers none of them and sends the client tools unchanged, so a harness with a handful of non-core tools and no MCP servers pays no search turn for them. Counted after the interface exclusions; ignored with a custom search, whose client decides what it loads. Absent: every wrappable tool in scope is deferred.
     *
     * @return JSON field {@code min_deferred_tools}, {@code null} (a list or map: empty) when absent
     */
    public Long minDeferredTools() {
        return get("min_deferred_tools", Json::integer);
    }

    /**
     * Loading profile. `portable` serves the `defer_loading` tools with router-built search and call wrappers on any model and keeps the catalog fixed. `universal` defers every wrappable tool behind the same wrappers so the provider-facing tool list never changes (unless `min_deferred_tools` inlines a small catalog), and rebuilds the catalog from each request so tools can be added or removed mid-conversation.
     *
     * @return JSON field {@code profile}, {@code null} (a list or map: empty) when absent
     */
    public String profile() {
        return get("profile", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code protocol}, {@code null} (a list or map: empty) when absent
     */
    public String protocol() {
        return get("protocol", Json::string);
    }

    /**
     * Which tools the universal profile defers. Absent or `all`: every wrappable tool outside the coding-harness core set. `mcp`: only MCP server tools (`mcp__*` names and Responses namespaces outside `functions`); the harness keeps its own built-in tools direct. Experimental.
     *
     * @return JSON field {@code scope}, {@code null} (a list or map: empty) when absent
     */
    public String scope() {
        return get("scope", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code search}, {@code null} (a list or map: empty) when absent
     */
    public DeferredToolsSearchStrategy search() {
        return get("search", DeferredToolsSearchStrategy::of);
    }

    /**
     * Where tool-call arguments are checked against the original schema. Only `runtime` (in OpenRouter) is available in this release.
     *
     * @return JSON field {@code validation}, {@code null} (a list or map: empty) when absent
     */
    public String validation() {
        return get("validation", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("protocol", "v1");
            json.put("validation", "runtime");
        }

        /** Sets {@code announce_catalog_changes}. Universal profile only. When true, a catalog whose deferred tools changed between two of the model's own turns (a client that connects MCP servers while the model works) is re-announced before the next model turn, with the sources added, changed and removed since the previous index, or that no deferred tools remain. Applies when the router lists the catalog itself; a client whose own tool search was adopted lists its deferred tools itself and is not re-announced. The announcement shares the result budget of the turn and is skipped when it does not fit. Absent or false: the catalog index is announced on a user turn only. */
        public Builder announceCatalogChanges(Boolean value) {
            Json.put(json, "announce_catalog_changes", value);
            return this;
        }

        /** Sets {@code announce_catalog_changes}. Universal profile only. When true, a catalog whose deferred tools changed between two of the model's own turns (a client that connects MCP servers while the model works) is re-announced before the next model turn, with the sources added, changed and removed since the previous index, or that no deferred tools remain. Applies when the router lists the catalog itself; a client whose own tool search was adopted lists its deferred tools itself and is not re-announced. The announcement shares the result budget of the turn and is skipped when it does not fit. Absent or false: the catalog index is announced on a user turn only. */
        public Builder announceCatalogChanges(boolean value) {
            Json.put(json, "announce_catalog_changes", value);
            return this;
        }

        /** Sets {@code cascade_mode}. How a universal `tool_search` query reaches the client's own tool search. Absent or `keywords`: a `select:` query becomes the words of the selected names and the limit is always filled. `native`: a `select:` query passes through verbatim when the client search documents `select:`, and the limit field is sent only when the model gave one, unless the client search requires it, in which case its documented default is sent. A tool the client sent with `defer_loading: true` that universal keeps direct is forwarded with that flag, so the provider loads it through the client search as it would without universal. Experimental. */
        public Builder cascadeMode(String value) {
            Json.put(json, "cascade_mode", value);
            return this;
        }

        /** Sets {@code hint}. Universal profile only. Caller text announced to the model with the deferred catalog before its first turn, for example which sources the task needs. Repeated only when it changes. Trimmed before the length bounds apply. Recorded in the `catalog_index` discovery record of the response, so it is replayed with the conversation. */
        public Builder hint(String value) {
            Json.put(json, "hint", value);
            return this;
        }

        /** Sets {@code interface}. How the universal profile exposes the hidden catalog to the provider. Absent or `wrappers`: the `tool_search` and `tool_exec` tools. `code_mode` is retired and rejected with HTTP 400 (kept in the enum for schema backward compatibility). */
        public Builder interface_(String value) {
            Json.put(json, "interface", value);
            return this;
        }

        /** Sets {@code min_deferred_tools}. Universal profile only. When fewer tools than this would be deferred, the universal profile defers none of them and sends the client tools unchanged, so a harness with a handful of non-core tools and no MCP servers pays no search turn for them. Counted after the interface exclusions; ignored with a custom search, whose client decides what it loads. Absent: every wrappable tool in scope is deferred. */
        public Builder minDeferredTools(Long value) {
            Json.put(json, "min_deferred_tools", value);
            return this;
        }

        /** Sets {@code min_deferred_tools}. Universal profile only. When fewer tools than this would be deferred, the universal profile defers none of them and sends the client tools unchanged, so a harness with a handful of non-core tools and no MCP servers pays no search turn for them. Counted after the interface exclusions; ignored with a custom search, whose client decides what it loads. Absent: every wrappable tool in scope is deferred. */
        public Builder minDeferredTools(long value) {
            Json.put(json, "min_deferred_tools", value);
            return this;
        }

        /** Sets {@code profile}. Loading profile. `portable` serves the `defer_loading` tools with router-built search and call wrappers on any model and keeps the catalog fixed. `universal` defers every wrappable tool behind the same wrappers so the provider-facing tool list never changes (unless `min_deferred_tools` inlines a small catalog), and rebuilds the catalog from each request so tools can be added or removed mid-conversation. */
        public Builder profile(String value) {
            Json.put(json, "profile", value);
            return this;
        }

        /** Sets {@code protocol}.  */
        public Builder protocol(String value) {
            Json.put(json, "protocol", value);
            return this;
        }

        /** Sets {@code scope}. Which tools the universal profile defers. Absent or `all`: every wrappable tool outside the coding-harness core set. `mcp`: only MCP server tools (`mcp__*` names and Responses namespaces outside `functions`); the harness keeps its own built-in tools direct. Experimental. */
        public Builder scope(String value) {
            Json.put(json, "scope", value);
            return this;
        }

        /** Sets {@code search}.  */
        public Builder search(DeferredToolsSearchStrategy value) {
            Json.put(json, "search", value);
            return this;
        }

        /** Sets {@code search}.  */
        public Builder search(DeferredRegexSearch value) {
            Json.put(json, "search", DeferredToolsSearchStrategy.of(value));
            return this;
        }

        /** Sets {@code search}.  */
        public Builder search(DeferredBm25Search value) {
            Json.put(json, "search", DeferredToolsSearchStrategy.of(value));
            return this;
        }

        /** Sets {@code search}.  */
        public Builder search(DeferredCustomSearch value) {
            Json.put(json, "search", DeferredToolsSearchStrategy.of(value));
            return this;
        }

        /** Sets {@code validation}. Where tool-call arguments are checked against the original schema. Only `runtime` (in OpenRouter) is available in this release. */
        public Builder validation(String value) {
            Json.put(json, "validation", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DeferredToolsControl build() {

            Json.require(json, "profile");

            Json.require(json, "protocol");

            Json.require(json, "search");

            Json.require(json, "validation");

            return of(Json.copy(json));
        }
    }
}
