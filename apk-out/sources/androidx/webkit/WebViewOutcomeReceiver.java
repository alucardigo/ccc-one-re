package androidx.webkit;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes5.dex */
public interface WebViewOutcomeReceiver<T, E extends Throwable> {
    default void onError(E e) {
    }

    void onResult(T t);
}
