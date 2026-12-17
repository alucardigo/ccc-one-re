package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/CreatedNewPayRequest;", "", "payRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "vehicleDescription", "", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;Ljava/lang/String;)V", "getPayRequest", "()Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "getVehicleDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreatedNewPayRequest {
    public static final int $stable = 8;
    private final PayRequest payRequest;
    private final String vehicleDescription;

    public static /* synthetic */ CreatedNewPayRequest copy$default(CreatedNewPayRequest createdNewPayRequest, PayRequest payRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            payRequest = createdNewPayRequest.payRequest;
        }
        if ((i & 2) != 0) {
            str = createdNewPayRequest.vehicleDescription;
        }
        return createdNewPayRequest.copy(payRequest, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PayRequest getPayRequest() {
        return this.payRequest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final CreatedNewPayRequest copy(PayRequest payRequest, String vehicleDescription) {
        Intrinsics.checkNotNullParameter(payRequest, "payRequest");
        return new CreatedNewPayRequest(payRequest, vehicleDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatedNewPayRequest)) {
            return false;
        }
        CreatedNewPayRequest createdNewPayRequest = (CreatedNewPayRequest) other;
        return Intrinsics.areEqual(this.payRequest, createdNewPayRequest.payRequest) && Intrinsics.areEqual(this.vehicleDescription, createdNewPayRequest.vehicleDescription);
    }

    public int hashCode() {
        int iHashCode = this.payRequest.hashCode() * 31;
        String str = this.vehicleDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CreatedNewPayRequest(payRequest=" + this.payRequest + ", vehicleDescription=" + this.vehicleDescription + ")";
    }

    public CreatedNewPayRequest(PayRequest payRequest, String str) {
        Intrinsics.checkNotNullParameter(payRequest, "payRequest");
        this.payRequest = payRequest;
        this.vehicleDescription = str;
    }

    public /* synthetic */ CreatedNewPayRequest(PayRequest payRequest, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payRequest, (i & 2) != 0 ? null : str);
    }

    public final PayRequest getPayRequest() {
        return this.payRequest;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }
}
