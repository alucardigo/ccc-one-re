package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContext;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PayChangeRequestTypeFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/IPayChangeRequestTypeFactory;", "", "context", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "getContext", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "setContext", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;)V", "payType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "getPayType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "setPayType", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "getTypes", "", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PaychangeRequestType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPayChangeRequestTypeFactory {
    MyPayDashboardContext getContext();

    PaysheetWageType getPayType();

    List<PaychangeRequestType> getTypes();

    void setContext(MyPayDashboardContext myPayDashboardContext);

    void setPayType(PaysheetWageType paysheetWageType);
}
