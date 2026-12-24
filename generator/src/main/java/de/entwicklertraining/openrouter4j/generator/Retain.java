package de.entwicklertraining.openrouter4j.generator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Keeps what the last release offered. OpenRouter removes fields and operations without notice; a library must not
 * remove the methods with them. Whatever the released specification had and the new one lacks is carried over and
 * marked deprecated. A changed type is not repaired: the new one wins and the API comparison stops the release.
 */
final class Retain {

    private static final String GONE = "No longer part of the OpenRouter specification.";

    private Retain() {
    }

    static void merge(ObjectNode released, ObjectNode spec) {
        ObjectNode schemas = (ObjectNode) spec.at("/components/schemas");
        for (Map.Entry<String, JsonNode> old : released.at("/components/schemas").properties()) {
            if (schemas.has(old.getKey())) {
                schema(old.getValue(), schemas.get(old.getKey()));
            } else {
                schemas.set(old.getKey(), old.getValue().deepCopy());
            }
        }
        ObjectNode paths = (ObjectNode) spec.get("paths");
        for (Map.Entry<String, JsonNode> path : released.path("paths").properties()) {
            ObjectNode now = paths.withObjectProperty(path.getKey());
            for (Map.Entry<String, JsonNode> op : path.getValue().properties()) {
                if (!op.getValue().has("operationId")) {
                    continue;
                }
                if (now.get(op.getKey()) instanceof ObjectNode present) {
                    operation(op.getValue(), present, released, spec);
                } else {
                    now.set(op.getKey(), gone(op.getValue()));
                }
            }
        }
    }

    private static JsonNode gone(JsonNode node) {
        JsonNode copy = node.deepCopy();
        if (copy instanceof ObjectNode o && !o.has("$ref")) {
            o.put("deprecated", true);
            String text = o.path("description").asText();
            if (!text.startsWith(GONE)) {
                o.put("description", (GONE + " " + text).strip());
            }
        }
        return copy;
    }

    private static void operation(JsonNode old, ObjectNode now, JsonNode released, JsonNode spec) {
        ArrayNode parameters = now.withArrayProperty("parameters");
        Set<String> names = new HashSet<>();
        parameters.forEach(p -> names.add(name(resolve(p, spec))));
        for (JsonNode p : old.path("parameters")) {
            JsonNode parameter = resolve(p, released);
            if (names.add(name(parameter)) && !"path".equals(parameter.path("in").asText())) {
                parameters.add(((ObjectNode) gone(parameter)).put("required", false));
            }
        }
        for (Map.Entry<String, JsonNode> c : old.at("/requestBody/content").properties()) {
            schema(c.getValue().path("schema"), now.at("/requestBody/content").path(c.getKey()).path("schema"));
        }
        for (Map.Entry<String, JsonNode> r : old.path("responses").properties()) {
            for (Map.Entry<String, JsonNode> c : r.getValue().path("content").properties()) {
                schema(c.getValue().path("schema"),
                        now.path("responses").path(r.getKey()).path("content").path(c.getKey()).path("schema"));
            }
        }
    }

    private static JsonNode resolve(JsonNode parameter, JsonNode spec) {
        return parameter.has("$ref") ? spec.at(parameter.get("$ref").asText().substring(1)) : parameter;
    }

    private static String name(JsonNode parameter) {
        return parameter.path("in").asText() + ":" + parameter.path("name").asText();
    }

    private static void schema(JsonNode old, JsonNode target) {
        if (!(target instanceof ObjectNode now) || !old.isObject() || old.has("$ref") || now.has("$ref")) {
            return;
        }
        nullable(old, now);
        values(old, now);
        for (Map.Entry<String, JsonNode> p : old.path("properties").properties()) {
            JsonNode present = now.path("properties").get(p.getKey());
            if (present == null) {
                // a property that moved into an allOf part or became a reference is found there by the generator
                if (now.has("properties") || !now.has("allOf")) {
                    now.withObjectProperty("properties").set(p.getKey(), gone(p.getValue()));
                }
            } else {
                schema(p.getValue(), present);
            }
        }
        schema(old.path("items"), now.path("items"));
        schema(old.path("additionalProperties"), now.path("additionalProperties"));
        for (String kind : List.of("oneOf", "anyOf", "allOf")) {
            if (!(now.get(kind) instanceof ArrayNode variants)) {
                continue;
            }
            int position = 0;
            for (JsonNode variant : old.path(kind)) {
                JsonNode match = null;
                for (JsonNode candidate : variants) {
                    if (key(candidate).equals(key(variant)) && !key(variant).isEmpty()) {
                        match = candidate;
                    }
                }
                if (match != null) {
                    schema(variant, match);
                } else if (!kind.equals("allOf")) {
                    variants.add(variant.deepCopy());
                } else if (position < variants.size() && !variant.has("$ref")) {
                    schema(variant, variants.get(position));
                }
                position++;
            }
        }
    }

    private static String key(JsonNode variant) {
        return variant.has("$ref") ? variant.get("$ref").asText()
                : variant.has("title") ? variant.get("title").asText()
                : "null".equals(variant.path("type").asText()) ? "null" : "";
    }

    /** A field that could be null keeps its explicit-null setter. */
    private static void nullable(JsonNode old, ObjectNode now) {
        JsonNode was = old.path("type");
        JsonNode is = now.path("type");
        if (was.isArray() && is.isTextual()) {
            Set<String> types = new HashSet<>();
            was.forEach(t -> types.add(t.asText()));
            if (types.equals(Set.of(is.asText(), "null"))) {
                now.set("type", was.deepCopy());
            }
        }
    }

    private static void values(JsonNode old, ObjectNode now) {
        // a single value is a constant the builder sets by itself, not a choice
        if (!(now.get("enum") instanceof ArrayNode values) || old.path("enum").size() < 2) {
            return;
        }
        Set<JsonNode> present = new HashSet<>();
        values.forEach(present::add);
        for (JsonNode v : old.get("enum")) {
            if (present.add(v)) {
                values.add(v);
            }
        }
    }
}
