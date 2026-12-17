package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractWorker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/AbstractWorker;", "", "id", "", "abstractWorkerType", "", "workerName", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getAbstractWorkerType", "()Ljava/lang/String;", "setAbstractWorkerType", "(Ljava/lang/String;)V", "getWorkerName", "setWorkerName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AbstractWorker {
    private String abstractWorkerType;
    private int id;
    private String workerName;

    public static /* synthetic */ AbstractWorker copy$default(AbstractWorker abstractWorker, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = abstractWorker.id;
        }
        if ((i2 & 2) != 0) {
            str = abstractWorker.abstractWorkerType;
        }
        if ((i2 & 4) != 0) {
            str2 = abstractWorker.workerName;
        }
        return abstractWorker.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAbstractWorkerType() {
        return this.abstractWorkerType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkerName() {
        return this.workerName;
    }

    public final AbstractWorker copy(int id, String abstractWorkerType, String workerName) {
        Intrinsics.checkNotNullParameter(abstractWorkerType, "abstractWorkerType");
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        return new AbstractWorker(id, abstractWorkerType, workerName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbstractWorker)) {
            return false;
        }
        AbstractWorker abstractWorker = (AbstractWorker) other;
        return this.id == abstractWorker.id && Intrinsics.areEqual(this.abstractWorkerType, abstractWorker.abstractWorkerType) && Intrinsics.areEqual(this.workerName, abstractWorker.workerName);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.abstractWorkerType.hashCode()) * 31) + this.workerName.hashCode();
    }

    public String toString() {
        return "AbstractWorker(id=" + this.id + ", abstractWorkerType=" + this.abstractWorkerType + ", workerName=" + this.workerName + ")";
    }

    public AbstractWorker(int i, String abstractWorkerType, String workerName) {
        Intrinsics.checkNotNullParameter(abstractWorkerType, "abstractWorkerType");
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        this.id = i;
        this.abstractWorkerType = abstractWorkerType;
        this.workerName = workerName;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getAbstractWorkerType() {
        return this.abstractWorkerType;
    }

    public final void setAbstractWorkerType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.abstractWorkerType = str;
    }

    public final String getWorkerName() {
        return this.workerName;
    }

    public final void setWorkerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workerName = str;
    }
}
