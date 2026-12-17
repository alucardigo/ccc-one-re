package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContext;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayChangeRequestTypeFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestTypeFactory;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/IPayChangeRequestTypeFactory;", "context", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "payType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "<init>", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "getContext", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "setContext", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;)V", "getPayType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "setPayType", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "getTypes", "", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestTypeFactory implements IPayChangeRequestTypeFactory {
    public static final int $stable = 8;
    private MyPayDashboardContext context;
    private PaysheetWageType payType;

    public PayChangeRequestTypeFactory(MyPayDashboardContext context, PaysheetWageType payType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payType, "payType");
        this.context = context;
        this.payType = payType;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.IPayChangeRequestTypeFactory
    public MyPayDashboardContext getContext() {
        return this.context;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.IPayChangeRequestTypeFactory
    public void setContext(MyPayDashboardContext myPayDashboardContext) {
        Intrinsics.checkNotNullParameter(myPayDashboardContext, "<set-?>");
        this.context = myPayDashboardContext;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.IPayChangeRequestTypeFactory
    public PaysheetWageType getPayType() {
        return this.payType;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.IPayChangeRequestTypeFactory
    public void setPayType(PaysheetWageType paysheetWageType) {
        Intrinsics.checkNotNullParameter(paysheetWageType, "<set-?>");
        this.payType = paysheetWageType;
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.IPayChangeRequestTypeFactory
    public List<PaychangeRequestType> getTypes() {
        if (getContext().getHasPayWF() && getContext().getHasHRPay()) {
            List<PaychangeRequestType> listMutableListOf = CollectionsKt.mutableListOf(PaychangeRequestType.ADVANCE, PaychangeRequestType.BONUS_ADJUSTMENT, PaychangeRequestType.COMMISSION_ADJUSTMENT, PaychangeRequestType.PTO, PaychangeRequestType.STO);
            if (getPayType().toPayType() == PaysheetWageType.FlatRate) {
                listMutableListOf.addAll(3, CollectionsKt.mutableListOf(PaychangeRequestType.MISSING_LABOR, PaychangeRequestType.PAY_ADJUSTMENT));
            }
            return listMutableListOf;
        }
        List<PaychangeRequestType> listMutableListOf2 = CollectionsKt.mutableListOf(PaychangeRequestType.ADVANCE, PaychangeRequestType.BONUS_ADJUSTMENT);
        if (getPayType().toPayType() == PaysheetWageType.FlatRate) {
            listMutableListOf2.addAll(0, CollectionsKt.mutableListOf(PaychangeRequestType.PAY_ADJUSTMENT, PaychangeRequestType.MISSING_LABOR));
        }
        return listMutableListOf2;
    }
}
