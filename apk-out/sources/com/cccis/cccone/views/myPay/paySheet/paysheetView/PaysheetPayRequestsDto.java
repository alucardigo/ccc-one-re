package com.cccis.cccone.views.myPay.paySheet.paysheetView;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetPayRequestsDto;", "Landroid/os/Parcelable;", "payRequests", "", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PayRequestDto;", "<init>", "(Ljava/util/List;)V", "getPayRequests", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetPayRequestsDto implements Parcelable {
    private final List<PayRequestDto> payRequests;
    public static final Parcelable.Creator<PaysheetPayRequestsDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PaysheetViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaysheetPayRequestsDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaysheetPayRequestsDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(PayRequestDto.CREATOR.createFromParcel(parcel));
            }
            return new PaysheetPayRequestsDto(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaysheetPayRequestsDto[] newArray(int i) {
            return new PaysheetPayRequestsDto[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaysheetPayRequestsDto copy$default(PaysheetPayRequestsDto paysheetPayRequestsDto, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paysheetPayRequestsDto.payRequests;
        }
        return paysheetPayRequestsDto.copy(list);
    }

    public final List<PayRequestDto> component1() {
        return this.payRequests;
    }

    public final PaysheetPayRequestsDto copy(List<PayRequestDto> payRequests) {
        Intrinsics.checkNotNullParameter(payRequests, "payRequests");
        return new PaysheetPayRequestsDto(payRequests);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaysheetPayRequestsDto) && Intrinsics.areEqual(this.payRequests, ((PaysheetPayRequestsDto) other).payRequests);
    }

    public int hashCode() {
        return this.payRequests.hashCode();
    }

    public String toString() {
        return "PaysheetPayRequestsDto(payRequests=" + this.payRequests + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<PayRequestDto> list = this.payRequests;
        dest.writeInt(list.size());
        Iterator<PayRequestDto> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public PaysheetPayRequestsDto(List<PayRequestDto> payRequests) {
        Intrinsics.checkNotNullParameter(payRequests, "payRequests");
        this.payRequests = payRequests;
    }

    public final List<PayRequestDto> getPayRequests() {
        return this.payRequests;
    }
}
