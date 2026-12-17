package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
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
final /* synthetic */ class TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ SnapshotStateList<LaborPunchRoute> $backStack;
    final /* synthetic */ MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> $teamOwner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1(SnapshotStateList<LaborPunchRoute> snapshotStateList, MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState) {
        super(0, Intrinsics.Kotlin.class, "enterTeamFlow", "TimeClockPunchFlowHost$enterTeamFlow(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$backStack = snapshotStateList;
        this.$teamOwner$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$enterTeamFlow(this.$backStack, this.$teamOwner$delegate);
    }
}
