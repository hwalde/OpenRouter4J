package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.api.CreateSystemoneRequest;
import de.entwicklertraining.openrouter4j.api.CreateSystemoneResponse;
import de.entwicklertraining.openrouter4j.api.model.DecisionsChoiceQuestion;
import de.entwicklertraining.openrouter4j.api.model.DecisionsChoiceQuestionCriteriaValue;
import de.entwicklertraining.openrouter4j.api.model.DecisionsImageAsset;
import de.entwicklertraining.openrouter4j.api.model.DecisionsNoulQuestion;
import de.entwicklertraining.openrouter4j.api.model.DecisionsRequestQuestionsValue;
import de.entwicklertraining.openrouter4j.api.model.DecisionsScoreQuestion;

import java.util.Map;

/**
 * Demonstrates the System One API: POST /systemone evaluates content against
 * typed questions with a System One model (TypeSafe Jev family) - boolean
 * {@code noul}, multi-class {@code choice} and ordered {@code score}.
 *
 * <p>Related but distinct from the Decisions API ({@code client.decisions()}):
 * the wire format and the question classes are identical, but System One
 * lives on the ordinary {@code /api/v1} base (no alpha namespace) and accepts
 * bare model ids such as {@code jev-1.13} / {@code jev-latest}, which the API
 * maps onto the {@code typesafe/} namespace.
 */
public class OpenRouterSystemOneExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        CreateSystemoneResponse response = client.systemOne()
                // Bare System One model ids work here (mapped to typesafe/).
                .model("jev-1.13")
                // The state accepts a plain string, a Map or a List of
                // related context - the last form set wins.
                .state(Map.of(
                        "customer_tier", "enterprise",
                        "ticket", "My checkout page shows a blank screen after I click Pay."))
                // All questions in one map: the key names the answer.
                .questions(Map.of(
                        "is_bug", DecisionsRequestQuestionsValue.of(DecisionsNoulQuestion.builder()
                                .instructions("Is the customer reporting a software defect?")
                                .criteria(c -> c
                                        .true_("The customer describes broken or unexpected product behavior.")
                                        .false_("The customer is asking a question or requesting a feature."))
                                .build()),
                        "team", DecisionsRequestQuestionsValue.of(DecisionsChoiceQuestion.builder()
                                .instructions("Which team should own this ticket?")
                                .criteria(Map.of(
                                        "account", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Login, permissions, or profile issues."),
                                        "frontend", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Rendering, layout, or browser compatibility issues."),
                                        "payments", DecisionsChoiceQuestionCriteriaValue.of(
                                                "Checkout, billing, or payment processing issues.")))
                                .build()),
                        "urgency", DecisionsRequestQuestionsValue.of(DecisionsScoreQuestion.builder()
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

        // Each answer has one typed form; the other as...() views are null.
        response.answers().forEach((key, answer) -> {
            if (answer.asDecisionsNoulAnswer() != null) {
                System.out.println(key + ": noul=" + answer.asDecisionsNoulAnswer().noul());
            } else if (answer.asDecisionsChoiceAnswer() != null) {
                System.out.println(key + ": choice=" + answer.asDecisionsChoiceAnswer().choice()
                        + " probabilities=" + answer.asDecisionsChoiceAnswer().probabilities());
            } else if (answer.asDecisionsScoreAnswer() != null) {
                System.out.println(key + ": score=" + answer.asDecisionsScoreAnswer().score()
                        + " confidence=" + answer.asDecisionsScoreAnswer().confidence());
            } else {
                System.out.println(key + ": " + answer);
            }
        });

        // Multimodal System One request with image assets (built without
        // executing to show the wire shape). Every key in assets must be
        // referenced in state, instructions or criteria (400 otherwise).
        // Note: referencing checkout_screenshot inside longer text works on
        // TypeSafe Jev endpoints; other providers only accept whole-string
        // references on top-level state items.
        CreateSystemoneRequest multimodal = client.systemOne()
                .model("jev-1.13")
                .state("Inspect checkout_screenshot for a blank screen error.")
                .questions(Map.of("is_blank", DecisionsRequestQuestionsValue.of(DecisionsNoulQuestion.builder()
                        .instructions("Does checkout_screenshot show a blank checkout page?")
                        .build())))
                .assets(Map.of("checkout_screenshot", DecisionsImageAsset.builder()
                        .type("image")
                        .format("png")
                        .dataBase64("iVBORw0K")
                        .build()))
                .build();
        System.out.println("Multimodal systemone body: " + multimodal.getBody());
    }
}
