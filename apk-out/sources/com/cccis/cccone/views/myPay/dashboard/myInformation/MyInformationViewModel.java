package com.cccis.cccone.views.myPay.dashboard.myInformation;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.cccone.views.myPay.util.MyPayUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyInformationViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010$\u001a\u00020\u00002\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&J\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001b¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "socialSecurity", "Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;", "taxWithholdings", "payPreference", "contractorInfo", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;)V", "getAppVM", "()Lcom/cccis/cccone/app/AppViewModel;", "getSocialSecurity", "()Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;", "getTaxWithholdings", "getPayPreference", "getContractorInfo", "hasSSNPermission", "", "getHasSSNPermission", "()Z", "setHasSSNPermission", "(Z)V", "hasTaxWithholdingPermission", "getHasTaxWithholdingPermission", "setHasTaxWithholdingPermission", "hasPayPreferencePermission", "getHasPayPreferencePermission", "setHasPayPreferencePermission", "isContractor", "setContractor", "processExceptions", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "trackAnalytics", "", LinkHeader.Parameters.Title, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyInformationViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appVM;
    private final MyInformationItemViewModel contractorInfo;
    private boolean hasPayPreferencePermission;
    private boolean hasSSNPermission;
    private boolean hasTaxWithholdingPermission;
    private boolean isContractor;
    private final MyInformationItemViewModel payPreference;
    private final IHRPayrollManagementService payrollService;
    private final MyInformationItemViewModel socialSecurity;
    private final MyInformationItemViewModel taxWithholdings;

    public MyInformationViewModel(AppViewModel appVM, IHRPayrollManagementService payrollService, IAnalyticsService analyticsService, MyInformationItemViewModel socialSecurity, MyInformationItemViewModel taxWithholdings, MyInformationItemViewModel payPreference, MyInformationItemViewModel contractorInfo) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(socialSecurity, "socialSecurity");
        Intrinsics.checkNotNullParameter(taxWithholdings, "taxWithholdings");
        Intrinsics.checkNotNullParameter(payPreference, "payPreference");
        Intrinsics.checkNotNullParameter(contractorInfo, "contractorInfo");
        this.appVM = appVM;
        this.payrollService = payrollService;
        this.analyticsService = analyticsService;
        this.socialSecurity = socialSecurity;
        this.taxWithholdings = taxWithholdings;
        this.payPreference = payPreference;
        this.contractorInfo = contractorInfo;
        this.hasSSNPermission = appVM.getUser().hasPermission(PermissionCodes.editSocialSecurityNumber);
        this.hasTaxWithholdingPermission = appVM.getUser().hasPermission(PermissionCodes.editTaxWithholdings);
        this.hasPayPreferencePermission = appVM.getUser().hasPermission(PermissionCodes.editMyPayPreferences);
        this.isContractor = appVM.isUserContractor();
    }

    public final AppViewModel getAppVM() {
        return this.appVM;
    }

    public /* synthetic */ MyInformationViewModel(AppViewModel appViewModel, IHRPayrollManagementService iHRPayrollManagementService, IAnalyticsService iAnalyticsService, MyInformationItemViewModel myInformationItemViewModel, MyInformationItemViewModel myInformationItemViewModel2, MyInformationItemViewModel myInformationItemViewModel3, MyInformationItemViewModel myInformationItemViewModel4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appViewModel, iHRPayrollManagementService, iAnalyticsService, (i & 8) != 0 ? new MyInformationItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.SSN), MyPayCheckComponentType.SSN, iHRPayrollManagementService, appViewModel) : myInformationItemViewModel, (i & 16) != 0 ? new MyInformationItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.TaxWitholdings), MyPayCheckComponentType.TaxWitholdings, iHRPayrollManagementService, appViewModel) : myInformationItemViewModel2, (i & 32) != 0 ? new MyInformationItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.PayPreference), MyPayCheckComponentType.PayPreference, iHRPayrollManagementService, appViewModel) : myInformationItemViewModel3, (i & 64) != 0 ? new MyInformationItemViewModel(MyPayCheckComponentType.INSTANCE.toName(MyPayCheckComponentType.ContractorSetup), MyPayCheckComponentType.ContractorSetup, iHRPayrollManagementService, appViewModel) : myInformationItemViewModel4);
    }

    public final MyInformationItemViewModel getSocialSecurity() {
        return this.socialSecurity;
    }

    public final MyInformationItemViewModel getTaxWithholdings() {
        return this.taxWithholdings;
    }

    public final MyInformationItemViewModel getPayPreference() {
        return this.payPreference;
    }

    public final MyInformationItemViewModel getContractorInfo() {
        return this.contractorInfo;
    }

    public final boolean getHasSSNPermission() {
        return this.hasSSNPermission;
    }

    public final void setHasSSNPermission(boolean z) {
        this.hasSSNPermission = z;
    }

    public final boolean getHasTaxWithholdingPermission() {
        return this.hasTaxWithholdingPermission;
    }

    public final void setHasTaxWithholdingPermission(boolean z) {
        this.hasTaxWithholdingPermission = z;
    }

    public final boolean getHasPayPreferencePermission() {
        return this.hasPayPreferencePermission;
    }

    public final void setHasPayPreferencePermission(boolean z) {
        this.hasPayPreferencePermission = z;
    }

    /* JADX INFO: renamed from: isContractor, reason: from getter */
    public final boolean getIsContractor() {
        return this.isContractor;
    }

    public final void setContractor(boolean z) {
        this.isContractor = z;
    }

    public final MyInformationViewModel processExceptions(List<EmployeeOnboardStatus> exceptions) {
        List<EmployeeOnboardStatus> list = exceptions;
        if (list != null && !list.isEmpty()) {
            boolean zExceptionExists = MyPayUtil.INSTANCE.exceptionExists("SSN", this.appVM.getWorkerId(), exceptions);
            boolean zExceptionExists2 = MyPayUtil.INSTANCE.exceptionExists("Withholdings", this.appVM.getWorkerId(), exceptions);
            boolean zExceptionExists3 = MyPayUtil.INSTANCE.exceptionExists("PaymentMethod", this.appVM.getWorkerId(), exceptions);
            boolean zExceptionExists4 = MyPayUtil.INSTANCE.exceptionExists("ContractorType", this.appVM.getWorkerId(), exceptions);
            this.socialSecurity.setMissingInfo(zExceptionExists);
            this.taxWithholdings.setMissingInfo(zExceptionExists2);
            this.payPreference.setMissingInfo(zExceptionExists3);
            this.contractorInfo.setMissingInfo(zExceptionExists4);
        }
        return this;
    }

    public final void trackAnalytics(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        String lowerCase = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) NotificationCompat.CATEGORY_SOCIAL, false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_VIEW_SSN, null);
            return;
        }
        String lowerCase2 = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) FirebaseAnalytics.Param.TAX, false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_TAX_WITHOLDINGS, null);
            return;
        }
        String lowerCase3 = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) "pay", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_PAY_PREFERENCE, null);
            return;
        }
        String lowerCase4 = title.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) "contractor", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_CONTRACTOR_SETUP, null);
        }
    }
}
