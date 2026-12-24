package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Placement distribution from tournament matches.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UnifiedBenchmarksDAItemTournamentStats extends JsonValue {

    private UnifiedBenchmarksDAItemTournamentStats(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksDAItemTournamentStats of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksDAItemTournamentStats(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "first_place") && Json.has(raw, "fourth_place") && Json.has(raw, "second_place") && Json.has(raw, "third_place") && Json.has(raw, "total") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code first_place}, {@code null} (a list or map: empty) when absent
     */
    public Long firstPlace() {
        return get("first_place", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code fourth_place}, {@code null} (a list or map: empty) when absent
     */
    public Long fourthPlace() {
        return get("fourth_place", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code second_place}, {@code null} (a list or map: empty) when absent
     */
    public Long secondPlace() {
        return get("second_place", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code third_place}, {@code null} (a list or map: empty) when absent
     */
    public Long thirdPlace() {
        return get("third_place", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code total}, {@code null} (a list or map: empty) when absent
     */
    public Long total() {
        return get("total", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code first_place}.  */
        public Builder firstPlace(Long value) {
            Json.put(json, "first_place", value);
            return this;
        }

        /** Sets {@code first_place}.  */
        public Builder firstPlace(long value) {
            Json.put(json, "first_place", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code first_place}. */
        public Builder firstPlaceNull() {
            json.put("first_place", JSONObject.NULL);
            return this;
        }

        /** Sets {@code fourth_place}.  */
        public Builder fourthPlace(Long value) {
            Json.put(json, "fourth_place", value);
            return this;
        }

        /** Sets {@code fourth_place}.  */
        public Builder fourthPlace(long value) {
            Json.put(json, "fourth_place", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code fourth_place}. */
        public Builder fourthPlaceNull() {
            json.put("fourth_place", JSONObject.NULL);
            return this;
        }

        /** Sets {@code second_place}.  */
        public Builder secondPlace(Long value) {
            Json.put(json, "second_place", value);
            return this;
        }

        /** Sets {@code second_place}.  */
        public Builder secondPlace(long value) {
            Json.put(json, "second_place", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code second_place}. */
        public Builder secondPlaceNull() {
            json.put("second_place", JSONObject.NULL);
            return this;
        }

        /** Sets {@code third_place}.  */
        public Builder thirdPlace(Long value) {
            Json.put(json, "third_place", value);
            return this;
        }

        /** Sets {@code third_place}.  */
        public Builder thirdPlace(long value) {
            Json.put(json, "third_place", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code third_place}. */
        public Builder thirdPlaceNull() {
            json.put("third_place", JSONObject.NULL);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(Long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code total}. */
        public Builder totalNull() {
            json.put("total", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksDAItemTournamentStats build() {

            Json.require(json, "first_place");

            Json.require(json, "fourth_place");

            Json.require(json, "second_place");

            Json.require(json, "third_place");

            Json.require(json, "total");

            return of(Json.copy(json));
        }
    }
}
