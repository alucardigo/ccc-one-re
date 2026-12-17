package com.cccis.cccone.app.async;

import com.cccis.framework.core.android.async.Dispatcher;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: ReauthAwareBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\b\u00028\u00000\r0\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b9¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/app/async/OnReauthRepeatBlock;", "T", "Lcom/cccis/cccone/app/async/ReauthAwareBlock;", "eventBus", "Lcom/squareup/otto/Bus;", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "innerBlock", "Lkotlin/Function0;", "<init>", "(Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/android/async/Dispatcher;Lkotlin/jvm/functions/Function0;)V", "onReauthAsync", "Lkotlinx/coroutines/Deferred;", "Lcom/cccis/cccone/app/async/ReauthResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OnReauthRepeatBlock<T> extends ReauthAwareBlock<T> {
    public static final int $stable = 8;

    @Override // com.cccis.cccone.app.async.ReauthAwareBlock
    public Object onReauthAsync(Continuation<? super Deferred<? extends ReauthResult<? extends T>>> continuation) {
        return onReauthAsync$suspendImpl(this, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnReauthRepeatBlock(Bus eventBus, Dispatcher dispatcher, Function0<? extends T> innerBlock) {
        super(eventBus, dispatcher, innerBlock);
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(innerBlock, "innerBlock");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.async.OnReauthRepeatBlock$onReauthAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReauthAwareBlock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/app/async/ReauthResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.async.OnReauthRepeatBlock$onReauthAsync$2", f = "ReauthAwareBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReauthResult<? extends T>>, Object> {
        int label;
        final /* synthetic */ OnReauthRepeatBlock<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OnReauthRepeatBlock<T> onReauthRepeatBlock, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = onReauthRepeatBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReauthResult<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new ReauthResult(this.this$0.getInnerBlock().invoke(), null, false, 6, null);
        }
    }

    static /* synthetic */ <T> Object onReauthAsync$suspendImpl(OnReauthRepeatBlock<T> onReauthRepeatBlock, Continuation<? super Deferred<? extends ReauthResult<? extends T>>> continuation) {
        return BuildersKt__Builders_commonKt.async$default(onReauthRepeatBlock, onReauthRepeatBlock.getDispatcher().mo11513default(), null, new AnonymousClass2(onReauthRepeatBlock, null), 2, null);
    }
}
