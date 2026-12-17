package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.p002domainobjects.payroll.CoreEmployeePayroll;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayroll;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayCardFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007Jz\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0082\u0001\u0010\"\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardFactory;", "", "<init>", "()V", "createEmptyPayCard", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/EmptyPayCardViewModel;", "isHRPayOnly", "", "createCorePayCard", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardViewModel;", "hasHRPay", "isRealtime", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "payPeriodStatus", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayPeriodStatus;", "isContractor", "isCurrent", "payroll", "Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "payDay", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "createHRPayCard", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "hrPayrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "corePayrollService", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayCardFactory {
    public static final int $stable = 0;
    public static final PayCardFactory INSTANCE = new PayCardFactory();

    private PayCardFactory() {
    }

    public final EmptyPayCardViewModel createEmptyPayCard(boolean isHRPayOnly) {
        return new EmptyPayCardViewModel("LAST PAY PERIOD", isHRPayOnly ? "No paystubs available yet." : "No paysheets available yet.");
    }

    public final PayCardViewModel createCorePayCard(boolean hasHRPay, boolean isRealtime, PayCardStatus status, PayPeriodStatus payPeriodStatus, boolean isContractor, boolean isCurrent, CoreEmployeePayroll payroll, String payDay, AppViewModel appViewModel, ApplicationDialog appDialog, IAnalyticsService analyticsService, IAndroidPendoService pendoService, ICorePayrollManagementService payrollService, PaysheetCache paysheetCache) {
        PayCardValuesViewModel payCardValuesViewModel;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(payPeriodStatus, "payPeriodStatus");
        Intrinsics.checkNotNullParameter(payroll, "payroll");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(paysheetCache, "paysheetCache");
        if (!isRealtime && (isRealtime || status == PayCardStatus.Pending)) {
            payCardValuesViewModel = null;
        } else if (isContractor) {
            payCardValuesViewModel = new ContractorPayCardValues(payroll);
        } else {
            payCardValuesViewModel = new PayCardValuesViewModel(payroll);
        }
        return new PayCardViewModel(isCurrent ? "CURRENT PAY PERIOD" : "LAST PAY PERIOD", PayCardContentViewModel.INSTANCE.fromCorePayroll(payroll, status, payDay, payCardValuesViewModel, new PaysheetCardAction(status, payPeriodStatus, isRealtime, hasHRPay, payroll.getPaysheetId(), appViewModel, appDialog, analyticsService, pendoService, payrollService, paysheetCache)));
    }

    public final PayCardViewModel createHRPayCard(boolean hasHRPay, boolean isRealtime, PayCardStatus status, PayPeriodStatus payPeriodStatus, boolean isContractor, boolean isCurrent, HREmployeePayroll payroll, AppViewModel appViewModel, IHRPayrollManagementService hrPayrollService, SecureFileSystemCache<?> fsCache, ApplicationDialog appDialog, IAnalyticsService analyticsService, IAndroidPendoService pendoService, ICorePayrollManagementService corePayrollService, PaysheetCache paysheetCache) {
        PayCardValuesViewModel payCardValuesViewModel;
        PayCardStatus payCardStatus;
        PaystubCardAction paystubCardAction;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(payPeriodStatus, "payPeriodStatus");
        Intrinsics.checkNotNullParameter(payroll, "payroll");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(hrPayrollService, "hrPayrollService");
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(corePayrollService, "corePayrollService");
        Intrinsics.checkNotNullParameter(paysheetCache, "paysheetCache");
        if (isContractor) {
            payCardValuesViewModel = new ContractorPayCardValues(payroll);
        } else {
            payCardValuesViewModel = new PayCardValuesViewModel(payroll);
        }
        IPayCardValues iPayCardValues = payCardValuesViewModel;
        if (status == PayCardStatus.Paid || status == PayCardStatus.Processing) {
            payCardStatus = status;
            paystubCardAction = new PaystubCardAction(isContractor, payroll.getPayPeriodId(), appViewModel, hrPayrollService, fsCache, appDialog, analyticsService);
        } else {
            payCardStatus = status;
            paystubCardAction = new PaysheetCardAction(status, payPeriodStatus, isRealtime, hasHRPay, payroll.getPaysheetId(), appViewModel, appDialog, analyticsService, pendoService, corePayrollService, paysheetCache);
        }
        return new PayCardViewModel(isCurrent ? "CURRENT PAY PERIOD" : "LAST PAY PERIOD", PayCardContentViewModel.INSTANCE.fromHRPayroll(payroll, payCardStatus, iPayCardValues, paystubCardAction));
    }
}
