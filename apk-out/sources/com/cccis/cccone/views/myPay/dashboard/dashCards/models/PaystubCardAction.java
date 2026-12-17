package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PaystubAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaystubCardAction;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "isContractor", "", "payPeriodId", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(ZILcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "actionDescription", "", "getActionDescription", "()Ljava/lang/String;", "_paystubData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaystubData;", "paystubData", "Lkotlinx/coroutines/flow/StateFlow;", "getPaystubData", "()Lkotlinx/coroutines/flow/StateFlow;", "onAction", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaystubCardAction implements IPayCardAction {
    public static final int $stable = 8;
    private final MutableStateFlow<PaystubData> _paystubData;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private final SecureFileSystemCache<?> fsCache;
    private final boolean isContractor;
    private final int payPeriodId;
    private final IHRPayrollManagementService payrollService;
    private final StateFlow<PaystubData> paystubData;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaystubCardAction$onAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaystubAction.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaystubCardAction", f = "PaystubAction.kt", i = {}, l = {44}, m = "onAction", n = {}, nl = {45}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaystubCardAction.this.onAction(this);
        }
    }

    public PaystubCardAction(boolean z, int i, AppViewModel appViewModel, IHRPayrollManagementService payrollService, SecureFileSystemCache<?> fsCache, ApplicationDialog appDialog, IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.isContractor = z;
        this.payPeriodId = i;
        this.appViewModel = appViewModel;
        this.payrollService = payrollService;
        this.fsCache = fsCache;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        MutableStateFlow<PaystubData> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._paystubData = MutableStateFlow;
        this.paystubData = MutableStateFlow;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    public String getActionDescription() {
        return "VIEW PAYSTUB";
    }

    public final StateFlow<PaystubData> getPaystubData() {
        return this.paystubData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    public Object onAction(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object paystub = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(paystub);
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_VIEW_PAYSTUB, this.isContractor ? "contractor" : null);
            IHRPayrollManagementService iHRPayrollManagementService = this.payrollService;
            int i2 = this.appViewModel.getRepairer().id;
            int workerId = this.appViewModel.getWorkerId();
            int i3 = this.payPeriodId;
            anonymousClass1.label = 1;
            paystub = iHRPayrollManagementService.getPaystub(i2, workerId, i3, anonymousClass1);
            if (paystub == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(paystub);
        }
        byte[] bArr = (byte[]) paystub;
        if (bArr != null) {
            PaystubData paystubData = new PaystubData(null, 1, null);
            SecureFileSystemCache<?> secureFileSystemCache = this.fsCache;
            Intrinsics.checkNotNull(secureFileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.SecureFileSystemCache<kotlin.ByteArray>");
            secureFileSystemCache.put(paystubData.getId(), bArr);
            this._paystubData.setValue(paystubData);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    public void onError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.appDialog.displayError(error, "Unable to download latest paystub", "Download Paystub failed");
    }
}
