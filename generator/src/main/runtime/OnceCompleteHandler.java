package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Passes everything through, but completes only once: the transport reports the end both at the {@code [DONE]} event
 * and at the end of the connection.
 */
public final class OnceCompleteHandler<T> implements StreamingResponseHandler<T> {

    private final StreamingResponseHandler<T> target;
    private final AtomicBoolean completed = new AtomicBoolean();

    private OnceCompleteHandler(StreamingResponseHandler<T> target) {
        this.target = target;
    }

    public static <T> StreamingResponseHandler<T> of(StreamingResponseHandler<T> target) {
        return target instanceof OnceCompleteHandler<T> ? target : new OnceCompleteHandler<>(target);
    }

    @Override
    public void onData(T data) {
        target.onData(data);
    }

    @Override
    public void onChunk(T chunk) {
        target.onChunk(chunk);
    }

    @Override
    public void onComplete() {
        if (completed.compareAndSet(false, true)) {
            target.onComplete();
        }
    }

    @Override
    public void onError(Throwable error) {
        target.onError(error);
    }

    @Override
    public void onMetadata(Map<String, Object> metadata) {
        target.onMetadata(metadata);
    }

    @Override
    public void onStreamStart() {
        completed.set(false);
        target.onStreamStart();
    }

    @Override
    public boolean shouldCancel() {
        return target.shouldCancel();
    }
}
