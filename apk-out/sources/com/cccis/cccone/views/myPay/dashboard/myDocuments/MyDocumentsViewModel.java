package com.cccis.cccone.views.myPay.dashboard.myDocuments;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyDocumentsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001bJ\u0012\u0010\u001f\u001a\u00020\u001b2\n\u0010 \u001a\u00060!j\u0002`\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentsViewModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "payHistory", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentItemViewModel;", "taxDocuments", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentItemViewModel;Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentItemViewModel;)V", "getAppVM", "()Lcom/cccis/cccone/app/AppViewModel;", "getPayrollService", "()Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "getPayHistory", "()Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentItemViewModel;", "getTaxDocuments", "trackAnalyticsForDocuments", "", LinkHeader.Parameters.Title, "", "trackContractorHistoryEvent", "onLoadContractorPayHistoryError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyDocumentsViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appVM;
    private final MyDocumentItemViewModel payHistory;
    private final IHRPayrollManagementService payrollService;
    private final MyDocumentItemViewModel taxDocuments;

    public MyDocumentsViewModel(AppViewModel appVM, IHRPayrollManagementService payrollService, IAnalyticsService analyticsService, ApplicationDialog appDialog, MyDocumentItemViewModel payHistory, MyDocumentItemViewModel taxDocuments) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(payHistory, "payHistory");
        Intrinsics.checkNotNullParameter(taxDocuments, "taxDocuments");
        this.appVM = appVM;
        this.payrollService = payrollService;
        this.analyticsService = analyticsService;
        this.appDialog = appDialog;
        this.payHistory = payHistory;
        this.taxDocuments = taxDocuments;
    }

    public final AppViewModel getAppVM() {
        return this.appVM;
    }

    public final IHRPayrollManagementService getPayrollService() {
        return this.payrollService;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final ApplicationDialog getAppDialog() {
        return this.appDialog;
    }

    public /* synthetic */ MyDocumentsViewModel(AppViewModel appViewModel, IHRPayrollManagementService iHRPayrollManagementService, IAnalyticsService iAnalyticsService, ApplicationDialog applicationDialog, MyDocumentItemViewModel myDocumentItemViewModel, MyDocumentItemViewModel myDocumentItemViewModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            if (appViewModel.isUserContractor()) {
                myDocumentItemViewModel = new ContractorPayHistoryItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.PayHistory), MyPayCheckComponentType.PayHistory, iHRPayrollManagementService, appViewModel);
            } else {
                myDocumentItemViewModel = new MyDocumentItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.PayHistory), MyPayCheckComponentType.PayHistory, iHRPayrollManagementService, appViewModel);
            }
        }
        this(appViewModel, iHRPayrollManagementService, iAnalyticsService, applicationDialog, myDocumentItemViewModel, (i & 32) != 0 ? new MyDocumentItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.TaxDocuments), MyPayCheckComponentType.TaxDocuments, iHRPayrollManagementService, appViewModel) : myDocumentItemViewModel2);
    }

    public final MyDocumentItemViewModel getPayHistory() {
        return this.payHistory;
    }

    public final MyDocumentItemViewModel getTaxDocuments() {
        return this.taxDocuments;
    }

    public final void trackAnalyticsForDocuments(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        String str = this.appVM.isUserContractor() ? "contractor" : null;
        String lowerCase = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) FirebaseAnalytics.Param.TAX, false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_TAX_DOCUMENTS, str);
            return;
        }
        String lowerCase2 = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "pay", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_PAY_HISTORY, str);
        }
    }

    public final void trackContractorHistoryEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_PAY_HISTORY, "contractor");
    }

    public final void onLoadContractorPayHistoryError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.appDialog.displayError(ex, "Unable to load pay history", "Pay History");
    }
}
