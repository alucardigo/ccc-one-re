package com.cccis.cccone.app.async;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReauthAwareBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J6\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0018\u0010\u0003\u001a\u0004\u0018\u00018\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/async/ReauthResult;", "T", "Lcom/cccis/cccone/app/async/IResult;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "isUnauthed", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;Z)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getError", "()Ljava/lang/Throwable;", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/Throwable;Z)Lcom/cccis/cccone/app/async/ReauthResult;", "equals", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReauthResult<T> implements IResult<T> {
    public static final int $stable = 8;
    private final Throwable error;
    private final boolean isUnauthed;
    private final T result;

    public ReauthResult() {
        this(null, null, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReauthResult copy$default(ReauthResult reauthResult, Object obj, Throwable th, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = reauthResult.result;
        }
        if ((i & 2) != 0) {
            th = reauthResult.error;
        }
        if ((i & 4) != 0) {
            z = reauthResult.isUnauthed;
        }
        return reauthResult.copy(obj, th, z);
    }

    public final T component1() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsUnauthed() {
        return this.isUnauthed;
    }

    public final ReauthResult<T> copy(T result, Throwable error, boolean isUnauthed) {
        return new ReauthResult<>(result, error, isUnauthed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReauthResult)) {
            return false;
        }
        ReauthResult reauthResult = (ReauthResult) other;
        return Intrinsics.areEqual(this.result, reauthResult.result) && Intrinsics.areEqual(this.error, reauthResult.error) && this.isUnauthed == reauthResult.isUnauthed;
    }

    public int hashCode() {
        T t = this.result;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        Throwable th = this.error;
        return ((iHashCode + (th != null ? th.hashCode() : 0)) * 31) + Boolean.hashCode(this.isUnauthed);
    }

    public String toString() {
        return "ReauthResult(result=" + this.result + ", error=" + this.error + ", isUnauthed=" + this.isUnauthed + ")";
    }

    public ReauthResult(T t, Throwable th, boolean z) {
        this.result = t;
        this.error = th;
        this.isUnauthed = z;
    }

    public /* synthetic */ ReauthResult(Object obj, Throwable th, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : th, (i & 4) != 0 ? false : z);
    }

    @Override // com.cccis.cccone.app.async.IResult
    public T getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.IResult
    public Throwable getError() {
        return this.error;
    }

    public final boolean isUnauthed() {
        return this.isUnauthed;
    }
}
