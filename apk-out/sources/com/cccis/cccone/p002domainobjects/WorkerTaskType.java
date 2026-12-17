package com.cccis.cccone.p002domainobjects;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J:\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\bJ\u0014\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\bHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\bR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001a¨\u00060"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "id", "", "name", "", "definitionID", "", "isActive", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;IZ)V", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getDefinitionID", "()I", "setDefinitionID", "(I)V", "()Z", "setActive", "(Z)V", "isMilestone", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;IZ)Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkerTaskType implements Serializable, Parcelable {
    public static final int RepairCompleted = 3;
    public static final int RepairStarted = 2;
    public static final int VehicleIn = 1;
    public static final int VehicleOut = 4;
    private static final long serialVersionUID = -7457563;
    private int definitionID;
    private Long id;
    private boolean isActive;
    private String name;
    public static final Parcelable.Creator<WorkerTaskType> CREATOR = new Creator();

    /* JADX INFO: compiled from: WorkerTask.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkerTaskType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkerTaskType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WorkerTaskType(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkerTaskType[] newArray(int i) {
            return new WorkerTaskType[i];
        }
    }

    public WorkerTaskType() {
        this(null, null, 0, false, 15, null);
    }

    public static /* synthetic */ WorkerTaskType copy$default(WorkerTaskType workerTaskType, Long l, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = workerTaskType.id;
        }
        if ((i2 & 2) != 0) {
            str = workerTaskType.name;
        }
        if ((i2 & 4) != 0) {
            i = workerTaskType.definitionID;
        }
        if ((i2 & 8) != 0) {
            z = workerTaskType.isActive;
        }
        return workerTaskType.copy(l, str, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDefinitionID() {
        return this.definitionID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final WorkerTaskType copy(Long id, String name, int definitionID, boolean isActive) {
        return new WorkerTaskType(id, name, definitionID, isActive);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkerTaskType)) {
            return false;
        }
        WorkerTaskType workerTaskType = (WorkerTaskType) other;
        return Intrinsics.areEqual(this.id, workerTaskType.id) && Intrinsics.areEqual(this.name, workerTaskType.name) && this.definitionID == workerTaskType.definitionID && this.isActive == workerTaskType.isActive;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.definitionID)) * 31) + Boolean.hashCode(this.isActive);
    }

    public String toString() {
        return "WorkerTaskType(id=" + this.id + ", name=" + this.name + ", definitionID=" + this.definitionID + ", isActive=" + this.isActive + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.id;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.name);
        dest.writeInt(this.definitionID);
        dest.writeInt(this.isActive ? 1 : 0);
    }

    public WorkerTaskType(Long l, String str, int i, boolean z) {
        this.id = l;
        this.name = str;
        this.definitionID = i;
        this.isActive = z;
    }

    public /* synthetic */ WorkerTaskType(Long l, String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
    }

    public final Long getId() {
        return this.id;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final int getDefinitionID() {
        return this.definitionID;
    }

    public final void setDefinitionID(int i) {
        this.definitionID = i;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final boolean isMilestone() {
        int i = this.definitionID;
        return i == 1 || i == 2 || i == 3 || i == 4;
    }
}
