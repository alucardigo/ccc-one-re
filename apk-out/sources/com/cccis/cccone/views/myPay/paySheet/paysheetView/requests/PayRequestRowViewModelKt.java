package com.cccis.cccone.views.myPay.paySheet.paysheetView.requests;

import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayRequestRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"hasResponse", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "getHasResponse", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;)Z", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayRequestRowViewModelKt {
    public static final boolean getHasResponse(PayRequest payRequest) {
        Intrinsics.checkNotNullParameter(payRequest, "<this>");
        return PayRequestStatus.INSTANCE.create(payRequest.getPayRequestStatus()) != PayRequestStatus.PENDING;
    }
}
