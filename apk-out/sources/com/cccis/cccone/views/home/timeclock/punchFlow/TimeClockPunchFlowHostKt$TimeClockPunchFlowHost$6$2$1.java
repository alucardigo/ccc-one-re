package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockPunchFlowHost.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ SnapshotStateList<LaborPunchRoute> $backStack;
    final /* synthetic */ MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> $laborOwner$delegate;
    final /* synthetic */ SelectPunchTypeViewModel $sheetViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1(SnapshotStateList<LaborPunchRoute> snapshotStateList, SelectPunchTypeViewModel selectPunchTypeViewModel, MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState) {
        super(0, Intrinsics.Kotlin.class, "enterLaborFlow", "TimeClockPunchFlowHost$enterLaborFlow(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$backStack = snapshotStateList;
        this.$sheetViewModel = selectPunchTypeViewModel;
        this.$laborOwner$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$enterLaborFlow(this.$backStack, this.$sheetViewModel, this.$laborOwner$delegate);
    }
}
