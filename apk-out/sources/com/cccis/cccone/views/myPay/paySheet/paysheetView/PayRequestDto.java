package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\\\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\tJ\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\tHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PayRequestDto;", "Landroid/os/Parcelable;", "payRequestId", "", "payRequestType", "", "payRequestStatus", "repairOrderId", "laborAccountId", "", "repairOrderNumber", "laborAccountName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getPayRequestId", "()J", "getPayRequestType", "()Ljava/lang/String;", "getPayRequestStatus", "getRepairOrderId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLaborAccountId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRepairOrderNumber", "getLaborAccountName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PayRequestDto;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayRequestDto implements Parcelable {
    private final Integer laborAccountId;
    private final String laborAccountName;
    private final long payRequestId;
    private final String payRequestStatus;
    private final String payRequestType;
    private final Long repairOrderId;
    private final String repairOrderNumber;
    public static final Parcelable.Creator<PayRequestDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PayRequestDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayRequestDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PayRequestDto(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PayRequestDto[] newArray(int i) {
            return new PayRequestDto[i];
        }
    }

    public static /* synthetic */ PayRequestDto copy$default(PayRequestDto payRequestDto, long j, String str, String str2, Long l, Integer num, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = payRequestDto.payRequestId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = payRequestDto.payRequestType;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = payRequestDto.payRequestStatus;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            l = payRequestDto.repairOrderId;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            num = payRequestDto.laborAccountId;
        }
        return payRequestDto.copy(j2, str5, str6, l2, num, (i & 32) != 0 ? payRequestDto.repairOrderNumber : str3, (i & 64) != 0 ? payRequestDto.laborAccountName : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPayRequestId() {
        return this.payRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayRequestStatus() {
        return this.payRequestStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    public final PayRequestDto copy(long payRequestId, String payRequestType, String payRequestStatus, Long repairOrderId, Integer laborAccountId, String repairOrderNumber, String laborAccountName) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(payRequestStatus, "payRequestStatus");
        return new PayRequestDto(payRequestId, payRequestType, payRequestStatus, repairOrderId, laborAccountId, repairOrderNumber, laborAccountName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayRequestDto)) {
            return false;
        }
        PayRequestDto payRequestDto = (PayRequestDto) other;
        return this.payRequestId == payRequestDto.payRequestId && Intrinsics.areEqual(this.payRequestType, payRequestDto.payRequestType) && Intrinsics.areEqual(this.payRequestStatus, payRequestDto.payRequestStatus) && Intrinsics.areEqual(this.repairOrderId, payRequestDto.repairOrderId) && Intrinsics.areEqual(this.laborAccountId, payRequestDto.laborAccountId) && Intrinsics.areEqual(this.repairOrderNumber, payRequestDto.repairOrderNumber) && Intrinsics.areEqual(this.laborAccountName, payRequestDto.laborAccountName);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.payRequestId) * 31) + this.payRequestType.hashCode()) * 31) + this.payRequestStatus.hashCode()) * 31;
        Long l = this.repairOrderId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.laborAccountId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.repairOrderNumber;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.laborAccountName;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PayRequestDto(payRequestId=" + this.payRequestId + ", payRequestType=" + this.payRequestType + ", payRequestStatus=" + this.payRequestStatus + ", repairOrderId=" + this.repairOrderId + ", laborAccountId=" + this.laborAccountId + ", repairOrderNumber=" + this.repairOrderNumber + ", laborAccountName=" + this.laborAccountName + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.payRequestId);
        dest.writeString(this.payRequestType);
        dest.writeString(this.payRequestStatus);
        Long l = this.repairOrderId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.laborAccountId;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.repairOrderNumber);
        dest.writeString(this.laborAccountName);
    }

    public PayRequestDto(long j, String payRequestType, String payRequestStatus, Long l, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(payRequestStatus, "payRequestStatus");
        this.payRequestId = j;
        this.payRequestType = payRequestType;
        this.payRequestStatus = payRequestStatus;
        this.repairOrderId = l;
        this.laborAccountId = num;
        this.repairOrderNumber = str;
        this.laborAccountName = str2;
    }

    public final long getPayRequestId() {
        return this.payRequestId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final String getPayRequestStatus() {
        return this.payRequestStatus;
    }

    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getLaborAccountName() {
        return this.laborAccountName;
    }
}
