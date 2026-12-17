package com.cccis.cccone.services.location;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.services.calendar.CalendarEventsError;
import com.cccis.cccone.services.calendar.CalendarEventsResult;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.OpenTasksResult;
import com.cccis.cccone.services.workfile.TasksError;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.tools.ConcurrencyUtilKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e0&H\u0016¢\u0006\u0002\u0010(JB\u0010)\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e0&H\u0082@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0082@¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0002J\u0017\u00101\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0082@¢\u0006\u0002\u0010/J\u0016\u00105\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0082@¢\u0006\u0002\u0010/J\u0016\u00106\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0082@¢\u0006\u0002\u0010/J\u0010\u00107\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020 H\u0002J\u0010\u00108\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020'H\u0002J\u001f\u0010;\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0002\u0010<JA\u0010=\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e0&H\u0016¢\u0006\u0002\u0010(J\b\u0010D\u001a\u00020\u001eH\u0002J\b\u0010E\u001a\u00020\u001eH\u0002J\b\u0010F\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/cccis/cccone/services/location/LocationBasedDataUpdateService;", "Lcom/cccis/cccone/services/location/ILocationBasedDataUpdateService;", "Lkotlinx/coroutines/CoroutineScope;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "mruSearchTermService", "Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "mruWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "calendarService", "Lcom/cccis/cccone/services/calendar/ICalendarService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "tasksServiceFactory", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/services/workfile/IMruSearchTermService;Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;Lcom/cccis/cccone/services/calendar/ICalendarService;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "updatesContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "setLocation", "", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "oldLocationId", "", "onLocationUpdateSuccess", "Lkotlin/Function0;", "onLocationUpdateFailed", "Lkotlin/Function1;", "", "(Lcom/cccis/cccone/domainobjects/RepairFacility;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "launchUpdateTasks", "successCallback", "errorCallback", "(Lcom/cccis/cccone/domainobjects/RepairFacility;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReferenceDataAsync", FirebaseAnalytics.Param.LOCATION, "(Lcom/cccis/cccone/domainobjects/RepairFacility;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMruServices", "revertMruServices", "locationId", "(Ljava/lang/Integer;)V", "updateWorkfileSearchAsync", "updateCalendarEventsAsync", "updateWorkerTasksAsync", "restartPendoAsync", "onUpdateBegin", "onUpdateError", "throwable", "onUpdateCompleted", "(Lcom/cccis/cccone/domainobjects/RepairFacility;Ljava/lang/Integer;)V", "requestLocationUpdate", "reauthEventSubscriber", "", "isRegistered", "Ljava/util/concurrent/atomic/AtomicBoolean;", "didReauth", "onReauthAction", "onReauth", "registerSubscriber", "unregisterSubscriber", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationBasedDataUpdateService implements ILocationBasedDataUpdateService, CoroutineScope {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ICalendarService calendarService;
    private final CoroutineContext coroutineContext;
    private final AtomicBoolean didReauth;
    private final Bus eventBus;
    private final AtomicBoolean isRegistered;
    private final IMruSearchTermService mruSearchTermService;
    private final IMruWorkfilesService mruWorkfilesService;
    private Function0<Unit> onReauthAction;
    private final IAndroidPendoService pendoService;
    private Object reauthEventSubscriber;
    private final ReferenceDataService referenceDataService;
    private final ITasksServiceFactory tasksServiceFactory;
    private final ExecutorCoroutineDispatcher updatesContext;
    private final IWorkfileSearchService workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$1, reason: invalid class name */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService", f = "LocationBasedDataUpdateService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {66, 86}, m = "launchUpdateTasks", n = {"repairFacility", "oldLocationId", "successCallback", "errorCallback", "repairFacility", "oldLocationId", "successCallback", "errorCallback", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, nl = {84, 92}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationBasedDataUpdateService.this.launchUpdateTasks(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$updateCalendarEventsAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService", f = "LocationBasedDataUpdateService.kt", i = {0}, l = {139}, m = "updateCalendarEventsAsync", n = {FirebaseAnalytics.Param.LOCATION}, nl = {140}, s = {"L$0"}, v = 2)
    static final class C09961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09961(Continuation<? super C09961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationBasedDataUpdateService.this.updateCalendarEventsAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$updateReferenceDataAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService", f = "LocationBasedDataUpdateService.kt", i = {0}, l = {108}, m = "updateReferenceDataAsync", n = {FirebaseAnalytics.Param.LOCATION}, nl = {109}, s = {"L$0"}, v = 2)
    static final class C09971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09971(Continuation<? super C09971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationBasedDataUpdateService.this.updateReferenceDataAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$updateWorkerTasksAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService", f = "LocationBasedDataUpdateService.kt", i = {0}, l = {150}, m = "updateWorkerTasksAsync", n = {FirebaseAnalytics.Param.LOCATION}, nl = {151}, s = {"L$0"}, v = 2)
    static final class C09981 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09981(Continuation<? super C09981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationBasedDataUpdateService.this.updateWorkerTasksAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$updateWorkfileSearchAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService", f = "LocationBasedDataUpdateService.kt", i = {0}, l = {133}, m = "updateWorkfileSearchAsync", n = {FirebaseAnalytics.Param.LOCATION}, nl = {134}, s = {"L$0"}, v = 2)
    static final class C09991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09991(Continuation<? super C09991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationBasedDataUpdateService.this.updateWorkfileSearchAsync(null, this);
        }
    }

    @Inject
    public LocationBasedDataUpdateService(IWorkfileSearchService workfileSearchService, IMruSearchTermService mruSearchTermService, IMruWorkfilesService mruWorkfilesService, ICalendarService calendarService, ReferenceDataService referenceDataService, AppViewModel appViewModel, Bus eventBus, ITasksServiceFactory tasksServiceFactory, IAndroidPendoService pendoService) {
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(mruSearchTermService, "mruSearchTermService");
        Intrinsics.checkNotNullParameter(mruWorkfilesService, "mruWorkfilesService");
        Intrinsics.checkNotNullParameter(calendarService, "calendarService");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(tasksServiceFactory, "tasksServiceFactory");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        this.workfileSearchService = workfileSearchService;
        this.mruSearchTermService = mruSearchTermService;
        this.mruWorkfilesService = mruWorkfilesService;
        this.calendarService = calendarService;
        this.referenceDataService = referenceDataService;
        this.appViewModel = appViewModel;
        this.eventBus = eventBus;
        this.tasksServiceFactory = tasksServiceFactory;
        this.pendoService = pendoService;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.updatesContext = ConcurrencyUtilKt.fixedThreadDispatcher(2);
        eventBus.register(this);
        this.isRegistered = new AtomicBoolean(false);
        this.didReauth = new AtomicBoolean(false);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.services.location.ILocationBasedDataUpdateService
    public void setLocation(RepairFacility repairFacility, Integer oldLocationId, Function0<Unit> onLocationUpdateSuccess, Function1<? super Throwable, Unit> onLocationUpdateFailed) {
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        Intrinsics.checkNotNullParameter(onLocationUpdateSuccess, "onLocationUpdateSuccess");
        Intrinsics.checkNotNullParameter(onLocationUpdateFailed, "onLocationUpdateFailed");
        Tracer.traceDebug("Updating location based data services for new location '" + repairFacility.name + "'...", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, this.updatesContext, null, new C09951(repairFacility, oldLocationId, onLocationUpdateSuccess, onLocationUpdateFailed, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$setLocation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$setLocation$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, nl = {53}, s = {}, v = 2)
    static final class C09951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $oldLocationId;
        final /* synthetic */ Function1<Throwable, Unit> $onLocationUpdateFailed;
        final /* synthetic */ Function0<Unit> $onLocationUpdateSuccess;
        final /* synthetic */ RepairFacility $repairFacility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09951(RepairFacility repairFacility, Integer num, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super C09951> continuation) {
            super(2, continuation);
            this.$repairFacility = repairFacility;
            this.$oldLocationId = num;
            this.$onLocationUpdateSuccess = function0;
            this.$onLocationUpdateFailed = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationBasedDataUpdateService.this.new C09951(this.$repairFacility, this.$oldLocationId, this.$onLocationUpdateSuccess, this.$onLocationUpdateFailed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocationBasedDataUpdateService.this.onUpdateBegin(this.$repairFacility);
                this.label = 1;
                if (LocationBasedDataUpdateService.this.launchUpdateTasks(this.$repairFacility, this.$oldLocationId, this.$onLocationUpdateSuccess, this.$onLocationUpdateFailed, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final LocationBasedDataUpdateService locationBasedDataUpdateService = LocationBasedDataUpdateService.this;
            final RepairFacility repairFacility = this.$repairFacility;
            final Integer num = this.$oldLocationId;
            final Function0<Unit> function0 = this.$onLocationUpdateSuccess;
            final Function1<Throwable, Unit> function1 = this.$onLocationUpdateFailed;
            locationBasedDataUpdateService.onReauthAction = new Function0() { // from class: com.cccis.cccone.services.location.LocationBasedDataUpdateService$setLocation$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LocationBasedDataUpdateService.C09951.invokeSuspend$lambda$0(locationBasedDataUpdateService, repairFacility, num, function0, function1);
                }
            };
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$0(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Integer num, Function0 function0, Function1 function1) {
            locationBasedDataUpdateService.onUpdateBegin(repairFacility);
            locationBasedDataUpdateService.setLocation(repairFacility, num, function0, function1);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6) == r7) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object launchUpdateTasks(com.cccis.cccone.p002domainobjects.RepairFacility r13, java.lang.Integer r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.location.LocationBasedDataUpdateService.launchUpdateTasks(com.cccis.cccone.domainobjects.RepairFacility, java.lang.Integer, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2, reason: invalid class name */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2", f = "LocationBasedDataUpdateService.kt", i = {0, 0, 1, 1}, l = {78, 80}, m = "invokeSuspend", n = {"$this$coroutineScope", "deferredsList", "$this$coroutineScope", "deferredsList"}, nl = {80, 82}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $oldLocationId;
        final /* synthetic */ RepairFacility $repairFacility;
        final /* synthetic */ Function0<Unit> $successCallback;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RepairFacility repairFacility, Integer num, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairFacility = repairFacility;
            this.$oldLocationId = num;
            this.$successCallback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = LocationBasedDataUpdateService.this.new AnonymousClass2(this.$repairFacility, this.$oldLocationId, this.$successCallback, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0108, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.services.location.LocationBasedDataUpdateService.AnonymousClass2.AnonymousClass13(r10.$successCallback, null), r10) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 279
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.location.LocationBasedDataUpdateService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.updateMruServices(this.$repairFacility);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$3", f = "LocationBasedDataUpdateService.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.updateWorkfileSearchAsync(this.$repairFacility, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$5", f = "LocationBasedDataUpdateService.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.updateReferenceDataAsync(this.$repairFacility, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$7", f = "LocationBasedDataUpdateService.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.updateCalendarEventsAsync(this.$repairFacility, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$9, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$9", f = "LocationBasedDataUpdateService.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass9(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass9> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass9(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.updateWorkerTasksAsync(this.$repairFacility, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$11, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$11", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RepairFacility $repairFacility;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass11(LocationBasedDataUpdateService locationBasedDataUpdateService, RepairFacility repairFacility, Continuation<? super AnonymousClass11> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$repairFacility = repairFacility;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass11(this.this$0, this.$repairFacility, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.restartPendoAsync(this.$repairFacility);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$13, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$2$13", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function0<Unit> $successCallback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass13(Function0<Unit> function0, Continuation<? super AnonymousClass13> continuation) {
                super(2, continuation);
                this.$successCallback = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass13(this.$successCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass13) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$successCallback.invoke();
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$3, reason: invalid class name */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$3", f = "LocationBasedDataUpdateService.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {90}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $oldLocationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Integer num, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$oldLocationId = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationBasedDataUpdateService.this.new AnonymousClass3(this.$oldLocationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$3$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Integer $oldLocationId;
            int label;
            final /* synthetic */ LocationBasedDataUpdateService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LocationBasedDataUpdateService locationBasedDataUpdateService, Integer num, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = locationBasedDataUpdateService;
                this.$oldLocationId = num;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$oldLocationId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.revertMruServices(this.$oldLocationId);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass1(LocationBasedDataUpdateService.this, this.$oldLocationId, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$4, reason: invalid class name */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$launchUpdateTasks$4", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $error;
        final /* synthetic */ Function1<Throwable, Unit> $errorCallback;
        int label;
        final /* synthetic */ LocationBasedDataUpdateService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Throwable th, LocationBasedDataUpdateService locationBasedDataUpdateService, Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$error = th;
            this.this$0 = locationBasedDataUpdateService;
            this.$errorCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$error, this.this$0, this.$errorCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(this.$error, Reflection.getOrCreateKotlinClass(InvalidServerSessionException.class)))) {
                this.this$0.registerSubscriber();
            }
            this.$errorCallback.invoke(this.$error);
            this.this$0.onUpdateError(this.$error);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object updateReferenceDataAsync(RepairFacility repairFacility, Continuation<? super Unit> continuation) {
        C09971 c09971;
        if (continuation instanceof C09971) {
            c09971 = (C09971) continuation;
            if ((c09971.label & Integer.MIN_VALUE) != 0) {
                c09971.label -= Integer.MIN_VALUE;
            } else {
                c09971 = new C09971(continuation);
            }
        } else {
            c09971 = new C09971(continuation);
        }
        Object obj = c09971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09971.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Tracer.traceDebug("Updating reference data for repairFacility '" + repairFacility.name + "'...", new Object[0]);
                ReferenceDataService referenceDataService = this.referenceDataService;
                int i2 = this.appViewModel.getRepairer().id;
                int i3 = repairFacility.id;
                c09971.L$0 = repairFacility;
                c09971.label = 1;
                if (referenceDataService.getAllReferenceDataAsync(i2, i3, c09971) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                repairFacility = (RepairFacility) c09971.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Tracer.traceDebug("Successfully downloaded reference data for repairFacility '" + repairFacility.name + "'", new Object[0]);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to get reference data for location: " + repairFacility.id, new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMruServices(RepairFacility location) {
        Tracer.traceDebug("Updating locations on MruServices for repairFacility '" + location.name + "'...", new Object[0]);
        this.mruSearchTermService.onLocationChanged(location);
        this.mruWorkfilesService.onLocationChanged(location);
        Tracer.traceDebug("Finished updating locations on MruServices for repairFacility '" + location.name + "'", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void revertMruServices(Integer locationId) {
        if (locationId != null) {
            int iIntValue = locationId.intValue();
            Tracer.traceWarning("Reverting locations on MruServices for repairFacilityId '" + iIntValue + "'...", new Object[0]);
            this.mruSearchTermService.onLocationChanged(iIntValue);
            this.mruWorkfilesService.onLocationChanged(iIntValue);
            Tracer.traceWarning("Finished locations on MruServices for repairFacilityId '" + iIntValue + "'", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateWorkfileSearchAsync(RepairFacility repairFacility, Continuation<? super Unit> continuation) {
        C09991 c09991;
        if (continuation instanceof C09991) {
            c09991 = (C09991) continuation;
            if ((c09991.label & Integer.MIN_VALUE) != 0) {
                c09991.label -= Integer.MIN_VALUE;
            } else {
                c09991 = new C09991(continuation);
            }
        } else {
            c09991 = new C09991(continuation);
        }
        Object obj = c09991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09991.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Tracer.traceDebug("Searching workfiles for repairFacility '" + repairFacility.name + "'...", new Object[0]);
            IWorkfileSearchService iWorkfileSearchService = this.workfileSearchService;
            int i2 = repairFacility.id;
            c09991.L$0 = repairFacility;
            c09991.label = 1;
            if (iWorkfileSearchService.searchAsync(i2, c09991) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            repairFacility = (RepairFacility) c09991.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Tracer.traceDebug("Finished searching workfiles for repairFacility " + repairFacility.name, new Object[0]);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateCalendarEventsAsync(RepairFacility repairFacility, Continuation<? super Unit> continuation) {
        C09961 c09961;
        Throwable throwable;
        if (continuation instanceof C09961) {
            c09961 = (C09961) continuation;
            if ((c09961.label & Integer.MIN_VALUE) != 0) {
                c09961.label -= Integer.MIN_VALUE;
            } else {
                c09961 = new C09961(continuation);
            }
        } else {
            c09961 = new C09961(continuation);
        }
        Object calendarAsync = c09961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(calendarAsync);
            Tracer.traceDebug("Getting calendar events for repairFacility '" + repairFacility.name + "'...", new Object[0]);
            ICalendarService iCalendarService = this.calendarService;
            int i2 = repairFacility.id;
            c09961.L$0 = repairFacility;
            c09961.label = 1;
            calendarAsync = iCalendarService.getCalendarAsync(i2, c09961);
            if (calendarAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            repairFacility = (RepairFacility) c09961.L$0;
            ResultKt.throwOnFailure(calendarAsync);
        }
        CalendarEventsError error = ((CalendarEventsResult) calendarAsync).getError();
        if (error != null && (throwable = error.getThrowable()) != null) {
            Tracer.traceError(throwable, "Failed to update Calendar events for location: " + repairFacility.name, new Object[0]);
        }
        Tracer.traceDebug("Finished getting calendar events for repairFacility '" + repairFacility.name + "'", new Object[0]);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateWorkerTasksAsync(RepairFacility repairFacility, Continuation<? super Unit> continuation) {
        C09981 c09981;
        Throwable throwable;
        if (continuation instanceof C09981) {
            c09981 = (C09981) continuation;
            if ((c09981.label & Integer.MIN_VALUE) != 0) {
                c09981.label -= Integer.MIN_VALUE;
            } else {
                c09981 = new C09981(continuation);
            }
        } else {
            c09981 = new C09981(continuation);
        }
        Object openTasksAsync = c09981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09981.label;
        if (i == 0) {
            ResultKt.throwOnFailure(openTasksAsync);
            Tracer.traceDebug("Getting worker tasks for repairFacility '" + repairFacility.name + "'...", new Object[0]);
            ITasksService iTasksServiceCreate = this.tasksServiceFactory.create(repairFacility.id);
            c09981.L$0 = repairFacility;
            c09981.label = 1;
            openTasksAsync = iTasksServiceCreate.getOpenTasksAsync(c09981);
            if (openTasksAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            repairFacility = (RepairFacility) c09981.L$0;
            ResultKt.throwOnFailure(openTasksAsync);
        }
        TasksError error = ((OpenTasksResult) openTasksAsync).getError();
        if (error != null && (throwable = error.getThrowable()) != null) {
            Tracer.traceError(throwable, "Failed to update worker tasks for location: " + repairFacility.name, new Object[0]);
        }
        Tracer.traceDebug("Finished getting worker tasks for repairFacility '" + repairFacility.name + "'", new Object[0]);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartPendoAsync(RepairFacility location) {
        Tracer.traceDebug("Restarting Pendo for repairFacility '" + location.name + "'...", new Object[0]);
        if (this.pendoService.restartPendoSession() == null) {
            Tracer.traceError(new CCCBusinessLogicException("Pendo could not restart", null, 0, 6, null), "Failed to restart Pendo for location: " + location.name, new Object[0]);
            Unit unit = Unit.INSTANCE;
        }
        Tracer.traceDebug("Finished Restarting Pendo for repairFacility '" + location.name + "'", new Object[0]);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateBegin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateBegin$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RepairFacility $repairFacility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09911(RepairFacility repairFacility, Continuation<? super C09911> continuation) {
            super(2, continuation);
            this.$repairFacility = repairFacility;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationBasedDataUpdateService.this.new C09911(this.$repairFacility, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LocationBasedDataUpdateService.this.eventBus.post(new LocationBasedDataBeginUpdateEvent(new LocationUpdateRequest(this.$repairFacility)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUpdateBegin(RepairFacility repairFacility) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C09911(repairFacility, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateError$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $throwable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09931(Throwable th, Continuation<? super C09931> continuation) {
            super(2, continuation);
            this.$throwable = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationBasedDataUpdateService.this.new C09931(this.$throwable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LocationBasedDataUpdateService.this.eventBus.post(new LocationBasedDataFailedUpdateEvent(this.$throwable));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUpdateError(Throwable throwable) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C09931(throwable, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateCompleted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LocationBasedDataUpdateService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.location.LocationBasedDataUpdateService$onUpdateCompleted$1", f = "LocationBasedDataUpdateService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $oldLocationId;
        final /* synthetic */ RepairFacility $repairFacility;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09921(RepairFacility repairFacility, Integer num, Continuation<? super C09921> continuation) {
            super(2, continuation);
            this.$repairFacility = repairFacility;
            this.$oldLocationId = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationBasedDataUpdateService.this.new C09921(this.$repairFacility, this.$oldLocationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LocationBasedDataUpdateService.this.eventBus.post(new LocationBasedDataUpdatedEvent(this.$repairFacility, this.$oldLocationId));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUpdateCompleted(RepairFacility repairFacility, Integer oldLocationId) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C09921(repairFacility, oldLocationId, null), 3, null);
    }

    @Override // com.cccis.cccone.services.location.ILocationBasedDataUpdateService
    public void requestLocationUpdate(RepairFacility repairFacility, Integer oldLocationId, Function0<Unit> onLocationUpdateSuccess, Function1<? super Throwable, Unit> onLocationUpdateFailed) {
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        Intrinsics.checkNotNullParameter(onLocationUpdateSuccess, "onLocationUpdateSuccess");
        Intrinsics.checkNotNullParameter(onLocationUpdateFailed, "onLocationUpdateFailed");
        this.reauthEventSubscriber = null;
        this.onReauthAction = null;
        this.didReauth.set(false);
        this.isRegistered.set(false);
        setLocation(repairFacility, oldLocationId, onLocationUpdateSuccess, onLocationUpdateFailed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReauth() {
        this.didReauth.set(true);
        Function0<Unit> function0 = this.onReauthAction;
        if (function0 != null) {
            function0.invoke();
        }
        this.onReauthAction = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerSubscriber() {
        if (this.reauthEventSubscriber != null) {
            return;
        }
        Object obj = new Object() { // from class: com.cccis.cccone.services.location.LocationBasedDataUpdateService.registerSubscriber.1
            @Subscribe
            public final void onUserReauthenticated(UserReauthenticatedEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LocationBasedDataUpdateService.this.onReauth();
                LocationBasedDataUpdateService.this.unregisterSubscriber();
            }
        };
        this.reauthEventSubscriber = obj;
        this.eventBus.register(obj);
        this.isRegistered.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterSubscriber() {
        if (this.reauthEventSubscriber == null || !this.isRegistered.get()) {
            return;
        }
        this.eventBus.unregister(this.reauthEventSubscriber);
        this.reauthEventSubscriber = null;
        this.isRegistered.set(false);
    }
}
