package de.entwicklertraining.openrouter4j.audio;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Package-private helpers for the TTS and STT model catalog requests and
 * response views: path-segment validation/encoding and strict non-coercing
 * swallow accessors.
 */
final class OpenRouterAudioCatalogJson {

    private OpenRouterAudioCatalogJson() {
    }

    static String requireSegment(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be null or blank");
        }
        if (".".equals(value) || "..".equals(value)) {
            throw new IllegalArgumentException(name + " must not be a dot segment (\".\" or \"..\")");
        }
        return value;
    }

    static String encodeSegment(String segment) {
        return URLEncoder.encode(segment, StandardCharsets.UTF_8);
    }

    static JSONObject parseResponseObject(String responseBody) {
        if (responseBody == null || responseBody.trim().isEmpty()) {
            return new JSONObject();
        }
        return new JSONObject(responseBody);
    }

    static String optString(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof String s ? s : null;
        } catch (Exception e) {
            return null;
        }
    }

    static Long optLong(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof Number n ? n.longValue() : null;
        } catch (Exception e) {
            return null;
        }
    }

    static Integer optInteger(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof Number n ? n.intValue() : null;
        } catch (Exception e) {
            return null;
        }
    }

    static Double optDouble(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof Number n ? n.doubleValue() : null;
        } catch (Exception e) {
            return null;
        }
    }

    static Boolean optBoolean(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof Boolean b ? b : null;
        } catch (Exception e) {
            return null;
        }
    }

    static JSONObject optObject(JSONObject obj, String key) {
        if (obj == null) {
            return null;
        }
        try {
            Object value = obj.opt(key);
            return value instanceof JSONObject nested ? nested : null;
        } catch (Exception e) {
            return null;
        }
    }

    static List<String> optStringList(JSONObject obj, String key) {
        List<String> result = new ArrayList<>();
        if (obj == null) {
            return result;
        }
        try {
            JSONArray arr = obj.optJSONArray(key);
            if (arr != null) {
                for (int i = 0; i < arr.length(); i++) {
                    Object entry = arr.opt(i);
                    if (entry instanceof String s) {
                        result.add(s);
                    }
                }
            }
        } catch (Exception ignored) {
            // swallow: return whatever was collected before the failure
        }
        return result;
    }
}
