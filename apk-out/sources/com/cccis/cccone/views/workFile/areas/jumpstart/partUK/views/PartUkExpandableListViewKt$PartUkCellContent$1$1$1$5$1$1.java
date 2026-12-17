package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views;

import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldState;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PartUkExpandableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1", f = "PartUkExpandableListView.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, nl = {396}, s = {}, v = 2)
final class PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PartUkViewModel $partUkVm;
    final /* synthetic */ TwoLayerCCCBottomSheetScaffoldState $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1(PartUkViewModel partUkViewModel, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, Continuation<? super PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1> continuation) {
        super(2, continuation);
        this.$partUkVm = partUkViewModel;
        this.$scaffoldState = twoLayerCCCBottomSheetScaffoldState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1(this.$partUkVm, this.$scaffoldState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$partUkVm.openLaborHourPicker();
            this.label = 1;
            if (this.$scaffoldState.getFirstBottomSheetState().expand(this) == coroutine_suspended) {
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
