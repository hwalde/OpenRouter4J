package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference to a container by its canonical id — a previously returned container_id or a fresh name to create a persistent container.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ContainerReferenceEnvironment extends JsonValue {

    private ContainerReferenceEnvironment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContainerReferenceEnvironment of(Object raw) {
        return raw == null ? null : new ContainerReferenceEnvironment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "container_reference") && raw != null;
    }

    /**
     * Canonical container id to reuse (max 40 characters, letters/digits/underscores/hyphens). Any container_id previously returned by a bash or shell tool result works here and reattaches to the same container and files — including session-derived ids (sess_...) and generation-derived ids (gen_...). Note that a session-derived id is always sess_ + the sanitized session key, which is not necessarily the raw session id you sent. Using the same container_id from both the bash and shell tools shares the same files, with last-write-wins when both flush concurrently. A fresh name creates a new persistent container. Containers are always scoped to your account and workspace.
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     * Workspace file ids (or_file_…) to attach into the container before the first command runs. Each file is copied to the container home as a writable copy named {last 8 characters of the file id}-{base filename} (a file stored as data/report.csv with id or_file_…NR6q4V8w attaches to ~/NR6q4V8w-report.csv), so same-named files never collide; the source document is never modified. Unknown, foreign, or malformed ids fail the request with a 400 before any command executes. Max 20 ids.
     *
     * @return JSON field {@code file_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> fileIds() {
        return getList("file_ids", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code network_policy}, {@code null} (a list or map: empty) when absent
     */
    public ContainerNetworkPolicy networkPolicy() {
        return get("network_policy", ContainerNetworkPolicy::of);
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
            json.put("type", "container_reference");
        }

        /** Sets {@code container_id}. Canonical container id to reuse (max 40 characters, letters/digits/underscores/hyphens). Any container_id previously returned by a bash or shell tool result works here and reattaches to the same container and files — including session-derived ids (sess_...) and generation-derived ids (gen_...). Note that a session-derived id is always sess_ + the sanitized session key, which is not necessarily the raw session id you sent. Using the same container_id from both the bash and shell tools shares the same files, with last-write-wins when both flush concurrently. A fresh name creates a new persistent container. Containers are always scoped to your account and workspace. */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code file_ids}. Workspace file ids (or_file_…) to attach into the container before the first command runs. Each file is copied to the container home as a writable copy named {last 8 characters of the file id}-{base filename} (a file stored as data/report.csv with id or_file_…NR6q4V8w attaches to ~/NR6q4V8w-report.csv), so same-named files never collide; the source document is never modified. Unknown, foreign, or malformed ids fail the request with a 400 before any command executes. Max 20 ids. */
        public Builder fileIds(List<String> value) {
            Json.put(json, "file_ids", value);
            return this;
        }

        /** Sets {@code file_ids}. Workspace file ids (or_file_…) to attach into the container before the first command runs. Each file is copied to the container home as a writable copy named {last 8 characters of the file id}-{base filename} (a file stored as data/report.csv with id or_file_…NR6q4V8w attaches to ~/NR6q4V8w-report.csv), so same-named files never collide; the source document is never modified. Unknown, foreign, or malformed ids fail the request with a 400 before any command executes. Max 20 ids. */
        public Builder fileIds(String... values) {
            Json.put(json, "file_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code file_ids}. Workspace file ids (or_file_…) to attach into the container before the first command runs. Each file is copied to the container home as a writable copy named {last 8 characters of the file id}-{base filename} (a file stored as data/report.csv with id or_file_…NR6q4V8w attaches to ~/NR6q4V8w-report.csv), so same-named files never collide; the source document is never modified. Unknown, foreign, or malformed ids fail the request with a 400 before any command executes. Max 20 ids. */
        public Builder addFileId(String value) {
            Json.add(json, "file_ids", value);
            return this;
        }

        /** Sets {@code network_policy}.  */
        public Builder networkPolicy(ContainerNetworkPolicy value) {
            Json.put(json, "network_policy", value);
            return this;
        }

        /** Sets {@code network_policy}.  */
        public Builder networkPolicy(ContainerNetworkPolicyDisabled value) {
            Json.put(json, "network_policy", ContainerNetworkPolicy.of(value));
            return this;
        }

        /** Sets {@code network_policy}.  */
        public Builder networkPolicy(ContainerNetworkPolicyAllowlist value) {
            Json.put(json, "network_policy", ContainerNetworkPolicy.of(value));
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

        public ContainerReferenceEnvironment build() {

            Json.require(json, "container_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
