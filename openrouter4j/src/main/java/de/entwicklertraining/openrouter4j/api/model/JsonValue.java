package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/** A typed view of a JSON value. Unknown fields stay readable through {@link #field(String)} and {@link #raw()}. */
public abstract class JsonValue {

    private final Object raw;

    protected JsonValue(Object raw) {
        this.raw = raw;
    }

    /** @return the underlying JSON value: {@code JSONObject}, {@code JSONArray}, {@code String}, number or boolean */
    public final Object raw() {
        return raw;
    }

    /** @return any field by its JSON name, or {@code null} when absent */
    public final Object field(String name) {
        return get(name, Json::any);
    }

    final <T> T get(String name, Function<Object, T> reader) {
        return raw instanceof JSONObject o ? Json.get(o, name, reader) : null;
    }

    final <T> List<T> getList(String name, Function<Object, List<T>> reader) {
        return raw instanceof JSONObject o ? Json.getList(o, name, reader) : List.of();
    }

    final <T> Map<String, T> getMap(String name, Function<Object, Map<String, T>> reader) {
        return raw instanceof JSONObject o ? Json.getMap(o, name, reader) : Map.of();
    }

    @Override
    public final boolean equals(Object other) {
        if (other == null || other.getClass() != getClass()) {
            return false;
        }
        Object that = ((JsonValue) other).raw;
        if (raw instanceof JSONObject o) {
            return o.similar(that);
        }
        return raw instanceof org.json.JSONArray a ? a.similar(that) : raw.equals(that);
    }

    @Override
    public final int hashCode() {
        return raw instanceof JSONObject o ? o.keySet().hashCode()
                : raw instanceof org.json.JSONArray a ? a.length() : raw.hashCode();
    }

    @Override
    public final String toString() {
        return String.valueOf(raw);
    }
}
