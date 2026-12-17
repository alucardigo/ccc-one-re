package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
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

/* JADX INFO: compiled from: CCCHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1", f = "CCCHorizontalPager.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, nl = {101}, s = {}, v = 2)
final class CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $currentPageIndex$delegate;
    final /* synthetic */ int $dotSizePx;
    final /* synthetic */ LazyListState $indicatorListState;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ int $viewportWidthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1(PagerState pagerState, int i, int i2, LazyListState lazyListState, MutableState<Integer> mutableState, Continuation<? super CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$viewportWidthPx = i;
        this.$dotSizePx = i2;
        this.$indicatorListState = lazyListState;
        this.$currentPageIndex$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1(this.$pagerState, this.$viewportWidthPx, this.$dotSizePx, this.$indicatorListState, this.$currentPageIndex$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PagerState pagerState = this.$pagerState;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(pagerState.getCurrentPage());
                }
            }));
            final int i2 = this.$viewportWidthPx;
            final int i3 = this.$dotSizePx;
            final LazyListState lazyListState = this.$indicatorListState;
            final MutableState<Integer> mutableState = this.$currentPageIndex$delegate;
            this.label = 1;
            if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt$CCCHorizontalPager$PageIndexIndicator$1$1$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(int i4, Continuation<? super Unit> continuation) {
                    CCCHorizontalPagerKt.CCCHorizontalPager_yxae9cw$PageIndexIndicator$lambda$0$2(mutableState, i4);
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
