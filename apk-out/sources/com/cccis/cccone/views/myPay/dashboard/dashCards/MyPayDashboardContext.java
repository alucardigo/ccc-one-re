package com.cccis.cccone.views.myPay.dashboard.dashCards;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayTrackingType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u0003J\u0014\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000f¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "Landroid/os/Parcelable;", "paysheetId", "", "isWorksheet", "", "hasHRPay", "hasPayWF", "trackingType", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;", "isPayRequestEnabled", "<init>", "(IZZZLcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;Z)V", "getPaysheetId", "()I", "()Z", "getHasHRPay", "getHasPayWF", "getTrackingType", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyPayDashboardContext implements Parcelable {
    private final boolean hasHRPay;
    private final boolean hasPayWF;
    private final boolean isPayRequestEnabled;
    private final boolean isWorksheet;
    private final int paysheetId;
    private final PayTrackingType trackingType;
    public static final Parcelable.Creator<MyPayDashboardContext> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MyPayDashboardContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPayDashboardContext createFromParcel(Parcel parcel) {
            boolean z;
            PayTrackingType payTrackingType;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            boolean z2 = true;
            boolean z3 = false;
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            }
            if (parcel.readInt() != 0) {
                z3 = z2;
            }
            PayTrackingType payTrackingTypeValueOf = PayTrackingType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                payTrackingType = payTrackingTypeValueOf;
                z = z2;
            } else {
                z = false;
                payTrackingType = payTrackingTypeValueOf;
            }
            return new MyPayDashboardContext(i, z2, z3, z3, payTrackingType, z);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPayDashboardContext[] newArray(int i) {
            return new MyPayDashboardContext[i];
        }
    }

    public static /* synthetic */ MyPayDashboardContext copy$default(MyPayDashboardContext myPayDashboardContext, int i, boolean z, boolean z2, boolean z3, PayTrackingType payTrackingType, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = myPayDashboardContext.paysheetId;
        }
        if ((i2 & 2) != 0) {
            z = myPayDashboardContext.isWorksheet;
        }
        if ((i2 & 4) != 0) {
            z2 = myPayDashboardContext.hasHRPay;
        }
        if ((i2 & 8) != 0) {
            z3 = myPayDashboardContext.hasPayWF;
        }
        if ((i2 & 16) != 0) {
            payTrackingType = myPayDashboardContext.trackingType;
        }
        if ((i2 & 32) != 0) {
            z4 = myPayDashboardContext.isPayRequestEnabled;
        }
        PayTrackingType payTrackingType2 = payTrackingType;
        boolean z5 = z4;
        return myPayDashboardContext.copy(i, z, z2, z3, payTrackingType2, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPaysheetId() {
        return this.paysheetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsWorksheet() {
        return this.isWorksheet;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasHRPay() {
        return this.hasHRPay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasPayWF() {
        return this.hasPayWF;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PayTrackingType getTrackingType() {
        return this.trackingType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsPayRequestEnabled() {
        return this.isPayRequestEnabled;
    }

    public final MyPayDashboardContext copy(int paysheetId, boolean isWorksheet, boolean hasHRPay, boolean hasPayWF, PayTrackingType trackingType, boolean isPayRequestEnabled) {
        Intrinsics.checkNotNullParameter(trackingType, "trackingType");
        return new MyPayDashboardContext(paysheetId, isWorksheet, hasHRPay, hasPayWF, trackingType, isPayRequestEnabled);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPayDashboardContext)) {
            return false;
        }
        MyPayDashboardContext myPayDashboardContext = (MyPayDashboardContext) other;
        return this.paysheetId == myPayDashboardContext.paysheetId && this.isWorksheet == myPayDashboardContext.isWorksheet && this.hasHRPay == myPayDashboardContext.hasHRPay && this.hasPayWF == myPayDashboardContext.hasPayWF && this.trackingType == myPayDashboardContext.trackingType && this.isPayRequestEnabled == myPayDashboardContext.isPayRequestEnabled;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.paysheetId) * 31) + Boolean.hashCode(this.isWorksheet)) * 31) + Boolean.hashCode(this.hasHRPay)) * 31) + Boolean.hashCode(this.hasPayWF)) * 31) + this.trackingType.hashCode()) * 31) + Boolean.hashCode(this.isPayRequestEnabled);
    }

    public String toString() {
        return "MyPayDashboardContext(paysheetId=" + this.paysheetId + ", isWorksheet=" + this.isWorksheet + ", hasHRPay=" + this.hasHRPay + ", hasPayWF=" + this.hasPayWF + ", trackingType=" + this.trackingType + ", isPayRequestEnabled=" + this.isPayRequestEnabled + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.paysheetId);
        dest.writeInt(this.isWorksheet ? 1 : 0);
        dest.writeInt(this.hasHRPay ? 1 : 0);
        dest.writeInt(this.hasPayWF ? 1 : 0);
        dest.writeString(this.trackingType.name());
        dest.writeInt(this.isPayRequestEnabled ? 1 : 0);
    }

    public MyPayDashboardContext(int i, boolean z, boolean z2, boolean z3, PayTrackingType trackingType, boolean z4) {
        Intrinsics.checkNotNullParameter(trackingType, "trackingType");
        this.paysheetId = i;
        this.isWorksheet = z;
        this.hasHRPay = z2;
        this.hasPayWF = z3;
        this.trackingType = trackingType;
        this.isPayRequestEnabled = z4;
    }

    public final int getPaysheetId() {
        return this.paysheetId;
    }

    public final boolean isWorksheet() {
        return this.isWorksheet;
    }

    public final boolean getHasHRPay() {
        return this.hasHRPay;
    }

    public final boolean getHasPayWF() {
        return this.hasPayWF;
    }

    public final PayTrackingType getTrackingType() {
        return this.trackingType;
    }

    public final boolean isPayRequestEnabled() {
        return this.isPayRequestEnabled;
    }
}
