package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockPunch.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "updatePunchType", "", "punchTypeItem", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunch {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Scope activeScope;
    private final MutableStateFlow<PunchTypeItem> _model;
    private final StateFlow<PunchTypeItem> model;

    public TimeClockPunch(PunchTypeItem initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<PunchTypeItem> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<PunchTypeItem> getModel() {
        return this.model;
    }

    public final void updatePunchType(PunchTypeItem punchTypeItem) {
        Intrinsics.checkNotNullParameter(punchTypeItem, "punchTypeItem");
        this._model.setValue(punchTypeItem);
    }

    /* JADX INFO: compiled from: TimeClockPunch.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0006\u0010\u0018\u001a\u00020\u0019JH\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010%J2\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0086@¢\u0006\u0002\u0010(R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch$Companion;", "", "<init>", "()V", "activeScope", "Lorg/koin/core/scope/Scope;", "setActiveScope", "", "scope", "clearActiveScope", "requireActiveScope", "getSingleton", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "selectRoVM", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderViewModel;", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "lastRoIds", "", "selectLaborTypeVM", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeViewModel;", "vinScannerVM", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerViewModel;", "selectTeamVM", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel;", "getPunchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "type", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "repairFacilityId", "", "userId", "workerId", "timeCardId", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;Ljava/lang/Integer;IILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoAndTeamsEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;Ljava/lang/Integer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setActiveScope(Scope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            TimeClockPunch.activeScope = scope;
        }

        public final void clearActiveScope(Scope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            if (TimeClockPunch.activeScope == scope) {
                TimeClockPunch.activeScope = null;
            }
        }

        private final Scope requireActiveScope() {
            Scope scope = TimeClockPunch.activeScope;
            if (scope != null) {
                return scope;
            }
            throw new IllegalStateException("No active TimeClockPunch scope. A punch flow must be presented before resolving its view models.");
        }

        public final TimeClockPunch getSingleton() {
            return (TimeClockPunch) requireActiveScope().get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null);
        }

        public final TimeClockSelectRepairOrderViewModel selectRoVM(final List<TimeClockRepairOrderModel> repairOrders, final List<Long> lastRoIds) {
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            Intrinsics.checkNotNullParameter(lastRoIds, "lastRoIds");
            return (TimeClockSelectRepairOrderViewModel) requireActiveScope().get(Reflection.getOrCreateKotlinClass(TimeClockSelectRepairOrderViewModel.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParametersHolderKt.parametersOf(repairOrders, lastRoIds);
                }
            });
        }

        public final TimeClockSelectLaborTypeViewModel selectLaborTypeVM(final List<TimeClockRepairOrderModel> repairOrders) {
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            return (TimeClockSelectLaborTypeViewModel) requireActiveScope().get(Reflection.getOrCreateKotlinClass(TimeClockSelectLaborTypeViewModel.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParametersHolderKt.parametersOf(repairOrders);
                }
            });
        }

        public final TimeClockVinScannerViewModel vinScannerVM(final List<TimeClockRepairOrderModel> repairOrders) {
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            return (TimeClockVinScannerViewModel) requireActiveScope().get(Reflection.getOrCreateKotlinClass(TimeClockVinScannerViewModel.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParametersHolderKt.parametersOf(repairOrders);
                }
            });
        }

        public final SelectTeamViewModel selectTeamVM() {
            return (SelectTeamViewModel) requireActiveScope().get(Reflection.getOrCreateKotlinClass(SelectTeamViewModel.class), null, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object getPunchCategories(PunchCategoryType punchCategoryType, ITimeCardService iTimeCardService, Integer num, int i, int i2, Long l, Continuation<? super List<TimecardPunchCategory>> continuation) throws Exception {
            TimeClockPunch$Companion$getPunchCategories$1 timeClockPunch$Companion$getPunchCategories$1;
            if (continuation instanceof TimeClockPunch$Companion$getPunchCategories$1) {
                timeClockPunch$Companion$getPunchCategories$1 = (TimeClockPunch$Companion$getPunchCategories$1) continuation;
                if ((timeClockPunch$Companion$getPunchCategories$1.label & Integer.MIN_VALUE) != 0) {
                    timeClockPunch$Companion$getPunchCategories$1.label -= Integer.MIN_VALUE;
                } else {
                    timeClockPunch$Companion$getPunchCategories$1 = new TimeClockPunch$Companion$getPunchCategories$1(this, continuation);
                }
            } else {
                timeClockPunch$Companion$getPunchCategories$1 = new TimeClockPunch$Companion$getPunchCategories$1(this, continuation);
            }
            Object punchCategories = timeClockPunch$Companion$getPunchCategories$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = timeClockPunch$Companion$getPunchCategories$1.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(punchCategories);
                    if (num == null) {
                        return CollectionsKt.emptyList();
                    }
                    int iIntValue = num.intValue();
                    timeClockPunch$Companion$getPunchCategories$1.L$0 = SpillingKt.nullOutSpilledVariable(punchCategoryType);
                    timeClockPunch$Companion$getPunchCategories$1.L$1 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                    timeClockPunch$Companion$getPunchCategories$1.L$2 = SpillingKt.nullOutSpilledVariable(num);
                    timeClockPunch$Companion$getPunchCategories$1.L$3 = SpillingKt.nullOutSpilledVariable(l);
                    timeClockPunch$Companion$getPunchCategories$1.I$0 = i;
                    timeClockPunch$Companion$getPunchCategories$1.I$1 = i2;
                    timeClockPunch$Companion$getPunchCategories$1.label = 1;
                    punchCategories = iTimeCardService.getPunchCategories(iIntValue, punchCategoryType, i, i2, l, timeClockPunch$Companion$getPunchCategories$1);
                    if (punchCategories == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = timeClockPunch$Companion$getPunchCategories$1.I$1;
                    int i5 = timeClockPunch$Companion$getPunchCategories$1.I$0;
                    ResultKt.throwOnFailure(punchCategories);
                }
                return ((TimecardPunchCategoryResponse) punchCategories).getTimecardPunchCategories();
            } catch (Throwable th) {
                TracerKt.getTracerX().traceWarning("Unable to load work punch categories: " + th.getMessage());
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object getRoAndTeamsEligibility(ITimeCardService iTimeCardService, Integer num, int i, int i2, Continuation<? super RepairEligibilityResponse> continuation) throws Exception {
            TimeClockPunch$Companion$getRoAndTeamsEligibility$1 timeClockPunch$Companion$getRoAndTeamsEligibility$1;
            if (continuation instanceof TimeClockPunch$Companion$getRoAndTeamsEligibility$1) {
                timeClockPunch$Companion$getRoAndTeamsEligibility$1 = (TimeClockPunch$Companion$getRoAndTeamsEligibility$1) continuation;
                if ((timeClockPunch$Companion$getRoAndTeamsEligibility$1.label & Integer.MIN_VALUE) != 0) {
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.label -= Integer.MIN_VALUE;
                } else {
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1 = new TimeClockPunch$Companion$getRoAndTeamsEligibility$1(this, continuation);
                }
            } else {
                timeClockPunch$Companion$getRoAndTeamsEligibility$1 = new TimeClockPunch$Companion$getRoAndTeamsEligibility$1(this, continuation);
            }
            Object repairEligibility = timeClockPunch$Companion$getRoAndTeamsEligibility$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = timeClockPunch$Companion$getRoAndTeamsEligibility$1.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(repairEligibility);
                    if (num == null) {
                        return null;
                    }
                    int iIntValue = num.intValue();
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.L$0 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.L$1 = SpillingKt.nullOutSpilledVariable(num);
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.I$0 = i;
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.I$1 = i2;
                    timeClockPunch$Companion$getRoAndTeamsEligibility$1.label = 1;
                    repairEligibility = iTimeCardService.getRepairEligibility(i, i2, iIntValue, timeClockPunch$Companion$getRoAndTeamsEligibility$1);
                    if (repairEligibility == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = timeClockPunch$Companion$getRoAndTeamsEligibility$1.I$1;
                    int i5 = timeClockPunch$Companion$getRoAndTeamsEligibility$1.I$0;
                    ResultKt.throwOnFailure(repairEligibility);
                }
                return (RepairEligibilityResponse) repairEligibility;
            } catch (Throwable th) {
                TracerKt.getTracerX().traceWarning("Unable to load repair eligibility: " + th.getMessage());
                throw th;
            }
        }
    }
}
