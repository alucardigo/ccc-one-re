package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HorizontalPagerWithDotsIndicatorScreen.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1", f = "HorizontalPagerWithDotsIndicatorScreen.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, nl = {32}, s = {}, v = 2)
final class HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Integer> $initialPage$delegate;
    final /* synthetic */ PagerState $pagerState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1(PagerState pagerState, State<Integer> state, Continuation<? super HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$initialPage$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1(this.$pagerState, this.$initialPage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (PagerState.animateScrollToPage$default(this.$pagerState, HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$0(this.$initialPage$delegate), 0.0f, null, this, 6, null) == coroutine_suspended) {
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
