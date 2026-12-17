package com.cccis.cccone.views.myPay.paySheet.paysheetView.requests;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetBase;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PaychangeRequestType;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowViewModelBase;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayRequestRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#H¦@¢\u0006\u0002\u0010$R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u0018X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/PayRequestRowViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;", "isPayRequestEnabled", "", "request", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "paysheet", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "hasHRPay", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "paysheetType", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "<init>", "(ZLcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;ZLcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;)V", "getPaysheet", "()Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "getHasHRPay", "()Z", "getPaysheetType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetWageType;", "assignedHours", "", "getAssignedHours", "()Ljava/lang/String;", "paidHours", "getPaidHours", "unpaidHours", "getUnpaidHours", "isHoursViewVisible", "trackOtherPayRequestHistoryEvent", "", "onViewPayHistory", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PayRequestRowViewModel extends PaysheetRowViewModelBase {
    public static final int $stable = 8;
    private final String assignedHours;
    private final boolean hasHRPay;
    private final boolean isHoursViewVisible;
    private final String paidHours;
    private final PaysheetBase paysheet;
    private final PaysheetWageType paysheetType;
    private final String unpaidHours;

    public abstract Object onViewPayHistory(Continuation<? super PaysheetPayHistoryViewModel> continuation);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayRequestRowViewModel(boolean z, PayRequest request, PaysheetBase paysheet, boolean z2, ApplicationDialog appDialog, IAnalyticsService analyticsService, PaysheetWageType paysheetType) {
        super(z, appDialog, analyticsService, null, null, 24, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(paysheet, "paysheet");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(paysheetType, "paysheetType");
        this.paysheet = paysheet;
        this.hasHRPay = z2;
        this.paysheetType = paysheetType;
        this.assignedHours = "--";
        this.paidHours = "--";
        this.unpaidHours = "--";
        boolean zAreEqual = Intrinsics.areEqual(request.getPayRequestType(), "MissingLabor");
        this.isHoursViewVisible = zAreEqual;
        setPayRequest(request);
        PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(request.getPayRequestType());
        String displayName = (paychangeRequestTypeCreate == null || (displayName = paychangeRequestTypeCreate.getDisplayName()) == null) ? "" : displayName;
        if (zAreEqual) {
            String laborAccountName = request.getLaborAccountName();
            displayName = displayName + " - " + (laborAccountName != null ? laborAccountName : "");
        }
        setTitle(displayName);
    }

    protected final PaysheetBase getPaysheet() {
        return this.paysheet;
    }

    protected final boolean getHasHRPay() {
        return this.hasHRPay;
    }

    public final PaysheetWageType getPaysheetType() {
        return this.paysheetType;
    }

    public final String getAssignedHours() {
        return this.assignedHours;
    }

    public final String getPaidHours() {
        return this.paidHours;
    }

    public final String getUnpaidHours() {
        return this.unpaidHours;
    }

    public final void trackOtherPayRequestHistoryEvent() {
        getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAYREQUEST_HISTORY, this.paysheetType.toAnalyticLabel());
    }
}
