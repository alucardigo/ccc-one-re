package com.cccis.cccone.services.payroll;

import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.p002domainobjects.payroll.GetMyPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.PayHistoryByROResult;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateLaborPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateOtherPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.CreateOtherPayResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetLaborPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetOtherPayRequestHistoryResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.GetPayRequestsResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.cccone.p002domainobjects.payroll.timecard.GetTimecardSessionByIdResponse;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PaychangeRequestType;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CorePayrollManagementService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J<\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J>\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J.\u0010&\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020\u00102\u0006\u0010*\u001a\u00020.2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010/R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/cccis/cccone/services/payroll/CorePayrollManagementService;", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "<init>", "(Lcom/cccis/cccone/app/net/OneCoreApiProvider;)V", "corePayrollMgmtApi", "Lcom/cccis/cccone/services/payroll/CorePayrollManagementAPI;", "getEmployeePayrollInfo", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "workerId", "", "userId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaysheet", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "", "paysheetId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimecard", "Lcom/cccis/cccone/domainobjects/payroll/timecard/GetTimecardSessionByIdResponse;", "timecardSessionId", "getPaysheetPayHistory", "", "Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "repairOrderId", "laborAccountId", "(JJIJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayRequests", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "getOtherPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetOtherPayRequestHistoryResponse;", "otherPayRequestId", "payRequestType", "", "hasHRPay", "", "(IIJJLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLaborPayRequestHistory", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetLaborPayRequestHistoryResponse;", "(IIJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postLaborPayRequest", "request", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateLaborPayRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postOtherPayRequest", "Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/CreateOtherPayRequest;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CorePayrollManagementService implements ICorePayrollManagementService {
    public static final int $stable = 8;
    private final CorePayrollManagementAPI corePayrollMgmtApi;

    public CorePayrollManagementService(OneCoreApiProvider corePayrollMgmtApiProvider) {
        Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
        this.corePayrollMgmtApi = corePayrollMgmtApiProvider.provideCorePayrollApi();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getEmployeePayrollInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getEmployeePayrollInfo$2", f = "CorePayrollManagementService.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, nl = {27}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetMyPayResponse>, Object> {
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$workerId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new AnonymousClass2(this.$userId, this.$workerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetMyPayResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.EmployeePayrollError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getEmployeePayrollInfo$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, this.$userId, this.$workerId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (GetMyPayResponse) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.EmployeePayrollError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getEmployeePayrollInfo(int i, int i2, Continuation<? super GetMyPayResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i2, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getPaysheet$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getPaysheet$2", f = "CorePayrollManagementService.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, nl = {39}, s = {}, v = 2)
    static final class C10032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetPaysheetByIdResponse>, Object> {
        final /* synthetic */ long $paysheetId;
        final /* synthetic */ long $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10032(long j, long j2, Continuation<? super C10032> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$paysheetId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10032(this.$userId, this.$paysheetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetPaysheetByIdResponse> continuation) {
            return ((C10032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetPaysheetError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getPaysheet$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, (int) this.$userId, this.$paysheetId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (GetPaysheetByIdResponse) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetPaysheetError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getPaysheet(long j, long j2, Continuation<? super GetPaysheetByIdResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10032(j, j2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getTimecard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/timecard/GetTimecardSessionByIdResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getTimecard$2", f = "CorePayrollManagementService.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, nl = {58}, s = {}, v = 2)
    static final class C10052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetTimecardSessionByIdResponse>, Object> {
        final /* synthetic */ long $timecardSessionId;
        final /* synthetic */ long $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10052(long j, long j2, Continuation<? super C10052> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$timecardSessionId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10052(this.$userId, this.$timecardSessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetTimecardSessionByIdResponse> continuation) {
            return ((C10052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetTimecardError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getTimecard$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, (int) this.$userId, this.$timecardSessionId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (GetTimecardSessionByIdResponse) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetTimecardError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getTimecard(long j, long j2, Continuation<? super GetTimecardSessionByIdResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10052(j, j2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getPaysheetPayHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getPaysheetPayHistory$2", f = "CorePayrollManagementService.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, nl = {80}, s = {}, v = 2)
    static final class C10042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PayHistoryByROResult>>, Object> {
        final /* synthetic */ int $laborAccountId;
        final /* synthetic */ long $paysheetId;
        final /* synthetic */ long $repairOrderId;
        final /* synthetic */ long $userId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10042(long j, long j2, long j3, int i, int i2, Continuation<? super C10042> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$repairOrderId = j2;
            this.$paysheetId = j3;
            this.$workerId = i;
            this.$laborAccountId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10042(this.$userId, this.$repairOrderId, this.$paysheetId, this.$workerId, this.$laborAccountId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PayHistoryByROResult>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PayHistoryByROResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PayHistoryByROResult>> continuation) {
            return ((C10042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetPayHistoryError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CorePayrollManagementAPI corePayrollManagementAPI = CorePayrollManagementService.this.corePayrollMgmtApi;
                    int i2 = (int) this.$userId;
                    int i3 = (int) this.$repairOrderId;
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getPaysheetPayHistoryByRO$default(corePayrollManagementAPI, 0, i2, this.$paysheetId, this.$workerId, i3, this.$laborAccountId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (List) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetPayHistoryError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getPaysheetPayHistory(long j, long j2, int i, long j3, int i2, Continuation<? super List<PayHistoryByROResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10042(j3, j, j2, i2, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getPayRequests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getPayRequests$2", f = "CorePayrollManagementService.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, nl = {94}, s = {}, v = 2)
    static final class C10022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PayRequest>>, Object> {
        final /* synthetic */ long $paysheetId;
        final /* synthetic */ long $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10022(long j, long j2, Continuation<? super C10022> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$paysheetId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10022(this.$userId, this.$paysheetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PayRequest>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PayRequest>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PayRequest>> continuation) {
            return ((C10022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetPayRequestsError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getPayRequests$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, (int) this.$userId, (int) this.$paysheetId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((GetPayRequestsResponse) obj).getPayRequests();
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetPayRequestsError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getPayRequests(long j, long j2, Continuation<? super List<PayRequest>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10022(j2, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getOtherPayRequestHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetOtherPayRequestHistoryResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getOtherPayRequestHistory$2", f = "CorePayrollManagementService.kt", i = {0}, l = {114}, m = "invokeSuspend", n = {"getAllHistoryItems"}, nl = {122}, s = {"I$0"}, v = 2)
    static final class C10012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetOtherPayRequestHistoryResponse>, Object> {
        final /* synthetic */ boolean $hasHRPay;
        final /* synthetic */ long $otherPayRequestId;
        final /* synthetic */ String $payRequestType;
        final /* synthetic */ long $paysheetId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
        int I$0;
        int label;
        final /* synthetic */ CorePayrollManagementService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10012(String str, boolean z, CorePayrollManagementService corePayrollManagementService, int i, int i2, long j, long j2, Continuation<? super C10012> continuation) {
            super(2, continuation);
            this.$payRequestType = str;
            this.$hasHRPay = z;
            this.this$0 = corePayrollManagementService;
            this.$userId = i;
            this.$workerId = i2;
            this.$paysheetId = j;
            this.$otherPayRequestId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10012(this.$payRequestType, this.$hasHRPay, this.this$0, this.$userId, this.$workerId, this.$paysheetId, this.$otherPayRequestId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetOtherPayRequestHistoryResponse> continuation) {
            return ((C10012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetOtherPayRequestHistoryError {
            Object otherPayRequestHistory$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = ((!Intrinsics.areEqual(this.$payRequestType, PaychangeRequestType.BONUS_ADJUSTMENT.getApiValue()) || this.$hasHRPay) && !Intrinsics.areEqual(this.$payRequestType, PaychangeRequestType.ADVANCE.getApiValue())) ? 0 : 1;
                    CorePayrollManagementAPI corePayrollManagementAPI = this.this$0.corePayrollMgmtApi;
                    int i3 = this.$userId;
                    int i4 = this.$workerId;
                    long j = this.$paysheetId;
                    String str = this.$payRequestType;
                    Long lBoxLong = i2 == 0 ? Boxing.boxLong(this.$otherPayRequestId) : null;
                    this.I$0 = i2;
                    this.label = 1;
                    otherPayRequestHistory$default = CorePayrollManagementAPI.getOtherPayRequestHistory$default(corePayrollManagementAPI, 0, i3, i4, j, str, lBoxLong, this, 1, null);
                    if (otherPayRequestHistory$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    otherPayRequestHistory$default = obj;
                }
                return (GetOtherPayRequestHistoryResponse) otherPayRequestHistory$default;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetOtherPayRequestHistoryError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getOtherPayRequestHistory(int i, int i2, long j, long j2, String str, boolean z, Continuation<? super GetOtherPayRequestHistoryResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10012(str, z, this, i, i2, j, j2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$getLaborPayRequestHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/payroll/payChange/GetLaborPayRequestHistoryResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$getLaborPayRequestHistory$2", f = "CorePayrollManagementService.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, nl = {142}, s = {}, v = 2)
    static final class C10002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetLaborPayRequestHistoryResponse>, Object> {
        final /* synthetic */ int $laborAccountId;
        final /* synthetic */ long $repairOrderId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10002(int i, int i2, long j, int i3, Continuation<? super C10002> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$workerId = i2;
            this.$repairOrderId = j;
            this.$laborAccountId = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10002(this.$userId, this.$workerId, this.$repairOrderId, this.$laborAccountId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetLaborPayRequestHistoryResponse> continuation) {
            return ((C10002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.GetLaborPayRequestHistoryError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.getLaborPayRequestHistory$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, this.$userId, this.$workerId, this.$repairOrderId, this.$laborAccountId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (GetLaborPayRequestHistoryResponse) obj;
            } catch (Exception e) {
                throw new PayrollManagementServiceError.GetLaborPayRequestHistoryError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object getLaborPayRequestHistory(int i, int i2, long j, int i3, Continuation<? super GetLaborPayRequestHistoryResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10002(i, i2, j, i3, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$postLaborPayRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$postLaborPayRequest$2", f = "CorePayrollManagementService.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, nl = {156}, s = {}, v = 2)
    static final class C10062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ CreateLaborPayRequest $request;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10062(int i, CreateLaborPayRequest createLaborPayRequest, Continuation<? super C10062> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$request = createLaborPayRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10062(this.$userId, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((C10062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.CreateLaborPayRequestError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.postLaborPayRequest$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, this.$userId, this.$request, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxLong(((CreateLaborPayResponse) obj).getLaborPayRequestId());
            } catch (Exception e) {
                throw new PayrollManagementServiceError.CreateLaborPayRequestError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object postLaborPayRequest(CreateLaborPayRequest createLaborPayRequest, int i, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10062(i, createLaborPayRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.payroll.CorePayrollManagementService$postOtherPayRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorePayrollManagementService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.payroll.CorePayrollManagementService$postOtherPayRequest$2", f = "CorePayrollManagementService.kt", i = {}, l = {Token.COMMENT}, m = "invokeSuspend", n = {}, nl = {170}, s = {}, v = 2)
    static final class C10072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ CreateOtherPayRequest $request;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10072(int i, CreateOtherPayRequest createOtherPayRequest, Continuation<? super C10072> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$request = createOtherPayRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CorePayrollManagementService.this.new C10072(this.$userId, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((C10072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PayrollManagementServiceError.CreateOtherPayRequestError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CorePayrollManagementAPI.postOtherPayRequest$default(CorePayrollManagementService.this.corePayrollMgmtApi, 0, this.$userId, this.$request, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxLong(((CreateOtherPayResponse) obj).getOtherPayRequestId());
            } catch (Exception e) {
                throw new PayrollManagementServiceError.CreateOtherPayRequestError(e, null, 2, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.payroll.ICorePayrollManagementService
    public Object postOtherPayRequest(CreateOtherPayRequest createOtherPayRequest, int i, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C10072(i, createOtherPayRequest, null), continuation);
    }
}
