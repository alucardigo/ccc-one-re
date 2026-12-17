package com.cccis.cccone.rfmobilex.fusionai.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AIModelState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/AIModelState;", "", "isLoading", "", "isDownloaded", "isLoadedIntoMemory", "lastError", "", "<init>", "(ZZZLjava/lang/Throwable;)V", "()Z", "getLastError", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AIModelState {
    private final boolean isDownloaded;
    private final boolean isLoadedIntoMemory;
    private final boolean isLoading;
    private final Throwable lastError;

    public AIModelState() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ AIModelState copy$default(AIModelState aIModelState, boolean z, boolean z2, boolean z3, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            z = aIModelState.isLoading;
        }
        if ((i & 2) != 0) {
            z2 = aIModelState.isDownloaded;
        }
        if ((i & 4) != 0) {
            z3 = aIModelState.isLoadedIntoMemory;
        }
        if ((i & 8) != 0) {
            th = aIModelState.lastError;
        }
        return aIModelState.copy(z, z2, z3, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDownloaded() {
        return this.isDownloaded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLoadedIntoMemory() {
        return this.isLoadedIntoMemory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Throwable getLastError() {
        return this.lastError;
    }

    public final AIModelState copy(boolean isLoading, boolean isDownloaded, boolean isLoadedIntoMemory, Throwable lastError) {
        return new AIModelState(isLoading, isDownloaded, isLoadedIntoMemory, lastError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIModelState)) {
            return false;
        }
        AIModelState aIModelState = (AIModelState) other;
        return this.isLoading == aIModelState.isLoading && this.isDownloaded == aIModelState.isDownloaded && this.isLoadedIntoMemory == aIModelState.isLoadedIntoMemory && Intrinsics.areEqual(this.lastError, aIModelState.lastError);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.isDownloaded)) * 31) + Boolean.hashCode(this.isLoadedIntoMemory)) * 31;
        Throwable th = this.lastError;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "AIModelState(isLoading=" + this.isLoading + ", isDownloaded=" + this.isDownloaded + ", isLoadedIntoMemory=" + this.isLoadedIntoMemory + ", lastError=" + this.lastError + ")";
    }

    public AIModelState(boolean z, boolean z2, boolean z3, Throwable th) {
        this.isLoading = z;
        this.isDownloaded = z2;
        this.isLoadedIntoMemory = z3;
        this.lastError = th;
    }

    public /* synthetic */ AIModelState(boolean z, boolean z2, boolean z3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? null : th);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isDownloaded() {
        return this.isDownloaded;
    }

    public final boolean isLoadedIntoMemory() {
        return this.isLoadedIntoMemory;
    }

    public final Throwable getLastError() {
        return this.lastError;
    }
}
