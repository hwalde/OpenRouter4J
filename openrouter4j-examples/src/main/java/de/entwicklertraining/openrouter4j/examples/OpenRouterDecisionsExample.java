package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateDecisionsRequest;
import de.entwicklertraining.openrouter4j.api.CreateDecisionsResponse;
import de.entwicklertraining.openrouter4j.api.model.DecisionsChoiceAnswer;
import de.entwicklertraining.openrouter4j.api.model.DecisionsChoiceQuestion;
import de.entwicklertraining.openrouter4j.api.model.DecisionsChoiceQuestionCriteriaValue;
import de.entwicklertraining.openrouter4j.api.model.DecisionsNoulQuestion;
import de.entwicklertraining.openrouter4j.api.model.DecisionsScoreAnswer;
import de.entwicklertraining.openrouter4j.api.model.DecisionsScoreQuestion;
import de.entwicklertraining.openrouter4j.api.model.DecisionsV1RequestQuestionsValue;
import de.entwicklertraining.openrouter4j.api.model.ExtractionAsset;

import java.util.Map;

/**
 * Demonstrates the Decisions API: POST /decisions evaluates
 * content against typed questions - boolean {@code noul}, multi-class
 * {@code choice} and ordered {@code score}.
 *
 * <p>The older alpha route POST /api/alpha/decisions stays available as
 * {@code client.alphaDecisions()}; every alpha body works on
 * {@code client.decisions()} unchanged. Alpha surfaces may change or disappear
 * without a major version of the API, so prefer this one.
 */
public class OpenRouterDecisionsExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        CreateDecisionsResponse response = client.decisions()
                // The Decisions router serves its own judging models.
                .model("typesafe/jev-1.13")
                // The state accepts a plain string, a JSON object or an
                // array of related context - the last form set wins.
                .state(Map.of(
                        "customer_tier", "enterprise",
                        "ticket", "My checkout page shows a blank screen after I click Pay."))
                // One typed question per key - the answers come back under the same keys.
                .questions(Map.of(
                        "is_bug", DecisionsV1RequestQuestionsValue.of(DecisionsNoulQuestion.builder()
                                .instructions("Is the customer reporting a software defect?")
                                .criteria(c -> c
                                        .true_("The customer describes broken or unexpected product behavior.")
                                        .false_("The customer is asking a question or requesting a feature."))
                                .build()),
                        "team", DecisionsV1RequestQuestionsValue.of(DecisionsChoiceQuestion.builder()
                                .instructions("Which team should own this ticket?")
                                .criteria(Map.of(
                                        "account", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Login, permissions, or profile issues."),
                                        "frontend", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Rendering, layout, or browser compatibility issues."),
                                        "payments", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Checkout, billing, or payment processing issues.")))
                                .build()),
                        "urgency", DecisionsV1RequestQuestionsValue.of(DecisionsScoreQuestion.builder()
                                .instructions("How urgent is this ticket?")
                                .criteria("Can wait for the next release",
                                        "Should be fixed this week",
                                        "Blocking revenue right now")
                                .build())))
                .execute();

        System.out.println("id:       " + response.id());
        System.out.println("model:    " + response.model());
        System.out.println("provider: " + response.provider());
        System.out.println("usage:    in=" + response.usage().inputTokens()
                + " out=" + response.usage().outputTokens() + " cost=" + response.usage().cost());

        // An answer is a union: field("type") tells which as...() form it has.
        response.answers().forEach((key, answer) -> {
            switch (String.valueOf(answer.field("type"))) {
                case "noul" -> System.out.println(key + ": noul=" + answer.asDecisionsNoulAnswer().noul());
                case "choice" -> {
                    DecisionsChoiceAnswer choice = answer.asDecisionsChoiceAnswer();
                    System.out.println(key + ": choice=" + choice.choice()
                            + " probabilities=" + choice.probabilities());
                }
                case "score" -> {
                    DecisionsScoreAnswer score = answer.asDecisionsScoreAnswer();
                    System.out.println(key + ": score=" + score.score()
                            + " confidence=" + score.confidence());
                }
                default -> System.out.println(key + ": " + answer);
            }
        });

        // Multimodal Decisions request with image assets (built without
        // executing to show the wire shape). Every key in assets must be
        // referenced in state, instructions or criteria (400 otherwise).
        // Note: referencing checkout_screenshot inside longer text works on
        // TypeSafe Jev endpoints; other providers only accept whole-string
        // references on top-level state items.
        CreateDecisionsRequest multimodal = client.decisions()
                .model("typesafe/jev-1.13")
                .state("Inspect checkout_screenshot for a blank screen error.")
                .questions(Map.of(
                        "is_blank", DecisionsV1RequestQuestionsValue.of(DecisionsNoulQuestion.builder()
                                .instructions("Does checkout_screenshot show a blank checkout page?")
                                .build())))
                .assets(Map.of(
                        "checkout_screenshot", ExtractionAsset.builder()
                                .type("image").format("png").dataBase64("iVBORw0K").build()))
                .build();
        System.out.println("Multimodal decisions body: " + multimodal.getBody());
    }
}
