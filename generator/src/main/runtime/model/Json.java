package de.entwicklertraining.openrouter4j.api.model;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import org.json.JSONArray;
import org.json.JSONObject;

/** Runtime support of the generated classes. Not meant to be called by applications. */
public final class Json {

    /** Lists whose order carries meaning cannot be joined from two sources. */
    private static final java.util.Set<String> ORDERED = java.util.Set.of("messages", "input", "models", "stop");

    private Json() {
    }

    // ---- reading: a value of another JSON type reads as null, never as an exception --------------------------------

    public static Object any(Object value) {
        return value;
    }

    public static String string(Object value) {
        return value instanceof String s ? s : null;
    }

    public static Boolean bool(Object value) {
        return value instanceof Boolean b ? b : null;
    }

    public static Long integer(Object value) {
        return value instanceof Number n ? Long.valueOf(n.longValue()) : null;
    }

    public static Double number(Object value) {
        return value instanceof Number n ? Double.valueOf(n.doubleValue()) : null;
    }

    public static Upload upload(Object value) {
        return value instanceof Upload u ? u : null;
    }

    public static <T> Function<Object, List<T>> list(Function<Object, T> item) {
        return value -> {
            if (!(value instanceof JSONArray array)) {
                return null;
            }
            List<T> result = new ArrayList<>();
            for (Object o : array) {
                result.add(o == JSONObject.NULL ? null : item.apply(o));
            }
            return result;
        };
    }

    public static <T> Function<Object, Map<String, T>> map(Function<Object, T> item) {
        return value -> {
            if (!(value instanceof JSONObject object)) {
                return null;
            }
            Map<String, T> result = new LinkedHashMap<>();
            for (String key : object.keySet()) {
                result.put(key, object.isNull(key) ? null : item.apply(object.get(key)));
            }
            return result;
        };
    }

    public static <T> T get(JSONObject json, String field, Function<Object, T> reader) {
        return json.isNull(field) ? null : reader.apply(json.get(field));
    }

    /** An absent list reads as an empty one, so that it can be iterated without a check. */
    public static <T> List<T> getList(JSONObject json, String field, Function<Object, List<T>> reader) {
        List<T> value = get(json, field, reader);
        return value == null ? List.of() : value;
    }

    public static <T> Map<String, T> getMap(JSONObject json, String field, Function<Object, Map<String, T>> reader) {
        Map<String, T> value = get(json, field, reader);
        return value == null ? Map.of() : value;
    }

    static <T> T as(Object raw, Predicate<Object> matches, Function<Object, T> reader) {
        return raw == JSONObject.NULL || !matches.test(raw) ? null : reader.apply(raw);
    }

    static boolean is(Object raw, String field, String... values) {
        return raw instanceof JSONObject o && java.util.Arrays.asList(values).contains(o.opt(field));
    }

    static boolean anything(Object raw) {
        return true;
    }

    static boolean isString(Object raw) {
        return raw instanceof String;
    }

    static boolean isBoolean(Object raw) {
        return raw instanceof Boolean;
    }

    static boolean isNumber(Object raw) {
        return raw instanceof Number;
    }

    static boolean isObject(Object raw) {
        return raw instanceof JSONObject;
    }

    static Predicate<Object> isList(Predicate<Object> item) {
        return raw -> {
            if (!(raw instanceof JSONArray array)) {
                return false;
            }
            for (Object o : array) {
                if (o != JSONObject.NULL && !item.test(o)) {
                    return false;
                }
            }
            return true;
        };
    }

    static boolean has(Object raw, String field) {
        return raw instanceof JSONObject o && o.has(field);
    }

    static byte[] base64(String text) {
        return text == null ? null : java.util.Base64.getDecoder().decode(text);
    }

    public static JSONObject object(String text) {
        return text == null || text.isBlank() ? new JSONObject() : new JSONObject(text);
    }

    // ---- writing ---------------------------------------------------------------------------------------------------

    /** Converts typed values to the {@code org.json} representation. */
    public static Object wire(Object value) {
        if (value == null) {
            return JSONObject.NULL;
        }
        if (value instanceof JsonValue v) {
            return v.raw();
        }
        if (value instanceof Collection<?> c) {
            JSONArray array = new JSONArray();
            c.forEach(o -> array.put(wire(o)));
            return array;
        }
        if (value instanceof Map<?, ?> m) {
            JSONObject object = new JSONObject();
            m.forEach((k, o) -> object.put(String.valueOf(k), wire(o)));
            return object;
        }
        return value;
    }

    /** {@code null} means "not set": the field is removed. */
    public static void put(JSONObject json, String field, Object value) {
        if (value == null) {
            json.remove(field);
        } else {
            json.put(field, wire(value));
        }
    }

    /** Copies lists and objects, so that a finished value does not change when its builder is used further. */
    static Object copy(Object value) {
        if (value instanceof JSONObject o) {
            JSONObject result = new JSONObject();
            o.keySet().forEach(k -> result.put(k, copy(o.get(k))));
            return result;
        }
        if (value instanceof JSONArray a) {
            JSONArray result = new JSONArray();
            a.forEach(v -> result.put(copy(v)));
            return result;
        }
        return value;
    }

    /** Appends to a list field. */
    public static void add(JSONObject json, String field, Object value) {
        JSONArray list = json.optJSONArray(field);
        if (list == null) {
            json.put(field, list = new JSONArray());
        }
        list.put(wire(value));
    }

    /** Sets one entry of a map field. */
    public static void entry(JSONObject json, String field, String key, Object value) {
        JSONObject map = json.optJSONObject(field);
        if (map == null) {
            json.put(field, map = new JSONObject());
        }
        map.put(key, wire(value));
    }

