package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.pager.PagerState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContinousHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1", f = "ContinousHorizontalPager.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, nl = {155}, s = {}, v = 2)
final class ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ List<T> $items;
    final /* synthetic */ PagerState $pagerState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1(PagerState pagerState, int i, List<? extends T> list, Continuation<? super ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$index = i;
        this.$items = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1(this.$pagerState, this.$index, this.$items, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PagerState pagerState = this.$pagerState;
            this.label = 1;
            if (PagerState.scrollToPage$default(pagerState, ContinousHorizontalPagerKt.nearestVirtualPage(pagerState.getCurrentPage(), this.$index, this.$items.size()), 0.0f, this, 2, null) == coroutine_suspended) {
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
