package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$4$1", f = "TimeCardDetailView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TimeCardDetailViewKt$TimeCardDetailView$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<TimeCardDetailModel> $model$delegate;
    final /* synthetic */ Function1<PunchHistoryItemModel, Unit> $onOpenRepairOrders;
    final /* synthetic */ MutableState<String> $pendingRoRestoreId$delegate;
    final /* synthetic */ MutableState<Boolean> $restoreRoConsumed$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TimeCardDetailViewKt$TimeCardDetailView$4$1(MutableState<Boolean> mutableState, MutableState<String> mutableState2, State<TimeCardDetailModel> state, Function1<? super PunchHistoryItemModel, Unit> function1, Continuation<? super TimeCardDetailViewKt$TimeCardDetailView$4$1> continuation) {
        super(2, continuation);
        this.$restoreRoConsumed$delegate = mutableState;
        this.$pendingRoRestoreId$delegate = mutableState2;
        this.$model$delegate = state;
        this.$onOpenRepairOrders = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeCardDetailViewKt$TimeCardDetailView$4$1(this.$restoreRoConsumed$delegate, this.$pendingRoRestoreId$delegate, this.$model$delegate, this.$onOpenRepairOrders, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeCardDetailViewKt$TimeCardDetailView$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strTimeCardDetailView$lambda$13;
        Object next;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!TimeCardDetailViewKt.TimeCardDetailView$lambda$25(this.$restoreRoConsumed$delegate) && (strTimeCardDetailView$lambda$13 = TimeCardDetailViewKt.TimeCardDetailView$lambda$13(this.$pendingRoRestoreId$delegate)) != null) {
                List<IPunchHistoryItem> punchHistoryItems = TimeCardDetailViewKt.TimeCardDetailView$lambda$0(this.$model$delegate).getPunchHistoryItems();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : punchHistoryItems) {
                    if (obj2 instanceof PunchHistoryItemModel) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    PunchHistoryItemModel punchHistoryItemModel = (PunchHistoryItemModel) next;
                    if (Intrinsics.areEqual(punchHistoryItemModel.getId(), strTimeCardDetailView$lambda$13) && punchHistoryItemModel.getHasRepairOrders()) {
                        break;
                    }
                }
                PunchHistoryItemModel punchHistoryItemModel2 = (PunchHistoryItemModel) next;
                if (punchHistoryItemModel2 != null) {
                    Function1<PunchHistoryItemModel, Unit> function1 = this.$onOpenRepairOrders;
                    MutableState<String> mutableState = this.$pendingRoRestoreId$delegate;
                    MutableState<Boolean> mutableState2 = this.$restoreRoConsumed$delegate;
                    function1.invoke(punchHistoryItemModel2);
                    mutableState.setValue(null);
                    TimeCardDetailViewKt.TimeCardDetailView$lambda$26(mutableState2, true);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
