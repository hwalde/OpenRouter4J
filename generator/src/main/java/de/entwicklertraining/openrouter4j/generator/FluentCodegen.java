package de.entwicklertraining.openrouter4j.generator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Schema;
import org.openapitools.codegen.CodegenModel;
import org.openapitools.codegen.CodegenOperation;
import org.openapitools.codegen.CodegenParameter;
import org.openapitools.codegen.CodegenProperty;
import org.openapitools.codegen.languages.JavaClientCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.ModelsMap;
import org.openapitools.codegen.model.OperationsMap;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Generates the fluent core of OpenRouter4J: one request/response pair per operation, one value class per schema and
 * the {@code OpenRouterEndpoints} entry points.
 *
 * <p>Reads {@code endpoints.json} (operationId to call name, append-only) and {@code handwritten.json} (operations
 * whose request is written by hand on top of a generated field base).
 */
public final class FluentCodegen extends JavaClientCodegen {

    static final String API = "de.entwicklertraining.openrouter4j.api";
    static final String MODEL = API + ".model";
    static final Path CONFIG = Path.of(System.getProperty("fluent.config", "."));
    static final Path SOURCES = Path.of(System.getProperty("fluent.sources", "."));

    /** Java keywords plus methods a generated accessor must not collide with. */
    private static final Set<String> RESERVED = Set.of("abstract", "assert", "boolean", "break", "byte", "case", "catch",
            "char", "class", "const", "continue", "default", "do", "double", "else", "enum", "extends", "final",
            "finally", "float", "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long",
            "native", "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void", "volatile",
            "while", "true", "false", "null", "getClass", "notify", "notifyAll", "wait", "hashCode", "toString",
            "clone", "finalize", "equals", "raw", "build", "of", "set", "field", "builder", "matches", "execute");

    private static final Pattern IDENTIFIER = Pattern.compile("(?<![\\w.])[A-Z]\\w*");

    private final Map<String, CodegenModel> models = new HashMap<>();
    private final Map<String, String> endpoints = new TreeMap<>();
    private JsonNode handwritten;
    /** Names of request and response classes; a schema of the same name must be written fully qualified there. */
    private final Set<String> operationClasses = new HashSet<>();
    private final Map<String, List<String[]>> entryPoints = new TreeMap<>();

    /** A Java type together with the expression that reads it from JSON. */
    private record Type(String name, String reader) {
    }

    public FluentCodegen() {
        setLibrary("native");
    }

    @Override
    public String getName() {
        return "openrouter4j-fluent";
    }

