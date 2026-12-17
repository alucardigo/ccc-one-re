package com.cccis.cccone.views.myPay.dashboard.dashCards;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.p002domainobjects.payroll.CoreEmployeePayroll;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayroll;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayCardFactory;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayCardStatus;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayCardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayPeriodStatus;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayTrackingType;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaystubCardAction;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaystubData;
import com.cccis.cccone.views.myPay.dashboard.myDocuments.MyDocumentsViewModel;
import com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewModel;
import com.cccis.cccone.views.myPay.paySheet.PaysheetCache;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.PaysheetWageType;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001_B¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u000e\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010>JB\u0010?\u001a\u00020=2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010BJ<\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0002J0\u0010K\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0002J\"\u0010L\u001a\u00020=2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\nH\u0002J\"\u0010M\u001a\u00020=2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\nH\u0002J\u0006\u0010N\u001a\u00020=J*\u0010O\u001a\u000e\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0P2\u0006\u0010S\u001a\u00020T2\u0006\u0010A\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010UJ \u0010V\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020H2\u0006\u0010A\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010WJ\u000e\u0010X\u001a\u00020=2\u0006\u0010Y\u001a\u00020ZJ\u0018\u0010[\u001a\u00020=2\u0006\u0010Y\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010^R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006`"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "hrPayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "corePayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "payTrackingType", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;", "hasHRPay", "", "hasPayWF", "allowMyPayDebug", "dashboardDelegate", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "corePayrollManagementService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;Ljava/util/List;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;ZZZLcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;)V", "getAllowMyPayDebug", "()Z", "currentPayPeriodCard", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardViewModel;", "getCurrentPayPeriodCard", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardViewModel;", "setCurrentPayPeriodCard", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardViewModel;)V", "lastPayPeriodCard", "getLastPayPeriodCard", "setLastPayPeriodCard", "myDocumentsVM", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentsViewModel;", "getMyDocumentsVM", "()Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentsViewModel;", "setMyDocumentsVM", "(Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/MyDocumentsViewModel;)V", "myInformationVM", "Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;", "getMyInformationVM", "()Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;", "setMyInformationVM", "(Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;)V", "initialize", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCards", "isContractor", "type", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;ZZZLcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHRandPayWFCards", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardViewModel;", "corePayroll", "Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "hrPayroll", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "hrPayrollAlternative", "isCurrent", "createFinalizedStatusCards", "createPayWorkflowOnlyCards", "createHRPayOnlyCards", "refreshExceptions", "loadPaySheet", "Lkotlin/Pair;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/PaysheetViewModel;", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "paySheetId", "", "(JLcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorePayroll", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onViewPaySheet", "model", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaysheetCardAction;", "onViewPayStub", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaystubCardAction;", "payDay", "", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayDashboardViewModel extends ViewModel {
    public static final int $stable = 8;
    private final boolean allowMyPayDebug;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private final ICorePayrollManagementService corePayrollManagementService;
    private final GetMyPayResponse corePayrollResponse;
    private IPayCardViewModel currentPayPeriodCard;
    private final MyPayDashboardDelegate dashboardDelegate;
    private final List<EmployeeOnboardStatus> exceptions;
    private final SecureFileSystemCache<?> fsCache;
    private final boolean hasHRPay;
    private final boolean hasPayWF;
    private final HREmployeePayrollResponse hrPayrollResponse;
    private IPayCardViewModel lastPayPeriodCard;
    private MyDocumentsViewModel myDocumentsVM;
    private MyInformationViewModel myInformationVM;
    private final PayTrackingType payTrackingType;
    private final IHRPayrollManagementService payrollService;
    private final PaysheetCache paysheetCache;
    private final IAndroidPendoService pendoService;
    private final IWorkfileService workfileService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel$createCards$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel", f = "MyPayDashboardViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {Token.YIELD_STAR}, m = "createCards", n = {"hrPayrollResponse", "corePayrollResponse", "type", "didUseCoreRecent", "$this$createCards_u24lambda_u241", "coreRecent", "hrPayUpcoming", "hasHRPay", "hasPayWF", "isContractor", "$i$a$-run-MyPayDashboardViewModel$createCards$3", "$i$a$-let-MyPayDashboardViewModel$createCards$3$1", "$i$a$-let-MyPayDashboardViewModel$createCards$3$1$1"}, nl = {170}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "Z$2", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayDashboardViewModel.this.createCards(null, null, false, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel$getCorePayroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel", f = "MyPayDashboardViewModel.kt", i = {0, 0}, l = {495}, m = "getCorePayroll", n = {"hrPayroll", "type"}, nl = {496}, s = {"L$0", "L$1"}, v = 2)
    static final class C10971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10971(Continuation<? super C10971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayDashboardViewModel.this.getCorePayroll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel", f = "MyPayDashboardViewModel.kt", i = {}, l = {90}, m = "initialize", n = {}, nl = {99}, s = {}, v = 2)
    static final class C10981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10981(Continuation<? super C10981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayDashboardViewModel.this.initialize(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel$loadPaySheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel", f = "MyPayDashboardViewModel.kt", i = {0, 0}, l = {474}, m = "loadPaySheet", n = {"type", "paySheetId"}, nl = {475}, s = {"L$0", "J$0"}, v = 2)
    static final class C10991 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10991(Continuation<? super C10991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayDashboardViewModel.this.loadPaySheet(0L, null, this);
        }
    }

    public MyPayDashboardViewModel(HREmployeePayrollResponse hREmployeePayrollResponse, GetMyPayResponse getMyPayResponse, List<EmployeeOnboardStatus> list, PayTrackingType payTrackingType, boolean z, boolean z2, boolean z3, MyPayDashboardDelegate myPayDashboardDelegate, AppViewModel appViewModel, IHRPayrollManagementService payrollService, ICorePayrollManagementService corePayrollManagementService, SecureFileSystemCache<?> fsCache, ApplicationDialog appDialog, IAnalyticsService analyticsService, IAndroidPendoService pendoService, IWorkfileService workfileService, PaysheetCache paysheetCache) {
        Intrinsics.checkNotNullParameter(payTrackingType, "payTrackingType");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(corePayrollManagementService, "corePayrollManagementService");
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(paysheetCache, "paysheetCache");
        this.hrPayrollResponse = hREmployeePayrollResponse;
        this.corePayrollResponse = getMyPayResponse;
        this.exceptions = list;
        this.payTrackingType = payTrackingType;
        this.hasHRPay = z;
        this.hasPayWF = z2;
        this.allowMyPayDebug = z3;
        this.dashboardDelegate = myPayDashboardDelegate;
        this.appViewModel = appViewModel;
        this.payrollService = payrollService;
        this.corePayrollManagementService = corePayrollManagementService;
        this.fsCache = fsCache;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        this.pendoService = pendoService;
        this.workfileService = workfileService;
        this.paysheetCache = paysheetCache;
    }

    public final boolean getAllowMyPayDebug() {
        return this.allowMyPayDebug;
    }

    public final IPayCardViewModel getCurrentPayPeriodCard() {
        return this.currentPayPeriodCard;
    }

    public final void setCurrentPayPeriodCard(IPayCardViewModel iPayCardViewModel) {
        this.currentPayPeriodCard = iPayCardViewModel;
    }

    public final IPayCardViewModel getLastPayPeriodCard() {
        return this.lastPayPeriodCard;
    }

    public final void setLastPayPeriodCard(IPayCardViewModel iPayCardViewModel) {
        this.lastPayPeriodCard = iPayCardViewModel;
    }

    public final MyDocumentsViewModel getMyDocumentsVM() {
        return this.myDocumentsVM;
    }

    public final void setMyDocumentsVM(MyDocumentsViewModel myDocumentsViewModel) {
        this.myDocumentsVM = myDocumentsViewModel;
    }

    public final MyInformationViewModel getMyInformationVM() {
        return this.myInformationVM;
    }

    public final void setMyInformationVM(MyInformationViewModel myInformationViewModel) {
        this.myInformationVM = myInformationViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object initialize(Continuation<? super Unit> continuation) {
        C10981 c10981;
        MyPayDashboardViewModel myPayDashboardViewModel;
        if (continuation instanceof C10981) {
            c10981 = (C10981) continuation;
            if ((c10981.label & Integer.MIN_VALUE) != 0) {
                c10981.label -= Integer.MIN_VALUE;
            } else {
                c10981 = new C10981(continuation);
            }
        } else {
            c10981 = new C10981(continuation);
        }
        C10981 c10982 = c10981;
        Object obj = c10982.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10982.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HREmployeePayrollResponse hREmployeePayrollResponse = this.hrPayrollResponse;
            GetMyPayResponse getMyPayResponse = this.corePayrollResponse;
            boolean z = this.hasHRPay;
            boolean z2 = this.hasPayWF;
            boolean zIsUserContractor = this.appViewModel.isUserContractor();
            PayTrackingType payTrackingType = this.payTrackingType;
            c10982.label = 1;
            myPayDashboardViewModel = this;
            if (myPayDashboardViewModel.createCards(hREmployeePayrollResponse, getMyPayResponse, z, z2, zIsUserContractor, payTrackingType, c10982) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            myPayDashboardViewModel = this;
        }
        if (myPayDashboardViewModel.hasHRPay) {
            myPayDashboardViewModel.myDocumentsVM = new MyDocumentsViewModel(myPayDashboardViewModel.appViewModel, myPayDashboardViewModel.payrollService, myPayDashboardViewModel.analyticsService, myPayDashboardViewModel.appDialog, null, null, 48, null);
            myPayDashboardViewModel.myInformationVM = new MyInformationViewModel(myPayDashboardViewModel.appViewModel, myPayDashboardViewModel.payrollService, myPayDashboardViewModel.analyticsService, null, null, null, null, 120, null).processExceptions(myPayDashboardViewModel.exceptions);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x013d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0184  */
    /* JADX WARN: Code duplicated, block: B:56:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final Object createCards(HREmployeePayrollResponse hREmployeePayrollResponse, GetMyPayResponse getMyPayResponse, boolean z, boolean z2, boolean z3, PayTrackingType payTrackingType, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.BooleanRef booleanRef;
        boolean z4;
        PayTrackingType payTrackingType2;
        boolean z5;
        boolean z6;
        HREmployeePayrollResponse hREmployeePayrollResponse2;
        CoreEmployeePayroll recent;
        HREmployeePayroll upcoming;
        HREmployeePayroll hREmployeePayroll;
        Ref.BooleanRef booleanRef2;
        MyPayDashboardViewModel myPayDashboardViewModel;
        CoreEmployeePayroll upcoming2;
        PayTrackingType payTrackingType3;
        boolean z7;
        CoreEmployeePayroll recent2;
        HREmployeePayroll recent3;
        GetMyPayResponse getMyPayResponse2 = getMyPayResponse;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object corePayroll = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(corePayroll);
            if (z && z2) {
                booleanRef = new Ref.BooleanRef();
                if (getMyPayResponse2 == null || (upcoming2 = getMyPayResponse2.getUpcoming()) == null) {
                    if (getMyPayResponse2 == null || (recent = getMyPayResponse2.getRecent()) == null || hREmployeePayrollResponse == null || (upcoming = hREmployeePayrollResponse.getUpcoming()) == null) {
                        z4 = true;
                        payTrackingType2 = payTrackingType;
                        z5 = z3;
                        z6 = z;
                        hREmployeePayrollResponse2 = hREmployeePayrollResponse;
                    } else {
                        if (recent.getPayPeriodId() == upcoming.getPayPeriodId()) {
                            this.currentPayPeriodCard = createHRandPayWFCards(recent, upcoming, null, payTrackingType, z3, true);
                            z5 = z3;
                            payTrackingType2 = payTrackingType;
                            z6 = z;
                            z4 = true;
                            hREmployeePayrollResponse2 = hREmployeePayrollResponse;
                        } else {
                            this.currentPayPeriodCard = createHRandPayWFCards(recent, null, null, payTrackingType, z3, true);
                            anonymousClass2.L$0 = hREmployeePayrollResponse;
                            anonymousClass2.L$1 = getMyPayResponse2;
                            anonymousClass2.L$2 = payTrackingType;
                            anonymousClass2.L$3 = booleanRef;
                            anonymousClass2.L$4 = this;
                            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(recent);
                            anonymousClass2.L$6 = upcoming;
                            anonymousClass2.Z$0 = z;
                            anonymousClass2.Z$1 = z2;
                            anonymousClass2.Z$2 = z3;
                            anonymousClass2.I$0 = 0;
                            anonymousClass2.I$1 = 0;
                            anonymousClass2.I$2 = 0;
                            anonymousClass2.label = 1;
                            corePayroll = getCorePayroll(upcoming, payTrackingType, anonymousClass2);
                            if (corePayroll == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            payTrackingType2 = payTrackingType;
                            z5 = z3;
                            z6 = z;
                            hREmployeePayroll = upcoming;
                            booleanRef2 = booleanRef;
                            myPayDashboardViewModel = this;
                            hREmployeePayrollResponse2 = hREmployeePayrollResponse;
                        }
                        booleanRef.element = z4;
                    }
                    z7 = z6;
                    payTrackingType3 = payTrackingType2;
                } else {
                    this.currentPayPeriodCard = createHRandPayWFCards(upcoming2, null, null, payTrackingType, z3, true);
                    z5 = z3;
                    payTrackingType3 = payTrackingType;
                    z7 = z;
                    z4 = true;
                    hREmployeePayrollResponse2 = hREmployeePayrollResponse;
                }
                if (this.lastPayPeriodCard == null) {
                    if (booleanRef.element) {
                        if (hREmployeePayrollResponse2 == null && (recent3 = hREmployeePayrollResponse2.getRecent()) != null) {
                            this.lastPayPeriodCard = PayCardFactory.INSTANCE.createHRPayCard(z7, payTrackingType3 == PayTrackingType.RealTime ? z4 : false, PayCardStatus.Paid, PayPeriodStatus.Finalized, z5, false, recent3, this.appViewModel, this.payrollService, this.fsCache, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
                        } else {
                            this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
                        }
                    } else if (getMyPayResponse2 == null && (recent2 = getMyPayResponse2.getRecent()) != null) {
                        this.lastPayPeriodCard = createHRandPayWFCards(recent2, hREmployeePayrollResponse2 != null ? hREmployeePayrollResponse2.getRecent() : null, hREmployeePayrollResponse2 != null ? hREmployeePayrollResponse2.getUpcoming() : null, payTrackingType3, z5, false);
                    } else {
                        this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
                    }
                }
            } else if (z) {
                createHRPayOnlyCards(hREmployeePayrollResponse, z3, payTrackingType);
            } else if (z2) {
                createPayWorkflowOnlyCards(getMyPayResponse2, z3, payTrackingType);
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = anonymousClass2.I$2;
        int i3 = anonymousClass2.I$1;
        int i4 = anonymousClass2.I$0;
        boolean z8 = anonymousClass2.Z$2;
        boolean z9 = anonymousClass2.Z$1;
        z6 = anonymousClass2.Z$0;
        HREmployeePayroll hREmployeePayroll2 = (HREmployeePayroll) anonymousClass2.L$6;
        MyPayDashboardViewModel myPayDashboardViewModel2 = (MyPayDashboardViewModel) anonymousClass2.L$4;
        booleanRef2 = (Ref.BooleanRef) anonymousClass2.L$3;
        PayTrackingType payTrackingType4 = (PayTrackingType) anonymousClass2.L$2;
        getMyPayResponse2 = (GetMyPayResponse) anonymousClass2.L$1;
        hREmployeePayrollResponse2 = (HREmployeePayrollResponse) anonymousClass2.L$0;
        ResultKt.throwOnFailure(corePayroll);
        z5 = z8;
        hREmployeePayroll = hREmployeePayroll2;
        myPayDashboardViewModel = myPayDashboardViewModel2;
        payTrackingType2 = payTrackingType4;
        CoreEmployeePayroll coreEmployeePayroll = (CoreEmployeePayroll) corePayroll;
        if (coreEmployeePayroll != null) {
            myPayDashboardViewModel.lastPayPeriodCard = myPayDashboardViewModel.createHRandPayWFCards(coreEmployeePayroll, hREmployeePayroll, null, payTrackingType2, z5, false);
        }
        booleanRef = booleanRef2;
        z4 = true;
        booleanRef.element = z4;
        z7 = z6;
        payTrackingType3 = payTrackingType2;
        if (this.lastPayPeriodCard == null) {
            if (booleanRef.element) {
                if (hREmployeePayrollResponse2 == null) {
                    this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
                } else {
                    this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
                }
            } else if (getMyPayResponse2 == null) {
                this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
            } else {
                this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    private final PayCardViewModel createHRandPayWFCards(CoreEmployeePayroll corePayroll, HREmployeePayroll hrPayroll, HREmployeePayroll hrPayrollAlternative, PayTrackingType type, boolean isContractor, boolean isCurrent) {
        String lowerCase;
        PayCardStatus.Companion companion = PayCardStatus.INSTANCE;
        String payPeriodStatus = corePayroll.getPayPeriodStatus();
        if (payPeriodStatus != null) {
            lowerCase = payPeriodStatus.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        PayCardStatus payCardStatusFromString = companion.fromString(lowerCase);
        if (payCardStatusFromString == PayCardStatus.Finalized) {
            if (hrPayroll != null && hrPayroll.getPayPeriodId() == corePayroll.getPayPeriodId()) {
                return createFinalizedStatusCards(corePayroll, hrPayroll, type, isContractor, isCurrent);
            }
            if (hrPayrollAlternative == null || hrPayrollAlternative.getPayPeriodId() != corePayroll.getPayPeriodId()) {
                return PayCardFactory.INSTANCE.createCorePayCard(this.hasHRPay, type == PayTrackingType.RealTime, payCardStatusFromString, PayPeriodStatus.Finalized, isContractor, isCurrent, corePayroll, (128 & 128) != 0 ? null : null, this.appViewModel, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
            }
            return createFinalizedStatusCards(corePayroll, hrPayrollAlternative, type, isContractor, isCurrent);
        }
        return PayCardFactory.INSTANCE.createCorePayCard(this.hasHRPay, type == PayTrackingType.RealTime, corePayroll.getIsApproved() ? PayCardStatus.Approved : payCardStatusFromString, PayPeriodStatus.INSTANCE.fromString(corePayroll.getPayPeriodStatus()), isContractor, isCurrent, corePayroll, (128 & 128) != 0 ? null : null, this.appViewModel, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    private final PayCardViewModel createFinalizedStatusCards(CoreEmployeePayroll corePayroll, HREmployeePayroll hrPayroll, PayTrackingType type, boolean isContractor, boolean isCurrent) {
        String lowerCase;
        PayrollStatus payrollStatusCreate = PayrollStatus.INSTANCE.create(hrPayroll.getPayrollStatus(), Double.valueOf(hrPayroll.getNetPay()));
        if (payrollStatusCreate == PayrollStatus.NONE) {
            PayCardStatus.Companion companion = PayCardStatus.INSTANCE;
            String payPeriodStatus = corePayroll.getPayPeriodStatus();
            if (payPeriodStatus != null) {
                lowerCase = payPeriodStatus.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            PayCardStatus payCardStatusFromString = companion.fromString(lowerCase);
            if (payCardStatusFromString != PayCardStatus.Finalized && corePayroll.getIsApproved()) {
                payCardStatusFromString = PayCardStatus.Approved;
            }
            return PayCardFactory.INSTANCE.createCorePayCard(this.hasHRPay, type == PayTrackingType.RealTime, payCardStatusFromString, PayPeriodStatus.Finalized, isContractor, isCurrent, corePayroll, hrPayroll.getPayDay(), this.appViewModel, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
        }
        return PayCardFactory.INSTANCE.createHRPayCard(this.hasHRPay, type == PayTrackingType.RealTime, payrollStatusCreate == PayrollStatus.PAID ? PayCardStatus.Paid : PayCardStatus.Processing, PayPeriodStatus.Finalized, isContractor, isCurrent, hrPayroll, this.appViewModel, this.payrollService, this.fsCache, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    private final void createPayWorkflowOnlyCards(GetMyPayResponse corePayrollResponse, boolean isContractor, PayTrackingType type) {
        CoreEmployeePayroll recent;
        CoreEmployeePayroll upcoming;
        String lowerCase;
        if (corePayrollResponse != null && (upcoming = corePayrollResponse.getUpcoming()) != null) {
            PayCardStatus.Companion companion = PayCardStatus.INSTANCE;
            String payPeriodStatus = upcoming.getPayPeriodStatus();
            if (payPeriodStatus != null) {
                lowerCase = payPeriodStatus.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } else {
                lowerCase = "";
            }
            PayCardStatus payCardStatusFromString = companion.fromString(lowerCase);
            if (payCardStatusFromString != PayCardStatus.Finalized && upcoming.getIsApproved()) {
                payCardStatusFromString = PayCardStatus.Approved;
            }
            this.currentPayPeriodCard = PayCardFactory.INSTANCE.createCorePayCard(this.hasHRPay, type == PayTrackingType.RealTime, payCardStatusFromString, PayPeriodStatus.INSTANCE.fromString(upcoming.getPayPeriodStatus()), isContractor, true, upcoming, (128 & 128) != 0 ? null : null, this.appViewModel, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
        }
        if (corePayrollResponse != null && (recent = corePayrollResponse.getRecent()) != null) {
            this.lastPayPeriodCard = PayCardFactory.INSTANCE.createCorePayCard(this.hasHRPay, type == PayTrackingType.RealTime, PayCardStatus.Finalized, PayPeriodStatus.INSTANCE.fromString(recent.getPayPeriodStatus()), isContractor, false, recent, (128 & 128) != 0 ? null : null, this.appViewModel, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
        } else {
            this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(false);
        }
    }

    private final void createHRPayOnlyCards(HREmployeePayrollResponse hrPayrollResponse, boolean isContractor, PayTrackingType type) {
        HREmployeePayroll recent;
        if (hrPayrollResponse != null && (recent = hrPayrollResponse.getRecent()) != null) {
            this.currentPayPeriodCard = PayCardFactory.INSTANCE.createHRPayCard(this.hasHRPay, type == PayTrackingType.RealTime, PayCardStatus.Paid, PayPeriodStatus.Finalized, isContractor, false, recent, this.appViewModel, this.payrollService, this.fsCache, this.appDialog, this.analyticsService, this.pendoService, this.corePayrollManagementService, this.paysheetCache);
        } else {
            this.lastPayPeriodCard = PayCardFactory.INSTANCE.createEmptyPayCard(true);
        }
    }

    public final void refreshExceptions() {
        MyInformationViewModel myInformationViewModel = this.myInformationVM;
        if (myInformationViewModel != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MyPayDashboardViewModel$refreshExceptions$1$1(this, myInformationViewModel, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object loadPaySheet(long j, PayTrackingType payTrackingType, Continuation<? super Pair<PaysheetViewModel, GetPaysheetByIdResponse>> continuation) {
        C10991 c10991;
        PayTrackingType payTrackingType2;
        Object paysheet;
        if (continuation instanceof C10991) {
            c10991 = (C10991) continuation;
            if ((c10991.label & Integer.MIN_VALUE) != 0) {
                c10991.label -= Integer.MIN_VALUE;
            } else {
                c10991 = new C10991(continuation);
            }
        } else {
            c10991 = new C10991(continuation);
        }
        C10991 c10992 = c10991;
        Object obj = c10992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10992.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ICorePayrollManagementService iCorePayrollManagementService = this.corePayrollManagementService;
            long userId = this.appViewModel.getUserId();
            payTrackingType2 = payTrackingType;
            c10992.L$0 = payTrackingType2;
            c10992.J$0 = j;
            c10992.label = 1;
            paysheet = iCorePayrollManagementService.getPaysheet(userId, j, c10992);
            if (paysheet == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c10992.J$0;
            PayTrackingType payTrackingType3 = (PayTrackingType) c10992.L$0;
            ResultKt.throwOnFailure(obj);
            paysheet = obj;
            payTrackingType2 = payTrackingType3;
        }
        GetPaysheetByIdResponse getPaysheetByIdResponse = (GetPaysheetByIdResponse) paysheet;
        return new Pair(new PaysheetViewModel(true, this.hasHRPay, getPaysheetByIdResponse, payTrackingType2 != PayTrackingType.RealTime, this.analyticsService, this.pendoService, this.appViewModel, this.corePayrollManagementService, this.workfileService, this.appDialog, null, 1024, null), getPaysheetByIdResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object getCorePayroll(HREmployeePayroll hREmployeePayroll, PayTrackingType payTrackingType, Continuation<? super CoreEmployeePayroll> continuation) {
        C10971 c10971;
        HREmployeePayroll hREmployeePayroll2;
        double totalRegularHourlyAmount;
        if (continuation instanceof C10971) {
            c10971 = (C10971) continuation;
            if ((c10971.label & Integer.MIN_VALUE) != 0) {
                c10971.label -= Integer.MIN_VALUE;
            } else {
                c10971 = new C10971(continuation);
            }
        } else {
            c10971 = new C10971(continuation);
        }
        Object obj = c10971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10971.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long paysheetId = hREmployeePayroll.getPaysheetId();
                c10971.L$0 = hREmployeePayroll;
                c10971.L$1 = SpillingKt.nullOutSpilledVariable(payTrackingType);
                c10971.label = 1;
                Object objLoadPaySheet = loadPaySheet(paysheetId, payTrackingType, c10971);
                if (objLoadPaySheet == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objLoadPaySheet;
                hREmployeePayroll2 = hREmployeePayroll;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hREmployeePayroll2 = (HREmployeePayroll) c10971.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            PaysheetViewModel paysheetViewModel = (PaysheetViewModel) pair.getFirst();
            GetPaysheetByIdResponse getPaysheetByIdResponse = (GetPaysheetByIdResponse) pair.getSecond();
            int payPeriodId = hREmployeePayroll2.getPayPeriodId();
            int paysheetId2 = hREmployeePayroll2.getPaysheetId();
            String payPeriodStatus = hREmployeePayroll2.getPayPeriodStatus();
            String payrollStart = hREmployeePayroll2.getPayrollStart();
            String payrollEnd = hREmployeePayroll2.getPayrollEnd();
            double paysheetTotalAmount = getPaysheetByIdResponse.getPaysheet().getPaysheetTotalAmount();
            boolean isApproved = paysheetViewModel.getIsApproved();
            Double totalTeamAmount = paysheetViewModel.getTotalTeamAmount();
            double dDoubleValue = totalTeamAmount != null ? totalTeamAmount.doubleValue() : 0.0d;
            double totalOtherPayAmount = paysheetViewModel.getTotalOtherPayAmount() + getPaysheetByIdResponse.getPaysheet().getGuaranteeActualPayAmount();
            if (paysheetViewModel.getPaysheetType() == PaysheetWageType.Salary) {
                totalRegularHourlyAmount = paysheetViewModel.getTotalSalaryAmount();
            } else {
                totalRegularHourlyAmount = paysheetViewModel.getTotalRegularHourlyAmount() + paysheetViewModel.getTotalRegularFlatRateAmount();
            }
            return new CoreEmployeePayroll(payPeriodId, paysheetId2, payPeriodStatus, payrollStart, payrollEnd, Boxing.boxDouble(totalRegularHourlyAmount), Boxing.boxDouble(dDoubleValue), Boxing.boxDouble(totalOtherPayAmount), Boxing.boxDouble(paysheetTotalAmount), isApproved);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void onViewPaySheet(PaysheetCardAction model) {
        Intrinsics.checkNotNullParameter(model, "model");
        MyPayDashboardDelegate myPayDashboardDelegate = this.dashboardDelegate;
        if (myPayDashboardDelegate != null) {
            myPayDashboardDelegate.launchPaysheetDetail(new MyPayDashboardContext((int) model.getPaysheetId(), !model.getIsPaysheet(), this.hasHRPay, this.hasPayWF, this.payTrackingType, model.getIsPayRequestEnabled()));
        }
    }

    public final void onViewPayStub(PaystubCardAction model, String payDay) {
        MyPayDashboardDelegate myPayDashboardDelegate;
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        PaystubData value = model.getPaystubData().getValue();
        if (value == null || (myPayDashboardDelegate = this.dashboardDelegate) == null) {
            return;
        }
        String id = value.getId();
        String str2 = payDay;
        if (str2 == null || str2.length() == 0) {
            str = "PDF";
        } else {
            str = payDay + " Paystub";
        }
        myPayDashboardDelegate.launchPDFViewer(id, str);
    }

    /* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JT\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel$Factory;", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "hrPayrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "corePayrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "paysheetCache", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;)V", "create", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "hrPayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "corePayrollResponse", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "exceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "payTrackingType", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayTrackingType;", "hasHRPay", "", "hasPayWF", "allowMyPayDebug", "dashDelegate", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final IAnalyticsService analyticsService;
        private final ApplicationDialog appDialog;
        private final AppViewModel appViewModel;
        private final ICorePayrollManagementService corePayrollService;
        private final SecureFileSystemCache<?> fsCache;
        private final IHRPayrollManagementService hrPayrollService;
        private final PaysheetCache paysheetCache;
        private final IAndroidPendoService pendoService;
        private final IWorkfileService workfileService;

        public Factory(AppViewModel appViewModel, IHRPayrollManagementService hrPayrollService, ICorePayrollManagementService corePayrollService, SecureFileSystemCache<?> fsCache, ApplicationDialog appDialog, IAnalyticsService analyticsService, IAndroidPendoService pendoService, IWorkfileService workfileService, PaysheetCache paysheetCache) {
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(hrPayrollService, "hrPayrollService");
            Intrinsics.checkNotNullParameter(corePayrollService, "corePayrollService");
            Intrinsics.checkNotNullParameter(fsCache, "fsCache");
            Intrinsics.checkNotNullParameter(appDialog, "appDialog");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(pendoService, "pendoService");
            Intrinsics.checkNotNullParameter(workfileService, "workfileService");
            Intrinsics.checkNotNullParameter(paysheetCache, "paysheetCache");
            this.appViewModel = appViewModel;
            this.hrPayrollService = hrPayrollService;
            this.corePayrollService = corePayrollService;
            this.fsCache = fsCache;
            this.appDialog = appDialog;
            this.analyticsService = analyticsService;
            this.pendoService = pendoService;
            this.workfileService = workfileService;
            this.paysheetCache = paysheetCache;
        }

        public final MyPayDashboardViewModel create(HREmployeePayrollResponse hrPayrollResponse, GetMyPayResponse corePayrollResponse, List<EmployeeOnboardStatus> exceptions, PayTrackingType payTrackingType, boolean hasHRPay, boolean hasPayWF, boolean allowMyPayDebug, MyPayDashboardDelegate dashDelegate) {
            Intrinsics.checkNotNullParameter(payTrackingType, "payTrackingType");
            return new MyPayDashboardViewModel(hrPayrollResponse, corePayrollResponse, exceptions, payTrackingType, hasHRPay, hasPayWF, allowMyPayDebug, dashDelegate, this.appViewModel, this.hrPayrollService, this.corePayrollService, this.fsCache, this.appDialog, this.analyticsService, this.pendoService, this.workfileService, this.paysheetCache);
        }
    }
}
