package de.entwicklertraining.openrouter4j.decisions;

import org.json.JSONObject;

import java.util.regex.Pattern;

/**
 * An image asset of a Decisions or System One request - one entry of the
 * {@code assets} map of {@link OpenRouterDecisionsRequest} or
 * {@link de.entwicklertraining.openrouter4j.systemone.OpenRouterSystemOneRequest},
 * keyed by a caller-chosen reference string (schema
 * {@code DecisionsImageAsset}).
 *
 * <p>Write the reference string wherever the image belongs in {@code state},
 * {@code instructions} or {@code criteria}. {@code data_base64} is the PNG or
 * JPEG file in standard base64 with no {@code data:} prefix.
 *
 * <p><b>Traps:</b>
 * <ul>
 *   <li><b>Every asset must be referenced at least once</b> in {@code state},
 *   {@code instructions} or {@code criteria}, or the API rejects the request
 *   with HTTP 400 naming the unused key.</li>
 *   <li><b>Provider resolution differences:</b> TypeSafe Jev endpoints receive
 *   {@code assets} as written and read a reference either as a whole string
 *   value or inside longer text. Every other provider has each whole-string
 *   reference resolved to an {@code image_url} part before the request is sent,
 *   so it is accepted only where that provider reads {@code image_url} parts
 *   (top-level {@code state} items), and a reference inside longer text fails
 *   with HTTP 400. {@code image_url} parts and {@code assets} can be mixed in
 *   one request.</li>
 *   <li><b>Images only (narrower than Extractions):</b> unlike
 *   {@link de.entwicklertraining.openrouter4j.extractions.OpenRouterExtractionAsset}
 *   (schema {@code ExtractionAsset}, which also covers PDFs and
 *   {@code type: "document"}), {@code DecisionsImageAsset} is images only:
 *   documented {@code format} values are {@code png}, {@code jpg} and
 *   {@code jpeg} (unknown spellings pass through verbatim per the schema's
 *   {@code x-speakeasy-unknown-values: allow}), and {@code type} is a closed
 *   enum accepting only {@code "image"} when set. The multipart {@code part}
 *   field of TypeSafe's own API is not accepted.</li>
 * </ul>
 */
public final class OpenRouterDecisionImageAsset {

    private static final Pattern BASE64 = Pattern.compile(
            "^(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?$");

    private final JSONObject json;

    private OpenRouterDecisionImageAsset(JSONObject json) {
        this.json = json;
    }

    /**
     * Creates an image asset without the optional {@code type} hint.
     *
     * @param format     the image format ({@code "png"}, {@code "jpg"} or
     *                   {@code "jpeg"}; unknown spellings pass through verbatim)
     * @param dataBase64 the PNG or JPEG file in standard base64 with no
     *                   {@code data:} prefix (validated loudly: non-empty and
     *                   well-formed standard base64)
     * @return the image asset
     */
    public static OpenRouterDecisionImageAsset of(String format, String dataBase64) {
        return of(format, dataBase64, null);
    }

    /**
     * Creates an image asset with the optional {@code type} hint.
     *
     * @param format     the image format ({@code "png"}, {@code "jpg"} or
     *                   {@code "jpeg"}; unknown spellings pass through verbatim)
     * @param dataBase64 the PNG or JPEG file in standard base64 with no
     *                   {@code data:} prefix (validated loudly: non-empty and
     *                   well-formed standard base64)
     * @param type       the optional asset kind - must be {@code "image"} when
     *                   non-{@code null} (closed schema enum), or {@code null}
     *                   to omit the hint
     * @return the image asset
     */
    public static OpenRouterDecisionImageAsset of(String format, String dataBase64, String type) {
        if (format == null || format.isEmpty()) {
            throw new IllegalArgumentException(
                    "decision image asset format is required (\"png\", \"jpg\" or \"jpeg\")");
        }
        if (dataBase64 == null || dataBase64.isEmpty()) {
            throw new IllegalArgumentException(
                    "decision image asset data_base64 is required and must not be empty");
        }
        if (!BASE64.matcher(dataBase64).matches()) {
            throw new IllegalArgumentException(
                    "decision image asset data_base64 must be standard base64 (with padding, no \"data:\" prefix)");
        }
        if (type != null && !"image".equals(type)) {
            throw new IllegalArgumentException(
                    "decision image asset type must be \"image\" when set, got: " + type);
        }
        JSONObject json = new JSONObject();
        json.put("format", format);
        json.put("data_base64", dataBase64);
        if (type != null) {
            json.put("type", type);
        }
        return new OpenRouterDecisionImageAsset(json);
    }

    /**
     * JSON path: {@code format} - the image format as written.
     *
     * @return the format, or {@code null} when not a string
     */
    public String format() {
        Object value = json.opt("format");
        return value instanceof String text ? text : null;
    }

    /**
     * JSON path: {@code data_base64} - the image in standard base64 with no
     * {@code data:} prefix.
     *
     * @return the base64 payload, or {@code null} when not a string
     */
    public String dataBase64() {
        Object value = json.opt("data_base64");
        return value instanceof String text ? text : null;
    }

    /**
     * JSON path: {@code type} - the optional asset kind ({@code "image"}), or
     * {@code null} when unset.
     *
     * @return the type hint, or {@code null} when unset
     */
    public String type() {
        Object value = json.opt("type");
        return value instanceof String text ? text : null;
    }

    /**
     * Returns a detached copy of the JSON object emitted as the
     * {@code assets[reference]} value.
     *
     * @return the JSON object
     */
    public JSONObject toJson() {
        return new JSONObject(json.toString());
    }
}
