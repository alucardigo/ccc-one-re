package com.cccis.cccone.views.myPay.paySheet.assignments;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewPaysheetAssignmentActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0017\u001a\u00020\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÂ\u0003J\t\u0010\u001d\u001a\u00020\tHÂ\u0003J\t\u0010\u001e\u001a\u00020\fHÂ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\fHÂ\u0003¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u0004\u0018\u00010\fHÂ\u0003¢\u0006\u0002\u0010 Jh\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\fJ\u0014\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\fHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModelDto;", "Landroid/os/Parcelable;", "roNumber", "", "detailsFinalItemDto", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", LinkHeader.Parameters.Title, "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "getRoNumber", "()Ljava/lang/String;", "getDetailsFinalItemDto", "()Ljava/util/ArrayList;", "getTitle", "Ljava/lang/Integer;", "toDomainObject", "Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "copy", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)Lcom/cccis/cccone/views/myPay/paySheet/assignments/PaysheetAssignmentViewModelDto;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetAssignmentViewModelDto implements Parcelable {
    private final ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItemDto;
    private final Integer payType;
    private final String roNumber;
    private final boolean shouldShowAssignedHours;
    private final boolean showLaborAsUnits;
    private final Integer teamType;
    private final String title;
    private final int workerType;
    public static final Parcelable.Creator<PaysheetAssignmentViewModelDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ViewPaysheetAssignmentActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaysheetAssignmentViewModelDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaysheetAssignmentViewModelDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(WorkOrderDetailsFinalItemDto.CREATOR.createFromParcel(parcel));
            }
            String string2 = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new PaysheetAssignmentViewModelDto(string, arrayList, string2, z, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaysheetAssignmentViewModelDto[] newArray(int i) {
            return new PaysheetAssignmentViewModelDto[i];
        }
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final int getWorkerType() {
        return this.workerType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final Integer getTeamType() {
        return this.teamType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final Integer getPayType() {
        return this.payType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaysheetAssignmentViewModelDto copy$default(PaysheetAssignmentViewModelDto paysheetAssignmentViewModelDto, String str, ArrayList arrayList, String str2, boolean z, boolean z2, int i, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paysheetAssignmentViewModelDto.roNumber;
        }
        if ((i2 & 2) != 0) {
            arrayList = paysheetAssignmentViewModelDto.detailsFinalItemDto;
        }
        if ((i2 & 4) != 0) {
            str2 = paysheetAssignmentViewModelDto.title;
        }
        if ((i2 & 8) != 0) {
            z = paysheetAssignmentViewModelDto.shouldShowAssignedHours;
        }
        if ((i2 & 16) != 0) {
            z2 = paysheetAssignmentViewModelDto.showLaborAsUnits;
        }
        if ((i2 & 32) != 0) {
            i = paysheetAssignmentViewModelDto.workerType;
        }
        if ((i2 & 64) != 0) {
            num = paysheetAssignmentViewModelDto.teamType;
        }
        if ((i2 & 128) != 0) {
            num2 = paysheetAssignmentViewModelDto.payType;
        }
        Integer num3 = num;
        Integer num4 = num2;
        boolean z3 = z2;
        int i3 = i;
        return paysheetAssignmentViewModelDto.copy(str, arrayList, str2, z, z3, i3, num3, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoNumber() {
        return this.roNumber;
    }

    public final ArrayList<WorkOrderDetailsFinalItemDto> component2() {
        return this.detailsFinalItemDto;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final PaysheetAssignmentViewModelDto copy(String roNumber, ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItemDto, String title, boolean shouldShowAssignedHours, boolean showLaborAsUnits, int workerType, Integer teamType, Integer payType) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(detailsFinalItemDto, "detailsFinalItemDto");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PaysheetAssignmentViewModelDto(roNumber, detailsFinalItemDto, title, shouldShowAssignedHours, showLaborAsUnits, workerType, teamType, payType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetAssignmentViewModelDto)) {
            return false;
        }
        PaysheetAssignmentViewModelDto paysheetAssignmentViewModelDto = (PaysheetAssignmentViewModelDto) other;
        return Intrinsics.areEqual(this.roNumber, paysheetAssignmentViewModelDto.roNumber) && Intrinsics.areEqual(this.detailsFinalItemDto, paysheetAssignmentViewModelDto.detailsFinalItemDto) && Intrinsics.areEqual(this.title, paysheetAssignmentViewModelDto.title) && this.shouldShowAssignedHours == paysheetAssignmentViewModelDto.shouldShowAssignedHours && this.showLaborAsUnits == paysheetAssignmentViewModelDto.showLaborAsUnits && this.workerType == paysheetAssignmentViewModelDto.workerType && Intrinsics.areEqual(this.teamType, paysheetAssignmentViewModelDto.teamType) && Intrinsics.areEqual(this.payType, paysheetAssignmentViewModelDto.payType);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.roNumber.hashCode() * 31) + this.detailsFinalItemDto.hashCode()) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.shouldShowAssignedHours)) * 31) + Boolean.hashCode(this.showLaborAsUnits)) * 31) + Integer.hashCode(this.workerType)) * 31;
        Integer num = this.teamType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.payType;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PaysheetAssignmentViewModelDto(roNumber=" + this.roNumber + ", detailsFinalItemDto=" + this.detailsFinalItemDto + ", title=" + this.title + ", shouldShowAssignedHours=" + this.shouldShowAssignedHours + ", showLaborAsUnits=" + this.showLaborAsUnits + ", workerType=" + this.workerType + ", teamType=" + this.teamType + ", payType=" + this.payType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.roNumber);
        ArrayList<WorkOrderDetailsFinalItemDto> arrayList = this.detailsFinalItemDto;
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

    public PaysheetAssignmentViewModelDto(String roNumber, ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItemDto, String title, boolean z, boolean z2, int i, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(detailsFinalItemDto, "detailsFinalItemDto");
        Intrinsics.checkNotNullParameter(title, "title");
        this.roNumber = roNumber;
        this.detailsFinalItemDto = detailsFinalItemDto;
        this.title = title;
        this.shouldShowAssignedHours = z;
        this.showLaborAsUnits = z2;
        this.workerType = i;
        this.teamType = num;
        this.payType = num2;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final ArrayList<WorkOrderDetailsFinalItemDto> getDetailsFinalItemDto() {
        return this.detailsFinalItemDto;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PaysheetAssignmentViewModel toDomainObject() {
        return new PaysheetAssignmentViewModel(this.roNumber, new WorkOrderDetailsViewModel(this.detailsFinalItemDto, this.title, this.shouldShowAssignedHours, this.showLaborAsUnits, this.workerType, this.teamType, this.payType));
    }
}
