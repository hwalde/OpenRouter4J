package de.entwicklertraining.openrouter4j.generator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Normalizes the published OpenRouter specification before generation.
 *
 * <ol>
 *   <li>applies {@code overlay.json}: documented corrections where the specification deviates from the API</li>
 *   <li>drops the headers the client sets centrally</li>
 *   <li>gives every anonymous union variant a title derived from its content instead of its position, so that
 *       inserting a variant does not rename its neighbours</li>
 * </ol>
 *
 * Usage: {@code SpecPrep <spec.json> <overlay.json> <out.json>}
 */
public final class SpecPrep {

    private static final Set<String> CLIENT_HEADERS =
            Set.of("http-referer", "x-openrouter-title", "x-openrouter-categories", "authorization");

    private SpecPrep() {
    }

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        ObjectNode spec = (ObjectNode) mapper.readTree(Path.of(args[0]).toFile());
        for (JsonNode change : mapper.readTree(Path.of(args[1]).toFile())) {
            apply(spec, change);
        }
        dropClientHeaders(spec);
        ObjectNode schemas = (ObjectNode) spec.at("/components/schemas");
        for (Map.Entry<String, JsonNode> e : schemas.properties()) {
            name(e.getValue(), pascal(e.getKey()), false);
        }
        for (Map.Entry<String, JsonNode> path : spec.withObject("/paths").properties()) {
            for (Map.Entry<String, JsonNode> op : path.getValue().properties()) {
                if (op.getValue().has("operationId")) {
                    nameOperation(op.getValue());
                }
            }
        }
        Files.writeString(Path.of(args[2]), mapper.writeValueAsString(spec));
    }

    /** One overlay entry: {@code {"reason", "op": "set"|"remove", "at": <JSON pointer>, "value"}}. */
    private static void apply(ObjectNode spec, JsonNode change) {
        String at = change.path("at").asText();
        String reason = change.path("reason").asText();
        if (reason.isBlank()) {
            throw new IllegalStateException("overlay entry without a reason: " + at);
        }
        int cut = at.lastIndexOf('/');
        String key = at.substring(cut + 1).replace("~1", "/").replace("~0", "~");
        if (!(spec.at(at.substring(0, cut)) instanceof ObjectNode parent)) {
            throw new IllegalStateException("overlay target is gone, review the entry: " + at);
        }
        switch (change.path("op").asText()) {
            case "set" -> {
                if (change.path("value").equals(parent.get(key))) {
                    throw new IllegalStateException("overlay entry is obsolete, the specification caught up: " + at);
                }
                parent.set(key, change.path("value"));
            }
            case "remove" -> {
                if (parent.remove(key) == null) {
                    throw new IllegalStateException("overlay entry is obsolete, already gone: " + at);
                }
            }
            default -> throw new IllegalStateException("unknown overlay op at " + at);
        }
    }

    private static void dropClientHeaders(ObjectNode spec) {
        for (JsonNode path : spec.path("paths")) {
            for (JsonNode op : path) {
                JsonNode parameters = op.isArray() ? op : op.path("parameters");
                if (parameters instanceof ArrayNode list) {
                    for (int i = list.size() - 1; i >= 0; i--) {
                        JsonNode p = list.get(i);
                        if (p.has("$ref")) {
                            p = spec.at(p.get("$ref").asText().substring(1));
                        }
                        if ("header".equals(p.path("in").asText())
                                && CLIENT_HEADERS.contains(p.path("name").asText().toLowerCase())) {
                            list.remove(i);
                        }
                    }
                }
            }
        }
    }

    private static void nameOperation(JsonNode op) {
        String id = pascal(op.get("operationId").asText());
        for (JsonNode content : op.path("requestBody").path("content")) {
            name(content.path("schema"), id + "Body", true);
        }
        for (JsonNode response : op.path("responses")) {
            for (JsonNode content : response.path("content")) {
                name(content.path("schema"), id + "Result", true);
            }
        }
    }

    /** Assigns titles top-down. A title is the class name the generator will use. */
    private static void name(JsonNode schema, String path, boolean title) {
        if (!(schema instanceof ObjectNode node) || node.has("$ref")) {
            return;
        }
        if (title) {
            node.put("title", path);
        } else {
            node.remove("title");
        }
        for (Map.Entry<String, JsonNode> p : node.path("properties").properties()) {
            name(p.getValue(), path + pascal(p.getKey()), true);
        }
        name(node.path("items"), path + "Item", true);
        name(node.path("additionalProperties"), path + "Value", true);
        for (JsonNode part : node.path("allOf")) {
            // merged into this type: its members belong to the same path
            name(part, path, false);
        }
        for (String kind : List.of("oneOf", "anyOf")) {
            Set<String> used = new HashSet<>();
            for (JsonNode variant : node.path(kind)) {
                if (variant.has("$ref") || "null".equals(variant.path("type").asText())) {
                    continue;
                }
                String label = path + variantLabel(variant);
                String unique = label;
                for (int i = 2; !used.add(unique); i++) {
                    unique = label + i;
                }
                name(variant, unique, true);
            }
        }
    }

    /** Names a variant by what it is: its {@code type} constant, else its JSON type, else its required fields. */
    private static String variantLabel(JsonNode variant) {
        List<JsonNode> views = new ArrayList<>();
        views.add(variant);
        variant.path("allOf").forEach(views::add);
        for (JsonNode view : views) {
            for (String field : List.of("type", "role", "object", "status", "mode")) {
                JsonNode p = view.path("properties").path(field);
                String value = p.has("const") ? p.get("const").asText()
                        : p.path("enum").size() == 1 ? p.get("enum").get(0).asText() : "";
                if (!value.isEmpty()) {
                    return pascal(value);
                }
            }
        }
        for (JsonNode view : views) {
            String type = view.path("type").isArray() ? view.path("type").get(0).asText() : view.path("type").asText();
            if (type.equals("array")) {
                return "List";
            }
            if (!type.isEmpty() && !type.equals("object")) {
                return pascal(type);
            }
            if (view.path("required").size() > 0) {
                List<String> names = new ArrayList<>();
                view.path("required").forEach(n -> names.add(n.asText()));
                names.sort(null);
                return "With" + pascal(names.get(0));
            }
        }
        return "Object";
    }

    static String pascal(String s) {
        StringBuilder b = new StringBuilder();
        for (String part : s.split("[^A-Za-z0-9]+")) {
            if (!part.isEmpty()) {
                b.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
            }
        }
        return b.toString();
    }
}
