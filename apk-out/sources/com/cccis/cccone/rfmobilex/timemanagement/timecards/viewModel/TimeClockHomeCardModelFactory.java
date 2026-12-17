package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.LocationGeofenceSetting;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationFailureReason;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedOutContentModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.OnBreakContentModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockCardContentModelFactory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentModelErrorType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\u0005J\"\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u0005J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u000e\u0010\u001a\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010#J(\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0002\u0010+¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModelFactory;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "createInitialModels", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockInitialModels;", "shouldLoadGeofenceSettings", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createStubModels", "buildErrorModels", "errorType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "buildInitialPlaceholderModels", "createBreakContent", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "timecard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "activeElapsedSeconds", "", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "previousPunchTypeItem", "getTimeCardModelsForToday", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeCardModelsForHistoricalDate", "dateTime", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeCardAndModels", "mode", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModelFactory$LoadMode;", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModelFactory$LoadMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadGeofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "workerId", "", "repairFacilityId", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LoadMode", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardModelFactory implements KoinComponent {

    /* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModelFactory$LoadMode;", "", "<init>", "(Ljava/lang/String;I)V", "LiveCard", "History", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private enum LoadMode {
        LiveCard,
        History;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LoadMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory$createInitialModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory", f = "TimeClockHomeCardModelFactory.kt", i = {0, 1, 2, 2, 2}, l = {72, 74, 85}, m = "createInitialModels", n = {"shouldLoadGeofenceSettings", "shouldLoadGeofenceSettings", "e", "previousDayUtc", "shouldLoadGeofenceSettings"}, nl = {74, 76, 89}, s = {"Z$0", "Z$0", "L$0", "L$1", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockHomeCardModelFactory.this.createInitialModels(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory$loadGeofenceSettings$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory", f = "TimeClockHomeCardModelFactory.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {479, 495}, m = "loadGeofenceSettings", n = {"timeCardService", "sharedAppViewModel", "workerId", "repairFacilityId", "timeCardService", "sharedAppViewModel", "response", "geoLocationService", "workerId", "repairFacilityId"}, nl = {484, 496}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
    static final class C09131 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C09131(Continuation<? super C09131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockHomeCardModelFactory.this.loadGeofenceSettings(null, 0, 0, this);
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public static /* synthetic */ Object createInitialModels$default(TimeClockHomeCardModelFactory timeClockHomeCardModelFactory, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = true;
        }
        return timeClockHomeCardModelFactory.createInitialModels(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0107, code lost:
    
        if (r0 == r4) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createInitialModels(boolean r27, kotlin.coroutines.Continuation<? super com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockInitialModels> r28) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory.createInitialModels(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final TimeClockInitialModels createStubModels() {
        return new TimeClockInitialModels(new TimeClockHomeCardModel((Long) null, PunchStatus.ClockedOut, (PunchTypeItem) null, (PunchTypeItem) null, CollectionsKt.emptyList(), (Long) 0L, (Long) 0L, (Long) 0L, (Long) 0L, false, false, false, CollectionsKt.emptyList(), new TimeClockHomeCardHeaderModel((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, (String) null, (PunchProcessType) null, (GetGeofenceSettingsByWorkerResponse) null, (List) null, (String) null, (List) null, 1378816, (DefaultConstructorMarker) null), new ClockedOutContentModel(Uuid.INSTANCE.random().toString(), "StubClockedOut", TimeClockUtil.INSTANCE.formattedTotalHours(0L), TimeClockUtil.Companion.clockedOutFormattedDateTime$default(TimeClockUtil.INSTANCE, null, 1, null)), null);
    }

    static /* synthetic */ TimeClockInitialModels buildErrorModels$default(TimeClockHomeCardModelFactory timeClockHomeCardModelFactory, TimeClockContentModelErrorType timeClockContentModelErrorType, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            exc = null;
        }
        return timeClockHomeCardModelFactory.buildErrorModels(timeClockContentModelErrorType, exc);
    }

    private final TimeClockInitialModels buildErrorModels(TimeClockContentModelErrorType errorType, Exception exception) {
        return new TimeClockInitialModels(new TimeClockHomeCardModel((Long) null, (PunchStatus) null, (PunchTypeItem) null, (PunchTypeItem) null, (List) null, (Long) null, (Long) null, (Long) null, (Long) null, true, false, false, (List) null, (TimeClockHomeCardHeaderModel) null, (String) null, (String) null, (PunchProcessType) null, (GetGeofenceSettingsByWorkerResponse) null, (List) null, (String) null, (List) null, 2096639, (DefaultConstructorMarker) null), TimeClockCardContentModelFactory.INSTANCE.buildContentModel(null, null, null, null, errorType, exception), null);
    }

    public final TimeClockInitialModels buildInitialPlaceholderModels() {
        return new TimeClockInitialModels(new TimeClockHomeCardModel((Long) null, (PunchStatus) null, (PunchTypeItem) null, (PunchTypeItem) null, (List) null, (Long) null, (Long) null, (Long) null, (Long) null, false, false, false, (List) null, (TimeClockHomeCardHeaderModel) null, (String) null, (String) null, (PunchProcessType) null, (GetGeofenceSettingsByWorkerResponse) null, (List) null, (String) null, (List) null, 2097151, (DefaultConstructorMarker) null), new ClockedOutContentModel("ClockedOut", "ClockedOut", TimeClockUtil.INSTANCE.formattedTotalHours(0L), TimeClockUtil.Companion.clockedOutFormattedDateTime$default(TimeClockUtil.INSTANCE, null, 1, null)), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnBreakContentModel createBreakContent(TimecardResponse timecard, long activeElapsedSeconds, PunchTypeItem punch, PunchTypeItem previousPunchTypeItem) {
        boolean z;
        long j;
        Long breakDurationInSeconds = punch.getBreakDurationInSeconds();
        long j2 = 0;
        long jLongValue = breakDurationInSeconds != null ? breakDurationInSeconds.longValue() : 0L;
        if (activeElapsedSeconds <= jLongValue) {
            z = false;
            j = 0;
            j2 = jLongValue - activeElapsedSeconds;
        } else {
            z = true;
            j = activeElapsedSeconds - jLongValue;
        }
        boolean z2 = z;
        String string = Uuid.INSTANCE.random().toString();
        long timecardId = timecard.getTimecardId();
        String str = TimeClockUtil.INSTANCE.formattedBreakTimerText(j2);
        String str2 = TimeClockUtil.INSTANCE.formattedBreakDurationText(jLongValue);
        LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(punch.getPunchInDateTime());
        if (punchInDateTime == null) {
            punchInDateTime = ServerClock.INSTANCE.nowUtc();
        }
        return new OnBreakContentModel(string, "OnBreak", timecardId, punch, previousPunchTypeItem, str, str2, z2, jLongValue, j2, j, 0L, 0.0d, punchInDateTime, 6144, (DefaultConstructorMarker) null);
    }

    public final Object getTimeCardModelsForToday(Continuation<? super TimeClockInitialModels> continuation) throws Exception {
        return getTimeCardAndModels(ServerClock.INSTANCE.nowUtc().toString(), LoadMode.LiveCard, continuation);
    }

    public final Object getTimeCardModelsForHistoricalDate(String str, Continuation<? super TimeClockInitialModels> continuation) throws Exception {
        return getTimeCardAndModels(str, LoadMode.History, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory$getTimeCardAndModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockInitialModels;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory$getTimeCardAndModels$2", f = "TimeClockHomeCardModelFactory.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {240, 254, 262, 287, 302, 426}, m = "invokeSuspend", n = {"timeCardService", "sharedAppViewModel", "workerId", "userId", "repairFacilityId", "timeCardService", "sharedAppViewModel", "geofenceSettings", "workerId", "userId", "repairFacilityId", "timeCardService", "sharedAppViewModel", "geofenceSettings", "getTimeCardResponse", "timecard", "workerId", "userId", "repairFacilityId", "timeCardService", "sharedAppViewModel", "geofenceSettings", "getTimeCardResponse", "timecard", "workerId", "userId", "repairFacilityId", "hasPastTimeCardActivePunch", "timeCardService", "sharedAppViewModel", "geofenceSettings", "getTimeCardResponse", "timecard", "roSearchResponse", "workfileSeachService", "workerId", "userId", "repairFacilityId", "hasPastTimeCardActivePunch", "timeCardService", "sharedAppViewModel", "geofenceSettings", "getTimeCardResponse", "timecard", "roSearchResponse", "workfileSeachService", "workfileSearchResults", "punchItems", "currentActivePunch", "previousPunchTypeItem", "effectivePunchStatus", "completedPunches", "contentModel", "lastPunchRepairOrderIds", "headerModel", "workerId", "userId", "repairFacilityId", "hasPastTimeCardActivePunch", "hasVoidedOpenPunch", "activeElapsedSeconds", "workedHoursInSeconds", "paidBreakHoursInSeconds", "unpaidBreakHoursInSeconds", "totalHoursInSeconds"}, nl = {241, 258, 267, 301, 304, 433}, s = {"L$0", "L$1", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "I$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "J$0", "I$1", "Z$0", "I$2", "J$1", "J$2", "J$3", "J$4", "J$5"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimeClockInitialModels>, Object> {
        final /* synthetic */ String $dateTime;
        final /* synthetic */ LoadMode $mode;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
        long J$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory$getTimeCardAndModels$2$WhenMappings */
        /* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[PunchValidationFailureReason.values().length];
                try {
                    iArr[PunchValidationFailureReason.LocationAccessError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PunchValidationFailureReason.OutOfGeofenceArea.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PunchValidationFailureReason.OutsideProductionHours.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PunchValidationFailureReason.NoProductionHoursAvailable.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[PunchStatus.values().length];
                try {
                    iArr2[PunchStatus.ClockedOut.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[PunchStatus.ClockedIn.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[PunchStatus.OnBreak.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LoadMode loadMode, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mode = loadMode;
            this.$dateTime = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardModelFactory.this.new AnonymousClass2(this.$mode, this.$dateTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimeClockInitialModels> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:106:0x03b4  */
        /* JADX WARN: Code duplicated, block: B:107:0x03c1  */
        /* JADX WARN: Code duplicated, block: B:110:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:117:0x03ed  */
        /* JADX WARN: Code duplicated, block: B:123:0x0417 A[LOOP:5: B:121:0x0411->B:123:0x0417, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:127:0x0443  */
        /* JADX WARN: Code duplicated, block: B:136:0x0465  */
        /* JADX WARN: Code duplicated, block: B:144:0x04d9  */
        /* JADX WARN: Code duplicated, block: B:148:0x04f5  */
        /* JADX WARN: Code duplicated, block: B:155:0x051c  */
        /* JADX WARN: Code duplicated, block: B:163:0x0540  */
        /* JADX WARN: Code duplicated, block: B:178:0x0574  */
        /* JADX WARN: Code duplicated, block: B:180:0x0577 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:182:0x057c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:188:0x0589  */
        /* JADX WARN: Code duplicated, block: B:197:0x05c0  */
        /* JADX WARN: Code duplicated, block: B:212:0x060a  */
        /* JADX WARN: Code duplicated, block: B:214:0x0610  */
        /* JADX WARN: Code duplicated, block: B:225:0x0643  */
        /* JADX WARN: Code duplicated, block: B:229:0x065b  */
        /* JADX WARN: Code duplicated, block: B:231:0x0671  */
        /* JADX WARN: Code duplicated, block: B:236:0x0691  */
        /* JADX WARN: Code duplicated, block: B:238:0x069d  */
        /* JADX WARN: Code duplicated, block: B:239:0x06a2  */
        /* JADX WARN: Code duplicated, block: B:244:0x06b7  */
        /* JADX WARN: Code duplicated, block: B:246:0x06cb  */
        /* JADX WARN: Code duplicated, block: B:253:0x06ed  */
        /* JADX WARN: Code duplicated, block: B:255:0x06f9  */
        /* JADX WARN: Code duplicated, block: B:256:0x06fe  */
        /* JADX WARN: Code duplicated, block: B:261:0x0714  */
        /* JADX WARN: Code duplicated, block: B:263:0x072a  */
        /* JADX WARN: Code duplicated, block: B:270:0x0751  */
        /* JADX WARN: Code duplicated, block: B:272:0x075d  */
        /* JADX WARN: Code duplicated, block: B:273:0x0762  */
        /* JADX WARN: Code duplicated, block: B:277:0x0772  */
        /* JADX WARN: Code duplicated, block: B:278:0x077b  */
        /* JADX WARN: Code duplicated, block: B:280:0x077e  */
        /* JADX WARN: Code duplicated, block: B:282:0x078b  */
        /* JADX WARN: Code duplicated, block: B:284:0x078e  */
        /* JADX WARN: Code duplicated, block: B:286:0x0791  */
        /* JADX WARN: Code duplicated, block: B:287:0x07b8  */
        /* JADX WARN: Code duplicated, block: B:289:0x07be  */
        /* JADX WARN: Code duplicated, block: B:290:0x080e  */
        /* JADX WARN: Code duplicated, block: B:292:0x0844  */
        /* JADX WARN: Code duplicated, block: B:294:0x087d  */
        /* JADX WARN: Code duplicated, block: B:320:0x090b  */
        /* JADX WARN: Code duplicated, block: B:323:0x0915  */
        /* JADX WARN: Code duplicated, block: B:324:0x0918  */
        /* JADX WARN: Code duplicated, block: B:326:0x091c  */
        /* JADX WARN: Code duplicated, block: B:327:0x0927  */
        /* JADX WARN: Code duplicated, block: B:335:0x095c  */
        /* JADX WARN: Code duplicated, block: B:361:0x09e7  */
        /* JADX WARN: Code duplicated, block: B:367:0x0a20 A[Catch: Exception -> 0x0a52, LOOP:0: B:365:0x0a1a->B:367:0x0a20, LOOP_END, TryCatch #7 {Exception -> 0x0a52, blocks: (B:364:0x0a0d, B:365:0x0a1a, B:367:0x0a20, B:368:0x0a3a), top: B:421:0x0a0d }] */
        /* JADX WARN: Code duplicated, block: B:386:0x0ac4  */
        /* JADX WARN: Code duplicated, block: B:387:0x0acf  */
        /* JADX WARN: Code duplicated, block: B:389:0x0ad3  */
        /* JADX WARN: Code duplicated, block: B:390:0x0ada  */
        /* JADX WARN: Code duplicated, block: B:392:0x0ade  */
        /* JADX WARN: Code duplicated, block: B:393:0x0ae5  */
        /* JADX WARN: Code duplicated, block: B:395:0x0ae9  */
        /* JADX WARN: Code duplicated, block: B:396:0x0af0  */
        /* JADX WARN: Code duplicated, block: B:398:0x0af4  */
        /* JADX WARN: Code duplicated, block: B:400:0x0afa  */
        /* JADX WARN: Code duplicated, block: B:429:0x093c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:446:0x0468 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:450:0x03e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:454:0x0451 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:455:0x0458 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:458:0x043d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:460:0x0503 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:464:0x0529 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:467:0x0516 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:485:0x0674 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:491:0x06d6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:498:0x0735 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x0204  */
        /* JADX WARN: Code duplicated, block: B:514:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:515:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:516:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x0215 A[Catch: PunchValidationException -> 0x0108, Exception -> 0x023c, TRY_ENTER, TryCatch #19 {PunchValidationException -> 0x0108, Exception -> 0x023c, blocks: (B:14:0x0101, B:55:0x0239, B:52:0x0215), top: B:437:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0238  */
        /* JADX WARN: Code duplicated, block: B:78:0x02cf  */
        /* JADX WARN: Code duplicated, block: B:81:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:82:0x02f5  */
        /* JADX WARN: Code duplicated, block: B:86:0x033b  */
        /* JADX WARN: Code duplicated, block: B:89:0x0343  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v7, types: [kotlin.jvm.functions.Function0, org.koin.core.qualifier.Qualifier] */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.functions.Function0, org.koin.core.qualifier.Qualifier] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r21v11 java.lang.Object, still in use, count: 2, list:
              (r21v11 java.lang.Object) from 0x03b0: PHI (r21 I:??) = (r21v8 java.lang.Object), (r21v11 java.lang.Object) binds: [B:103:0x03ae, B:448:0x03b0] A[DONT_GENERATE, DONT_INLINE]
              (r21v11 java.lang.Object) from 0x039f: CHECK_CAST (com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResult) (r21v11 java.lang.Object)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r56) {
            /*
                Method dump skipped, instruction units count: 2900
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getTimeCardAndModels(String str, LoadMode loadMode, Continuation<? super TimeClockInitialModels> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(loadMode, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadGeofenceSettings(ITimeCardService iTimeCardService, int i, int i2, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) throws Exception {
        C09131 c09131;
        Scope rootScope;
        SharedAppViewModel sharedAppViewModel;
        Object geofenceSettings;
        Scope rootScope2;
        GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse;
        if (continuation instanceof C09131) {
            c09131 = (C09131) continuation;
            if ((c09131.label & Integer.MIN_VALUE) != 0) {
                c09131.label -= Integer.MIN_VALUE;
            } else {
                c09131 = new C09131(continuation);
            }
        } else {
            c09131 = new C09131(continuation);
        }
        Object objRequestLocationPermission = c09131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09131.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objRequestLocationPermission);
                    TimeClockHomeCardModelFactory timeClockHomeCardModelFactory = this;
                    if (timeClockHomeCardModelFactory instanceof KoinScopeComponent) {
                        rootScope = ((KoinScopeComponent) timeClockHomeCardModelFactory).getScope();
                    } else {
                        rootScope = timeClockHomeCardModelFactory.getKoin().getScopeRegistry().getRootScope();
                    }
                    sharedAppViewModel = (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
                    int userId = (int) sharedAppViewModel.getUserId();
                    c09131.L$0 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                    c09131.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                    c09131.I$0 = i;
                    c09131.I$1 = i2;
                    c09131.label = 1;
                    geofenceSettings = iTimeCardService.getGeofenceSettings(i, userId, i2, c09131);
                    if (geofenceSettings == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    i2 = c09131.I$1;
                    i = c09131.I$0;
                    SharedAppViewModel sharedAppViewModel2 = (SharedAppViewModel) c09131.L$1;
                    ITimeCardService iTimeCardService2 = (ITimeCardService) c09131.L$0;
                    ResultKt.throwOnFailure(objRequestLocationPermission);
                    sharedAppViewModel = sharedAppViewModel2;
                    iTimeCardService = iTimeCardService2;
                    geofenceSettings = objRequestLocationPermission;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c09131.I$1;
                    int i5 = c09131.I$0;
                    getGeofenceSettingsByWorkerResponse = (GetGeofenceSettingsByWorkerResponse) c09131.L$2;
                    ResultKt.throwOnFailure(objRequestLocationPermission);
                }
                return getGeofenceSettingsByWorkerResponse;
                GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse2 = (GetGeofenceSettingsByWorkerResponse) geofenceSettings;
                List<LocationGeofenceSetting> geofenceSettings2 = getGeofenceSettingsByWorkerResponse2 != null ? getGeofenceSettingsByWorkerResponse2.getGeofenceSettings() : null;
                if (geofenceSettings2 == null || geofenceSettings2.isEmpty()) {
                    return getGeofenceSettingsByWorkerResponse2;
                }
                TimeClockHomeCardModelFactory timeClockHomeCardModelFactory2 = this;
                if (timeClockHomeCardModelFactory2 instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) timeClockHomeCardModelFactory2).getScope();
                } else {
                    rootScope2 = timeClockHomeCardModelFactory2.getKoin().getScopeRegistry().getRootScope();
                }
                IGeoLocationService iGeoLocationService = (IGeoLocationService) rootScope2.get(Reflection.getOrCreateKotlinClass(IGeoLocationService.class), null, null);
                c09131.L$0 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                c09131.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                c09131.L$2 = getGeofenceSettingsByWorkerResponse2;
                c09131.L$3 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
                c09131.I$0 = i;
                c09131.I$1 = i2;
                c09131.label = 2;
                objRequestLocationPermission = iGeoLocationService.requestLocationPermission(c09131);
                if (objRequestLocationPermission != coroutine_suspended) {
                    getGeofenceSettingsByWorkerResponse = getGeofenceSettingsByWorkerResponse2;
                    return getGeofenceSettingsByWorkerResponse;
                }
                return coroutine_suspended;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                throw new LocationPermissionException("Failed to request location permission", e2);
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new GeofenceException("Failed to load geofence settings", e4);
        }
    }
}