    @Override
    public void processOpts() {
        super.processOpts();
        supportingFiles.clear();
        for (Map<?, ?> m : List.of(apiTemplateFiles, modelTemplateFiles, apiTestTemplateFiles, modelTestTemplateFiles,
                apiDocTemplateFiles, modelDocTemplateFiles)) {
            m.clear();
        }
        apiTemplateFiles.put("request.mustache", "Request.java");
        apiTemplateFiles.put("response.mustache", "Response.java");
        modelTemplateFiles.put("model.mustache", ".java");
        try {
            ObjectMapper mapper = new ObjectMapper();
            handwritten = mapper.readTree(CONFIG.resolve("handwritten.json").toFile());
            for (Map.Entry<String, JsonNode> e : mapper.readTree(CONFIG.resolve("endpoints.json").toFile()).properties()) {
                endpoints.put(e.getKey(), e.getValue().asText());
                operationClasses.add(className(e.getKey()) + "Request");
                operationClasses.add(className(e.getKey()) + "Response");
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // ---- naming ----------------------------------------------------------------------------------------------------

    @Override
    public String toModelName(String name) {
        return SpecPrep.pascal(name);
    }

    @Override
    public String toModelFilename(String name) {
        return toModelName(name);
    }

    @Override
    public String toApiName(String name) {
        return name;
    }

    @Override
    public String toApiFilename(String name) {
        return name;
    }

    /** Every operation gets its own group and therefore its own files. */
    @Override
    public void addOperationToGroup(String tag, String path, Operation operation, CodegenOperation co,
                                    Map<String, List<CodegenOperation>> operations) {
        String id = operation.getOperationId();
        List<CodegenOperation> group = operations.computeIfAbsent(className(id), k -> new ArrayList<>());
        if (group.isEmpty()) {
            co.vendorExtensions.put("x-id", id);
            group.add(co);
        }
    }

    private String qualified(String java) {
        return IDENTIFIER.matcher(java).replaceAll(m -> operationClasses.contains(m.group()) && models.containsKey(m.group())
                ? MODEL + "." + m.group() : m.group());
    }

    private static String className(String operationId) {
        String name = SpecPrep.pascal(operationId);
        return name.endsWith("Request") ? name.substring(0, name.length() - "Request".length()) : name;
    }

    static String member(String name) {
        String pascal = SpecPrep.pascal(name);
        if (pascal.isEmpty()) {
            return "value";
        }
        String result = Character.toLowerCase(pascal.charAt(0)) + pascal.substring(1);
        if (Character.isDigit(result.charAt(0))) {
            result = "n" + result;
        }
        return RESERVED.contains(result) ? result + "_" : result;
    }

    static String doc(String text) {
        return text == null ? "" : text.strip().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("*/", "*&#47;").replace("@", "&#64;").replace("\\", "&#92;").replaceAll("\\R", "\n     * ");
    }

    // ---- types -----------------------------------------------------------------------------------------------------

    private Type type(CodegenProperty p) {
        if (p == null) {
            return new Type("Object", "Json::any");
        }
        if (p.isArray) {
            Type item = type(p.items);
            return new Type("List<" + item.name + ">", "Json.list(" + item.reader + ")");
        }
        if (p.isMap) {
            Type value = type(p.additionalProperties != null ? p.additionalProperties : p.items);
            return new Type("Map<String, " + value.name + ">", "Json.map(" + value.reader + ")");
        }
        if (models.containsKey(p.dataType)) {
            return new Type(p.dataType, p.dataType + "::of");
        }
        if (p.isBoolean) {
            return new Type("Boolean", "Json::bool");
        }
        if (p.isInteger || p.isLong) {
            return new Type("Long", "Json::integer");
        }
        if (p.isNumeric) {
            return new Type("Double", "Json::number");
        }
        if (p.isBinary || p.isFile) {
            return new Type("Upload", "Json::upload");
        }
        if (p.isString || p.isEnum || "String".equals(p.dataType) || p.isDateTime || p.isDate || p.isUri || p.isUuid) {
            return new Type("String", "Json::string");
        }
        return new Type("Object", "Json::any");
    }

    /** The single value a required property can have, as a Java literal, or {@code null}. */
    private static String constant(CodegenProperty p) {
        if (!p.required || p.isNullable || !p.isString || p.allowableValues == null
                || !(p.allowableValues.get("values") instanceof Collection<?> values) || values.size() != 1) {
            return null;
        }
        return "\"" + String.valueOf(values.iterator().next()).replace("\"", "\\\"") + "\"";
    }

    private void describe(CodegenProperty p, String owner, Set<String> used) {
        Map<String, Object> x = p.vendorExtensions;
        Type type = type(p);
        String name = member(p.baseName);
        while (!used.add(name)) {
            name += "_";
        }
        x.put("x-name", name);
        x.put("x-type", type.name);
        x.put("x-reader", type.reader);
        x.put("x-doc", doc(p.unescapedDescription));
        x.put("x-get", p.isArray ? "getList" : p.isMap ? "getMap" : "get");
        List<Map<String, Object>> setters = setters(p, type);
        x.put("x-setters", setters);
        x.put("x-adders", adders(p, name));
        x.put("x-api-type", qualified(type.name));
        x.put("x-api-reader", qualified(type.reader));
        x.put("x-api-setters", setters.stream().map(s -> Map.<String, Object>of("param", qualified((String) s.get("param")),
                "value", qualified((String) s.get("value")))).toList());
        x.put("x-api-adders", adders(p, name).stream().map(a -> {
            Map<String, Object> copy = new HashMap<>(a);
            copy.replaceAll((k, v) -> k.equals("name") ? v : qualified((String) v));
            return copy;
        }).toList());
        if (p.baseName.equals("b64_json")) {
            x.put("x-base64", true);
        }
        if (p.isNullable) {
            x.put("x-nullable", true);
        }
        String constant = constant(p);
        if (constant != null) {
            x.put("x-constant", constant);
        }
    }

    /** The convenience overloads of one property; {@code param} is the parameter list, {@code value} the argument. */
    private List<Map<String, Object>> setters(CodegenProperty p, Type type) {
        Map<String, String> found = new LinkedHashMap<>();
        found.put(type.name + " value", "value");
        String primitive = Map.of("Long", "long", "Double", "double", "Boolean", "boolean").get(type.name);
        if (primitive != null) {
            found.put(primitive + " value", "value");
        } else if (type.name.equals("Map<String, Object>")) {
            found.put("org.json.JSONObject value", "value");
        } else if (p.isArray) {
            Type item = type(p.items);
            if (!item.name.contains("<")) {
                found.put(item.name + "... values", "java.util.Arrays.asList(values)");
            }
            CodegenModel m = models.get(item.name);
            if (m != null && textual(m)) {
                found.put("String... values", "java.util.Arrays.stream(values).map(" + item.name + "::of).toList()");
            }
        } else if (models.get(type.name) instanceof CodegenModel m) {
            boolean lambda = hasBuilder(m);
            if (lambda) {
                found.put("UnaryOperator<" + m.classname + ".Builder> spec",
                        "spec.apply(" + m.classname + ".builder()).build()");
            }
            if (isEnum(m)) {
                found.put("String value", m.classname + ".of(value)");
            }
            boolean list = false;
            for (Variant v : variants(m)) {
                if (v.type.name.equals("Object") || v.type.name.startsWith("List<") && list) {
                    continue;
                }
                list |= v.type.name.startsWith("List<");
                found.put(v.type.name + " value", m.classname + "." + v.factory + "(value)");
                if (v.type.name.matches("List<\\w+>") && !v.type.name.equals("List<Object>")) {
                    found.put(v.type.name.substring(5, v.type.name.length() - 1) + "... values",
                            m.classname + "." + v.factory + "(java.util.Arrays.asList(values))");
                }
                primitive = Map.of("Long", "long", "Double", "double", "Boolean", "boolean").get(v.type.name);
                if (primitive != null) {
                    found.put(primitive + " value", m.classname + "." + v.factory + "((" + v.type.name + ") value)");
                }
            }
        }
        List<Map<String, Object>> result = new ArrayList<>();
        found.forEach((param, value) -> result.add(Map.of("param", param, "value", value)));
        return result;
    }

    /** The overloads that take one element of a list or map; {@code owner} is where the builder keeps its fields. */
    private List<Map<String, Object>> adders(CodegenProperty p, String name) {
        CodegenProperty element = p.isArray ? p.items : p.isMap
                ? p.additionalProperties != null ? p.additionalProperties : p.items : null;
        if (element == null) {
            return List.of();
        }
        Type type = type(element);
        Map<String, String> found = new LinkedHashMap<>();
        found.put(type.name + " value", "value");
        if (models.get(type.name) instanceof CodegenModel m) {
            if (isEnum(m)) {
                found.put("String value", m.classname + ".of(value)");
            }
            if (hasBuilder(m)) {
                found.put("UnaryOperator<" + m.classname + ".Builder> spec",
                        "spec.apply(" + m.classname + ".builder()).build()");
            }
            for (Variant v : variants(m)) {
                if (!v.type.name.contains("<") && !v.type.name.equals("Object")) {
                    found.put(v.type.name + " value", m.classname + "." + v.factory + "(value)");
                }
            }
        }
        List<Map<String, Object>> result = new ArrayList<>();
        String method = "add" + Character.toUpperCase(name.charAt(0)) + singular(name.substring(1));
        String key = p.isMap ? "String key, " : "";
        found.forEach((param, value) -> result.add(Map.of("name", method, "param", key + param,
                "call", p.isMap ? "Json.entry" : "Json.add", "value", (p.isMap ? "key, " : "") + value)));
        return result;
    }

    static String singular(String name) {
        if (name.endsWith("ies")) {
            return name.substring(0, name.length() - 3) + "y";
        }
        if (name.matches(".*(sh|ch|x|ss)es")) {
            return name.substring(0, name.length() - 2);
        }
        return name.endsWith("s") && !name.endsWith("ss") ? name.substring(0, name.length() - 1) : name;
    }

    /** Fields every variant of a union has with the same type: readable without knowing the variant. */
    private List<Map<String, Object>> shared(CodegenModel m) {
        List<CodegenModel> all = new ArrayList<>();
        for (Variant v : variants(m)) {
            if (!(models.get(v.type.name) instanceof CodegenModel variant) || !variants(variant).isEmpty()) {
                return List.of();
            }
            all.add(variant);
        }
        if (all.size() < 2) {
            return List.of();
        }
        List<Map<String, Object>> result = new ArrayList<>();
        Set<String> own = new HashSet<>();
        members(m).forEach(p -> own.add(p.baseName));
        for (CodegenProperty p : members(all.get(0))) {
            Type t = type(p);
            boolean everywhere = all.stream().allMatch(v -> members(v).stream()
                    .anyMatch(q -> q.baseName.equals(p.baseName) && type(q).equals(t)));
            if (everywhere && !own.contains(p.baseName)) {
                result.add(Map.of("get", p.isArray ? "getList" : p.isMap ? "getMap" : "get", "name", member(p.baseName), "key", p.baseName, "type", t.name, "reader", t.reader));
            }
        }
        return result;
    }

    /** Required fields named like a discriminator tell variants apart even when they allow several values. */
    private static List<Map<String, Object>> choices(List<CodegenProperty> members) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (CodegenProperty p : members) {
            if (p.required && !p.isNullable && p.baseName.endsWith("type") && p.isString && p.allowableValues != null
                    && p.allowableValues.get("values") instanceof Collection<?> values && values.size() > 1) {
                result.add(Map.of("key", p.baseName, "values", String.join(", ",
                        values.stream().map(v -> "\"" + v + "\"").toList())));
            }
        }
        return result;
    }

    private record Variant(Type type, String factory, String accessor, String match) {
    }

    private List<CodegenProperty> alternatives(CodegenModel m) {
        List<CodegenProperty> result = new ArrayList<>();
        if (m.getComposedSchemas() != null) {
            if (m.getComposedSchemas().getOneOf() != null) {
                result.addAll(m.getComposedSchemas().getOneOf());
            }
            if (m.getComposedSchemas().getAnyOf() != null) {
                result.addAll(m.getComposedSchemas().getAnyOf());
            }
        }
        return result;
    }

    private List<Variant> variants(CodegenModel m) {
        Map<String, Variant> result = new LinkedHashMap<>();
        for (CodegenProperty p : alternatives(m)) {
            Type t = type(p);
            String label = SpecPrep.pascal(t.name);
            boolean plain = !t.name.contains("<") && !t.name.equals("Object");
            result.putIfAbsent(t.name, new Variant(t, plain ? "of" : "of" + label, "as" + label, match(p)));
        }
        result.remove(m.classname);
        return new ArrayList<>(result.values());
    }

    /** An expression that tells whether a JSON value has the form of this property. */
    private String match(CodegenProperty p) {
        if (p == null) {
            return "Json::anything";
        }
        if (p.isArray) {
            return "Json.isList(" + match(p.items) + ")";
        }
        String type = type(p).name;
        if (p.isMap) {
            return "Json::isObject";
        }
        if (models.containsKey(type)) {
            return type + "::matches";
        }
        return switch (type) {
            case "String" -> "Json::isString";
            case "Boolean" -> "Json::isBoolean";
            case "Long", "Double" -> "Json::isNumber";
            default -> "Json::anything";
        };
    }

    private static boolean isEnum(CodegenModel m) {
        return m.isEnum || m.allowableValues != null && m.allowableValues.get("enumVars") instanceof List<?>;
    }

    private boolean textual(CodegenModel m) {
        return isEnum(m) || variants(m).stream().anyMatch(v -> v.type.name.equals("String"));
    }

    /** Properties the type itself declares; a union does not get the merged members of its variants. */
    private List<CodegenProperty> members(CodegenModel m) {
        List<CodegenProperty> all = m.allVars.isEmpty() ? m.vars : m.allVars;
        if (variants(m).isEmpty()) {
            return all;
        }
        Schema<?> schema = openAPI.getComponents().getSchemas().get(m.name);
        Set<String> own = new HashSet<>();
        if (schema != null && schema.getProperties() != null) {
            own.addAll(schema.getProperties().keySet());
        }
        return all.stream().filter(p -> own.contains(p.baseName)).toList();
    }

    private boolean hasBuilder(CodegenModel m) {
        return !members(m).isEmpty() || variants(m).isEmpty() && !isEnum(m);
    }

    // ---- models ----------------------------------------------------------------------------------------------------

    @Override
    @SuppressWarnings("unchecked")
    public Map<String, ModelsMap> postProcessAllModels(Map<String, ModelsMap> objs) {
        Map<String, ModelsMap> result = super.postProcessAllModels(objs);
        for (ModelsMap map : result.values()) {
            for (ModelMap m : map.getModels()) {
                models.put(m.getModel().classname, m.getModel());
            }
        }
        for (CodegenModel m : models.values()) {
            Map<String, Object> x = m.vendorExtensions;
            Set<String> used = new HashSet<>();
            List<CodegenProperty> members = members(m);
            members.forEach(p -> describe(p, m.classname, used));
            // a real field "add_x" wins over the adder of a field "xs"
            members.forEach(p -> p.vendorExtensions.computeIfPresent("x-adders", (k, v) -> distinct((List<Map<String, Object>>) v, used)));
            members.forEach(p -> p.vendorExtensions.computeIfPresent("x-api-adders", (k, v) -> distinct((List<Map<String, Object>>) v, used)));
            x.put("x-members", members);
            x.put("x-doc", doc(m.unescapedDescription));
            x.put("x-builder", hasBuilder(m));
            List<Map<String, Object>> variants = new ArrayList<>();
            for (Variant v : variants(m)) {
                variants.add(Map.of("type", v.type.name, "reader", v.type.reader, "factory", v.factory,
                        "accessor", v.accessor, "match", v.match));
            }
            x.put("x-variants", variants);
            x.put("x-constants", members.stream().filter(p -> p.vendorExtensions.containsKey("x-constant")).toList());
            x.put("x-enum", constants(m));
            x.put("x-shared", shared(m));
            x.put("x-choices", choices(members));
            if (((List<?>) x.get("x-constants")).isEmpty() && ((List<?>) x.get("x-choices")).isEmpty()) {
                // nothing names this form: its required fields tell it apart
                x.put("x-needs", members.stream().filter(p -> p.required).toList());
            }
        }
        return result;
    }

    private static List<Map<String, Object>> distinct(List<Map<String, Object>> adders, Set<String> fields) {
        return adders.stream().filter(a -> !fields.contains((String) a.get("name"))).toList();
    }

    private static List<Map<String, Object>> constants(CodegenModel m) {
        List<Map<String, Object>> result = new ArrayList<>();
        if (m.allowableValues != null && m.allowableValues.get("enumVars") instanceof List<?> vars) {
            Set<String> used = new HashSet<>();
            for (Object v : vars) {
                String value = String.valueOf(((Map<?, ?>) v).get("value"));
                String name = value.replaceAll("^\"|\"$", "").replaceAll("[^A-Za-z0-9]+", "_").toUpperCase();
                if (name.isEmpty() || Character.isDigit(name.charAt(0))) {
                    name = "_" + name;
                }
                while (!used.add(name)) {
                    name += "_";
                }
                result.add(Map.of("name", name, "value", value));
            }
        }
        return result;
    }

    // ---- operations ------------------------------------------------------------------------------------------------

    @Override
    public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
        OperationsMap result = super.postProcessOperationsWithModels(objs, allModels);
        result.getOperations().getOperation().forEach(this::describe);
        return result;
    }

    @SuppressWarnings("unchecked")
    private void describe(CodegenOperation o) {
        Map<String, Object> x = o.vendorExtensions;
        String id = (String) x.get("x-id");
        String name = className(id);
        x.put("x-method", o.httpMethod.toUpperCase());
        x.put("x-doc", doc(o.unescapedNotes));
        x.put("x-summary", doc(o.summary));

        Set<String> used = new HashSet<>();
        List<Map<String, Object>> path = o.pathParams.stream().map(p -> parameter(p, used)).toList();
        List<CodegenProperty> body = List.of();
        if (!o.formParams.isEmpty()) {
            // a form: the parameters are the fields
            x.put("x-form", true);
            x.put("x-multipart", o.isMultipart);
            x.put("x-form-fields", o.formParams.stream().map(p -> parameter(p, used)).toList());
        } else if (o.bodyParam != null) {
            CodegenModel m = models.get(o.bodyParam.dataType);
            if (m == null || !variants(m).isEmpty()) {
                x.put("x-body-type", m == null ? "Object" : qualified(m.classname));
            }
            if (m != null) {
                body = members(m);
                body.forEach(p -> used.add((String) p.vendorExtensions.get("x-name")));
            }
            x.put("x-json", true);
        }
        x.put("x-body", body);
        x.put("x-path", path);
        x.put("x-query", o.queryParams.stream().map(p -> parameter(p, used)).toList());
        x.put("x-header", o.headerParams.stream().map(p -> parameter(p, used)).toList());

        String url = o.path;
        if (url.startsWith("/api/alpha/")) {
            x.put("x-alpha", true);
            url = url.substring("/api/alpha".length());
        }
        url = "\"" + url + "\"";
        for (Map<String, Object> p : path) {
            url = url.replace("{" + p.get("key") + "}", "\" + Json.segment(b." + p.get("name") + ") + \"");
        }
        x.put("x-url", url.replace(" + \"\"", ""));

        Set<String> produces = new LinkedHashSet<>();
        if (o.produces != null) {
            o.produces.forEach(p -> produces.add(p.get("mediaType")));
        }
        CodegenModel answer = o.returnType == null ? null : models.get(o.returnType);
        boolean binary = answer == null && ("File".equals(o.returnType) || o.isResponseBinary);
        boolean text = answer == null && !binary && "String".equals(o.returnType);
        x.put(binary ? "x-binary" : text ? "x-text" : "x-object", true);
        if (produces.contains("text/event-stream") || body.stream().anyMatch(p -> p.baseName.equals("stream"))) {
            x.put("x-sse", true);
        }
        if (answer != null) {
            x.put("x-answer", qualified(answer.classname));
            x.put("x-members", members(answer));
        }
        x.put("x-class", name);
        JsonNode fields = handwritten.get(id);
        if (fields != null) {
            x.put("x-fields", fields.get("class").asText());
            Map<String, String> own = handwrittenSetters(fields.get("builder").asText());
            for (CodegenProperty p : body) {
                p.vendorExtensions.put("x-field-setters", remaining(p, own));
            }
        }
        String call = endpoints.get(id);
        if (call == null) {
            throw new IllegalStateException("operation without a call name, add it to endpoints.json: " + id + " ("
                    + o.httpMethod + " " + o.path + ")");
        }
        int dot = call.lastIndexOf('.');
        StringBuilder params = new StringBuilder();
        StringBuilder args = new StringBuilder(Boolean.TRUE.equals(x.get("x-alpha")) ? "alphaClient()" : "client()");
        for (Map<String, Object> p : path) {
            params.append(params.isEmpty() ? "" : ", ").append("String ").append(p.get("name"));
            args.append(", ").append(p.get("name"));
        }
        if (fields == null) {
            String summary = doc(o.summary) + ". {@code " + o.httpMethod.toUpperCase() + " " + o.path + "}";
            if (o.isDeprecated) {
                summary += "\n     * @deprecated " + doc(o.unescapedNotes);
            }
            entryPoints.computeIfAbsent(dot < 0 ? "" : call.substring(0, dot), k -> new ArrayList<>())
                    .add(new String[]{call.substring(dot + 1), name, params.toString(), args + ")", summary});
            List<String[]> group = entryPoints.get(dot < 0 ? "" : call.substring(0, dot));
            if (params.toString().equals("String author, String slug")) {
                // a model id is one value for users: "author/slug"
                group.add(new String[]{call.substring(dot + 1), name, "String modelId",
                        args.toString().replace("author, slug", "Json.author(modelId), Json.slug(modelId)") + ")", summary});
            }
            List<Map<String, Object>> required = ((List<Map<String, Object>>) x.get("x-query")).stream()
                    .filter(q -> Boolean.TRUE.equals(q.get("required"))).toList();
            if (path.isEmpty() && o.bodyParam == null && required.size() == 1 && "String".equals(required.get(0).get("type"))) {
                String q = (String) required.get(0).get("name");
                group.add(new String[]{call.substring(dot + 1), name, "String " + q, args + ")." + q + "(" + q + ")", summary});
            }
        }
    }

    /** Names of the handwritten builder's setters with the parameter lists of all their overloads. */
    private static Map<String, String> handwrittenSetters(String file) {
        Map<String, String> result = new HashMap<>();
        try {
            Matcher m = Pattern.compile("public Builder (\\w+)\\(([^)]*)\\)").matcher(Files.readString(SOURCES.resolve(file)));
            while (m.find()) {
                result.merge(m.group(1), "(" + m.group(2), String::concat);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return result;
    }

    /**
     * The overloads a field base adds. Where the handwritten builder has a setter of the same name, only overloads
     * taking generated types remain: a {@code temperature(double)} next to a handwritten {@code temperature(Double)}
     * would silently win and bypass its checks.
     */
    private List<?> remaining(CodegenProperty p, Map<String, String> own) {
        String overloads = own.get((String) p.vendorExtensions.get("x-name"));
        List<?> all = (List<?>) p.vendorExtensions.get("x-api-setters");
        if (overloads == null) {
            return all;
        }
        return all.stream().filter(s -> {
            String param = String.valueOf(((Map<?, ?>) s).get("param"));
            boolean typed = IDENTIFIER.matcher(param.replace(MODEL + ".", "")).results()
                    .anyMatch(m -> models.containsKey(m.group()));
            boolean clash = param.startsWith("List<") && overloads.contains("(List<")
                    || param.startsWith("Map<") && overloads.contains("(Map<");
            return typed && !clash;
        }).toList();
    }

    /** The code generator reads a {@code ["number", "null"]} parameter as text. */
    private static boolean isNumber(CodegenParameter p) {
        return Boolean.TRUE.equals(p.vendorExtensions.get("x-number"));
    }

    private static boolean textualBoolean(CodegenParameter p) {
        return p.allowableValues != null && p.allowableValues.get("values") instanceof Collection<?> values
                && !values.isEmpty() && Set.of("true", "false").containsAll(values.stream().map(String::valueOf).toList());
    }

    private static Map<String, Object> parameter(CodegenParameter p, Set<String> used) {
        String name = member(p.baseName);
        while (!used.add(name)) {
            name += "_";
        }
        String type = p.isArray ? "List<String>" : p.isBoolean ? "Boolean" : p.isInteger || p.isLong ? "Long"
                : p.isNumeric ? "Double" : p.isBinary || p.isFile ? "Upload" : "String";
        Map<String, Object> result = new HashMap<>(Map.of("name", name, "key", p.baseName, "type", type,
                "doc", doc(p.unescapedDescription), "required", p.required));
        if (p.required && p.allowableValues != null && p.allowableValues.get("values") instanceof Collection<?> values
                && values.size() == 1 && type.equals("String")) {
            result.put("constant", "\"" + values.iterator().next() + "\"");
        }
        if (type.equals("List<String>") && p.isExplode) {
            result.put("repeat", true);
        }
        if (type.equals("List<String>")) {
            result.put("overload", "String... values");
            result.put("overloadValue", "java.util.Arrays.asList(values)");
        } else if (type.equals("String") && textualBoolean(p)) {
            result.put("overload", "boolean value");
            result.put("overloadValue", "value");
        } else if (type.equals("String") && isNumber(p)) {
            result.put("overload", "double value");
            result.put("overloadValue", "java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()");
        } else if (!type.equals("String") && !type.equals("Upload")) {
            result.put("overload", type.toLowerCase() + " value");
            result.put("overloadValue", "value");
        }
        return result;
    }

    // ---- entry points ----------------------------------------------------------------------------------------------

    /** Writes {@code OpenRouterEndpoints}, the base class of the client that offers every generated operation. */
    void writeEndpoints(Path sources) throws IOException {
        StringBuilder b = new StringBuilder("package " + API + ";\n\n"
                + "import de.entwicklertraining.api.base.ApiClient;\n"
                + "import de.entwicklertraining.api.base.ApiClientSettings;\n"
                + "import de.entwicklertraining.api.base.ApiHttpConfiguration;\n"
                + "import de.entwicklertraining.openrouter4j.OpenRouterClient;\n"
                + "import " + MODEL + ".Json;\n\n"
                + "/** Entry points of every generated operation. Generated, do not edit. */\n"
                + "public abstract class OpenRouterEndpoints extends ApiClient {\n\n"
                + "    protected OpenRouterEndpoints(ApiClientSettings settings, ApiHttpConfiguration httpConfig) {\n"
                + "        super(settings, httpConfig);\n    }\n\n"
                + "    /** @return the client the requests are sent with */\n"
                + "    protected abstract OpenRouterClient client();\n\n"
                + "    /** @return the client for the {@code /api/alpha} namespace */\n"
                + "    protected abstract OpenRouterClient alphaClient();\n");
        Map<String, List<String[]>> all = new TreeMap<>(entryPoints);
        for (String group : entryPoints.keySet()) {
            for (int i = group.indexOf('.'); i > 0; i = group.indexOf('.', i + 1)) {
                all.putIfAbsent(group.substring(0, i), new ArrayList<>());
            }
        }
        group(b, "", all, "    ");
        b.append("}\n");
        Files.writeString(sources.resolve(API.replace('.', '/')).resolve("OpenRouterEndpoints.java"), b.toString());
    }

    private static void group(StringBuilder b, String group, Map<String, List<String[]>> all, String in) {
        List<String[]> own = new ArrayList<>(all.getOrDefault(group, List.of()));
        own.sort((x, y) -> (x[0] + "(" + x[2]).compareTo(y[0] + "(" + y[2]));
        for (String[] e : own) {
            b.append("\n").append(in).append("/** ").append(e[4]).append(" */\n").append(in)
                    .append(e[4].contains("@deprecated") ? "@Deprecated\n" + in : "").append("public final ")
                    .append(e[1]).append("Request.Builder ").append(e[0]).append("(").append(e[2])
                    .append(") {\n").append(in).append("    return ").append(e[1]).append("Request.builder(")
                    .append(e[3]).append(";\n").append(in).append("}\n");
        }
        for (String child : all.keySet()) {
            int dot = child.lastIndexOf('.');
            if (child.isEmpty() || !(dot < 0 ? "" : child.substring(0, dot)).equals(group)) {
                continue;
            }
            String method = child.substring(dot + 1);
            String type = SpecPrep.pascal(method) + "Endpoints";
            b.append("\n").append(in).append("/** @return the {@code ").append(child).append("} operations */\n")
                    .append(in).append("public final ").append(type).append(" ").append(method).append("() {\n")
                    .append(in).append("    return new ").append(type).append("();\n").append(in).append("}\n\n")
                    .append(in).append("/** The {@code ").append(child).append("} operations. */\n")
                    .append(in).append("public final class ").append(type).append(" {\n").append(in)
                    .append("    private ").append(type).append("() {\n").append(in).append("    }\n");
            group(b, child, all, in + "    ");
            b.append(in).append("}\n");
        }
    }
}
