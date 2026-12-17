package com.cccis.cccone.app.ml;

import com.cccis.cccone.p002domainobjects.Vehicle$$ExternalSyntheticBackport0;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: TFLiteInterpreterHandle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "delegates", "", "<init>", "(Lorg/tensorflow/lite/Interpreter;Lcom/cccis/cccone/app/ml/ComputeUnit;Ljava/util/List;)V", "getInterpreter", "()Lorg/tensorflow/lite/Interpreter;", "getBackend", "()Lcom/cccis/cccone/app/ml/ComputeUnit;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "close", "", "closeResources", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteInterpreterHandle implements AutoCloseable {
    public static final int $stable = 8;
    private final ComputeUnit backend;
    private final AtomicBoolean closed;
    private final List<AutoCloseable> delegates;
    private final Interpreter interpreter;

    /* JADX WARN: Multi-variable type inference failed */
    public TFLiteInterpreterHandle(Interpreter interpreter, ComputeUnit backend, List<? extends AutoCloseable> delegates) {
        Intrinsics.checkNotNullParameter(interpreter, "interpreter");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.interpreter = interpreter;
        this.backend = backend;
        this.delegates = delegates;
        this.closed = new AtomicBoolean(false);
        if (backend.getUsesGpuDelegate()) {
            TFLiteGpuThread.INSTANCE.register(interpreter);
        }
    }

    public final Interpreter getInterpreter() {
        return this.interpreter;
    }

    public final ComputeUnit getBackend() {
        return this.backend;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.closed.compareAndSet(false, true)) {
            if (this.backend.getUsesGpuDelegate()) {
                TFLiteGpuThread.INSTANCE.unregister(this.interpreter);
                TFLiteGpuThread.INSTANCE.call(new Function0() { // from class: com.cccis.cccone.app.ml.TFLiteInterpreterHandle$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TFLiteInterpreterHandle.close$lambda$0(this.f$0);
                    }
                });
            } else {
                closeResources();
            }
        }
    }

    static final Unit close$lambda$0(TFLiteInterpreterHandle tFLiteInterpreterHandle) {
        tFLiteInterpreterHandle.closeResources();
        return Unit.INSTANCE;
    }

    private final void closeResources() {
        try {
            this.interpreter.close();
        } catch (Throwable th) {
            TracerKt.getTracerX().traceInfo("Failed to close interpreter: " + th.getMessage());
        }
        Iterator it = CollectionsKt.asReversed(this.delegates).iterator();
        while (it.hasNext()) {
            try {
                Vehicle$$ExternalSyntheticBackport0.m10823m(it.next());
            } catch (Throwable th2) {
                TracerKt.getTracerX().traceInfo("Failed to close delegate: " + th2.getMessage());
            }
        }
    }
}
