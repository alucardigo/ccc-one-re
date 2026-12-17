package com.cccis.cccone.views.myPay.dashboard.myInformation;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.cccone.views.myPay.shared.MyPayWebLinkViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyInformationViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R$\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;", "Lcom/cccis/cccone/views/myPay/shared/MyPayWebLinkViewModel;", LinkHeader.Parameters.Title, "", "type", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "_isMissingInfoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isMissingInfoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "isMissingInfo", "()Z", "setMissingInfo", "(Z)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyInformationItemViewModel extends MyPayWebLinkViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _isMissingInfoFlow;
    private boolean isMissingInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyInformationItemViewModel(String title, MyPayCheckComponentType type, IHRPayrollManagementService payrollService, AppViewModel appVM) {
        super(title, type, payrollService, appVM);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        this._isMissingInfoFlow = StateFlowKt.MutableStateFlow(false);
    }

    public final StateFlow<Boolean> isMissingInfoFlow() {
        return this._isMissingInfoFlow;
    }

    /* JADX INFO: renamed from: isMissingInfo, reason: from getter */
    public final boolean getIsMissingInfo() {
        return this.isMissingInfo;
    }

    public final void setMissingInfo(boolean z) {
        this.isMissingInfo = z;
        this._isMissingInfoFlow.setValue(Boolean.valueOf(z));
    }
}
