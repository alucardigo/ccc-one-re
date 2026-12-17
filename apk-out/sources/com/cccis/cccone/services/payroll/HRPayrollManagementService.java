package com.cccis.cccone.services.payroll;

import android.content.res.AssetManager;
import com.cccis.cccone.app.net.HRPayrollManagementApiProvider;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeExceptionResponse;
import com.cccis.cccone.p002domainobjects.payroll.EmployeeOnboardStatus;
import com.cccis.cccone.p002domainobjects.payroll.GetClearComponentURLResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPayStubResponse;
import com.cccis.cccone.p002domainobjects.payroll.HREmployeePayrollResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import com.cccis.cccone.services.estimating.EstimatingServiceKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.io.IOUtil;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HRPayrollManagementService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010 \u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J(\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010$J(\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0015J \u0010*\u001a\u00020+2\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0002\u0010-J\u0012\u0010.\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/cccis/cccone/services/payroll/HRPayrollManagementService;", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "payrollApiProvider", "Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;", "repairerId", "", "employeeId", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Lcom/cccis/cccone/app/net/HRPayrollManagementApiProvider;IILcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Landroid/content/res/AssetManager;)V", "payrollApi", "Lcom/cccis/cccone/services/payroll/HRPayrollManagementAPI;", "errorFactory", "Lcom/cccis/cccone/services/payroll/HRPayrollErrorFactory;", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEmployeeExceptions", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayHistoryURL", "", "workerId", "getTaxDocumentsURL", "getSsnURL", "getTaxWithholdingsURL", "getPayPreferencesURL", "getPaystub", "", "payPeriodId", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContractorPaystub", "contractorPaymentId", "payStatus", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContractorSetupURL", "getPayStatements", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "currentPageKey", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMockPayStatements", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HRPayrollManagementService implements IHRPayrollManagementService {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AssetManager assetManager;
    private final HRPayrollErrorFactory errorFactory;
    private final HRPayrollManagementAPI payrollApi;
    private final UserSettingsService settingsService;

    public HRPayrollManagementService(HRPayrollManagementApiProvider payrollApiProvider, int i, int i2, IAnalyticsService analyticsService, UserSettingsService settingsService, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(payrollApiProvider, "payrollApiProvider");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.analyticsService = analyticsService;
        this.settingsService = settingsService;
        this.assetManager = assetManager;
        this.payrollApi = payrollApiProvider.provideHRPayrollApi();
        this.errorFactory = new HRPayrollErrorFactory(i, i2);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getEmployeePayrollInfo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getEmployeePayrollInfo$2", f = "HRPayrollManagementService.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, nl = {110}, s = {}, v = 2)
    static final class C10102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HREmployeePayrollResponse>, Object> {
        final /* synthetic */ int $employeeId;
        final /* synthetic */ int $repairerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10102(int i, int i2, Continuation<? super C10102> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$employeeId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10102(this.$repairerId, this.$employeeId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HREmployeePayrollResponse> continuation) {
            return ((C10102) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.EmployeePayrollError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getEmployeePayrollInfo$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$employeeId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (HREmployeePayrollResponse) obj;
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_PAY, null);
                throw new PayrollManagementServiceError.EmployeePayrollError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getEmployeePayrollInfo(int i, int i2, Continuation<? super HREmployeePayrollResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10102(i2, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getEmployeeExceptions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getEmployeeExceptions$2", f = "HRPayrollManagementService.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, nl = {121}, s = {}, v = 2)
    static final class C10092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends EmployeeOnboardStatus>>, Object> {
        final /* synthetic */ int $repairerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10092(int i, Continuation<? super C10092> continuation) {
            super(2, continuation);
            this.$repairerId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10092(this.$repairerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends EmployeeOnboardStatus>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<EmployeeOnboardStatus>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<EmployeeOnboardStatus>> continuation) {
            return ((C10092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.EmployeeExceptionsError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getEmployeeExceptions$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((EmployeeExceptionResponse) obj).getEmployees();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_EXCEPTION, null);
                throw new PayrollManagementServiceError.EmployeeExceptionsError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getEmployeeExceptions(int i, Continuation<? super List<EmployeeOnboardStatus>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10092(i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayHistoryURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayHistoryURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, nl = {132}, s = {}, v = 2)
    static final class C10112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10112(int i, int i2, Continuation<? super C10112> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10112(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10112) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getPayHistoryURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_HISTORY, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getPayHistoryURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10112(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getTaxDocumentsURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getTaxDocumentsURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, nl = {144}, s = {}, v = 2)
    static final class C10162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10162(int i, int i2, Continuation<? super C10162> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10162(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getTaxDocumentsURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_TAX_DOCS, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getTaxDocumentsURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10162(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getSsnURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getSsnURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, nl = {156}, s = {}, v = 2)
    static final class C10152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10152(int i, int i2, Continuation<? super C10152> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10152(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getSsnURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_SSN, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getSsnURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10152(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getTaxWithholdingsURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getTaxWithholdingsURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {Token.GENEXPR}, m = "invokeSuspend", n = {}, nl = {Token.ARROW}, s = {}, v = 2)
    static final class C10172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10172(int i, int i2, Continuation<? super C10172> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10172(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getTaxWithholdingsURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_WITHHOLDINGS, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getTaxWithholdingsURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10172(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayPreferencesURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayPreferencesURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, nl = {Context.VERSION_1_8}, s = {}, v = 2)
    static final class C10122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10122(int i, int i2, Continuation<? super C10122> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10122(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getPayPreferencesURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_PREFERENCES, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getPayPreferencesURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10122(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getPaystub$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getPaystub$2", f = "HRPayrollManagementService.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, nl = {192}, s = {}, v = 2)
    static final class C10142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ int $payPeriodId;
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10142(int i, int i2, int i3, Continuation<? super C10142> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
            this.$payPeriodId = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10142(this.$repairerId, this.$workerId, this.$payPeriodId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C10142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetPaystubError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getPaystub$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this.$payPeriodId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String document = ((GetPayStubResponse) obj).getDocument();
                if (document != null) {
                    return Base64.INSTANCE.decode(document, 0, document.length());
                }
                return null;
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_PAYSTUB, "");
                throw new PayrollManagementServiceError.GetPaystubError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getPaystub(int i, int i2, int i3, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10142(i, i2, i3, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getContractorPaystub$2, reason: invalid class name */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getContractorPaystub$2", f = "HRPayrollManagementService.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, nl = {211}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $contractorPaymentId;
        final /* synthetic */ String $payStatus;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workerId = i;
            this.$contractorPaymentId = str;
            this.$payStatus = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new AnonymousClass2(this.$workerId, this.$contractorPaymentId, this.$payStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetContractorPaystubError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getContractorPaystub$default(HRPayrollManagementService.this.payrollApi, 0, this.$workerId, this.$contractorPaymentId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String document = ((GetPayStubResponse) obj).getDocument();
                if (document != null) {
                    return Base64.INSTANCE.decode(document, 0, document.length());
                }
                return null;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetContractorPaystubError(e, "Error on getting contractor paystub. contractorPaymentId: " + this.$contractorPaymentId + ", status: " + this.$payStatus);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getContractorPaystub(int i, String str, String str2, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getContractorSetupURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getContractorSetupURL$2", f = "HRPayrollManagementService.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, nl = {226}, s = {}, v = 2)
    static final class C10082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ int $repairerId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10082(int i, int i2, Continuation<? super C10082> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10082(this.$repairerId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getContractorSetupURL$default(HRPayrollManagementService.this.payrollApi, 0, this.$repairerId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetClearComponentURLResponse) obj).getComponentUrl();
            } catch (Exception e) {
                HRPayrollManagementService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_CONTRACTOR_SETUP, null);
                PayrollManagementServiceError payrollManagementServiceErrorCreateInstance = HRPayrollManagementService.this.errorFactory.createInstance(e, EstimatingServiceKt.getHttpErrorBody(e));
                if (payrollManagementServiceErrorCreateInstance == null) {
                    payrollManagementServiceErrorCreateInstance = new PayrollManagementServiceError.ClearComponentURLError(e, null, 2, null);
                }
                throw payrollManagementServiceErrorCreateInstance;
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getContractorSetupURL(int i, int i2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10082(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayStatements$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HRPayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.HRPayrollManagementService$getPayStatements$2", f = "HRPayrollManagementService.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, nl = {245}, s = {}, v = 2)
    static final class C10132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PayStatementsResponse>, Object> {
        final /* synthetic */ String $currentPageKey;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10132(String str, int i, Continuation<? super C10132> continuation) {
            super(2, continuation);
            this.$currentPageKey = str;
            this.$workerId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HRPayrollManagementService.this.new C10132(this.$currentPageKey, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PayStatementsResponse> continuation) {
            return ((C10132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetPayStatementsError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = HRPayrollManagementAPI.getPayStatements$default(HRPayrollManagementService.this.payrollApi, 0, this.$workerId, this.$currentPageKey, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (PayStatementsResponse) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetPayStatementsError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.IHRPayrollManagementService
    public Object getPayStatements(int i, String str, Continuation<? super PayStatementsResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10132(str, i, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PayStatementsResponse getMockPayStatements(String currentPageKey) throws IOException {
        InputStream inputStreamOpen = this.assetManager.open("ContractorPayHistory.json");
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            Type type = new TypeToken<HashMap<String, PayStatementsResponse>>() { // from class: com.cccis.cccone.services.payroll.HRPayrollManagementService$getMockPayStatements$1$type$1
            }.getType();
            if (str.length() > 0) {
                try {
                    Object objFromJson = new Gson().fromJson(str, type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    HashMap map = (HashMap) objFromJson;
                    if (currentPageKey == null) {
                        currentPageKey = "1";
                    }
                    Object obj = map.get(currentPageKey);
                    Intrinsics.checkNotNull(obj);
                    PayStatementsResponse payStatementsResponse = (PayStatementsResponse) obj;
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return payStatementsResponse;
                } catch (JsonSyntaxException e) {
                    throw new CCCJsonDeserializationException(str, PayStatementsResponse.class, e);
                }
            }
            throw new Exception("Unable to read mock contractor pay statements json");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }
}
