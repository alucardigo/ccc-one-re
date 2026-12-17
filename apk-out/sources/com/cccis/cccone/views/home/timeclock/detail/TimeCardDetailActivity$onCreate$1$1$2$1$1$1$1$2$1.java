package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeCardDetailActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TimeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1 extends FunctionReferenceImpl implements Function1<PunchHistoryItemModel, Unit> {
    final /* synthetic */ MutableState<ROPunchHistoryDetailViewModel> $roDetailViewModel$delegate;
    final /* synthetic */ TimeCardDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1(TimeCardDetailActivity timeCardDetailActivity, MutableState<ROPunchHistoryDetailViewModel> mutableState) {
        super(1, Intrinsics.Kotlin.class, "openRepairOrders", "invokeSuspend$lambda$0$openRepairOrders(Lcom/cccis/cccone/views/home/timeclock/detail/TimeCardDetailActivity;Landroidx/compose/runtime/MutableState;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;)V", 0);
        this.this$0 = timeCardDetailActivity;
        this.$roDetailViewModel$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PunchHistoryItemModel punchHistoryItemModel) {
        invoke2(punchHistoryItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PunchHistoryItemModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$openRepairOrders(this.this$0, this.$roDetailViewModel$delegate, p0);
    }
}