    public static void require(JSONObject json, String field) {
        if (!json.has(field)) {
            throw new IllegalStateException(field + " is required");
        }
    }

    /**
     * The request body as text: simple values first, then lists and objects, each in alphabetical order. The Batch API
     * reads its body as a stream and needs the options before the large {@code requests} list.
     */
    public static String text(Object body) {
        if (!(body instanceof JSONObject json)) {
            return String.valueOf(body);
        }
        StringBuilder b = new StringBuilder("{");
        json.keySet().stream()
                .sorted(Comparator.comparing((String k) -> container(json.get(k))).thenComparing(Comparator.naturalOrder()))
                .forEach(k -> b.append(b.length() == 1 ? "" : ",").append(JSONObject.quote(k)).append(':')
                        .append(JSONObject.valueToString(json.get(k))));
        return b.append('}').toString();
    }

    private static boolean container(Object value) {
        return value instanceof JSONObject || value instanceof JSONArray;
    }

    /**
     * Combines a handwritten body with typed fields: objects are merged and lists such as tools and plugins appended.
     * A value set both ways is an error, because which one was meant cannot be known. Neither argument is changed.
     *
     * @throws IllegalStateException when both sides set the same value
     */
    public static String merged(JSONObject body, JSONObject fields) {
        if (fields.isEmpty()) {
            return body.toString();
        }
        JSONObject result = new JSONObject(body.toString());
        merge(result, new JSONObject(fields.toString()), "");
        return result.toString();
    }

    private static void merge(JSONObject into, JSONObject from, String path) {
        for (String key : from.keySet()) {
            Object value = from.get(key);
            Object present = into.opt(key);
            if (present instanceof JSONObject a && value instanceof JSONObject b) {
                merge(a, b, path + key + ".");
            } else if (path.isEmpty() && !ORDERED.contains(key) && present instanceof JSONArray a
                    && value instanceof JSONArray b) {
                b.forEach(a::put);
            } else if (present != null) {
                throw new IllegalStateException(path + key + " is set twice, through the handwritten and the typed "
                        + "methods of this builder: use one of them");
            } else {
                into.put(key, value);
            }
        }
    }

    // ---- url and forms ---------------------------------------------------------------------------------------------

    public static String segment(String value) {
        if (value == null || value.isEmpty() || value.equals(".") || value.equals("..")) {
            throw new IllegalArgumentException("invalid path segment: " + value);
        }
        return encode(value).replace("+", "%20");
    }

    /** The part of {@code author/slug} before the slash. */
    public static String author(String modelId) {
        return modelId.substring(0, slash(modelId));
    }

    /** The part of {@code author/slug} after the slash. */
    public static String slug(String modelId) {
        return modelId.substring(slash(modelId) + 1);
    }

    private static int slash(String modelId) {
        int slash = modelId == null ? -1 : modelId.indexOf('/');
        if (slash < 1 || slash == modelId.length() - 1) {
            throw new IllegalArgumentException("model id must have the form author/slug: " + modelId);
        }
        return slash;
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    /** Query parameters in insertion order. */
    public static final class Query {

        private final Map<String, List<String>> values = new LinkedHashMap<>();

        public void put(String key, Object value) {
            if (value == null) {
                values.remove(key);
            } else {
                values.put(key, List.of(value instanceof Collection<?> c
                        ? String.join(",", c.stream().map(String::valueOf).toList()) : String.valueOf(value)));
            }
        }

        /** Sends the parameter once per value: {@code status=a&status=b}. */
        public void repeat(String key, List<String> list) {
            if (list == null || list.isEmpty()) {
                values.remove(key);
            } else {
                values.put(key, List.copyOf(list));
            }
        }

        public void require(String key) {
            if (!values.containsKey(key)) {
                throw new IllegalStateException(key + " is required");
            }
        }

        @Override
        public String toString() {
            StringBuilder b = new StringBuilder();
            values.forEach((k, list) -> list.forEach(v ->
                    b.append(b.isEmpty() ? '?' : '&').append(encode(k)).append('=').append(encode(v))));
            return b.toString();
        }
    }

    /** Form fields, sent as multipart or url-encoded. */
    public static final class Form {

        private final Map<String, Object> values = new LinkedHashMap<>();
        private final String boundary = "openrouter4j-" + UUID.randomUUID();

        public void put(String key, Object value) {
            if (value == null) {
                values.remove(key);
            } else {
                values.put(key, value);
            }
        }

        public void require(String key) {
            if (!values.containsKey(key)) {
                throw new IllegalStateException(key + " is required");
            }
        }

        public String multipartType() {
            return "multipart/form-data; boundary=" + boundary;
        }

        /** The url-encoded body, or for multipart a summary without file contents. */
        public String text(boolean multipart) {
            StringBuilder b = new StringBuilder();
            values.forEach((k, v) -> b.append(b.isEmpty() ? "" : "&").append(encode(k)).append('=')
                    .append(encode(v instanceof Upload u ? u.name() : String.valueOf(v))));
            return multipart ? "multipart/form-data body: " + b : b.toString();
        }

        public byte[] multipart() {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            values.forEach((k, v) -> {
                String head = "--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + k + "\"";
                byte[] content;
                if (v instanceof Upload u) {
                    head += "; filename=\"" + u.name() + "\"\r\nContent-Type: application/octet-stream";
                    content = u.content();
                } else {
                    content = String.valueOf(v).getBytes(StandardCharsets.UTF_8);
                }
                out.writeBytes((head + "\r\n\r\n").getBytes(StandardCharsets.UTF_8));
                out.writeBytes(content);
                out.writeBytes("\r\n".getBytes(StandardCharsets.UTF_8));
            });
            out.writeBytes(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
            return out.toByteArray();
        }
    }
}
