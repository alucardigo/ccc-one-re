package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views;

import androidx.compose.foundation.lazy.LazyListState;
import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PartUkExpandableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1", f = "PartUkExpandableListView.kt", i = {}, l = {367, 368, 369}, m = "invokeSuspend", n = {}, nl = {368, 369, 370}, s = {}, v = 2)
final class PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $hourLazyState;
    final /* synthetic */ LazyListState $minuteLazyState;
    final /* synthetic */ TwoLayerCCCBottomSheetScaffoldState $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1(TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, LazyListState lazyListState, LazyListState lazyListState2, Continuation<? super PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1> continuation) {
        super(2, continuation);
        this.$scaffoldState = twoLayerCCCBottomSheetScaffoldState;
        this.$hourLazyState = lazyListState;
        this.$minuteLazyState = lazyListState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1(this.$scaffoldState, this.$hourLazyState, this.$minuteLazyState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (androidx.compose.foundation.lazy.LazyListState.animateScrollToItem$default(r10.$minuteLazyState, 0, 0, r10, 2, null) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5e
        L15:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4c
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3a
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldState r11 = r10.$scaffoldState
            com.cccis.cccone.app.ui.compose.component.CCCBottomSheetState r11 = r11.getFirstBottomSheetState()
            r1 = r10
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r10.label = r4
            java.lang.Object r11 = r11.collapse(r1)
            if (r11 != r0) goto L3a
            goto L5d
        L3a:
            androidx.compose.foundation.lazy.LazyListState r4 = r10.$hourLazyState
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r10.label = r3
            r5 = 0
            r6 = 0
            r8 = 2
            r9 = 0
            java.lang.Object r11 = androidx.compose.foundation.lazy.LazyListState.animateScrollToItem$default(r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L4c
            goto L5d
        L4c:
            androidx.compose.foundation.lazy.LazyListState r3 = r10.$minuteLazyState
            r6 = r10
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r10.label = r2
            r4 = 0
            r5 = 0
            r7 = 2
            r8 = 0
            java.lang.Object r10 = androidx.compose.foundation.lazy.LazyListState.animateScrollToItem$default(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
