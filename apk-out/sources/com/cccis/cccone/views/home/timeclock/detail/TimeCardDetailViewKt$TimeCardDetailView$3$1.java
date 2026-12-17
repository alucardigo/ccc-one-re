package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.runtime.MutableState;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$3$1", f = "TimeCardDetailView.kt", i = {}, l = {Token.METHOD}, m = "invokeSuspend", n = {}, nl = {Token.ARROW}, s = {}, v = 2)
final class TimeCardDetailViewKt$TimeCardDetailView$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<LocalDateTime> $pendingSnapRestoreDate$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeCardDetailViewKt$TimeCardDetailView$3$1(MutableState<LocalDateTime> mutableState, Continuation<? super TimeCardDetailViewKt$TimeCardDetailView$3$1> continuation) {
        super(2, continuation);
        this.$pendingSnapRestoreDate$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeCardDetailViewKt$TimeCardDetailView$3$1(this.$pendingSnapRestoreDate$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeCardDetailViewKt$TimeCardDetailView$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (TimeCardDetailViewKt.TimeCardDetailView$lambda$16(this.$pendingSnapRestoreDate$delegate) != null) {
                Duration.Companion companion = Duration.INSTANCE;
                this.label = 1;
                if (DelayKt.m13559delayVtjQ1oo(DurationKt.toDuration(4000L, DurationUnit.MILLISECONDS), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$pendingSnapRestoreDate$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
