package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020(H\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\"\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaysheetCardAction;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;", "payPeriodStatus", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayPeriodStatus;", "isRealtime", "", "hasHRPay", "paysheetId", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "<init>", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardStatus;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayPeriodStatus;ZZJLcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;)V", "getHasHRPay", "()Z", "getPaysheetId", "()J", "actionDescription", "", "getActionDescription", "()Ljava/lang/String;", "isPaysheet", "isPayRequestEnabled", "onAction", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetCardAction implements IPayCardAction {
    public static final int $stable = 8;
    private final String actionDescription;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private final boolean hasHRPay;
    private final boolean isPayRequestEnabled;
    private final boolean isPaysheet;
    private final ICorePayrollManagementService payrollService;
    private final PaysheetCache paysheetCache;
    private final long paysheetId;
    private final IAndroidPendoService pendoService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction$onAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetAction.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction", f = "PaysheetAction.kt", i = {1, 2, 2}, l = {54, 59, 61}, m = "onAction", n = {"paysheetResponse", "paysheetResponse", "payRequests"}, nl = {59, 58, 67}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaysheetCardAction.this.onAction(this);
        }
    }

    public PaysheetCardAction(PayCardStatus status, PayPeriodStatus payPeriodStatus, boolean z, boolean z2, long j, AppViewModel appViewModel, ApplicationDialog appDialog, IAnalyticsService analyticsService, IAndroidPendoService pendoService, ICorePayrollManagementService payrollService, PaysheetCache paysheetCache) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(payPeriodStatus, "payPeriodStatus");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(paysheetCache, "paysheetCache");
        this.hasHRPay = z2;
        this.paysheetId = j;
        this.appViewModel = appViewModel;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        this.pendoService = pendoService;
        this.payrollService = payrollService;
        this.paysheetCache = paysheetCache;
        if (status == PayCardStatus.Pending && !z) {
            this.actionDescription = "VIEW WORKSHEET";
            this.isPaysheet = false;
        } else {
            this.actionDescription = "VIEW PAYSHEET";
            this.isPaysheet = true;
        }
        this.isPayRequestEnabled = payPeriodStatus == PayPeriodStatus.Unused || payPeriodStatus == PayPeriodStatus.Pending;
    }

    public final boolean getHasHRPay() {
        return this.hasHRPay;
    }

    public final long getPaysheetId() {
        return this.paysheetId;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    public String getActionDescription() {
        return this.actionDescription;
    }

    /* JADX INFO: renamed from: isPaysheet, reason: from getter */
    public final boolean getIsPaysheet() {
        return this.isPaysheet;
    }

    /* JADX INFO: renamed from: isPayRequestEnabled, reason: from getter */
    public final boolean getIsPayRequestEnabled() {
        return this.isPayRequestEnabled;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
    
        if (r2.savePaysheetAndPayRequests(r1, r12, r3, r6) == r0) goto L34;
     */
    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onAction(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Exception {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r12
            com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction$onAction$1 r0 = (com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction$onAction$1 r0 = new com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction$onAction$1
            r0.<init>(r12)
        L19:
            r6 = r0
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 3
            r2 = 1
            r8 = 2
            r9 = 0
            if (r1 == 0) goto L52
            if (r1 == r2) goto L4b
            if (r1 == r8) goto L43
            if (r1 != r7) goto L3b
            java.lang.Object r0 = r6.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r6.L$0
            com.cccis.cccone.domainobjects.payroll.GetPaysheetByIdResponse r0 = (com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L4f
            goto La7
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            java.lang.Object r1 = r6.L$0
            com.cccis.cccone.domainobjects.payroll.GetPaysheetByIdResponse r1 = (com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L4f
            goto L8b
        L4b:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L4f
            goto L71
        L4f:
            r0 = move-exception
            r12 = r0
            goto Laa
        L52:
            kotlin.ResultKt.throwOnFailure(r12)
            com.cccis.cccone.app.pendo.IAndroidPendoService r12 = r11.pendoService     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = "View-paysheet-button"
            com.cccis.cccone.app.pendo.IAndroidPendoService.track$default(r12, r1, r9, r8, r9)     // Catch: java.lang.Exception -> L4f
            com.cccis.cccone.services.payroll.ICorePayrollManagementService r1 = r11.payrollService     // Catch: java.lang.Exception -> L4f
            com.cccis.cccone.app.AppViewModel r12 = r11.appViewModel     // Catch: java.lang.Exception -> L4f
            long r3 = r12.getUserId()     // Catch: java.lang.Exception -> L4f
            r12 = r2
            r2 = r3
            long r4 = r11.paysheetId     // Catch: java.lang.Exception -> L4f
            r6.label = r12     // Catch: java.lang.Exception -> L4f
            java.lang.Object r12 = r1.getPaysheet(r2, r4, r6)     // Catch: java.lang.Exception -> L4f
            if (r12 != r0) goto L71
            goto La6
        L71:
            com.cccis.cccone.domainobjects.payroll.GetPaysheetByIdResponse r12 = (com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse) r12     // Catch: java.lang.Exception -> L4f
            com.cccis.cccone.services.payroll.ICorePayrollManagementService r1 = r11.payrollService     // Catch: java.lang.Exception -> L4f
            long r2 = r11.paysheetId     // Catch: java.lang.Exception -> L4f
            com.cccis.cccone.app.AppViewModel r4 = r11.appViewModel     // Catch: java.lang.Exception -> L4f
            long r4 = r4.getUserId()     // Catch: java.lang.Exception -> L4f
            r6.L$0 = r12     // Catch: java.lang.Exception -> L4f
            r6.label = r8     // Catch: java.lang.Exception -> L4f
            java.lang.Object r1 = r1.getPayRequests(r2, r4, r6)     // Catch: java.lang.Exception -> L4f
            if (r1 != r0) goto L88
            goto La6
        L88:
            r10 = r1
            r1 = r12
            r12 = r10
        L8b:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Exception -> L4f
            com.cccis.cccone.views.myPay.paySheet.PaysheetCache r2 = r11.paysheetCache     // Catch: java.lang.Exception -> L4f
            long r3 = r11.paysheetId     // Catch: java.lang.Exception -> L4f
            int r3 = (int) r3     // Catch: java.lang.Exception -> L4f
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L4f
            r6.L$0 = r4     // Catch: java.lang.Exception -> L4f
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Exception -> L4f
            r6.L$1 = r4     // Catch: java.lang.Exception -> L4f
            r6.label = r7     // Catch: java.lang.Exception -> L4f
            java.lang.Object r11 = r2.savePaysheetAndPayRequests(r1, r12, r3, r6)     // Catch: java.lang.Exception -> L4f
            if (r11 != r0) goto La7
        La6:
            return r0
        La7:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Laa:
            boolean r0 = r12 instanceof com.cccis.cccone.services.payroll.PayrollManagementServiceError.GetPaysheetError
            java.lang.String r1 = "Pay"
            if (r0 == 0) goto Lb7
            com.cccis.framework.core.common.analytics.IAnalyticsService r0 = r11.analyticsService
            java.lang.String r2 = "mp_error_paysheet"
            r0.mo11317trackEvent(r1, r2, r9)
        Lb7:
            boolean r0 = r12 instanceof com.cccis.cccone.services.payroll.PayrollManagementServiceError.GetPayRequestsError
            if (r0 == 0) goto Lc2
            com.cccis.framework.core.common.analytics.IAnalyticsService r11 = r11.analyticsService
            java.lang.String r0 = "mp_error_pr"
            r11.mo11317trackEvent(r1, r0, r9)
        Lc2:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction.onAction(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction
    public void onError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        String str = this.isPaysheet ? "Paysheet" : "Worksheet";
        this.appDialog.displayError(error, "Unable to download ".concat(str), "Download " + str + " failed");
    }
}
