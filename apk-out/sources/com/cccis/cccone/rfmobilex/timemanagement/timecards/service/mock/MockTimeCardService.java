package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: MockTimeCardService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J8\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020 H\u0096@¢\u0006\u0002\u0010!J&\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020&2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010'\u001a\u00020(H\u0096@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J&\u0010,\u001a\u00020-2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010$J\u001e\u0010.\u001a\u00020/2\u0006\u0010\r\u001a\u00020\f2\u0006\u00100\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u00101R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/MockTimeCardService;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "store", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/IMockTimecardStore;", "latencyMs", "", "passthrough", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/IMockTimecardStore;JLcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;)V", "getTimeCardForWorker", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "workerId", "", "userId", "repairFacilityId", "dateTime", "", "(IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPunchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "punchCategoryType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "timeCardId", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;IILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchOut", "", "timecardPunchId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "(IJLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRepairEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "request", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateOf", "Lkotlinx/datetime/LocalDate;", "getGeofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "getTimeCard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timecardId", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockTimeCardService implements ITimeCardService {
    private final long latencyMs;
    private final ITimeCardService passthrough;
    private final IMockTimecardStore store;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$getGeofenceSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 0}, l = {87}, m = "getGeofenceSettings", n = {"workerId", "userId", "repairFacilityId"}, nl = {88}, s = {"I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.getGeofenceSettings(0, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$getPunchCategories$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {43, 44}, m = "getPunchCategories", n = {"punchCategoryType", "timeCardId", "repairFacilityId", "userId", "workerId", "punchCategoryType", "timeCardId", "repairFacilityId", "userId", "workerId"}, nl = {44, 45}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09061 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09061(Continuation<? super C09061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.getPunchCategories(0, null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$getRepairEligibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 0}, l = {66}, m = "getRepairEligibility", n = {"userId", "workerId", "repairFacilityId"}, nl = {67}, s = {"I$0", "I$1", "I$2"}, v = 2)
    static final class C09071 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int label;
        /* synthetic */ Object result;

        C09071(Continuation<? super C09071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.getRepairEligibility(0, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$getTimeCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0}, l = {93}, m = "getTimeCard", n = {"userId", "timecardId"}, nl = {94}, s = {"I$0", "J$0"}, v = 2)
    static final class C09081 extends ContinuationImpl {
        int I$0;
        long J$0;
        int label;
        /* synthetic */ Object result;

        C09081(Continuation<? super C09081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.getTimeCard(0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$getTimeCardForWorker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 0, 0}, l = {31}, m = "getTimeCardForWorker", n = {"dateTime", "workerId", "userId", "repairFacilityId"}, nl = {32}, s = {"L$0", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09091 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09091(Continuation<? super C09091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.getTimeCardForWorker(0, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$punchIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0}, l = {50}, m = "punchIn", n = {"command", "userId"}, nl = {51}, s = {"L$0", "I$0"}, v = 2)
    static final class C09101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09101(Continuation<? super C09101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.punchIn(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$punchOut$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 0}, l = {56}, m = "punchOut", n = {"command", "userId", "timecardPunchId"}, nl = {57}, s = {"L$0", "I$0", "J$0"}, v = 2)
    static final class C09111 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09111(Continuation<? super C09111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.punchOut(0, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$searchRepairOrders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockTimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService", f = "MockTimeCardService.kt", i = {0, 0, 1, 1}, l = {75, 76}, m = "searchRepairOrders", n = {"request", "userId", "request", "userId"}, nl = {76, 77}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 2)
    static final class C09121 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09121(Continuation<? super C09121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockTimeCardService.this.searchRepairOrders(0, null, this);
        }
    }

    public MockTimeCardService(IMockTimecardStore store, long j, ITimeCardService iTimeCardService) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.latencyMs = j;
        this.passthrough = iTimeCardService;
    }

    public /* synthetic */ MockTimeCardService(IMockTimecardStore iMockTimecardStore, long j, ITimeCardService iTimeCardService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMockTimecardStore, (i & 2) != 0 ? 800L : j, (i & 4) != 0 ? null : iTimeCardService);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCardForWorker(int i, int i2, int i3, String str, Continuation<? super GetTimeCardResponse> continuation) {
        C09091 c09091;
        if (continuation instanceof C09091) {
            c09091 = (C09091) continuation;
            if ((c09091.label & Integer.MIN_VALUE) != 0) {
                c09091.label -= Integer.MIN_VALUE;
            } else {
                c09091 = new C09091(continuation);
            }
        } else {
            c09091 = new C09091(continuation);
        }
        Object obj = c09091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c09091.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09091.L$0 = str;
            c09091.I$0 = i;
            c09091.I$1 = i2;
            c09091.I$2 = i3;
            c09091.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09091) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c09091.I$2;
            int i6 = c09091.I$1;
            int i7 = c09091.I$0;
            str = (String) c09091.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.store.timecardFor(dateOf(str), DateTime_ExtKt.now(LocalDateTime.INSTANCE));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getPunchCategories(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation<? super TimecardPunchCategoryResponse> continuation) throws Exception {
        C09061 c09061;
        PunchCategoryType punchCategoryType2;
        TimecardPunchCategoryResponse timecardPunchCategoryResponse;
        if (continuation instanceof C09061) {
            c09061 = (C09061) continuation;
            if ((c09061.label & Integer.MIN_VALUE) != 0) {
                c09061.label -= Integer.MIN_VALUE;
            } else {
                c09061 = new C09061(continuation);
            }
        } else {
            c09061 = new C09061(continuation);
        }
        C09061 c09062 = c09061;
        Object punchCategories = c09062.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c09062.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(punchCategories);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09062.L$0 = punchCategoryType;
            c09062.L$1 = l;
            c09062.I$0 = i;
            c09062.I$1 = i2;
            c09062.I$2 = i3;
            c09062.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09062) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            i3 = c09062.I$2;
            i2 = c09062.I$1;
            i = c09062.I$0;
            l = (Long) c09062.L$1;
            punchCategoryType = (PunchCategoryType) c09062.L$0;
            ResultKt.throwOnFailure(punchCategories);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c09062.I$2;
            int i6 = c09062.I$1;
            int i7 = c09062.I$0;
            punchCategoryType2 = (PunchCategoryType) c09062.L$0;
            ResultKt.throwOnFailure(punchCategories);
        }
        timecardPunchCategoryResponse = (TimecardPunchCategoryResponse) punchCategories;
        if (timecardPunchCategoryResponse == null) {
            return timecardPunchCategoryResponse;
        }
        punchCategoryType = punchCategoryType2;
        return TimecardFixtures.INSTANCE.punchCategories(punchCategoryType);
        ITimeCardService iTimeCardService = this.passthrough;
        if (iTimeCardService != null) {
            c09062.L$0 = punchCategoryType;
            c09062.L$1 = SpillingKt.nullOutSpilledVariable(l);
            c09062.I$0 = i;
            c09062.I$1 = i2;
            c09062.I$2 = i3;
            c09062.label = 2;
            punchCategories = iTimeCardService.getPunchCategories(i, punchCategoryType, i2, i3, l, c09062);
            if (punchCategories != coroutine_suspended) {
                punchCategoryType2 = punchCategoryType;
                timecardPunchCategoryResponse = (TimecardPunchCategoryResponse) punchCategories;
                if (timecardPunchCategoryResponse == null) {
                    return timecardPunchCategoryResponse;
                }
                punchCategoryType = punchCategoryType2;
            }
            return coroutine_suspended;
        }
        return TimecardFixtures.INSTANCE.punchCategories(punchCategoryType);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchIn(int i, PunchInCommand punchInCommand, Continuation<? super PunchInResponse> continuation) throws Exception {
        C09101 c09101;
        if (continuation instanceof C09101) {
            c09101 = (C09101) continuation;
            if ((c09101.label & Integer.MIN_VALUE) != 0) {
                c09101.label -= Integer.MIN_VALUE;
            } else {
                c09101 = new C09101(continuation);
            }
        } else {
            c09101 = new C09101(continuation);
        }
        Object obj = c09101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c09101.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09101.L$0 = punchInCommand;
            c09101.I$0 = i;
            c09101.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09101) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c09101.I$0;
            punchInCommand = (PunchInCommand) c09101.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.store.punchIn(punchInCommand, DateTime_ExtKt.now(LocalDateTime.INSTANCE));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchOut(int i, long j, PunchOutCommand punchOutCommand, Continuation<? super Unit> continuation) throws Exception {
        C09111 c09111;
        if (continuation instanceof C09111) {
            c09111 = (C09111) continuation;
            if ((c09111.label & Integer.MIN_VALUE) != 0) {
                c09111.label -= Integer.MIN_VALUE;
            } else {
                c09111 = new C09111(continuation);
            }
        } else {
            c09111 = new C09111(continuation);
        }
        Object obj = c09111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c09111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09111.L$0 = punchOutCommand;
            c09111.I$0 = i;
            c09111.J$0 = j;
            c09111.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09111) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c09111.J$0;
            int i3 = c09111.I$0;
            punchOutCommand = (PunchOutCommand) c09111.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.store.punchOut(j, punchOutCommand, DateTime_ExtKt.now(LocalDateTime.INSTANCE));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getRepairEligibility(int i, int i2, int i3, Continuation<? super RepairEligibilityResponse> continuation) throws Exception {
        C09071 c09071;
        if (continuation instanceof C09071) {
            c09071 = (C09071) continuation;
            if ((c09071.label & Integer.MIN_VALUE) != 0) {
                c09071.label -= Integer.MIN_VALUE;
            } else {
                c09071 = new C09071(continuation);
            }
        } else {
            c09071 = new C09071(continuation);
        }
        Object obj = c09071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c09071.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09071.I$0 = i;
            c09071.I$1 = i2;
            c09071.I$2 = i3;
            c09071.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09071) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c09071.I$2;
            int i6 = c09071.I$1;
            int i7 = c09071.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return TimecardFixtures.INSTANCE.repairEligibility();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (r10 == r1) goto L23;
     */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object searchRepairOrders(int r8, com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest r9, kotlin.coroutines.Continuation<? super com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse> r10) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService.C09121
            if (r0 == 0) goto L14
            r0 = r10
            com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$searchRepairOrders$1 r0 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService.C09121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$searchRepairOrders$1 r0 = new com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService$searchRepairOrders$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            int r7 = r0.I$0
            java.lang.Object r7 = r0.L$0
            com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest r7 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L74
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$0
            com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest r9 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5f
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.time.Duration$Companion r10 = kotlin.time.Duration.INSTANCE
            long r5 = r7.latencyMs
            kotlin.time.DurationUnit r10 = kotlin.time.DurationUnit.MILLISECONDS
            long r5 = kotlin.time.DurationKt.toDuration(r5, r10)
            r0.L$0 = r9
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m13559delayVtjQ1oo(r5, r0)
            if (r10 != r1) goto L5f
            goto L73
        L5f:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService r7 = r7.passthrough
            if (r7 == 0) goto L7a
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r10
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r10 = r7.searchRepairOrders(r8, r9, r0)
            if (r10 != r1) goto L74
        L73:
            return r1
        L74:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse r10 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse) r10
            if (r10 != 0) goto L79
            goto L7a
        L79:
            return r10
        L7a:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.TimecardFixtures r7 = com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.TimecardFixtures.INSTANCE
            com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse r7 = r7.roSearch()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService.searchRepairOrders(int, com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final LocalDate dateOf(String dateTime) {
        LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(dateTime);
        if (punchInDateTime == null) {
            punchInDateTime = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        }
        return punchInDateTime.getDate();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getGeofenceSettings(int i, int i2, int i3, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i2;
            anonymousClass1.I$2 = i3;
            anonymousClass1.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = anonymousClass1.I$2;
            int i5 = anonymousClass1.I$1;
            int i6 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return TimecardFixtures.INSTANCE.geofenceSettings(i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCard(int i, long j, Continuation<? super TimecardResponse> continuation) throws Exception {
        C09081 c09081;
        if (continuation instanceof C09081) {
            c09081 = (C09081) continuation;
            if ((c09081.label & Integer.MIN_VALUE) != 0) {
                c09081.label -= Integer.MIN_VALUE;
            } else {
                c09081 = new C09081(continuation);
            }
        } else {
            c09081 = new C09081(continuation);
        }
        Object obj = c09081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c09081.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(this.latencyMs, DurationUnit.MILLISECONDS);
            c09081.I$0 = i;
            c09081.J$0 = j;
            c09081.label = 1;
            if (DelayKt.m13559delayVtjQ1oo(duration, c09081) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c09081.J$0;
            int i3 = c09081.I$0;
            ResultKt.throwOnFailure(obj);
        }
        LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        TimecardResponse response = this.store.timecardFor(LocalDateTime_ExtKt.toUtc(localDateTimeNow).getDate(), localDateTimeNow).getResponse();
        if (response != null) {
            return response;
        }
        throw new Exception("Timecard not found for timecardId: " + j);
    }
}
