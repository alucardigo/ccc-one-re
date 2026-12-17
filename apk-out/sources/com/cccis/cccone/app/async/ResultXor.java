package com.cccis.cccone.app.async;

import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\n\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/app/async/ResultXor;", "T", "Lcom/cccis/cccone/app/async/IResultXor;", "res", NotificationCompat.CATEGORY_ERROR, "", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "result", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "getError", "()Ljava/lang/Throwable;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ResultXor<T> implements IResultXor<T> {
    public static final int $stable = 8;
    private final Throwable error;
    private final T result;

    /* JADX WARN: Multi-variable type inference failed */
    public ResultXor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ResultXor(T t, Throwable th) {
        this.result = t;
        this.error = th;
        if (t == null || th != null) {
            if (t != null || th == null) {
                throw new IllegalStateException((getClass().getSimpleName() + " constraint violated. result=" + t + ", error=" + th).toString());
            }
        }
    }

    public /* synthetic */ ResultXor(Object obj, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : th);
    }

    @Override // com.cccis.cccone.app.async.IResult
    public T getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.IResult
    public Throwable getError() {
        return this.error;
    }
}
