package com.cccis.cccone.p002domainobjects;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkerHeader;", "Lcom/cccis/cccone/domainobjects/IWorkerHeader;", "Ljava/io/Serializable;", "workerID", "", "displayName", "", "<init>", "(ILjava/lang/String;)V", "getWorkerID", "()Ljava/lang/Integer;", "getDisplayName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkerHeader implements IWorkerHeader, Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long serialVersionUID = 20385621;
    private final String displayName;
    private final int workerID;

    public static /* synthetic */ WorkerHeader copy$default(WorkerHeader workerHeader, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = workerHeader.workerID;
        }
        if ((i2 & 2) != 0) {
            str = workerHeader.displayName;
        }
        return workerHeader.copy(i, str);
    }

    public static final long getSerialVersionUID() {
        return INSTANCE.getSerialVersionUID();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWorkerID() {
        return this.workerID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final WorkerHeader copy(int workerID, String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new WorkerHeader(workerID, displayName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkerHeader)) {
            return false;
        }
        WorkerHeader workerHeader = (WorkerHeader) other;
        return this.workerID == workerHeader.workerID && Intrinsics.areEqual(this.displayName, workerHeader.displayName);
    }

    public int hashCode() {
        return (Integer.hashCode(this.workerID) * 31) + this.displayName.hashCode();
    }

    public String toString() {
        return "WorkerHeader(workerID=" + this.workerID + ", displayName=" + this.displayName + ")";
    }

    public WorkerHeader(int i, String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.workerID = i;
        this.displayName = displayName;
    }

    @Override // com.cccis.cccone.p002domainobjects.IWorkerHeader
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.cccis.cccone.p002domainobjects.IWorkerHeader
    public Integer getWorkerID() {
        return Integer.valueOf(this.workerID);
    }

    /* JADX INFO: compiled from: WorkerHeader.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkerHeader$Companion;", "", "<init>", "()V", "serialVersionUID", "", "getSerialVersionUID$annotations", "getSerialVersionUID", "()J", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getSerialVersionUID$annotations() {
        }

        private Companion() {
        }

        public final long getSerialVersionUID() {
            return WorkerHeader.serialVersionUID;
        }
    }
}
