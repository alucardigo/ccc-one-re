package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.os.Parcel;
import android.os.Parcelable;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001bJh\u0010%\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010&J\u0006\u0010'\u001a\u00020\fJ\u0014\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\fHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0007HÖ\u0081\u0004J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\fR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001b¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsArgumentsParcel;", "Landroid/os/Parcelable;", "detailsFinalItems", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "Lkotlin/collections/ArrayList;", LinkHeader.Parameters.Title, "", "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "getDetailsFinalItems", "()Ljava/util/ArrayList;", "getTitle", "()Ljava/lang/String;", "getShouldShowAssignedHours", "()Z", "getShowLaborAsUnits", "getWorkerType", "()I", "getTeamType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPayType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsArgumentsParcel;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkOrderDetailsArgumentsParcel implements Parcelable {
    private final ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItems;
    private final Integer payType;
    private final boolean shouldShowAssignedHours;
    private final boolean showLaborAsUnits;
    private final Integer teamType;
    private final String title;
    private final int workerType;
    public static final Parcelable.Creator<WorkOrderDetailsArgumentsParcel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkOrderDetailsActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkOrderDetailsArgumentsParcel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkOrderDetailsArgumentsParcel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(WorkOrderDetailsFinalItemDto.CREATOR.createFromParcel(parcel));
            }
            String string = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new WorkOrderDetailsArgumentsParcel(arrayList, string, z, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkOrderDetailsArgumentsParcel[] newArray(int i) {
            return new WorkOrderDetailsArgumentsParcel[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkOrderDetailsArgumentsParcel copy$default(WorkOrderDetailsArgumentsParcel workOrderDetailsArgumentsParcel, ArrayList arrayList, String str, boolean z, boolean z2, int i, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = workOrderDetailsArgumentsParcel.detailsFinalItems;
        }
        if ((i2 & 2) != 0) {
            str = workOrderDetailsArgumentsParcel.title;
        }
        if ((i2 & 4) != 0) {
            z = workOrderDetailsArgumentsParcel.shouldShowAssignedHours;
        }
        if ((i2 & 8) != 0) {
            z2 = workOrderDetailsArgumentsParcel.showLaborAsUnits;
        }
        if ((i2 & 16) != 0) {
            i = workOrderDetailsArgumentsParcel.workerType;
        }
        if ((i2 & 32) != 0) {
            num = workOrderDetailsArgumentsParcel.teamType;
        }
        if ((i2 & 64) != 0) {
            num2 = workOrderDetailsArgumentsParcel.payType;
        }
        Integer num3 = num;
        Integer num4 = num2;
        int i3 = i;
        boolean z3 = z;
        return workOrderDetailsArgumentsParcel.copy(arrayList, str, z3, z2, i3, num3, num4);
    }

    public final ArrayList<WorkOrderDetailsFinalItemDto> component1() {
        return this.detailsFinalItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWorkerType() {
        return this.workerType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getTeamType() {
        return this.teamType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPayType() {
        return this.payType;
    }

    public final WorkOrderDetailsArgumentsParcel copy(ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItems, String title, boolean shouldShowAssignedHours, boolean showLaborAsUnits, int workerType, Integer teamType, Integer payType) {
        Intrinsics.checkNotNullParameter(detailsFinalItems, "detailsFinalItems");
        Intrinsics.checkNotNullParameter(title, "title");
        return new WorkOrderDetailsArgumentsParcel(detailsFinalItems, title, shouldShowAssignedHours, showLaborAsUnits, workerType, teamType, payType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkOrderDetailsArgumentsParcel)) {
            return false;
        }
        WorkOrderDetailsArgumentsParcel workOrderDetailsArgumentsParcel = (WorkOrderDetailsArgumentsParcel) other;
        return Intrinsics.areEqual(this.detailsFinalItems, workOrderDetailsArgumentsParcel.detailsFinalItems) && Intrinsics.areEqual(this.title, workOrderDetailsArgumentsParcel.title) && this.shouldShowAssignedHours == workOrderDetailsArgumentsParcel.shouldShowAssignedHours && this.showLaborAsUnits == workOrderDetailsArgumentsParcel.showLaborAsUnits && this.workerType == workOrderDetailsArgumentsParcel.workerType && Intrinsics.areEqual(this.teamType, workOrderDetailsArgumentsParcel.teamType) && Intrinsics.areEqual(this.payType, workOrderDetailsArgumentsParcel.payType);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.detailsFinalItems.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.shouldShowAssignedHours)) * 31) + Boolean.hashCode(this.showLaborAsUnits)) * 31) + Integer.hashCode(this.workerType)) * 31;
        Integer num = this.teamType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.payType;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "WorkOrderDetailsArgumentsParcel(detailsFinalItems=" + this.detailsFinalItems + ", title=" + this.title + ", shouldShowAssignedHours=" + this.shouldShowAssignedHours + ", showLaborAsUnits=" + this.showLaborAsUnits + ", workerType=" + this.workerType + ", teamType=" + this.teamType + ", payType=" + this.payType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ArrayList<WorkOrderDetailsFinalItemDto> arrayList = this.detailsFinalItems;
        dest.writeInt(arrayList.size());
        Iterator<WorkOrderDetailsFinalItemDto> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.title);
        dest.writeInt(this.shouldShowAssignedHours ? 1 : 0);
        dest.writeInt(this.showLaborAsUnits ? 1 : 0);
        dest.writeInt(this.workerType);
        Integer num = this.teamType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.payType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public WorkOrderDetailsArgumentsParcel(ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItems, String title, boolean z, boolean z2, int i, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(detailsFinalItems, "detailsFinalItems");
        Intrinsics.checkNotNullParameter(title, "title");
        this.detailsFinalItems = detailsFinalItems;
        this.title = title;
        this.shouldShowAssignedHours = z;
        this.showLaborAsUnits = z2;
        this.workerType = i;
        this.teamType = num;
        this.payType = num2;
    }

    public final ArrayList<WorkOrderDetailsFinalItemDto> getDetailsFinalItems() {
        return this.detailsFinalItems;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    public final int getWorkerType() {
        return this.workerType;
    }

    public final Integer getTeamType() {
        return this.teamType;
    }

    public final Integer getPayType() {
        return this.payType;
    }
}
