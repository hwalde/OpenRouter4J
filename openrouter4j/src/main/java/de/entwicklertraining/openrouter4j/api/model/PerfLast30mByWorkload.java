package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Endpoint performance over the last 30 minutes, keyed by the kind of request served (e.g. `text_generation`, `image_generation`). Additive to the legacy singular latency and throughput fields. Image and video report end-to-end generation time. 3D measures time from job admission to artifact storage, excluding download. Only visible when authenticated with an API key or cookie.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PerfLast30mByWorkload extends JsonValue {

    private PerfLast30mByWorkload(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PerfLast30mByWorkload of(Object raw) {
        return raw == null ? null : new PerfLast30mByWorkload(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code 3d_generation}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGeneration n3dGeneration() {
        return get("3d_generation", ThreeDGeneration::of);
    }

    /**
     *
     *
     * @return JSON field {@code decisions}, {@code null} (a list or map: empty) when absent
     */
    public Decisions decisions() {
        return get("decisions", Decisions::of);
    }

    /**
     *
     *
     * @return JSON field {@code embeddings}, {@code null} (a list or map: empty) when absent
     */
    public Embeddings embeddings() {
        return get("embeddings", Embeddings::of);
    }

    /**
     *
     *
     * @return JSON field {@code extractions}, {@code null} (a list or map: empty) when absent
     */
    public Extractions extractions() {
        return get("extractions", Extractions::of);
    }

    /**
     *
     *
     * @return JSON field {@code image_generation}, {@code null} (a list or map: empty) when absent
     */
    public ImageGeneration imageGeneration() {
        return get("image_generation", ImageGeneration::of);
    }

    /**
     *
     *
     * @return JSON field {@code realtime}, {@code null} (a list or map: empty) when absent
     */
    public Realtime realtime() {
        return get("realtime", Realtime::of);
    }

    /**
     *
     *
     * @return JSON field {@code rerank}, {@code null} (a list or map: empty) when absent
     */
    public Rerank rerank() {
        return get("rerank", Rerank::of);
    }

    /**
     *
     *
     * @return JSON field {@code stt}, {@code null} (a list or map: empty) when absent
     */
    public STT stt() {
        return get("stt", STT::of);
    }

    /**
     *
     *
     * @return JSON field {@code text_generation}, {@code null} (a list or map: empty) when absent
     */
    public TextGeneration textGeneration() {
        return get("text_generation", TextGeneration::of);
    }

    /**
     *
     *
     * @return JSON field {@code tts}, {@code null} (a list or map: empty) when absent
     */
    public TTS tts() {
        return get("tts", TTS::of);
    }

    /**
     *
     *
     * @return JSON field {@code unknown}, {@code null} (a list or map: empty) when absent
     */
    public Unknown unknown() {
        return get("unknown", Unknown::of);
    }

    /**
     *
     *
     * @return JSON field {@code video_generation}, {@code null} (a list or map: empty) when absent
     */
    public VideoGeneration videoGeneration() {
        return get("video_generation", VideoGeneration::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code 3d_generation}.  */
        public Builder n3dGeneration(ThreeDGeneration value) {
            Json.put(json, "3d_generation", value);
            return this;
        }

        /** Sets {@code 3d_generation}.  */
        public Builder n3dGeneration(UnaryOperator<ThreeDGeneration.Builder> spec) {
            Json.put(json, "3d_generation", spec.apply(ThreeDGeneration.builder()).build());
            return this;
        }

        /** Sets {@code decisions}.  */
        public Builder decisions(Decisions value) {
            Json.put(json, "decisions", value);
            return this;
        }

        /** Sets {@code decisions}.  */
        public Builder decisions(UnaryOperator<Decisions.Builder> spec) {
            Json.put(json, "decisions", spec.apply(Decisions.builder()).build());
            return this;
        }

        /** Sets {@code embeddings}.  */
        public Builder embeddings(Embeddings value) {
            Json.put(json, "embeddings", value);
            return this;
        }

        /** Sets {@code embeddings}.  */
        public Builder embeddings(UnaryOperator<Embeddings.Builder> spec) {
            Json.put(json, "embeddings", spec.apply(Embeddings.builder()).build());
            return this;
        }

        /** Sets {@code extractions}.  */
        public Builder extractions(Extractions value) {
            Json.put(json, "extractions", value);
            return this;
        }

        /** Sets {@code extractions}.  */
        public Builder extractions(UnaryOperator<Extractions.Builder> spec) {
            Json.put(json, "extractions", spec.apply(Extractions.builder()).build());
            return this;
        }

        /** Sets {@code image_generation}.  */
        public Builder imageGeneration(ImageGeneration value) {
            Json.put(json, "image_generation", value);
            return this;
        }

        /** Sets {@code image_generation}.  */
        public Builder imageGeneration(UnaryOperator<ImageGeneration.Builder> spec) {
            Json.put(json, "image_generation", spec.apply(ImageGeneration.builder()).build());
            return this;
        }

        /** Sets {@code realtime}.  */
        public Builder realtime(Realtime value) {
            Json.put(json, "realtime", value);
            return this;
        }

        /** Sets {@code realtime}.  */
        public Builder realtime(UnaryOperator<Realtime.Builder> spec) {
            Json.put(json, "realtime", spec.apply(Realtime.builder()).build());
            return this;
        }

        /** Sets {@code rerank}.  */
        public Builder rerank(Rerank value) {
            Json.put(json, "rerank", value);
            return this;
        }

        /** Sets {@code rerank}.  */
        public Builder rerank(UnaryOperator<Rerank.Builder> spec) {
            Json.put(json, "rerank", spec.apply(Rerank.builder()).build());
            return this;
        }

        /** Sets {@code stt}.  */
        public Builder stt(STT value) {
            Json.put(json, "stt", value);
            return this;
        }

        /** Sets {@code stt}.  */
        public Builder stt(UnaryOperator<STT.Builder> spec) {
            Json.put(json, "stt", spec.apply(STT.builder()).build());
            return this;
        }

        /** Sets {@code text_generation}.  */
        public Builder textGeneration(TextGeneration value) {
            Json.put(json, "text_generation", value);
            return this;
        }

        /** Sets {@code text_generation}.  */
        public Builder textGeneration(UnaryOperator<TextGeneration.Builder> spec) {
            Json.put(json, "text_generation", spec.apply(TextGeneration.builder()).build());
            return this;
        }

        /** Sets {@code tts}.  */
        public Builder tts(TTS value) {
            Json.put(json, "tts", value);
            return this;
        }

        /** Sets {@code tts}.  */
        public Builder tts(UnaryOperator<TTS.Builder> spec) {
            Json.put(json, "tts", spec.apply(TTS.builder()).build());
            return this;
        }

        /** Sets {@code unknown}.  */
        public Builder unknown(Unknown value) {
            Json.put(json, "unknown", value);
            return this;
        }

        /** Sets {@code unknown}.  */
        public Builder unknown(UnaryOperator<Unknown.Builder> spec) {
            Json.put(json, "unknown", spec.apply(Unknown.builder()).build());
            return this;
        }

        /** Sets {@code video_generation}.  */
        public Builder videoGeneration(VideoGeneration value) {
            Json.put(json, "video_generation", value);
            return this;
        }

        /** Sets {@code video_generation}.  */
        public Builder videoGeneration(UnaryOperator<VideoGeneration.Builder> spec) {
            Json.put(json, "video_generation", spec.apply(VideoGeneration.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PerfLast30mByWorkload build() {

            return of(Json.copy(json));
        }
    }
}
