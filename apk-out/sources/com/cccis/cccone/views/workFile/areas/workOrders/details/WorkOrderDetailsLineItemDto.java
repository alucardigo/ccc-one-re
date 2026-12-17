package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JN\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0003J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsLineItemDto;", "Landroid/os/Parcelable;", "estimateLineKey", "", "accountName", "", "laborType", "assignedHours", "", "partDescription", "linePartNumber", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;DLjava/lang/String;Ljava/lang/String;)V", "getEstimateLineKey", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAccountName", "()Ljava/lang/String;", "getLaborType", "getAssignedHours", "()D", "getPartDescription", "getLinePartNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;DLjava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsLineItemDto;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrderDetailsLineItemDto implements Parcelable {
    private final String accountName;
    private final double assignedHours;
    private final Integer estimateLineKey;
    private final Integer laborType;
    private final String linePartNumber;
    private final String partDescription;
    public static final Parcelable.Creator<WorkOrderDetailsLineItemDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkOrderDetailsLineItemDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkOrderDetailsLineItemDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WorkOrderDetailsLineItemDto(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readDouble(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkOrderDetailsLineItemDto[] newArray(int i) {
            return new WorkOrderDetailsLineItemDto[i];
        }
    }

    public WorkOrderDetailsLineItemDto() {
        this(null, null, null, 0.0d, null, null, 63, null);
    }

    public static /* synthetic */ WorkOrderDetailsLineItemDto copy$default(WorkOrderDetailsLineItemDto workOrderDetailsLineItemDto, Integer num, String str, Integer num2, double d, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = workOrderDetailsLineItemDto.estimateLineKey;
        }
        if ((i & 2) != 0) {
            str = workOrderDetailsLineItemDto.accountName;
        }
        if ((i & 4) != 0) {
            num2 = workOrderDetailsLineItemDto.laborType;
        }
        if ((i & 8) != 0) {
            d = workOrderDetailsLineItemDto.assignedHours;
        }
        if ((i & 16) != 0) {
            str2 = workOrderDetailsLineItemDto.partDescription;
        }
        if ((i & 32) != 0) {
            str3 = workOrderDetailsLineItemDto.linePartNumber;
        }
        double d2 = d;
        Integer num3 = num2;
        return workOrderDetailsLineItemDto.copy(num, str, num3, d2, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLaborType() {
        return this.laborType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAssignedHours() {
        return this.assignedHours;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLinePartNumber() {
        return this.linePartNumber;
    }

    public final WorkOrderDetailsLineItemDto copy(Integer estimateLineKey, String accountName, Integer laborType, double assignedHours, String partDescription, String linePartNumber) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(linePartNumber, "linePartNumber");
        return new WorkOrderDetailsLineItemDto(estimateLineKey, accountName, laborType, assignedHours, partDescription, linePartNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrderDetailsLineItemDto)) {
            return false;
        }
        WorkOrderDetailsLineItemDto workOrderDetailsLineItemDto = (WorkOrderDetailsLineItemDto) other;
        return Intrinsics.areEqual(this.estimateLineKey, workOrderDetailsLineItemDto.estimateLineKey) && Intrinsics.areEqual(this.accountName, workOrderDetailsLineItemDto.accountName) && Intrinsics.areEqual(this.laborType, workOrderDetailsLineItemDto.laborType) && Double.compare(this.assignedHours, workOrderDetailsLineItemDto.assignedHours) == 0 && Intrinsics.areEqual(this.partDescription, workOrderDetailsLineItemDto.partDescription) && Intrinsics.areEqual(this.linePartNumber, workOrderDetailsLineItemDto.linePartNumber);
    }

    public int hashCode() {
        Integer num = this.estimateLineKey;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.accountName.hashCode()) * 31;
        Integer num2 = this.laborType;
        return ((((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Double.hashCode(this.assignedHours)) * 31) + this.partDescription.hashCode()) * 31) + this.linePartNumber.hashCode();
    }

    public String toString() {
        return "WorkOrderDetailsLineItemDto(estimateLineKey=" + this.estimateLineKey + ", accountName=" + this.accountName + ", laborType=" + this.laborType + ", assignedHours=" + this.assignedHours + ", partDescription=" + this.partDescription + ", linePartNumber=" + this.linePartNumber + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.estimateLineKey;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.accountName);
        Integer num2 = this.laborType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeDouble(this.assignedHours);
        dest.writeString(this.partDescription);
        dest.writeString(this.linePartNumber);
    }

    public WorkOrderDetailsLineItemDto(Integer num, String accountName, Integer num2, double d, String partDescription, String linePartNumber) {
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(linePartNumber, "linePartNumber");
        this.estimateLineKey = num;
        this.accountName = accountName;
        this.laborType = num2;
        this.assignedHours = d;
        this.partDescription = partDescription;
        this.linePartNumber = linePartNumber;
    }

    public /* synthetic */ WorkOrderDetailsLineItemDto(Integer num, String str, Integer num2, double d, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? "" : str3);
    }

    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final Integer getLaborType() {
        return this.laborType;
    }

    public final double getAssignedHours() {
        return this.assignedHours;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final String getLinePartNumber() {
        return this.linePartNumber;
    }
}
