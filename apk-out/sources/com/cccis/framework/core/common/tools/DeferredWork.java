package com.cccis.framework.core.common.tools;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: ConcurrencyUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0006HÆ\u0003J-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/core/common/tools/DeferredWork;", "T", "", "isBusy", "", "deferred", "Lkotlinx/coroutines/Deferred;", "<init>", "(ZLkotlinx/coroutines/Deferred;)V", "()Z", "getDeferred", "()Lkotlinx/coroutines/Deferred;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeferredWork<T> {
    private final Deferred<T> deferred;
    private final boolean isBusy;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeferredWork copy$default(DeferredWork deferredWork, boolean z, Deferred deferred, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deferredWork.isBusy;
        }
        if ((i & 2) != 0) {
            deferred = deferredWork.deferred;
        }
        return deferredWork.copy(z, deferred);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBusy() {
        return this.isBusy;
    }

    public final Deferred<T> component2() {
        return this.deferred;
    }

    public final DeferredWork<T> copy(boolean isBusy, Deferred<? extends T> deferred) {
        return new DeferredWork<>(isBusy, deferred);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeferredWork)) {
            return false;
        }
        DeferredWork deferredWork = (DeferredWork) other;
        return this.isBusy == deferredWork.isBusy && Intrinsics.areEqual(this.deferred, deferredWork.deferred);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isBusy) * 31;
        Deferred<T> deferred = this.deferred;
        return iHashCode + (deferred == null ? 0 : deferred.hashCode());
    }

    public String toString() {
        return "DeferredWork(isBusy=" + this.isBusy + ", deferred=" + this.deferred + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeferredWork(boolean z, Deferred<? extends T> deferred) {
        this.isBusy = z;
        this.deferred = deferred;
    }

    public final Deferred<T> getDeferred() {
        return this.deferred;
    }

    public final boolean isBusy() {
        return this.isBusy;
    }
}
