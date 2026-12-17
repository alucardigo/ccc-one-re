package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel;

import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchSource;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.PunchErrorReason;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.TimeClockError;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockCardContentModelFactory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation.PunchInConfirmationModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModelFactory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010-\u001a\u00020.H\u0094@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u000201J\u0018\u00102\u001a\u00020.2\b\b\u0002\u00103\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u00104J\u0018\u00105\u001a\u00020.2\u0006\u00106\u001a\u0002072\u0006\u00103\u001a\u00020\u0018H\u0002J\u0016\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020:H\u0086@¢\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J \u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0086@¢\u0006\u0002\u0010GJ\u000e\u0010H\u001a\u00020=H\u0086@¢\u0006\u0002\u0010/J\u000e\u0010I\u001a\u00020=H\u0086@¢\u0006\u0002\u0010/J\u000e\u0010J\u001a\u00020=H\u0086@¢\u0006\u0002\u0010/J\u000e\u0010K\u001a\u00020=H\u0086@¢\u0006\u0002\u0010/J\u001a\u0010L\u001a\u00020M2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010FH\u0086@¢\u0006\u0002\u0010NJ\u0006\u0010O\u001a\u00020PJ\u001a\u0010Q\u001a\u0004\u0018\u00010F2\b\u0010>\u001a\u0004\u0018\u00010?H\u0086@¢\u0006\u0002\u0010@J\u0006\u0010R\u001a\u00020.R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010&R\u0012\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "initialContentBaseModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "contentModel", "getContentModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "setContentModel", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;)V", "_contentViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "contentViewModel", "getContentViewModel", "showPastTimeCardDialog", "", "getShowPastTimeCardDialog", "()Z", "setShowPastTimeCardDialog", "(Z)V", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "getTimeCardService", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "timeCardService$delegate", "Lkotlin/Lazy;", "sharedAppViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "getSharedAppViewModel", "()Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "sharedAppViewModel$delegate", "lastRefreshRepairFacilityId", "", "Ljava/lang/Integer;", "locationRefreshJob", "Lkotlinx/coroutines/Job;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "totalTimecardTimeInSeconds", "", "refreshTimeClockData", "shouldLoadGeofenceSettings", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateModel", "models", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockInitialModels;", "refreshTimeClockDataForDate", "dateTime", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStartPunchInProcess", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "punchProcessType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPunchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;", "item", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "coordinates", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStartClockIn", "onStartBreak", "onResume", "onSwitchWork", "punchOut", "Lkotlinx/datetime/LocalDateTime;", "(Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDetailsViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailViewModel;", "validatePunchCommand", "refreshContentViewModel", "UpdatedHours", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockContentViewModelBase> _contentViewModel;
    private final MutableStateFlow<TimeClockHomeCardModel> _model;
    private ITimeClockContentBaseModel contentModel;
    private final StateFlow<TimeClockContentViewModelBase> contentViewModel;
    private Integer lastRefreshRepairFacilityId;
    private Job locationRefreshJob;
    private final StateFlow<TimeClockHomeCardModel> model;

    /* JADX INFO: renamed from: sharedAppViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedAppViewModel;
    private boolean showPastTimeCardDialog;

    /* JADX INFO: renamed from: timeCardService$delegate, reason: from kotlin metadata */
    private final Lazy timeCardService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {74}, m = "onActivated", n = {}, nl = {76}, s = {}, v = 2)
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
            return TimeClockHomeCardViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$refreshTimeClockData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel", f = "TimeClockHomeCardViewModel.kt", i = {0}, l = {102}, m = "refreshTimeClockData", n = {"shouldLoadGeofenceSettings"}, nl = {103}, s = {"Z$0"}, v = 2)
    static final class C09201 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09201(Continuation<? super C09201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockHomeCardViewModel.this.refreshTimeClockData(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$refreshTimeClockDataForDate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel", f = "TimeClockHomeCardViewModel.kt", i = {0}, l = {124}, m = "refreshTimeClockDataForDate", n = {"dateTime"}, nl = {125}, s = {"L$0"}, v = 2)
    static final class C09211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09211(Continuation<? super C09211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockHomeCardViewModel.this.refreshTimeClockDataForDate(null, this);
        }
    }

    public TimeClockHomeCardViewModel(TimeClockHomeCardModel initialState, ITimeClockContentBaseModel initialContentBaseModel) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(initialContentBaseModel, "initialContentBaseModel");
        MutableStateFlow<TimeClockHomeCardModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.contentModel = initialContentBaseModel;
        MutableStateFlow<TimeClockContentViewModelBase> MutableStateFlow2 = StateFlowKt.MutableStateFlow(TimeClockCardContentModelFactory.INSTANCE.buildViewModel(initialContentBaseModel, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockHomeCardViewModel._contentViewModel$lambda$0(this.f$0, (ITimeClockContentBaseModel) obj);
            }
        }));
        this._contentViewModel = MutableStateFlow2;
        this.contentViewModel = FlowKt.asStateFlow(MutableStateFlow2);
        this.showPastTimeCardDialog = initialState.getHasPastTimeCardActivePunch();
        this.timeCardService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockHomeCardViewModel.timeCardService_delegate$lambda$0(this.f$0);
            }
        });
        this.sharedAppViewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockHomeCardViewModel.sharedAppViewModel_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final StateFlow<TimeClockHomeCardModel> getModel() {
        return this.model;
    }

    public final ITimeClockContentBaseModel getContentModel() {
        return this.contentModel;
    }

    public final void setContentModel(ITimeClockContentBaseModel iTimeClockContentBaseModel) {
        Intrinsics.checkNotNullParameter(iTimeClockContentBaseModel, "<set-?>");
        this.contentModel = iTimeClockContentBaseModel;
    }

    static final Unit _contentViewModel$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, ITimeClockContentBaseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        timeClockHomeCardViewModel.contentModel = it;
        return Unit.INSTANCE;
    }

    public final StateFlow<TimeClockContentViewModelBase> getContentViewModel() {
        return this.contentViewModel;
    }

    public final boolean getShowPastTimeCardDialog() {
        return this.showPastTimeCardDialog;
    }

    public final void setShowPastTimeCardDialog(boolean z) {
        this.showPastTimeCardDialog = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ITimeCardService getTimeCardService() {
        return (ITimeCardService) this.timeCardService.getValue();
    }

    static final ITimeCardService timeCardService_delegate$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel) {
        Scope rootScope;
        TimeClockHomeCardViewModel timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
        if (timeClockHomeCardViewModel2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) timeClockHomeCardViewModel2).getScope();
        } else {
            rootScope = timeClockHomeCardViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (ITimeCardService) rootScope.get(Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedAppViewModel getSharedAppViewModel() {
        return (SharedAppViewModel) this.sharedAppViewModel.getValue();
    }

    static final SharedAppViewModel sharedAppViewModel_delegate$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel) {
        Scope rootScope;
        TimeClockHomeCardViewModel timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
        if (timeClockHomeCardViewModel2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) timeClockHomeCardViewModel2).getScope();
        } else {
            rootScope = timeClockHomeCardViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        getEventBus().subscribe(this, Reflection.getOrCreateKotlinClass(LocationChangedEvent.class), new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TimeClockHomeCardViewModel.onActivated$lambda$0(this.f$0, (LocationChangedEvent) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, LocationChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Integer num = timeClockHomeCardViewModel.lastRefreshRepairFacilityId;
        int repairFacilityId = event.getRepairFacilityId();
        if (num != null && num.intValue() == repairFacilityId) {
            return Unit.INSTANCE;
        }
        Job job = timeClockHomeCardViewModel.locationRefreshJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        timeClockHomeCardViewModel.locationRefreshJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(timeClockHomeCardViewModel), null, null, new TimeClockHomeCardViewModel$onActivated$2$1(timeClockHomeCardViewModel, event, null), 3, null);
        return Unit.INSTANCE;
    }

    public final long totalTimecardTimeInSeconds() {
        Long totalHoursInSeconds = this.model.getValue().getTotalHoursInSeconds();
        if (totalHoursInSeconds != null) {
            return totalHoursInSeconds.longValue();
        }
        return 0L;
    }

    public static /* synthetic */ Object refreshTimeClockData$default(TimeClockHomeCardViewModel timeClockHomeCardViewModel, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = true;
        }
        return timeClockHomeCardViewModel.refreshTimeClockData(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refreshTimeClockData(boolean z, Continuation<? super Unit> continuation) throws Exception {
        C09201 c09201;
        if (continuation instanceof C09201) {
            c09201 = (C09201) continuation;
            if ((c09201.label & Integer.MIN_VALUE) != 0) {
                c09201.label -= Integer.MIN_VALUE;
            } else {
                c09201 = new C09201(continuation);
            }
        } else {
            c09201 = new C09201(continuation);
        }
        Object objCreateInitialModels = c09201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09201.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateInitialModels);
            TimeClockHomeCardModelFactory timeClockHomeCardModelFactory = new TimeClockHomeCardModelFactory();
            c09201.Z$0 = z;
            c09201.label = 1;
            objCreateInitialModels = timeClockHomeCardModelFactory.createInitialModels(z, c09201);
            if (objCreateInitialModels == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c09201.Z$0;
            ResultKt.throwOnFailure(objCreateInitialModels);
        }
        updateModel((TimeClockInitialModels) objCreateInitialModels, z);
        return Unit.INSTANCE;
    }

    private final void updateModel(TimeClockInitialModels models, boolean shouldLoadGeofenceSettings) {
        TimeClockHomeCardModel timeClockHomeCardModel;
        if (!shouldLoadGeofenceSettings && models.getTimeClockHomeCardModel().getGeofenceSettings() == null) {
            timeClockHomeCardModel = TimeClockHomeCardModel.copy$default(models.getTimeClockHomeCardModel(), null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, this._model.getValue().getGeofenceSettings(), null, null, null, 1966079, null);
        } else {
            timeClockHomeCardModel = models.getTimeClockHomeCardModel();
        }
        this._model.setValue(timeClockHomeCardModel);
        this.contentModel = models.getTimeClockHomeCardContentModel();
        this.showPastTimeCardDialog = timeClockHomeCardModel.getHasPastTimeCardActivePunch();
        this._contentViewModel.getValue().endTimer();
        this._contentViewModel.setValue(TimeClockCardContentModelFactory.INSTANCE.buildViewModel(models.getTimeClockHomeCardContentModel(), new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockHomeCardViewModel.updateModel$lambda$0(this.f$0, (ITimeClockContentBaseModel) obj);
            }
        }));
    }

    static final Unit updateModel$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, ITimeClockContentBaseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        timeClockHomeCardViewModel.contentModel = it;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refreshTimeClockDataForDate(String str, Continuation<? super Unit> continuation) throws Exception {
        C09211 c09211;
        if (continuation instanceof C09211) {
            c09211 = (C09211) continuation;
            if ((c09211.label & Integer.MIN_VALUE) != 0) {
                c09211.label -= Integer.MIN_VALUE;
            } else {
                c09211 = new C09211(continuation);
            }
        } else {
            c09211 = new C09211(continuation);
        }
        Object timeCardModelsForHistoricalDate = c09211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(timeCardModelsForHistoricalDate);
            TimeClockHomeCardModelFactory timeClockHomeCardModelFactory = new TimeClockHomeCardModelFactory();
            c09211.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c09211.label = 1;
            timeCardModelsForHistoricalDate = timeClockHomeCardModelFactory.getTimeCardModelsForHistoricalDate(str, c09211);
            if (timeCardModelsForHistoricalDate == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(timeCardModelsForHistoricalDate);
        }
        updateModel((TimeClockInitialModels) timeCardModelsForHistoricalDate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartPunchInProcess$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartPunchInProcess$2", f = "TimeClockHomeCardViewModel.kt", i = {0, 0}, l = {138}, m = "invokeSuspend", n = {"timeCardId", "repairFacilityId"}, nl = {145}, s = {"L$0", "I$0"}, v = 2)
    static final class C09172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        final /* synthetic */ PunchProcessType $punchProcessType;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09172(PunchProcessType punchProcessType, Continuation<? super C09172> continuation) {
            super(2, continuation);
            this.$punchProcessType = punchProcessType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new C09172(this.$punchProcessType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C09172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objBuildPunchTypeModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Integer selectedRepairFacilityId = TimeClockHomeCardViewModel.this.getSharedAppViewModel().getSelectedRepairFacilityId();
                if (selectedRepairFacilityId == null) {
                    throw new CCCException("Selected Repair Facility ID is null for worker " + TimeClockHomeCardViewModel.this.getSharedAppViewModel().getWorkerID(), null);
                }
                int iIntValue = selectedRepairFacilityId.intValue();
                Long timeCardId = TimeClockHomeCardViewModel.this.getModel().getValue().getTimeCardId();
                this.L$0 = SpillingKt.nullOutSpilledVariable(timeCardId);
                this.I$0 = iIntValue;
                this.label = 1;
                objBuildPunchTypeModel = new SelectPunchTypeModelFactory().buildPunchTypeModel(this.$punchProcessType, timeCardId, TimeClockHomeCardViewModel.this.getModel().getValue().getLastPunchRepairOrderIds(), TimeClockHomeCardViewModel.this.getModel().getValue().getBreakPunchItems(), this);
                if (objBuildPunchTypeModel == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objBuildPunchTypeModel = obj;
            }
            SelectPunchTypeModel selectPunchTypeModel = (SelectPunchTypeModel) objBuildPunchTypeModel;
            TimeClockHomeCardViewModel.this._model.setValue(TimeClockHomeCardModel.copy$default(TimeClockHomeCardViewModel.this.getModel().getValue(), null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, this.$punchProcessType, null, null, null, null, 2031615, null));
            return selectPunchTypeModel;
        }
    }

    public final Object onStartPunchInProcess(PunchProcessType punchProcessType, Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09172(punchProcessType, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onPunchIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onPunchIn$2", f = "TimeClockHomeCardViewModel.kt", i = {1, 1, 1, 1}, l = {159, 181}, m = "invokeSuspend", n = {"punchDateTime", "repairOrders", "teams", "command"}, nl = {161, 183}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PunchInConfirmationModel>, Object> {
        final /* synthetic */ GeoCoordinates $coordinates;
        final /* synthetic */ PunchTypeItem $item;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GeoCoordinates geoCoordinates, PunchTypeItem punchTypeItem, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$coordinates = geoCoordinates;
            this.$item = punchTypeItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new AnonymousClass2(this.$coordinates, this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PunchInConfirmationModel> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x008a A[LOOP:1: B:20:0x0084->B:22:0x008a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:30:0x0103  */
        /* JADX WARN: Code duplicated, block: B:31:0x010e  */
        /* JADX WARN: Code duplicated, block: B:34:0x0114  */
        /* JADX WARN: Code duplicated, block: B:35:0x011f  */
        /* JADX WARN: Code duplicated, block: B:39:0x015b  */
        /* JADX WARN: Code duplicated, block: B:43:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:52:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:53:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:56:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:57:0x020f  */
        /* JADX WARN: Code duplicated, block: B:60:0x0227  */
        /* JADX WARN: Code duplicated, block: B:61:0x023b  */
        /* JADX WARN: Code duplicated, block: B:64:0x029a  */
        /* JADX WARN: Code duplicated, block: B:65:0x029d  */
        /* JADX WARN: Code duplicated, block: B:67:0x02a1  */
        /* JADX WARN: Code duplicated, block: B:70:0x01c2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x01bb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x019f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
        
            if (r2 == r1) goto L38;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r76) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 795
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$3(TimeClockHomeCardViewModel timeClockHomeCardViewModel, ITimeClockContentBaseModel iTimeClockContentBaseModel) {
            timeClockHomeCardViewModel.setContentModel(iTimeClockContentBaseModel);
            return Unit.INSTANCE;
        }
    }

    public final Object onPunchIn(PunchTypeItem punchTypeItem, GeoCoordinates geoCoordinates, Continuation<? super PunchInConfirmationModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(geoCoordinates, punchTypeItem, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartClockIn$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartClockIn$2", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C09162(Continuation<? super C09162> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new C09162(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C09162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartPunchInProcess = TimeClockHomeCardViewModel.this.onStartPunchInProcess(PunchProcessType.ClockIn, this);
            return objOnStartPunchInProcess == coroutine_suspended ? coroutine_suspended : objOnStartPunchInProcess;
        }
    }

    public final Object onStartClockIn(Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09162(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartBreak$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onStartBreak$2", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C09152(Continuation<? super C09152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new C09152(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C09152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartPunchInProcess = TimeClockHomeCardViewModel.this.onStartPunchInProcess(PunchProcessType.Break, this);
            return objOnStartPunchInProcess == coroutine_suspended ? coroutine_suspended : objOnStartPunchInProcess;
        }
    }

    public final Object onStartBreak(Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09152(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onResume$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onResume$2", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C09142(Continuation<? super C09142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new C09142(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C09142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartPunchInProcess = TimeClockHomeCardViewModel.this.onStartPunchInProcess(PunchProcessType.Resume, this);
            return objOnStartPunchInProcess == coroutine_suspended ? coroutine_suspended : objOnStartPunchInProcess;
        }
    }

    public final Object onResume(Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09142(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onSwitchWork$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$onSwitchWork$2", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelectPunchTypeModel>, Object> {
        int label;

        C09182(Continuation<? super C09182> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockHomeCardViewModel.this.new C09182(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelectPunchTypeModel> continuation) {
            return ((C09182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objOnStartPunchInProcess = TimeClockHomeCardViewModel.this.onStartPunchInProcess(PunchProcessType.SwitchWork, this);
            return objOnStartPunchInProcess == coroutine_suspended ? coroutine_suspended : objOnStartPunchInProcess;
        }
    }

    public final Object onSwitchWork(Continuation<? super SelectPunchTypeModel> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09182(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$punchOut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/datetime/LocalDateTime;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$punchOut$2", f = "TimeClockHomeCardViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {307, 311}, m = "invokeSuspend", n = {"$this$coroutineScope", "currentPunchTypeItem", "punchOutDateTime", "command", "currentPunchId", "$this$coroutineScope", "currentPunchTypeItem", "punchOutDateTime", "command", "currentPunchId"}, nl = {311, 313}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
    static final class C09192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocalDateTime>, Object> {
        final /* synthetic */ GeoCoordinates $coordinates;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09192(GeoCoordinates geoCoordinates, Continuation<? super C09192> continuation) {
            super(2, continuation);
            this.$coordinates = geoCoordinates;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09192 c09192 = TimeClockHomeCardViewModel.this.new C09192(this.$coordinates, continuation);
            c09192.L$0 = obj;
            return c09192;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LocalDateTime> continuation) {
            return ((C09192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws TimeClockError {
            PunchTypeItem punchTypeItem;
            LocalDateTime localDateTimeNowUtc;
            long j;
            PunchOutCommand punchOutCommand;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (TimeClockHomeCardViewModel.this.getModel().getValue().getPunchStatus() != PunchStatus.ClockedIn && TimeClockHomeCardViewModel.this.getModel().getValue().getPunchStatus() != PunchStatus.OnBreak) {
                    throw new TimeClockError("Cannot punch out when not clocked in or on break.", null, PunchErrorReason.InvalidPunchStatus, 2, null);
                }
                punchTypeItem = TimeClockHomeCardViewModel.this.getModel().getValue().getPunchTypeItem();
                if (punchTypeItem == null) {
                    throw new TimeClockError("No active punch type item found in model when trying to punch out.", null, PunchErrorReason.NoActivePunch, 2, null);
                }
                Long punchId = punchTypeItem.getPunchId();
                if (punchId == null) {
                    throw new TimeClockError("Active punch type item has no punch ID.", null, PunchErrorReason.NoPunchId, 2, null);
                }
                long jLongValue = punchId.longValue();
                localDateTimeNowUtc = ServerClock.INSTANCE.nowUtc();
                String string = localDateTimeNowUtc.toString();
                PunchSource punchSource = PunchSource.Mobile;
                GeoCoordinates geoCoordinates = this.$coordinates;
                Double dBoxDouble = geoCoordinates != null ? Boxing.boxDouble(geoCoordinates.getLatitude()) : null;
                GeoCoordinates geoCoordinates2 = this.$coordinates;
                PunchOutCommand punchOutCommand2 = new PunchOutCommand(string, punchSource, (String) null, dBoxDouble, geoCoordinates2 != null ? Boxing.boxDouble(geoCoordinates2.getLongitude()) : null, 4, (DefaultConstructorMarker) null);
                if (((TimeClockHomeCardModel) TimeClockHomeCardViewModel.this._model.getValue()).getCreatedDateTime() != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(punchTypeItem);
                    this.L$2 = localDateTimeNowUtc;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(punchOutCommand2);
                    this.J$0 = jLongValue;
                    this.label = 1;
                    if (TimeClockHomeCardViewModel.this.getTimeCardService().punchOut((int) TimeClockHomeCardViewModel.this.getSharedAppViewModel().getUserId(), jLongValue, punchOutCommand2, this) != coroutine_suspended) {
                        j = jLongValue;
                        punchOutCommand = punchOutCommand2;
                    }
                }
                throw new TimeClockError("Time card model has no created date time. Cannot refresh time card data.", new Exception("Time card model has no created date time. Cannot refresh time card data."), PunchErrorReason.NoActivePunch);
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LocalDateTime localDateTime = (LocalDateTime) this.L$2;
                ResultKt.throwOnFailure(obj);
                return localDateTime;
            }
            j = this.J$0;
            punchOutCommand = (PunchOutCommand) this.L$3;
            localDateTimeNowUtc = (LocalDateTime) this.L$2;
            punchTypeItem = (PunchTypeItem) this.L$1;
            ResultKt.throwOnFailure(obj);
            TimeClockHomeCardViewModel timeClockHomeCardViewModel = TimeClockHomeCardViewModel.this;
            String createdDateTime = ((TimeClockHomeCardModel) timeClockHomeCardViewModel._model.getValue()).getCreatedDateTime();
            Intrinsics.checkNotNull(createdDateTime);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(punchTypeItem);
            this.L$2 = localDateTimeNowUtc;
            this.L$3 = SpillingKt.nullOutSpilledVariable(punchOutCommand);
            this.J$0 = j;
            this.label = 2;
            return timeClockHomeCardViewModel.refreshTimeClockDataForDate(createdDateTime, this) == coroutine_suspended ? coroutine_suspended : localDateTimeNowUtc;
        }
    }

    public static /* synthetic */ Object punchOut$default(TimeClockHomeCardViewModel timeClockHomeCardViewModel, GeoCoordinates geoCoordinates, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            geoCoordinates = null;
        }
        return timeClockHomeCardViewModel.punchOut(geoCoordinates, continuation);
    }

    public final Object punchOut(GeoCoordinates geoCoordinates, Continuation<? super LocalDateTime> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09192(geoCoordinates, null), continuation);
    }

    public final TimeCardDetailViewModel getDetailsViewModel() {
        return new TimeCardDetailViewModel(TimeCardDetailUtil.INSTANCE.buildDetailModel(this.model.getValue()));
    }

    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel$UpdatedHours;", "", "totalHoursInSeconds", "", "workedHoursInSeconds", "paidBreakHoursInSeconds", "unpaidBreakHoursInSeconds", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getTotalHoursInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWorkedHoursInSeconds", "getPaidBreakHoursInSeconds", "getUnpaidBreakHoursInSeconds", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel$UpdatedHours;", "equals", "", "other", "hashCode", "", "toString", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final /* data */ class UpdatedHours {
        private final Long paidBreakHoursInSeconds;
        private final Long totalHoursInSeconds;
        private final Long unpaidBreakHoursInSeconds;
        private final Long workedHoursInSeconds;

        public static /* synthetic */ UpdatedHours copy$default(UpdatedHours updatedHours, Long l, Long l2, Long l3, Long l4, int i, Object obj) {
            if ((i & 1) != 0) {
                l = updatedHours.totalHoursInSeconds;
            }
            if ((i & 2) != 0) {
                l2 = updatedHours.workedHoursInSeconds;
            }
            if ((i & 4) != 0) {
                l3 = updatedHours.paidBreakHoursInSeconds;
            }
            if ((i & 8) != 0) {
                l4 = updatedHours.unpaidBreakHoursInSeconds;
            }
            return updatedHours.copy(l, l2, l3, l4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getTotalHoursInSeconds() {
            return this.totalHoursInSeconds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getWorkedHoursInSeconds() {
            return this.workedHoursInSeconds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getPaidBreakHoursInSeconds() {
            return this.paidBreakHoursInSeconds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getUnpaidBreakHoursInSeconds() {
            return this.unpaidBreakHoursInSeconds;
        }

        public final UpdatedHours copy(Long totalHoursInSeconds, Long workedHoursInSeconds, Long paidBreakHoursInSeconds, Long unpaidBreakHoursInSeconds) {
            return new UpdatedHours(totalHoursInSeconds, workedHoursInSeconds, paidBreakHoursInSeconds, unpaidBreakHoursInSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedHours)) {
                return false;
            }
            UpdatedHours updatedHours = (UpdatedHours) other;
            return Intrinsics.areEqual(this.totalHoursInSeconds, updatedHours.totalHoursInSeconds) && Intrinsics.areEqual(this.workedHoursInSeconds, updatedHours.workedHoursInSeconds) && Intrinsics.areEqual(this.paidBreakHoursInSeconds, updatedHours.paidBreakHoursInSeconds) && Intrinsics.areEqual(this.unpaidBreakHoursInSeconds, updatedHours.unpaidBreakHoursInSeconds);
        }

        public int hashCode() {
            Long l = this.totalHoursInSeconds;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            Long l2 = this.workedHoursInSeconds;
            int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.paidBreakHoursInSeconds;
            int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
            Long l4 = this.unpaidBreakHoursInSeconds;
            return iHashCode3 + (l4 != null ? l4.hashCode() : 0);
        }

        public String toString() {
            return "UpdatedHours(totalHoursInSeconds=" + this.totalHoursInSeconds + ", workedHoursInSeconds=" + this.workedHoursInSeconds + ", paidBreakHoursInSeconds=" + this.paidBreakHoursInSeconds + ", unpaidBreakHoursInSeconds=" + this.unpaidBreakHoursInSeconds + ")";
        }

        public UpdatedHours(Long l, Long l2, Long l3, Long l4) {
            this.totalHoursInSeconds = l;
            this.workedHoursInSeconds = l2;
            this.paidBreakHoursInSeconds = l3;
            this.unpaidBreakHoursInSeconds = l4;
        }

        public final Long getTotalHoursInSeconds() {
            return this.totalHoursInSeconds;
        }

        public final Long getWorkedHoursInSeconds() {
            return this.workedHoursInSeconds;
        }

        public final Long getPaidBreakHoursInSeconds() {
            return this.paidBreakHoursInSeconds;
        }

        public final Long getUnpaidBreakHoursInSeconds() {
            return this.unpaidBreakHoursInSeconds;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$validatePunchCommand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockHomeCardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$validatePunchCommand$2", f = "TimeClockHomeCardViewModel.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeoCoordinates>, Object> {
        final /* synthetic */ PunchProcessType $punchProcessType;
        int label;
        final /* synthetic */ TimeClockHomeCardViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09222(PunchProcessType punchProcessType, TimeClockHomeCardViewModel timeClockHomeCardViewModel, Continuation<? super C09222> continuation) {
            super(2, continuation);
            this.$punchProcessType = punchProcessType;
            this.this$0 = timeClockHomeCardViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09222(this.$punchProcessType, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeoCoordinates> continuation) {
            return ((C09222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objValidatePunchCommand = new PunchValidationUtil().validatePunchCommand(this.$punchProcessType, this.this$0.getModel().getValue().getGeofenceSettings(), this);
            return objValidatePunchCommand == coroutine_suspended ? coroutine_suspended : objValidatePunchCommand;
        }
    }

    public final Object validatePunchCommand(PunchProcessType punchProcessType, Continuation<? super GeoCoordinates> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new C09222(punchProcessType, this, null), continuation);
    }

    public final void refreshContentViewModel() {
        this._contentViewModel.getValue().endTimer();
        ITimeClockContentBaseModel iTimeClockContentBaseModelRefresh = this.contentModel.refresh();
        this.contentModel = iTimeClockContentBaseModelRefresh;
        this._contentViewModel.setValue(TimeClockCardContentModelFactory.INSTANCE.buildViewModel(iTimeClockContentBaseModelRefresh, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockHomeCardViewModel.refreshContentViewModel$lambda$0(this.f$0, (ITimeClockContentBaseModel) obj);
            }
        }));
    }

    static final Unit refreshContentViewModel$lambda$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, ITimeClockContentBaseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        timeClockHomeCardViewModel.contentModel = it;
        return Unit.INSTANCE;
    }
}
