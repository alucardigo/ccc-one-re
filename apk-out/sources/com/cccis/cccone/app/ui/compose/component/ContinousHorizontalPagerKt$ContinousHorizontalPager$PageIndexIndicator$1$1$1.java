package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ContinousHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1", f = "ContinousHorizontalPager.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, nl = {122}, s = {}, v = 2)
final class ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $currentPageIndex$delegate;
    final /* synthetic */ int $dotSizePx;
    final /* synthetic */ LazyListState $indicatorListState;
    final /* synthetic */ List<T> $items;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ int $viewportWidthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1(PagerState pagerState, List<? extends T> list, int i, int i2, LazyListState lazyListState, MutableIntState mutableIntState, Continuation<? super ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$items = list;
        this.$viewportWidthPx = i;
        this.$dotSizePx = i2;
        this.$indicatorListState = lazyListState;
        this.$currentPageIndex$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1(this.$pagerState, this.$items, this.$viewportWidthPx, this.$dotSizePx, this.$indicatorListState, this.$currentPageIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PagerState pagerState = this.$pagerState;
            final List<T> list = this.$items;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(ContinousHorizontalPagerKt.actualPageIndex(pagerState.getCurrentPage(), list.size()));
                }
            }));
            final int i2 = this.$viewportWidthPx;
            final int i3 = this.$dotSizePx;
            final LazyListState lazyListState = this.$indicatorListState;
            final MutableIntState mutableIntState = this.$currentPageIndex$delegate;
            this.label = 1;
            if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(int i4, Continuation<? super Unit> continuation) {
                    mutableIntState.setIntValue(i4);
                    int i5 = i2;
                    if (i5 > 0) {
                        Object objAnimateScrollToItem = lazyListState.animateScrollToItem(i4, -((i5 / 2) - (i3 / 2)), continuation);
                        return objAnimateScrollToItem == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem : Unit.INSTANCE;
                    }
                    Object objAnimateScrollToItem$default = LazyListState.animateScrollToItem$default(lazyListState, i4, 0, continuation, 2, null);
                    return objAnimateScrollToItem$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollToItem$default : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
