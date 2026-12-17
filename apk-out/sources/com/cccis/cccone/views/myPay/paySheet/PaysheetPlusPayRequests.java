package com.cccis.cccone.views.myPay.paySheet;

import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/PaysheetPlusPayRequests;", "", "response", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "payRequests", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;Ljava/util/List;)V", "getResponse", "()Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "getPayRequests", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetPlusPayRequests {
    public static final int $stable = 8;
    private final List<PayRequest> payRequests;
    private final GetPaysheetByIdResponse response;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaysheetPlusPayRequests copy$default(PaysheetPlusPayRequests paysheetPlusPayRequests, GetPaysheetByIdResponse getPaysheetByIdResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            getPaysheetByIdResponse = paysheetPlusPayRequests.response;
        }
        if ((i & 2) != 0) {
            list = paysheetPlusPayRequests.payRequests;
        }
        return paysheetPlusPayRequests.copy(getPaysheetByIdResponse, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetPaysheetByIdResponse getResponse() {
        return this.response;
    }

    public final List<PayRequest> component2() {
        return this.payRequests;
    }

    public final PaysheetPlusPayRequests copy(GetPaysheetByIdResponse response, List<PayRequest> payRequests) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(payRequests, "payRequests");
        return new PaysheetPlusPayRequests(response, payRequests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetPlusPayRequests)) {
            return false;
        }
        PaysheetPlusPayRequests paysheetPlusPayRequests = (PaysheetPlusPayRequests) other;
        return Intrinsics.areEqual(this.response, paysheetPlusPayRequests.response) && Intrinsics.areEqual(this.payRequests, paysheetPlusPayRequests.payRequests);
    }

    public int hashCode() {
        return (this.response.hashCode() * 31) + this.payRequests.hashCode();
    }

    public String toString() {
        return "PaysheetPlusPayRequests(response=" + this.response + ", payRequests=" + this.payRequests + ")";
    }

    public PaysheetPlusPayRequests(GetPaysheetByIdResponse response, List<PayRequest> payRequests) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(payRequests, "payRequests");
        this.response = response;
        this.payRequests = payRequests;
    }

    public final GetPaysheetByIdResponse getResponse() {
        return this.response;
    }

    public final List<PayRequest> getPayRequests() {
        return this.payRequests;
    }
}
