package com.cccis.cccone.views.myPay.shared;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayWebLinkViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/myPay/shared/MyPayWebLinkViewModel;", "", LinkHeader.Parameters.Title, "", "type", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "getTitle", "()Ljava/lang/String;", "getType", "()Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "getPayrollService", "()Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "getAppVM", "()Lcom/cccis/cccone/app/AppViewModel;", "privacyPolicyText", "getPrivacyPolicyText", "getClearComponentUrl", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MyPayWebLinkViewModel {
    public static final int $stable = 8;
    private final AppViewModel appVM;
    private final IHRPayrollManagementService payrollService;
    private final String title;
    private final MyPayCheckComponentType type;

    /* JADX INFO: compiled from: MyPayWebLinkViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MyPayCheckComponentType.values().length];
            try {
                iArr[MyPayCheckComponentType.SSN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MyPayCheckComponentType.TaxWitholdings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MyPayCheckComponentType.PayPreference.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MyPayCheckComponentType.PayHistory.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MyPayCheckComponentType.TaxDocuments.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MyPayCheckComponentType.ContractorSetup.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MyPayWebLinkViewModel(String title, MyPayCheckComponentType type, IHRPayrollManagementService payrollService, AppViewModel appVM) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        this.title = title;
        this.type = type;
        this.payrollService = payrollService;
        this.appVM = appVM;
    }

    public final String getTitle() {
        return this.title;
    }

    public final MyPayCheckComponentType getType() {
        return this.type;
    }

    public final IHRPayrollManagementService getPayrollService() {
        return this.payrollService;
    }

    public final AppViewModel getAppVM() {
        return this.appVM;
    }

    public final String getPrivacyPolicyText() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
                return "CCC does not collect, receive, or process the Social Security Number you provide to Check. We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC’s privacy policy may not be the same as those described in Check’s Privacy Policy.";
            case 2:
                return "CCC does not collect, receive, or process the tax withholdings you provide to Check. We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC’s privacy policy may not be the same as those described in Check’s Privacy Policy.";
            case 3:
                return "CCC does not collect, receive, or process the bank account information you provide to Check. We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC’s privacy policy may not be the same as those described in Check’s Privacy Policy.";
            case 4:
                return "CCC does not retain your paystub history with Check.  We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC's privacy policy may not be the same as those described in Check's Privacy Policy.";
            case 5:
                return "CCC does not retain tax documents filed for you by Check. We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC’s privacy policy may not be the same as those described in Check’s Privacy Policy.";
            case 6:
                return "CCC does not collect, receive, or process personal information you provide to Check. We offer this connection for your convenience, but please be aware that the privacy notices and practices described in CCC’s privacy policy may not be the same as those described in Check’s Privacy Policy.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Object getClearComponentUrl(Continuation<? super String> continuation) {
        switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1:
                return this.payrollService.getSsnURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            case 2:
                return this.payrollService.getTaxWithholdingsURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            case 3:
                return this.payrollService.getPayPreferencesURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            case 4:
                return this.payrollService.getPayHistoryURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            case 5:
                return this.payrollService.getTaxDocumentsURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            case 6:
                return this.payrollService.getContractorSetupURL(this.appVM.getRepairer().id, this.appVM.getWorkerId(), continuation);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
