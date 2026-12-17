package com.cccis.cccone.app.ml;

import androidx.core.app.NotificationCompat;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: TFLiteGpuThread.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u001f\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013¢\u0006\u0002\u0010\u0014J'\u0010\u0015\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013¢\u0006\u0002\u0010\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteGpuThread;", "", "<init>", "()V", "gpuThread", "Ljava/lang/Thread;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "gpuInterpreters", "", "Lorg/tensorflow/lite/Interpreter;", "register", "", "interpreter", "unregister", NotificationCompat.CATEGORY_CALL, "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runOn", "(Lorg/tensorflow/lite/Interpreter;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteGpuThread {
    public static final int $stable;
    public static final TFLiteGpuThread INSTANCE = new TFLiteGpuThread();
    private static final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.cccis.cccone.app.ml.TFLiteGpuThread$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return TFLiteGpuThread.executor$lambda$0(runnable);
        }
    });
    private static final Set<Interpreter> gpuInterpreters;
    private static volatile Thread gpuThread;

    private TFLiteGpuThread() {
    }

    static {
        Set<Interpreter> setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        gpuInterpreters = setSynchronizedSet;
        $stable = 8;
    }

    static final Thread executor$lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "tflite-gpu");
        thread.setDaemon(true);
        gpuThread = thread;
        return thread;
    }

    public final void register(Interpreter interpreter) {
        Intrinsics.checkNotNullParameter(interpreter, "interpreter");
        gpuInterpreters.add(interpreter);
    }

    public final void unregister(Interpreter interpreter) {
        Intrinsics.checkNotNullParameter(interpreter, "interpreter");
        gpuInterpreters.remove(interpreter);
    }

    public final <T> T call(final Function0<? extends T> block) throws Throwable {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Thread.currentThread() == gpuThread) {
            return block.invoke();
        }
        try {
            return executor.submit(new Callable() { // from class: com.cccis.cccone.app.ml.TFLiteGpuThread$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return block.invoke();
                }
            }).get();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }

    public final <T> T runOn(Interpreter interpreter, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(interpreter, "interpreter");
        Intrinsics.checkNotNullParameter(block, "block");
        return gpuInterpreters.contains(interpreter) ? (T) call(block) : block.invoke();
    }
}
