package com.cccis.cccone.app.ml;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/ml/Best;", "", "handle", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;", "medianNs", "", "<init>", "(Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;J)V", "getHandle", "()Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;", "getMedianNs", "()J", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class Best {
    private final TFLiteInterpreterHandle handle;
    private final long medianNs;

    public Best(TFLiteInterpreterHandle handle, long j) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.handle = handle;
        this.medianNs = j;
    }

    public final TFLiteInterpreterHandle getHandle() {
        return this.handle;
    }

    public final long getMedianNs() {
        return this.medianNs;
    }
}
