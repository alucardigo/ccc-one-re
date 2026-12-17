package com.cccis.cccone.views.myPay.dashboard.myDocuments;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.cccone.views.myPay.shared.MyPayWebLinkViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyDocumentsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentItemViewModel;", "Lcom/cccis/cccone/views/myPay/shared/MyPayWebLinkViewModel;", LinkHeader.Parameters.Title, "", "type", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MyDocumentItemViewModel extends MyPayWebLinkViewModel {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyDocumentItemViewModel(String title, MyPayCheckComponentType type, IHRPayrollManagementService payrollService, AppViewModel appVM) {
        super(title, type, payrollService, appVM);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
    }
}
