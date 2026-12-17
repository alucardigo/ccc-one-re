package com.cccis.cccone.views.home.appointments;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.p002domainobjects.CalendarEvent;
import com.cccis.cccone.p002domainobjects.CalendarRepairOrderInfo;
import com.cccis.cccone.p002domainobjects.CalendarWorkerTask;
import com.cccis.cccone.p002domainobjects.CalendarWorkerTaskType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Repairer;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.calendar.CalendarEventsError;
import com.cccis.cccone.services.calendar.CalendarEventsResult;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.CalendarEventType;
import com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.NoAppointmentViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppointmentsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\u0016\u0010\u001c\u001a\u00020\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000eH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001fH\u0002J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/AppointmentsViewModel;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchBaseViewModel;", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "", "wfSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "calendarService", "Lcom/cccis/cccone/services/calendar/ICalendarService;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/calendar/ICalendarService;)V", "liveAppointments", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/cccis/cccone/views/home/appointments/item/IAppointmentItemViewModel;", "appointments", "Landroidx/lifecycle/LiveData;", "getAppointments", "()Landroidx/lifecycle/LiveData;", "setAppointments", "(Landroidx/lifecycle/LiveData;)V", "loadAppointments", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "refreshContent", "updateState", RemoteConfigConstants.ResponseFieldKey.STATE, "filterCalendarEvents", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "events", "getDropTime", "Ljava/util/Date;", "event", "getWorkfileSearchResultItem", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "vm", "Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel;", "roId", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppointmentsViewModel extends WorkfileSearchBaseViewModel implements IRefreshableContent<Object> {
    public static final int $stable = 8;
    private LiveData<List<IAppointmentItemViewModel>> appointments;
    private final ICalendarService calendarService;
    private final MutableLiveData<List<IAppointmentItemViewModel>> liveAppointments;

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.IWorkfileSearchBaseViewModel
    public void refreshContent() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AppointmentsViewModel(IWorkfileSearchService wfSearchService, AppViewModel appViewModel, ICalendarService calendarService) {
        super(wfSearchService, appViewModel);
        Intrinsics.checkNotNullParameter(wfSearchService, "wfSearchService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(calendarService, "calendarService");
        this.calendarService = calendarService;
        MutableLiveData<List<IAppointmentItemViewModel>> mutableLiveData = new MutableLiveData<>();
        this.liveAppointments = mutableLiveData;
        this.appointments = mutableLiveData;
    }

    public final LiveData<List<IAppointmentItemViewModel>> getAppointments() {
        return this.appointments;
    }

    public final void setAppointments(LiveData<List<IAppointmentItemViewModel>> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.appointments = liveData;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$loadAppointments$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppointmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.appointments.AppointmentsViewModel$loadAppointments$2", f = "AppointmentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppointmentsViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RepairFacility selectedRepairFacility = AppointmentsViewModel.this.getAppViewModel().getSelectedRepairFacility();
                if (selectedRepairFacility == null) {
                    throw new CCCException("Cannot load calendar events because the selected RepairFacility is null", null, 2, null);
                }
                AppointmentsViewModel appointmentsViewModel = AppointmentsViewModel.this;
                List listFilterCalendarEvents = appointmentsViewModel.filterCalendarEvents(appointmentsViewModel.calendarService.getCachedCalendarEvents(selectedRepairFacility.id));
                boolean zIsEmpty = listFilterCalendarEvents.isEmpty();
                AppointmentsViewModel appointmentsViewModel2 = AppointmentsViewModel.this;
                if (zIsEmpty) {
                    appointmentsViewModel2.updateState(CollectionsKt.listOf(new NoAppointmentViewModel(null, 1, null)));
                } else {
                    List list = listFilterCalendarEvents;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new AppointmentItemViewModel((CalendarEvent) it.next()));
                    }
                    appointmentsViewModel2.updateState(arrayList);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object loadAppointments(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$getRefreshTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppointmentsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.appointments.AppointmentsViewModel$getRefreshTaskAsync$1", f = "AppointmentsViewModel.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"repairFacility"}, nl = {55}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppointmentsViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RepairFacility selectedRepairFacility = AppointmentsViewModel.this.getAppViewModel().getSelectedRepairFacility();
                if (selectedRepairFacility != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
                    this.label = 1;
                    obj = AppointmentsViewModel.this.calendarService.getCalendarAsync(selectedRepairFacility.id, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new CCCException("Cannot create refreshTask because the selected RepairFacility is null", null, 2, null);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CalendarEventsResult calendarEventsResult = (CalendarEventsResult) obj;
            CalendarEventsError error = calendarEventsResult.getError();
            if ((error != null ? error.getThrowable() : null) != null) {
                throw calendarEventsResult.getError().getThrowable();
            }
            if (calendarEventsResult.getResult() == null || calendarEventsResult.getResult().isEmpty()) {
                AppointmentsViewModel.this.updateState(CollectionsKt.listOf(new NoAppointmentViewModel(null, 1, null)));
            } else {
                List listFilterCalendarEvents = AppointmentsViewModel.this.filterCalendarEvents(calendarEventsResult.getResult());
                boolean zIsEmpty = listFilterCalendarEvents.isEmpty();
                AppointmentsViewModel appointmentsViewModel = AppointmentsViewModel.this;
                if (zIsEmpty) {
                    appointmentsViewModel.updateState(CollectionsKt.listOf(new NoAppointmentViewModel(null, 1, null)));
                } else {
                    List list = listFilterCalendarEvents;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new AppointmentItemViewModel((CalendarEvent) it.next()));
                    }
                    appointmentsViewModel.updateState(arrayList);
                }
            }
            return null;
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel, com.cccis.cccone.app.ui.IRefreshableContent
    public Deferred<Object> getRefreshTaskAsync() {
        return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(List<? extends IAppointmentItemViewModel> state) {
        this.liveAppointments.postValue(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CalendarEvent> filterCalendarEvents(List<CalendarEvent> events) {
        return SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(events), new Function1() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppointmentsViewModel.filterCalendarEvents$lambda$0(this.f$0, (CalendarEvent) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppointmentsViewModel.filterCalendarEvents$lambda$1((CalendarEvent) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppointmentsViewModel.filterCalendarEvents$lambda$2((CalendarEvent) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppointmentsViewModel.filterCalendarEvents$lambda$3((CalendarEvent) obj));
            }
        }), new Comparator() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewModel$filterCalendarEvents$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((CalendarEvent) t).getStartDateTime(), ((CalendarEvent) t2).getStartDateTime());
            }
        }));
    }

    static final boolean filterCalendarEvents$lambda$0(AppointmentsViewModel appointmentsViewModel, CalendarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return (event.getStartDateTime() == null || event.getDurationMinutes() == 0 || !new Date().before(appointmentsViewModel.getDropTime(event))) ? false : true;
    }

    static final boolean filterCalendarEvents$lambda$1(CalendarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return CalendarEventType.INSTANCE.of(event.getEventType()) != CalendarEventType.Unknown;
    }

    static final boolean filterCalendarEvents$lambda$2(CalendarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CalendarWorkerTask workerTask = event.getWorkerTask();
        if ((workerTask != null ? workerTask.getStatus() : null) == WorkerTaskStatus.Complete) {
            return false;
        }
        CalendarWorkerTask workerTask2 = event.getWorkerTask();
        return (workerTask2 != null ? workerTask2.getStatus() : null) != WorkerTaskStatus.Cancelled;
    }

    static final boolean filterCalendarEvents$lambda$3(CalendarEvent event) {
        CalendarWorkerTaskType taskType;
        CalendarWorkerTaskType taskType2;
        Intrinsics.checkNotNullParameter(event, "event");
        CalendarWorkerTask workerTask = event.getWorkerTask();
        Integer workerTaskTypeDefinitionID = null;
        if ((workerTask != null ? workerTask.getTaskType() : null) == null) {
            return true;
        }
        CalendarWorkerTask workerTask2 = event.getWorkerTask();
        if (((workerTask2 == null || (taskType2 = workerTask2.getTaskType()) == null) ? null : taskType2.getWorkerTaskTypeDefinitionID()) == null) {
            return false;
        }
        com.cccis.cccone.views.home.appointments.item.CalendarWorkerTaskType.Companion companion = com.cccis.cccone.views.home.appointments.item.CalendarWorkerTaskType.INSTANCE;
        CalendarWorkerTask workerTask3 = event.getWorkerTask();
        if (workerTask3 != null && (taskType = workerTask3.getTaskType()) != null) {
            workerTaskTypeDefinitionID = taskType.getWorkerTaskTypeDefinitionID();
        }
        Intrinsics.checkNotNull(workerTaskTypeDefinitionID);
        return companion.of(workerTaskTypeDefinitionID.intValue()) != com.cccis.cccone.views.home.appointments.item.CalendarWorkerTaskType.NotValid;
    }

    private final Date getDropTime(CalendarEvent event) {
        AppointmentItemViewModel.Companion companion = AppointmentItemViewModel.INSTANCE;
        Date startDateTime = event.getStartDateTime();
        Intrinsics.checkNotNull(startDateTime);
        return new Date(companion.convertToLocalDate(startDateTime).getTime() + ((long) ((event.getDurationMinutes() + 30) * 60000)));
    }

    public final WorkFileSearchItemViewModel getWorkfileSearchResultItem(AppointmentItemViewModel vm, long roId) {
        CalendarRepairOrderInfo repairOrderInfo;
        CalendarRepairOrderInfo repairOrderInfo2;
        CalendarRepairOrderInfo repairOrderInfo3;
        CalendarRepairOrderInfo repairOrderInfo4;
        WorkfileSearchResult cachedSearchResultWithId;
        Intrinsics.checkNotNullParameter(vm, "vm");
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        if (selectedRepairFacility != null && (cachedSearchResultWithId = getWorkfileSearchService().getCachedSearchResultWithId(selectedRepairFacility.id, roId)) != null) {
            return new WorkFileSearchItemViewModel(cachedSearchResultWithId, getAppViewModel().getRepairer(), getAppViewModel().getWorkerId(), getAppViewModel().isUserTechnician());
        }
        Repairer repairer = new Repairer();
        repairer.isEstimatingOnly = false;
        Vehicle vehicle = new Vehicle();
        CalendarWorkerTask workerTask = vm.getEvent().getWorkerTask();
        String ownerFirstName = null;
        vehicle.makeName = (workerTask == null || (repairOrderInfo4 = workerTask.getRepairOrderInfo()) == null) ? null : repairOrderInfo4.getMakeCode();
        CalendarWorkerTask workerTask2 = vm.getEvent().getWorkerTask();
        vehicle.modelName = (workerTask2 == null || (repairOrderInfo3 = workerTask2.getRepairOrderInfo()) == null) ? null : repairOrderInfo3.getModel();
        CalendarWorkerTask workerTask3 = vm.getEvent().getWorkerTask();
        vehicle.year = (workerTask3 == null || (repairOrderInfo2 = workerTask3.getRepairOrderInfo()) == null) ? null : Integer.valueOf(repairOrderInfo2.getVehicleYear());
        WorkfileSearchResult workfileSearchResult = new WorkfileSearchResult(0L, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        workfileSearchResult.setId(roId);
        CalendarWorkerTask workerTask4 = vm.getEvent().getWorkerTask();
        if (workerTask4 != null && (repairOrderInfo = workerTask4.getRepairOrderInfo()) != null) {
            ownerFirstName = repairOrderInfo.getOwnerFirstName();
        }
        workfileSearchResult.setFirstName(ownerFirstName);
        workfileSearchResult.setIndividual(true);
        workfileSearchResult.setVehicleInfo(vehicle);
        return new WorkFileSearchItemViewModel(workfileSearchResult, repairer, 0, false);
    }
}
