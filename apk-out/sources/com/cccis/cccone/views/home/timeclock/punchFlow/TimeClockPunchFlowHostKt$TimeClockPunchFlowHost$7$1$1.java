package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamViewModel;
import com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockPunchFlowHost.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ SnapshotStateList<LaborPunchRoute> $backStack;
    final /* synthetic */ MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> $laborOwner$delegate;
    final /* synthetic */ MutableState<SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel>> $roOwner$delegate;
    final /* synthetic */ MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> $teamOwner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1(SnapshotStateList<LaborPunchRoute> snapshotStateList, MutableState<SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel>> mutableState, MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState2, MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "pop", "TimeClockPunchFlowHost$pop(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$backStack = snapshotStateList;
        this.$roOwner$delegate = mutableState;
        this.$laborOwner$delegate = mutableState2;
        this.$teamOwner$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$pop(this.$backStack, this.$roOwner$delegate, this.$laborOwner$delegate, this.$teamOwner$delegate);
    }
}
