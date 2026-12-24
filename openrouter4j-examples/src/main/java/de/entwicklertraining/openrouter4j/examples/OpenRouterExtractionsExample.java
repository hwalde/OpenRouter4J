package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateApiAlphaExtractionsRequest;
import de.entwicklertraining.openrouter4j.api.CreateApiAlphaExtractionsResponse;
import de.entwicklertraining.openrouter4j.api.model.ExtractionAsset;
import de.entwicklertraining.openrouter4j.api.model.ExtractionDateField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionDatetimeField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionDurationField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionEstimateAnswer;
import de.entwicklertraining.openrouter4j.api.model.ExtractionEstimateField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionForecastAnswer;
import de.entwicklertraining.openrouter4j.api.model.ExtractionForecastField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionListAnswer;
import de.entwicklertraining.openrouter4j.api.model.ExtractionListField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionNumberField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionTextField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionTimeField;
import de.entwicklertraining.openrouter4j.api.model.ExtractionsRequestFieldsValue;
import de.entwicklertraining.openrouter4j.api.model.ExtractionsUsage;

import java.util.Map;

/**
 * Demonstrates the Extractions surface (alpha):
 *
 * - POST /api/alpha/extractions (extract, compute, estimate or forecast
 *   typed fields from a state string and image assets)
 *
 * The endpoint lives in OpenRouter's alpha namespace - the route's own
 * description is "Alpha: the shape is not stable", so the surface may change
 * or disappear without a major version of the API. Which field types a model
 * answers is model-specific; unsupported types are rejected with 400. Asset
 * reference strings are written into {@code state} or a field's
 * {@code instructions} - every asset must be referenced at least once, and a
 * {@code state} that is exactly the sole asset's key is read as file-only.
 */
public class OpenRouterExtractionsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // One typed field spec per extraction kind, keyed by the name the
        // answers echo. estimate/forecast bound their range with min/max;
        // forecast adds horizon and interval.
        CreateApiAlphaExtractionsResponse response = client.extractions()
                .model("cloudflare/clairic")
                .state("Invoice INV-2291 issued 2026-09-02, net 30. "
                        + "Contacts: Dana Ruiz, Priya Shah. Total $1080.")
                .fields(Map.of(
                        "invoice_number", ExtractionsRequestFieldsValue.of(ExtractionTextField.builder().build()),
                        "due_date", ExtractionsRequestFieldsValue.of(ExtractionDateField.builder()
                                .instructions("Issue date plus the net payment days").build()),
                        "issued_at", ExtractionsRequestFieldsValue.of(ExtractionDatetimeField.builder().build()),
                        "office_hours", ExtractionsRequestFieldsValue.of(ExtractionTimeField.builder().build()),
                        "total", ExtractionsRequestFieldsValue.of(ExtractionNumberField.builder()
                                .decimals(2).unit("USD").build()),
                        "project_duration", ExtractionsRequestFieldsValue.of(ExtractionDurationField.builder()
                                .unit("weeks").build()),
                        "contacts", ExtractionsRequestFieldsValue.of(ExtractionListField.builder()
                                .items("text").build()),
                        "days_to_pay", ExtractionsRequestFieldsValue.of(ExtractionEstimateField.builder()
                                .min(0).max(120).step(1).unit("days").build()),
                        "cash_flow", ExtractionsRequestFieldsValue.of(ExtractionForecastField.builder()
                                .min(0).max(5000).horizon(6).interval("month").unit("USD").build())))
                // reference_date anchors dates written without a year
                .referenceDate("2026-10-28")
                // session_id groups related requests for observability
                // (Broadcast, private logging); never sent to the provider
                .sessionId("session-1234")
                .user("employee_123")
                .trace(t -> t.traceId("trace-1"))
                .provider(p -> p.zdr(true))
                .execute();

        System.out.println("Extraction " + response.id()
                + " via " + response.provider() + " (truncated: " + response.truncated() + ")");
        // An answer is a union with one form per field type. field(...) reads
        // what all forms share, as...() gives the typed view of one form.
        response.answers().forEach((name, answer) ->
                System.out.println("  " + name
                        + " [" + answer.field("type") + "] = " + answer.field("value")
                        + " (guess: " + answer.field("guess") + ", p_null: " + answer.field("p_null") + ")"));

        // estimate answers carry the distribution, list answers per-item
        // confidences, forecast answers the per-step series; spans index
        // Unicode code points into the state text and source() names where
        // the value was read from (state/image/document).
        ExtractionEstimateAnswer estimate = response.answers().get("days_to_pay")
                .asExtractionEstimateAnswer();
        System.out.println("days_to_pay mean=" + estimate.mean()
                + " median=" + estimate.median()
                + " p10=" + estimate.p10() + " p90=" + estimate.p90()
                + " p_above=" + estimate.pAbove() + " p_below=" + estimate.pBelow());
        ExtractionListAnswer contacts = response.answers().get("contacts")
                .asExtractionListAnswer();
        System.out.println("contacts confidences=" + contacts.confidences()
                + " spans=" + contacts.spans() + " source=" + contacts.source());
        ExtractionForecastAnswer forecast = response.answers().get("cash_flow")
                .asExtractionForecastAnswer();
        System.out.println("cash_flow steps=" + forecast.steps().size()
                + " meanSeries=" + forecast.mean());
        ExtractionsUsage usage = response.usage();
        System.out.println("Usage: " + usage.inputTokens() + " in / "
                + usage.outputTokens() + " out, cost " + usage.cost()
                + " in " + usage.passes() + " pass(es)");

        // Assets: an image sent once and referenced by key. Write the key
        // wherever the asset belongs in state or a field's instructions -
        // a state that is exactly the sole asset's key is read as file-only.
        CreateApiAlphaExtractionsRequest withAsset = client.extractions()
                .model("cloudflare/clairic")
                .state("photo_1")
                .fields(Map.of("caption", ExtractionsRequestFieldsValue.of(ExtractionTextField.builder().build())))
                .assets(Map.of("photo_1", ExtractionAsset.builder()
                        .type("image").format("png").dataBase64("aGVsbG8=").build()))
                .build();
        System.out.println("File-only request body: " + withAsset.getBody());
    }
}
